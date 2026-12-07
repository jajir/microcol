"""Live X11 and MCP contract check, with a purpose-built desktop fixture."""
import asyncio
import base64
import json
import os
from pathlib import Path
import subprocess
import sys
import time

RESULTS = Path(os.environ["UX_RESULTS"])


def fixture():
    import tkinter as tk
    root = tk.Tk()
    root.geometry("800x600+100+100")
    root.configure(background="white")
    text = tk.StringVar()
    state = {"text": "", "drag": None, "return": False, "scroll": 0, "mouse": []}
    def save(*args):
        state["text"] = text.get()
        (RESULTS / "fixture.json").write_text(json.dumps(state))
    entry = tk.Entry(root, textvariable=text)
    entry.place(x=20, y=20, width=500, height=35)
    text.trace_add("write", save)
    def enter(event):
        def completed():
            state["return"] = True
            entry.configure(background="lightgreen")
            save()
        root.after(500, completed)
    entry.bind("<Return>", enter)
    canvas = tk.Canvas(root, background="lightblue")
    canvas.place(x=20, y=100, width=500, height=350)
    canvas.create_rectangle(20, 20, 100, 100, fill="yellow")
    def dragged(event):
        state["drag"] = [event.x_root, event.y_root]
        save()
    def scrolled(event):
        state["scroll"] += 1
        save()
    def released(event):
        state["mouse"].append(event.state & 0x4d)  # X11 Shift, Control, Mod1/Alt, Mod4/Super.
        save()
    canvas.bind("<ButtonRelease-1>", released)
    canvas.bind("<B1-Motion>", dragged)
    canvas.bind("<Button-5>", scrolled)
    def ready():
        # Use the mapped client origin; Openbox owns placement and input focus.
        state["origin"] = [root.winfo_rootx(), root.winfo_rooty()]
        save()
    root.after(200, ready)
    root.mainloop()


async def check_javafx_drag(call):
    log_path = RESULTS / "javafx-drag.log"
    with log_path.open("w") as log:
        process = subprocess.Popen([
            "java", "-Dprism.order=sw", "-cp", "/opt/akropia/game.jar",
            str(Path(__file__).parent / "fixtures" / "DragFixture.java")],
            stdout=log, stderr=log)
        try:
            for _ in range(200):
                ready = next((line for line in log_path.read_text().splitlines()
                              if line.startswith("READY ")), None)
                if ready:
                    break
                assert process.poll() is None, "JavaFX fixture exited; inspect javafx-drag.log"
                await asyncio.sleep(0.05)
            else:
                raise RuntimeError("JavaFX fixture failed to start")
            x, y, to_x, to_y, full_x, full_y, full_to_x, full_to_y = map(int, ready.split()[1:])
            await call("drag", x=x, y=y, to_x=to_x, to_y=to_y)
            assert "DROPPED" in log_path.read_text().splitlines(), "JavaFX drop not delivered"
            for modifiers in ([], ["shift"], ["ctrl"], ["alt"], ["meta"], ["ctrl", "shift"], ["shift", "ctrl", "alt", "meta"]):
                # GTK maps Super to WINDOWS, not JavaFX META (macOS Command).
                flags = " ".join(str(m in modifiers).lower() for m in ("shift", "ctrl", "alt")) + " false"
                offset = len(log_path.read_text())
                await call("drag", x=full_x, y=full_y, to_x=full_to_x, to_y=full_to_y, modifiers=modifiers)
                assert "MODIFIED_DROP " + flags in log_path.read_text()[offset:].splitlines(), ("drop modifiers", modifiers)
                # Pause beyond the click interval so each double-click starts at count one.
                await call("wait", seconds=0.6)
                offset = len(log_path.read_text())
                await call("double_click", x=full_to_x, y=full_to_y, modifiers=modifiers)
                assert "CLICK 2 " + flags in log_path.read_text()[offset:].splitlines(), ("double-click modifiers", modifiers)
                await call("wait", seconds=0.6)
                offset = len(log_path.read_text())
                await call("click", x=full_to_x, y=full_to_y, modifiers=modifiers)
                assert "CLICK 1 " + flags in log_path.read_text()[offset:].splitlines(), ("click modifiers", modifiers)
                await call("wait", seconds=0.6)
                offset = len(log_path.read_text())
                await call("click", x=full_to_x, y=full_to_y)
                assert "CLICK 1 false false false false" in log_path.read_text()[offset:].splitlines(), "Modifiers stuck after gesture"
        finally:
            process.terminate()
            process.wait(timeout=5)


async def check():
    from mcp import ClientSession, StdioServerParameters
    from mcp.client.stdio import stdio_client
    process = subprocess.Popen([sys.executable, __file__, "fixture"])
    checks = []
    try:
        for _ in range(100):
            if (RESULTS / "fixture.json").exists():
                break
            await asyncio.sleep(0.05)
        else:
            raise RuntimeError("Desktop fixture failed to start")
        x, y = json.loads((RESULTS / "fixture.json").read_text())["origin"]
        parameters = StdioServerParameters(command=sys.executable, args=["/opt/ux/server.py"], env=dict(os.environ))
        async with stdio_client(parameters) as streams:
            async with ClientSession(*streams) as client:
                await client.initialize()
                listed = await client.list_tools()
                assert {t.name for t in listed.tools} == {"screenshot", "click", "double_click", "move", "drag", "scroll", "key", "type_text", "wait", "record_note"}
                for tool in listed.tools:
                    if tool.name in {"click", "double_click", "drag", "move", "scroll", "key", "type_text"}:
                        assert tool.inputSchema["properties"]["wait_after"]["default"] == 0.25
                checks.append("MCP initialization and ten desktop tools with wait_after")
                async def call(name, **arguments):
                    result = await client.call_tool(name, arguments)
                    assert not result.isError, str(result)
                    return result
                result = await call("screenshot")
                image = next(c for c in result.content if c.type == "image")
                assert base64.b64decode(image.data).startswith(b"\x89PNG")
                checks.append("MCP returns actual PNG pixels")
                invalid = await client.call_tool("click", {"x": -1, "y": 0})
                assert invalid.isError
                checks.append("out-of-screen input rejected")
                await call("click", x=x + 60, y=y + 35)
                await call("type_text", text="Příliš žluťoučký 🦊")
                await call("key", combo="Return", wait_after=0.8)
                assert json.loads((RESULTS / "fixture.json").read_text())["return"], "Delayed UI result not ready after combined action/wait"
                checks.append("action wait_after includes delayed UI result in one call")
                await call("drag", x=x + 60, y=y + 140, to_x=x + 200, to_y=y + 240)
                await call("scroll", x=x + 200, y=y + 240, amount=2)
                await call("move", x=400, y=400)
                result = await call("wait", seconds=0.1)
                source = json.loads(next(c.text for c in result.content if c.type == "text"))["frame"]
                state = json.loads((RESULTS / "fixture.json").read_text())
                assert state["text"] == "Příliš žluťoučký 🦊", state
                assert state["return"], state
                assert state["drag"] == [x + 200, y + 240], state
                assert state["scroll"] == 2, state
                checks += ["focus and Unicode clipboard", "keyboard Return", "native drag", "native scroll"]
                frames_before = set((RESULTS / "screenshots").glob("*.png"))
                result = await call("record_note", goal="self-check", expected="native inputs", observed=str(state), source=source)
                assert set((RESULTS / "screenshots").glob("*.png")) == frames_before, "Note captured a redundant screenshot"
                metadata = json.loads(next(c.text for c in result.content if c.type == "text"))
                assert metadata["reused_frame"] and metadata["frame"] == source
                checks.append("cited notes reuse screenshots without desktop capture")
                events = [json.loads(line) for line in (RESULTS / "actions.jsonl").read_text().splitlines()]
                assert any(e["kind"] == "note" for e in events)
                for event in events:
                    for field in ("frame", "before", "after"):
                        if field in event:
                            assert (RESULTS / "screenshots" / event[field]).is_file()
                checks.append("durable notes and linked screenshot files")
                await call("record_note", goal="profile finding", expected="explicit fields",
                           observed="Unicode nález", source=source, finding="Clear feedback",
                           category="finding", classification="positive", severity="info")
                await call("record_note", goal="screen coverage", expected="tracked coverage",
                           observed="fixture tested", source=source, category="coverage",
                           screen="fixture", status="tested")
                invalid = await client.call_tool("record_note", {"goal": "invalid", "expected": "reject",
                    "observed": "invalid type", "source": "fixture", "category": "finding"})
                assert invalid.isError
                recorded = [json.loads(line) for line in (RESULTS / "actions.jsonl").read_text().splitlines()]
                invalid = await client.call_tool("record_note", {"goal": "invalid citation",
                    "expected": "reject before logging", "observed": "unknown screenshot",
                    "source": "0" * 32})
                assert invalid.isError
                assert recorded == [json.loads(line) for line in (RESULTS / "actions.jsonl").read_text().splitlines()]
                assert any(e.get("finding_id") == "UX-001" for e in recorded)
                assert any(e.get("screen") == "fixture" and e.get("status") == "tested" for e in recorded)
                checks.append("structured profile findings and coverage through MCP")
                for modifiers, mask in ((["meta"], 64), (["shift", "ctrl", "alt", "meta"], 77)):
                    for action, count in (("click", 1), ("double_click", 2), ("drag", 1)):
                        offset = len(json.loads((RESULTS / "fixture.json").read_text())["mouse"])
                        arguments = {"x": x + 60, "y": y + 140, "modifiers": modifiers}
                        if action == "drag":
                            arguments.update(to_x=x + 200, to_y=y + 240)
                        await call(action, **arguments)
                        events = json.loads((RESULTS / "fixture.json").read_text())["mouse"][offset:]
                        assert events == [mask] * count, (action, modifiers, events)
                        await call("click", x=x + 60, y=y + 140)
                        assert json.loads((RESULTS / "fixture.json").read_text())["mouse"][-1] == 0
                checks.append("X11 Super and combined modifiers held and released through MCP")
                await check_javafx_drag(call)
                checks += ["JavaFX native drag-and-drop delivers payload",
                           "JavaFX double-click count and click modifiers through MCP",
                           "JavaFX drop modifiers and released keys through MCP"]
    finally:
        process.terminate()
        process.wait(timeout=5)
    with (RESULTS / "game.log").open("w") as log:
        game = subprocess.Popen(["java", "-Duser.home=/home/player", "-Dprism.order=sw", "-DsoundEnabled=false",
                                 "-jar", "/opt/akropia/game.jar"], stdout=log, stderr=log)
        try:
            await asyncio.sleep(5)
            assert game.poll() is None, "Packaged game exited; inspect game.log"
            from desktop import Desktop
            metadata, _ = Desktop(RESULTS).observe()
            (RESULTS / "game-frame.json").write_text(json.dumps(metadata))
            checks.append("packaged game remains running and captured")
        finally:
            game.terminate()
            game.wait(timeout=5)
    (RESULTS / "selfcheck.json").write_text(json.dumps({"checks": checks, "failures": 0}, indent=2) + "\n")
    print("PASS: " + str(len(checks)) + " live X11/MCP checks", flush=True)


if __name__ == "__main__":
    if sys.argv[1:] == ["fixture"]:
        fixture()
    else:
        asyncio.run(check())

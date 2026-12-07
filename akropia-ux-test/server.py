"""Only screen-level tools are exposed to the player; MCP uses stdio."""
import json
import os
from typing import List, Optional
from mcp.server.fastmcp import FastMCP, Image
from desktop import Desktop

desktop = Desktop(os.environ["UX_RESULTS"], int(os.environ.get("UX_MAX_ACTIONS", "100")))
mcp = FastMCP("Akropia desktop")


def result(value):
    metadata, data = value
    return [json.dumps(metadata), Image(data=data, format="png")]


@mcp.tool()
def screenshot():
    """See the actual X11 screen. All tool coordinates use these unscaled pixels."""
    return result(desktop.observe())


@mcp.tool()
def click(x: int, y: int, button: str = "left", modifiers: Optional[List[str]] = None, wait_after: float = 0.25):
    """Click with optional held shift/ctrl/alt/meta modifiers; return a screenshot. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("click", x=x, y=y, button=button, modifiers=modifiers or [], wait_after=wait_after))

@mcp.tool()
def double_click(x: int, y: int, button: str = "left", modifiers: Optional[List[str]] = None, wait_after: float = 0.25):
    """Send two native clicks 100 ms apart with optional shift/ctrl/alt/meta held. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("double_click", x=x, y=y, button=button, modifiers=modifiers or [], wait_after=wait_after))

@mcp.tool()
def move(x: int, y: int, wait_after: float = 0.25):
    """Move the pointer to inspect a visible control or its tooltip. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("move", x=x, y=y, wait_after=wait_after))


@mcp.tool()
def drag(x: int, y: int, to_x: int, to_y: int, modifiers: Optional[List[str]] = None, wait_after: float = 0.25):
    """Drag with the left button; hold shift/ctrl/alt/meta through drop, then release. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("drag", x=x, y=y, to_x=to_x, to_y=to_y, modifiers=modifiers or [], wait_after=wait_after))

@mcp.tool()
def scroll(x: int, y: int, amount: int, wait_after: float = 0.25):
    """Scroll at a location: negative up, positive down, at most ten notches. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("scroll", x=x, y=y, amount=amount, wait_after=wait_after))


@mcp.tool()
def key(combo: str, wait_after: float = 0.25):
    """Press an X11 key/chord, such as Escape, Return, Right or ctrl+s. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("key", combo=combo, wait_after=wait_after))


@mcp.tool()
def type_text(text: str, wait_after: float = 0.25):
    """Paste Unicode text into the focused text field using the X11 clipboard. Wait wait_after seconds (0–5) before the result screenshot."""
    return result(desktop.perform("text", text=text, wait_after=wait_after))


@mcp.tool()
def wait(seconds: float = 1):
    """Wait up to five seconds for a transition, then inspect a new screenshot."""
    return result(desktop.perform("wait", seconds=seconds))


@mcp.tool()
def record_note(goal: str, expected: str, observed: str, source: str, finding: str = "",
                category: str = "progress", classification: str = "", severity: str = "",
                turn: Optional[int] = None, screen: str = "", status: str = ""):
    """Record changes/milestones or a minimal turn checkpoint; reuse cited screenshots.

    Categories: progress, finding, coverage or final session outcome.

    finding: classification bug/unclear/contradiction/hypothesis/tool_error/positive,
    severity high/medium/low/info. coverage: screen and status
    tested/visited/unavailable/not_reached. session: status
    time_window/victory/defeat/blocked/action_limit. turn belongs to progress.
    Findings receive stable run-local IDs. Source cites screenshots/UI evidence.
    """
    return desktop.note(goal, expected, observed, source, finding, category,
                        classification, severity, turn, screen, status)


if __name__ == "__main__":
    mcp.run(transport="stdio")

package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.nio.file.Files;
import com.google.gson.*;
import org.mockito.Mockito;
import org.mockito.ArgumentMatchers;
import org.akropia.gui.FileSelectingService;
import org.akropia.model.*;

/** Founder-specific fixture choices and distinct observations of the colony. */
public final class FounderConstructionPage extends AbstractScreen {
    public FounderConstructionPage(TestContext context) {
        super(context);
    }

    public void prepareOffer(Founder founder, boolean queued) throws Exception {
        JsonObject saved = new Gson().fromJson(Files.readString(
                new File("src/test/scenarios/F48-founder-construction.akropia")
                        .toPath()),
                JsonObject.class);
        JsonObject model = saved.getAsJsonObject("model");
        JsonObject congress = model.getAsJsonObject("gameManager")
                .getAsJsonArray("players").get(0).getAsJsonObject()
                .getAsJsonObject("congress");
        if (founder == Founder.ADAM_SMITH) {
            congress.getAsJsonArray("members").add("HENRY_HUDSON");
            congress.addProperty("owls", 200);
        }
        if (queued) {
            JsonObject entry = new JsonObject();
            entry.addProperty("id", 9);
            entry.addProperty("type", "CONSTRUCTION");
            entry.addProperty("constructionType", "IRON_WORKS");
            model.getAsJsonArray("colonies").get(0).getAsJsonObject()
                    .getAsJsonArray("buildingQueue").add(entry);
        }
        File file = new File(System.getProperty("user.home"),
                "founder-construction.akropia");
        Files.writeString(file.toPath(), saved.toString());
        Mockito.when(getContext().getClassFromGuice(FileSelectingService.class)
                .loadFile(ArgumentMatchers.any(File.class))).thenReturn(file);
    }

    public void verifyMember(Founder founder) {
        assertTrue(getModel().getCurrentPlayer().getCongressMembers()
                .contains(founder));
    }

    public void verifyRushUnavailable(final String expectedReason) {
        assertTrue(getButtonById("constructionRushConfirm").isDisabled());
        assertEquals(expectedReason,
                getLabeledById("constructionRushDetail").getText());
        assertTrue(getModel().getColonyById(0).orElseThrow()
                .getColonyBuildingQueue().getRushQuote().isEmpty());
    }
}

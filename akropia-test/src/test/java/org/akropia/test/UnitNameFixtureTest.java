package org.akropia.test;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("local")
class UnitNameFixtureTest {
    @Test
    void copiedUnitsAndEquipmentDoNotRetainTheOriginalPersonalName() {
        final JsonObject worker = new JsonObject();
        worker.addProperty("id", 0);
        worker.addProperty("type", "COLONIST");
        UnitNameFixture.assign(worker);
        final JsonObject copy = worker.deepCopy();
        copy.addProperty("id", 1);
        UnitNameFixture.assign(copy);
        assertNotEquals(worker.get("name"), copy.get("name"));
        copy.addProperty("type", "WAGON");
        UnitNameFixture.assign(copy);
        assertTrue(copy.get("name").isJsonNull());
        copy.addProperty("type", "GALLEON");
        UnitNameFixture.assign(copy);
        assertFalse(copy.get("name").getAsString().isBlank());
        assertNotEquals(worker.get("name"), copy.get("name"));
    }
}

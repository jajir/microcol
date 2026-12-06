package org.akropia.test;

import org.akropia.model.UnitNames;
import org.akropia.model.UnitType;

import com.google.gson.JsonObject;

/** Explicitly give authored or copied test units their current identity. */
public final class UnitNameFixture {
    private UnitNameFixture() {
    }

    public static void assign(final JsonObject unit) {
        unit.addProperty("name",
                UnitNames.initialName(
                        UnitType.valueOf(unit.get("type").getAsString()),
                        unit.get("id").getAsInt()));
    }
}

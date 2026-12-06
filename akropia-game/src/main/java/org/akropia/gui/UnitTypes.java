package org.akropia.gui;

import org.akropia.i18n.MessageKeyResource;
import org.akropia.model.UnitType;

/**
 * Define keys for terrain names.
 */
public enum UnitTypes implements MessageKeyResource {

    MASTER_OLIVE_GROWER_name, MASTER_OLIVE_GROWER_name_7,
    MASTER_OLIVE_GROWER_name_7pl, MASTER_SHEPHERD_name, MASTER_SHEPHERD_name_7,
    MASTER_SHEPHERD_name_7pl, MASTER_GRAPE_GROWER_name,
    MASTER_GRAPE_GROWER_name_7, MASTER_GRAPE_GROWER_name_7pl, ARTILLERY_name,
    ARTILLERY_name_7, ARTILLERY_name_7pl, BRAVE_name, BRAVE_name_7,
    BRAVE_name_7pl, CARAVEL_name, CARAVEL_name_7, CARAVEL_name_7pl,
    MERCHANTMAN_name, MERCHANTMAN_name_7, MERCHANTMAN_name_7pl, SEA_RAIDER_name,
    SEA_RAIDER_name_7, SEA_RAIDER_name_7pl, WAR_GALLEY_name, WAR_GALLEY_name_7,
    WAR_GALLEY_name_7pl, FRIGATE_name, FRIGATE_name_7, FRIGATE_name_7pl,
    GALLEON_name, GALLEON_name_7, GALLEON_name_7pl, COLONIST_name,
    COLONIST_name_7, COLONIST_name_7pl, MASTER_BLACKSMITH_name,
    MASTER_BLACKSMITH_name_7, MASTER_BLACKSMITH_name_7pl, WAGON_name,
    WAGON_name_7, WAGON_name_7pl, EXPERT_FARMER_name, EXPERT_FARMER_name_7,
    EXPERT_FARMER_name_7pl, EXPERT_FISHERMAN_name, EXPERT_FISHERMAN_name_7,
    EXPERT_FISHERMAN_name_7pl, EXPERT_CLAY_DIGGER_name,
    EXPERT_CLAY_DIGGER_name_7, EXPERT_CLAY_DIGGER_name_7pl,
    EXPERT_SILVER_MINER_name, EXPERT_SILVER_MINER_name_7,
    EXPERT_SILVER_MINER_name_7pl, EXPERT_LUMBERJACK_name,
    EXPERT_LUMBERJACK_name_7, EXPERT_LUMBERJACK_name_7pl, EXPERT_ORE_MINER_name,
    EXPERT_ORE_MINER_name_7, EXPERT_ORE_MINER_name_7pl, MASTER_CARPENTER_name,
    MASTER_CARPENTER_name_7, MASTER_CARPENTER_name_7pl, MASTER_OIL_MAKER_name,
    MASTER_OIL_MAKER_name_7, MASTER_OIL_MAKER_name_7pl, MASTER_WEAVER_name,
    MASTER_WEAVER_name_7, MASTER_WEAVER_name_7pl, MASTER_WINEMAKER_name,
    MASTER_WINEMAKER_name_7, MASTER_WINEMAKER_name_7pl, MASTER_POTTER_name,
    MASTER_POTTER_name_7, MASTER_POTTER_name_7pl, MASTER_WEAPONSMITH_name,
    MASTER_WEAPONSMITH_name_7, MASTER_WEAPONSMITH_name_7pl,
    ORPHIC_TELESTES_name, ORPHIC_TELESTES_name_7, ORPHIC_TELESTES_name_7pl,
    PHILOSOPHER_name, PHILOSOPHER_name_7, PHILOSOPHER_name_7pl, WAYFARER_name,
    WAYFARER_name_7, WAYFARER_name_7pl, CULTIVATOR_name, CULTIVATOR_name_7,
    CULTIVATOR_name_7pl, VETERAN_SOLDIER_name, VETERAN_SOLDIER_name_7,
    VETERAN_SOLDIER_name_7pl, JESUIT_MISSIONARY_name, JESUIT_MISSIONARY_name_7,
    JESUIT_MISSIONARY_name_7pl, INDENTURED_SERVANT_name,
    INDENTURED_SERVANT_name_7, INDENTURED_SERVANT_name_7pl, PETTY_CRIMINAL_name,
    PETTY_CRIMINAL_name_7, PETTY_CRIMINAL_name_7pl, TREASURE_TRAIN_name,
    TREASURE_TRAIN_name_7, TREASURE_TRAIN_name_7pl;

    private static final String UNIT_SUFFIX_NAME = "_name";

    private static final String UNIT_SUFFIX_NAME_7 = "_name_7";

    private static final String UNIT_SUFFIX_NAME_7pl = "_name_7pl";

    public static String label(final org.akropia.i18n.I18n i18n,
            final org.akropia.model.Unit unit) {
        return unit.getName().map(name -> name + " · ").orElse("")
                + i18n.get(getUnitName(unit.getType()));
    }

    public static UnitTypes getUnitName(final UnitType unitType) {
        final String key = unitType.name() + UNIT_SUFFIX_NAME;
        return valueOf(key);
    }

    public static UnitTypes getUnitName7(final UnitType unitType) {
        final String key = unitType.name() + UNIT_SUFFIX_NAME_7;
        return valueOf(key);
    }

    public static UnitTypes getUnitName7pl(final UnitType unitType) {
        final String key = unitType.name() + UNIT_SUFFIX_NAME_7pl;
        return valueOf(key);
    }

}

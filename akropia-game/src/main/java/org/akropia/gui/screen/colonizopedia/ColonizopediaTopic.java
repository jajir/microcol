package org.akropia.gui.screen.colonizopedia;

import java.text.Normalizer;
import java.util.Arrays;
import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.GameFeatureVisibility.Feature;
import org.akropia.gui.screen.colony.ConstructionTypeName;
import org.akropia.model.ConstructionType;
import org.akropia.model.TerrainType;
import org.akropia.model.UnitType;
import org.akropia.model.ResourceOverlay;
import java.util.Locale;

import org.akropia.i18n.I18n;

/**
 * Rule topics of the Colonizopedia. The texts describe supported rules only;
 * the owning model and the rule documents decide the behavior.
 */
public enum ColonizopediaTopic {
    IDENTITIES(Colonizopedia.topic_identities_title,
            Colonizopedia.topic_identities_body),

    MOVEMENT(Colonizopedia.topic_movement_title,
            Colonizopedia.topic_movement_body),
    CARGO(Colonizopedia.topic_cargo_title, Colonizopedia.topic_cargo_body),
    COLONIES(Colonizopedia.topic_colonies_title,
            Colonizopedia.topic_colonies_body, Feature.FOUNDING),
    PRODUCTION(Colonizopedia.topic_production_title,
            Colonizopedia.topic_production_body, Feature.COLONIES),
    TRADE(Colonizopedia.topic_trade_title, Colonizopedia.topic_trade_body),
    DIPLOMACY(Colonizopedia.topic_diplomacy_title,
            Colonizopedia.topic_diplomacy_body, Feature.DIPLOMACY),
    COMBAT(Colonizopedia.topic_combat_title, Colonizopedia.topic_combat_body,
            Feature.MILITARY),
    INDEPENDENCE(Colonizopedia.topic_independence_title,
            Colonizopedia.topic_independence_body, Feature.INDEPENDENCE),
    SCORING(Colonizopedia.topic_scoring_title,
            Colonizopedia.topic_scoring_body),
    TERRAIN(Colonizopedia.topic_terrain_title,
            Colonizopedia.topic_terrain_body),
    RESOURCES(Colonizopedia.topic_resources_title,
            Colonizopedia.topic_resources_body),
    UNITS(Colonizopedia.topic_units_title, Colonizopedia.topic_units_body),
    BUILDINGS(Colonizopedia.topic_buildings_title,
            Colonizopedia.topic_buildings_body, Feature.COLONIES),
    KNOWLEDGE(Colonizopedia.topic_knowledge_title,
            Colonizopedia.topic_knowledge_body, Feature.KNOWLEDGE);

    private final Colonizopedia title;

    private final Colonizopedia body;
    private final Feature requiredFeature;

    ColonizopediaTopic(final Colonizopedia title, final Colonizopedia body) {
        this(title, body, null);
    }

    ColonizopediaTopic(final Colonizopedia title, final Colonizopedia body,
            final Feature requiredFeature) {
        this.title = title;
        this.body = body;
        this.requiredFeature = requiredFeature;
    }

    public boolean isVisible(final GameFeatureVisibility visibility) {
        return requiredFeature == null || visibility.isVisible(requiredFeature);
    }

    public String getTitle(final I18n i18n) {
        return i18n.get(title);
    }

    String getBody(final I18n i18n, final GameFeatureVisibility visibility) {
        final String text = i18n.get(body);
        if (this == TRADE && visibility.isVisible(Feature.TRADE_ROUTES)) {
            return text + "\n\n" + i18n.get(Colonizopedia.topic_trade_routes);
        }
        return text;
    }

    /**
     * Search the localized title and body. Letter case and accents are ignored;
     * a blank query matches every topic.
     *
     * @param i18n       localization used for the current language
     * @param visibility the same feature policy as for the displayed article
     * @param query      text typed by the player
     * @return true when the topic should stay in the list
     */
    boolean matches(final I18n i18n, final String query,
            final GameFeatureVisibility visibility) {
        final String needle = fold(query);
        return needle.isEmpty() || fold(getTitle(i18n)).contains(needle)
                || fold(getBody(i18n, visibility)).contains(needle)
                || referenceMatches(i18n, needle);
    }

    private boolean referenceMatches(final I18n i18n, final String needle) {
        if (this == KNOWLEDGE) {
            if (Arrays.stream(new Colonizopedia[] {
                    Colonizopedia.knowledgeStepsTitle,
                    Colonizopedia.knowledgeSteps, Colonizopedia.knowledgeCancel,
                    Colonizopedia.knowledgeRulesTitle,
                    Colonizopedia.knowledgeRules, Colonizopedia.knowledgePrice,
                    Colonizopedia.knowledgeIllustrations,
                    Colonizopedia.knowledgeOverview,
                    Colonizopedia.knowledgeEffect,
                    Colonizopedia.knowledgeHistory })
                    .anyMatch(key -> fold(i18n.get(key)).contains(needle))) {
                return true;
            }
            return Arrays.stream(org.akropia.model.Founder.values()).anyMatch(
                    founder -> fold(org.akropia.gui.screen.congress.CongressText
                            .name(i18n, founder)).contains(needle)
                            || fold(org.akropia.gui.screen.congress.KnowledgeReference
                                    .of(founder).getArtifact(i18n))
                                    .contains(needle));
        }
        if (this == BUILDINGS) {
            return ConstructionType.ALL.stream()
                    .anyMatch(type -> fold(
                            i18n.get(ConstructionTypeName.getNameForType(type)))
                            .contains(needle));
        }
        final LocalizationHelper names = new LocalizationHelper(i18n);
        if (this == UNITS) {
            return UnitType.UNIT_TYPES.stream().anyMatch(
                    type -> fold(names.getUnitName(type)).contains(needle));
        }
        if (this == TERRAIN) {
            return TerrainType.TERRAINS.stream()
                    .anyMatch(terrain -> fold(names.getTerrainName(terrain))
                            .contains(needle));
        }
        return this == RESOURCES && Arrays.stream(ResourceOverlay.values())
                .filter(resource -> resource != ResourceOverlay.NONE).anyMatch(
                        resource -> fold(names.getResourceOverlayName(resource))
                                .contains(needle));
    }

    private static String fold(final String text) {
        return Normalizer.normalize(text.strip(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }

}

package org.akropia.model;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Discoveries in tree order. A reference can only point to an earlier constant,
 * so a prerequisite cycle cannot be declared.
 */
public enum Founder {
    HERNANDO_DE_SOTO(Category.EXPLORATION),
    FERDINAND_MAGELLAN(Category.EXPLORATION, HERNANDO_DE_SOTO),
    FRANCIS_DRAKE(Category.MILITARY, FERDINAND_MAGELLAN),
    JOHN_PAUL_JONES(Category.MILITARY, FERDINAND_MAGELLAN),
    FRANCISCO_DE_CORONADO(Category.EXPLORATION, HERNANDO_DE_SOTO),

    PAUL_REVERE(Category.MILITARY),
    SIEUR_DE_LA_SALLE(Category.EXPLORATION, PAUL_REVERE),
    GEORGE_WASHINGTON(Category.MILITARY, PAUL_REVERE),
    HERNAN_CORTES(Category.MILITARY, GEORGE_WASHINGTON),

    HENRY_HUDSON(Category.EXPLORATION),
    ADAM_SMITH(Category.TRADE, HENRY_HUDSON),

    PETER_STUYVESANT(Category.TRADE),
    JAN_DE_WITT(Category.TRADE, PETER_STUYVESANT),
    THOMAS_PAINE(Category.POLITICAL, PETER_STUYVESANT),
    JAKOB_FUGGER(Category.TRADE, THOMAS_PAINE),

    BENJAMIN_FRANKLIN(Category.POLITICAL),
    PETER_MINUIT(Category.TRADE, BENJAMIN_FRANKLIN),
    POCAHONTAS(Category.POLITICAL, BENJAMIN_FRANKLIN),
    THOMAS_JEFFERSON(Category.POLITICAL, BENJAMIN_FRANKLIN),
    SIMON_BOLIVAR(Category.POLITICAL, THOMAS_JEFFERSON),

    WILLIAM_PENN(Category.RELIGIOUS),
    JEAN_DE_BREBEUF(Category.RELIGIOUS, WILLIAM_PENN),
    JUAN_DE_SEPULVEDA(Category.RELIGIOUS, JEAN_DE_BREBEUF),
    WILLIAM_BREWSTER(Category.RELIGIOUS, WILLIAM_PENN),
    BARTOLOME_DE_LAS_CASAS(Category.RELIGIOUS, WILLIAM_BREWSTER);

    public enum Category {
        MILITARY, POLITICAL, TRADE, RELIGIOUS, EXPLORATION
    }

    private final Category category;
    private final Founder prerequisite;

    Founder(final Category category) {
        this(category, null);
    }

    Founder(final Category category, final Founder prerequisite) {
        this.category = category;
        this.prerequisite = prerequisite;
    }

    public Category getCategory() {
        return category;
    }

    /** Empty for discoveries unlocked directly by the first colony. */
    public Optional<Founder> getPrerequisite() {
        return Optional.ofNullable(prerequisite);
    }

    public static List<Founder> firstDiscoveries() {
        return following(null);
    }

    public List<Founder> getSuccessors() {
        return following(this);
    }

    private static List<Founder> following(final Founder parent) {
        return Arrays.stream(values()).filter(f -> f.prerequisite == parent)
                .toList();
    }
}

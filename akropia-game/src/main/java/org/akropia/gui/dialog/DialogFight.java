package org.akropia.gui.dialog;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.preferences.PreferencesProperties;
import org.akropia.gui.util.AbstractMessageWindow;
import org.akropia.gui.util.ModalActions;
import org.akropia.gui.util.ViewUtil;
import org.akropia.i18n.I18n;
import org.akropia.model.AttackOrder;
import org.akropia.model.ColonyDefense;
import org.akropia.model.CombatStrength;
import org.akropia.model.Unit;
import org.akropia.model.unit.UnitNativeBrave;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.text.TextAlignment;

public final class DialogFight extends AbstractMessageWindow {

    /**
     * It's <code>true</code> when user choose to fight.
     */
    private boolean userChooseFight = false;

    private final I18n i18n;

    private final Label declaration = new Label();

    private final Label attackerStrength = new Label();
    private final Label defenderStrength = new Label();
    private final Label combatChance = new Label();

    private final CheckBox checkBoxShowNextTime;

    private final Label titleLabel;
    private final Label labelAttacker;
    private final Label labelDefender;
    private final Button buttonCancel;
    private final Button buttonFight;

    private final Label defenderLabelName;

    private final ImageView defenderImageView;

    private final Label attackerLabelName;

    private final ImageView attackerImageView;

    private final LocalizationHelper localizationHelper;

    private final ImageProvider imageProvider;

    /**
     * Constructor when parentFrame is not available.
     *
     * @param i18n                  required localization helper class
     * @param viewUtil              required show dialog utilities
     * @param imageProvider         required image provider
     * @param localizationHelper    required localization helper
     * @param preferencesProperties required game preferences
     */
    @Inject
    public DialogFight(final I18n i18n, final ViewUtil viewUtil,
            final ImageProvider imageProvider,
            final LocalizationHelper localizationHelper,
            final PreferencesProperties preferencesProperties) {
        super(viewUtil, i18n);
        this.i18n = i18n;
        this.localizationHelper = Preconditions
                .checkNotNull(localizationHelper);
        this.imageProvider = Preconditions.checkNotNull(imageProvider);
        setTitle(i18n.get(Dialog.fight_title));

        final GridPane root = new GridPane();
        root.setId("fightReview");
        final ColumnConstraints columnLeft = new ColumnConstraints();
        columnLeft.setHalignment(HPos.LEFT);
        final ColumnConstraints columnMiddle = new ColumnConstraints();
        columnMiddle.setHgrow(Priority.ALWAYS);
        columnMiddle.setHalignment(HPos.CENTER);
        final ColumnConstraints columnRight = new ColumnConstraints();
        columnRight.setHalignment(HPos.RIGHT);
        root.getColumnConstraints().addAll(columnLeft, columnMiddle,
                columnRight);
        root.setHgap(10);
        root.setVgap(10);
        root.setPadding(new Insets(25, 25, 25, 25));
        init(root);

        // Y=0
        // dialog title
        titleLabel = new Label();
        root.add(titleLabel, 0, 0, 3, 1);

        // Y=1
        // attacker and defender titles
        labelAttacker = new Label();
        root.add(labelAttacker, 0, 1);
        labelDefender = new Label();
        root.add(labelDefender, 2, 1);
        // sword image
        final ImageView swords = new ImageView(
                imageProvider.getImage(ImageProvider.IMG_CROSSED_SWORDS));
        root.add(swords, 1, 1, 1, 3);

        // Y=2
        // Unit names
        attackerLabelName = new Label();
        attackerLabelName.setId("fightAttacker");
        root.add(attackerLabelName, 0, 2);
        defenderLabelName = new Label();
        defenderLabelName.setId("fightDefender");
        root.add(defenderLabelName, 2, 2);

        // Y=3
        // Unit's images
        attackerImageView = new ImageView();
        attackerImageView.setId("fightAttackerImage");
        root.add(attackerImageView, 0, 3);
        defenderImageView = new ImageView();
        defenderImageView.setId("fightDefenderImage");
        root.add(defenderImageView, 2, 3);

        attackerStrength.setId("fightAttackerStrength");
        defenderStrength.setId("fightDefenderStrength");
        combatChance.setId("fightChance");
        attackerStrength.setWrapText(true);
        defenderStrength.setWrapText(true);
        attackerStrength.setMaxWidth(230);
        defenderStrength.setMaxWidth(230);
        combatChance.setWrapText(true);
        combatChance.setMaxWidth(460);
        root.add(attackerStrength, 0, 4);
        root.add(defenderStrength, 2, 4);
        root.add(combatChance, 0, 5, 3, 1);

        // Y=3
        // checkbox with question
        declaration.setId("fightDeclaration");
        declaration.setWrapText(true);
        declaration.setMaxWidth(420);
        root.add(declaration, 0, 8, 3, 1);
        checkBoxShowNextTime = new CheckBox();
        checkBoxShowNextTime.setId("fightHideAdvisor");
        checkBoxShowNextTime.setWrapText(true);
        checkBoxShowNextTime.setTextAlignment(TextAlignment.JUSTIFY);
        // following force dialog to split message into several lines.
        checkBoxShowNextTime.setMaxWidth(300);
        root.add(checkBoxShowNextTime, 0, 9, 3, 1);

        // Y=10
        // Cancel and OK buttons
        buttonCancel = ActionButtons.button(ButtonIcon.CANCEL);
        buttonCancel.setId("fightCancel");
        buttonCancel.setCancelButton(true);
        buttonCancel.setOnAction(e -> onClickCancel(
                checkBoxShowNextTime.isSelected(), preferencesProperties));

        buttonFight = ActionButtons.button(ButtonIcon.MILITARY);
        buttonFight.setId("fightConfirm");
        buttonCancel.requestFocus();
        buttonFight.setOnAction(e -> onClickFight(
                checkBoxShowNextTime.isSelected(), preferencesProperties));
        root.add(new ModalActions(buttonFight, buttonCancel), 0, 10, 3, 1);
    }

    public boolean showAndWait(final AttackOrder order) {
        userChooseFight = false;
        checkBoxShowNextTime.setSelected(false);
        final boolean mandatoryReview = order.isDeclarationRequired()
                || order.isSeaRaiderException();
        checkBoxShowNextTime.setVisible(!mandatoryReview);
        checkBoxShowNextTime.setManaged(!mandatoryReview);
        declaration.setVisible(mandatoryReview);
        declaration.setManaged(mandatoryReview);
        declaration
                .setText(
                        order.isDeclarationRequired()
                                ? i18n.get(Dialog.fight_declaration,
                                        order.getDefender().getOwner()
                                                .getDisplayName())
                                : order.isSeaRaiderException()
                                        ? i18n.get(
                                                Dialog.fight_seaRaiderException)
                                        : "");
        final boolean hasStrengths = order.getCombatStrengths().isPresent();
        attackerStrength.setVisible(hasStrengths);
        attackerStrength.setManaged(hasStrengths);
        defenderStrength.setVisible(hasStrengths);
        defenderStrength.setManaged(hasStrengths);
        combatChance.setVisible(hasStrengths);
        combatChance.setManaged(hasStrengths);
        order.getCombatStrengths().ifPresent(strengths -> {
            attackerStrength.setText(
                    describe(strengths.getAttacker(), order.getAttacker()));
            defenderStrength.setText(
                    describe(strengths.getDefender(), order.getDefender()));
            combatChance
                    .setText(
                            i18n.get(Dialog.fight_chance, number(100
                                    * strengths.getAttackerWinProbability()))
                                    + "\n"
                                    + (isNativeBattle(order) ? nativeNote(order)
                                            : order.getColonyDefense()
                                                    .isPresent()
                                                            ? isArmedRoleBattle(
                                                                    order) ? i18n.get(Dialog.fight_roleLoss) : colonyNote(order.getColonyDefense().get())
                                                            : i18n.get(order
                                                                    .getNavalPreview()
                                                                    .isPresent()
                                                                            ? Dialog.fight_navalLoss
                                                                            : hasSpecialRole(
                                                                                    order.getAttacker())
                                                                                    || hasSpecialRole(
                                                                                            order.getDefender())
                                                                                                    ? Dialog.fight_roleLoss
                                                                                                    : order.getAttacker() instanceof org.akropia.model.unit.UnitArtillery
                                                                                                            || order.getDefender() instanceof org.akropia.model.unit.UnitArtillery
                                                                                                                    ? Dialog.fight_artilleryLoss
                                                                                                                    : Dialog.fight_equipmentLoss)));
        });
        final Unit attacker = order.getAttacker();
        final Unit defender = order.getDefender();
        localizationHelper.bindText(attackerLabelName.textProperty(),
                () -> unitName(attacker));
        attackerImageView.setImage(imageProvider.getUnitImage(attacker));
        localizationHelper.bindText(defenderLabelName.textProperty(),
                () -> order.getColonyDefense().map(this::colonyDefenderName)
                        .orElseGet(() -> unitName(defender)));
        defenderImageView.setImage(imageProvider.getUnitImage(defender));
        showAndWait();
        return userChooseFight;
    }

    /** Explains what the quoted colony battle can win and lose. */
    private String colonyNote(final ColonyDefense defense) {
        final String colony = defense.getColony().getName();
        switch (defense.getKind()) {
        case ARMED:
            return i18n.get(Dialog.fight_colonyArmed, colony);
        case REVERE:
            return i18n.get(Dialog.fight_colonyRevere, colony,
                    defense.getRevereWeapons());
        case FIELD:
            return i18n.get(Dialog.fight_colonyField, colony);
        default:
            return i18n.get(Dialog.fight_colonyCivilians, colony);
        }
    }

    private String colonyDefenderName(final ColonyDefense defense) {
        switch (defense.getKind()) {
        case CIVILIANS:
            return i18n.get(Dialog.fight_colonistsName,
                    defense.getColony().getName());
        case REVERE:
            return i18n.get(Dialog.fight_revereName,
                    unitName(defense.getDefender()));
        case FIELD:
            return i18n.get(Dialog.fight_workerName,
                    defense.getColony().getName());
        default:
            return unitName(defense.getDefender());
        }
    }

    /**
     * An armed-defender battle of a colony where a Continental or royal soldier
     * fights: the loser is destroyed, not stripped of horses or weapons.
     */
    private static boolean isArmedRoleBattle(final AttackOrder order) {
        final ColonyDefense defense = order.getColonyDefense().orElseThrow();
        return defense.getKind() == ColonyDefense.Kind.ARMED
                && (hasSpecialRole(order.getAttacker())
                        || hasSpecialRole(defense.getDefender()));
    }

    private static boolean hasSpecialRole(final Unit unit) {
        return unit instanceof org.akropia.model.unit.UnitFreeColonist
                && ((org.akropia.model.unit.UnitFreeColonist) unit)
                        .getMilitaryRole().isSpecial();
    }

    private String unitName(final Unit unit) {
        if (unit instanceof UnitNativeBrave) {
            switch (((UnitNativeBrave) unit).getRole()) {
            case ARMED_BRAVE:
                return i18n.get(Dialog.fight_nativeArmedBrave);
            case MOUNTED_BRAVE:
                return i18n.get(Dialog.fight_nativeMountedBrave);
            case MOUNTED_WARRIOR:
                return i18n.get(Dialog.fight_nativeMountedWarrior);
            default:
                break;
            }
        }
        final String name = localizationHelper.getUnitName(unit);
        if (hasSpecialRole(unit)) {
            return i18n.get(((org.akropia.model.unit.UnitFreeColonist) unit)
                    .getMilitaryRole() == org.akropia.model.MilitaryRole.CONTINENTAL
                            ? Dialog.fight_continentalName
                            : Dialog.fight_royalName,
                    name);
        }
        if (unit instanceof org.akropia.model.unit.UnitFreeColonist
                && ((org.akropia.model.unit.UnitFreeColonist) unit).isVeteran()
                && unit.getType() != org.akropia.model.UnitType.VETERAN_SOLDIER) {
            return i18n.get(Dialog.fight_veteranName, name);
        }
        return unit instanceof org.akropia.model.unit.UnitArtillery
                && ((org.akropia.model.unit.UnitArtillery) unit).isDamaged()
                        ? i18n.get(Dialog.fight_damagedName, name)
                        : name;
    }

    private static boolean isNativeBattle(final AttackOrder order) {
        return order.getAttacker() instanceof UnitNativeBrave
                || order.getDefender() instanceof UnitNativeBrave;
    }

    /**
     * Explains what a battle with a native brave can win and lose, and its
     * effect on the native nation when a European attacks.
     */
    private String nativeNote(final AttackOrder order) {
        final String loss = i18n.get(Dialog.fight_nativeLoss);
        return order.getDefender() instanceof UnitNativeBrave
                ? loss + "\n" + i18n.get(Dialog.fight_nativeAnger)
                : loss;
    }

    /**
     * Strength lines of one participant. The model gives the numbers; only the
     * names depend on who gets them: a brave's terrain line is the native
     * ambush, and a positive artillery line is the native-raid defense of a
     * fortified colony, not the outdoor penalty.
     */
    private String describe(final CombatStrength strength, final Unit unit) {
        final StringBuilder out = new StringBuilder(
                i18n.get(Dialog.fight_base, number(strength.getBase())));
        appendBonus(out, Dialog.fight_attackBonus, strength.getAttackBonus());
        appendBonus(out,
                unit instanceof UnitNativeBrave ? Dialog.fight_ambushBonus
                        : Dialog.fight_terrainBonus,
                strength.getTerrainBonus());
        appendBonus(out, Dialog.fight_fortifyBonus,
                strength.getFortificationBonus());
        appendBonus(out, Dialog.fight_colonyBonus, strength.getColonyBonus());
        appendBonus(out,
                strength.getArtilleryBonus() > 0
                        ? Dialog.fight_artilleryRaidBonus
                        : Dialog.fight_artilleryBonus,
                strength.getArtilleryBonus());
        appendBonus(out, Dialog.fight_drakeBonus, strength.getFounderBonus());
        appendBonus(out, Dialog.fight_bombardmentBonus,
                strength.getBombardmentBonus());
        appendBonus(out, Dialog.fight_rebelAmbushBonus,
                strength.getRebelAmbushBonus());
        if (strength.getCauseSupportBonus() != 0) {
            out.append("\n").append(i18n.get(Dialog.fight_causeSupportBonus,
                    number(strength.getCauseSupportBonus())));
        }
        return out.append("\n").append(
                i18n.get(Dialog.fight_total, number(strength.getTotal())))
                .toString();
    }

    private void appendBonus(final StringBuilder out, final Dialog label,
            final int percent) {
        if (percent != 0) {
            out.append("\n").append(i18n.get(label, percent));
        }
    }

    private String number(final double value) {
        return java.math.BigDecimal.valueOf(value)
                .setScale(2, java.math.RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString();
    }

    @Override
    public void updateLanguage(final I18n language) {
        setTitle(language.get(Dialog.fight_title));
        titleLabel.setText(language.get(Dialog.fight_title));
        labelAttacker.setText(language.get(Dialog.fight_attacker));
        labelDefender.setText(language.get(Dialog.fight_defender));
        buttonCancel.setText(language.get(Dialog.fight_buttonCancel));
        buttonFight.setText(language.get(Dialog.fight_buttonFight));
        checkBoxShowNextTime.setText(language.get(Dialog.fight_hideOption));
    }

    private void onClickCancel(final boolean isCheckBoxShowNextTimeSelected,
            final PreferencesProperties preferencesProperties) {
        userChooseFight = false;
        if (isCheckBoxShowNextTimeSelected) {
            preferencesProperties.getShowFightAdvisorProperty().set(false);
        }
        close();
    }

    private void onClickFight(final boolean isCheckBoxShowNextTimeSelected,
            final PreferencesProperties preferencesProperties) {
        userChooseFight = true;
        if (isCheckBoxShowNextTimeSelected) {
            preferencesProperties.getShowFightAdvisorProperty().set(false);
        }
        close();
    }

}

package org.akropia.gui.screen.colony;

import java.util.List;
import java.util.Objects;
import org.akropia.gui.UnitTypes;
import org.akropia.i18n.I18n;
import org.akropia.model.Colony;
import org.akropia.model.Construction;
import org.akropia.model.ConstructionType;
import org.akropia.model.EducationCourse;
import org.akropia.model.Unit;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

/** Read-only teaching overview; assignments use the shared education dialog. */
final class SchoolPanel extends VBox {
    private final org.akropia.gui.LocalizationHelper unitLabels;
    private final org.akropia.model.Model model;

    private final Colony colony;
    private final I18n i18n;

    SchoolPanel(final Colony colony, final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels,
            final org.akropia.model.Model model) {
        super(8);
        this.unitLabels = unitLabels;
        this.model = model;
        this.colony = colony;
        this.i18n = i18n;
        setId("schoolPanel");
        refresh();
    }

    void refresh() {
        getChildren().clear();
        final Construction school = colony.getConstructions().stream()
                .filter(building -> List.of(ConstructionType.SCHOOLHOUSE,
                        ConstructionType.COLLEGE, ConstructionType.UNIVERSITY)
                        .contains(building.getType()))
                .findFirst().orElse(null);
        if (school == null) {
            getChildren().add(label("schoolState",
                    i18n.get(EducationText.missingSchool)));
        } else {
            getChildren().add(label("schoolLevel", i18n.get(
                    ConstructionTypeName.getNameForType(school.getType()))));
            for (int index = 0; index < school.getConstructionSlots()
                    .size(); index++) {
                final Unit teacher = school.getConstructionSlots().get(index)
                        .isEmpty() ? null
                                : school.getConstructionSlots().get(index)
                                        .getUnit();
                final EducationCourse course = teacher == null ? null
                        : colony.getEducationCourses().stream()
                                .filter(item -> Objects.equals(
                                        item.getTeacherId(), teacher.getId()))
                                .findFirst().orElse(null);
                addRow(Integer.toString(index), teacher, course);
            }
        }
        // A paused course can outlive its teacher's place in the school.
        for (EducationCourse course : colony.getEducationCourses()) {
            if (school == null
                    || school.getConstructionSlots().stream()
                            .noneMatch(slot -> !slot.isEmpty()
                                    && Objects.equals(course.getTeacherId(),
                                            slot.getUnit().getId()))) {
                addRow("paused-" + course.getStudentId(), null, course);
            }
        }
    }

    private void addRow(final String id, final Unit teacher,
            final EducationCourse course) {
        final VBox row = new VBox(4);
        row.getStyleClass().add("school-summary-row");
        row.getChildren()
                .add(label("schoolTeacherName-" + id, () -> course != null
                        ? i18n.get(EducationText.participants,
                                teacher == null ? "—" : unitName(teacher),
                                unitName(model
                                        .getUnitById(course.getStudentId())))
                        : teacher == null ? i18n.get(EducationText.vacant)
                                : unitName(teacher)));
        if (course == null) {
            if (teacher != null) {
                row.getChildren().add(label("schoolState-" + id,
                        i18n.get(EducationText.noStudent)));
            }
        } else {
            final String progressText = i18n.get(EducationText.overviewProgress,
                    i18n.get(UnitTypes.getUnitName(course.getSkill())),
                    course.getCompletedUpdates(), course.getRequiredUpdates(),
                    i18n.get(course.isPaused() ? EducationText.paused
                            : EducationText.active));
            row.getChildren().add(label("schoolProgress-" + id, progressText));
            final ProgressBar progress = new ProgressBar(
                    (double) course.getCompletedUpdates()
                            / course.getRequiredUpdates());
            progress.setId("schoolProgressBar-" + id);
            progress.setAccessibleText(progressText);
            progress.setMaxWidth(Double.MAX_VALUE);
            progress.getStyleClass().add("construction-progress");
            row.getChildren().add(progress);
        }
        getChildren().add(row);
    }

    private String unitName(final Unit unit) {
        return unitLabels.getUnitName(unit);
    }

    private Label label(final String id,
            final java.util.function.Supplier<String> text) {
        final Label label = label(id, "");
        unitLabels.bindText(label.textProperty(), text);
        return label;
    }

    private Label label(final String id, final String text) {
        final Label label = new Label(text);
        label.setId(id);
        label.setWrapText(true);
        label.setMinHeight(USE_PREF_SIZE);
        return label;
    }
}

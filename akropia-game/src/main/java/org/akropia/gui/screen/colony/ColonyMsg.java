package org.akropia.gui.screen.colony;

import org.akropia.i18n.MessageKeyResource;

public enum ColonyMsg implements MessageKeyResource {

    workUNAVAILABLE, workWRONG_TURN, workACTIVE_ORDER, workNOT_IN_PORT,
    workSHIP_DAMAGED, workEQUIPMENT_STORAGE, workEQUIPMENT_LOCATION,
    workUNREACHABLE, workOCCUPIED, workWORK_FORBIDDEN, workTEACHER_UNQUALIFIED,
    workSCHOOL_CAPACITY, workFIELD_FOREIGN_UNIT, workFIELD_LAND_BLOCKED,
    workFIELD_SETTLEMENT, goods, faminePreview, buttonClose, colonyName,
    unloadCaption, unloadLimited, unloadFood, unloadFull, unloadChanged,
    nameLabel, nameGenerate, nameCancel, localSupport, politicalProduction,
    nameFound, nameRename, nameSave, fieldCannotProduce, fieldDropRejected,
    fieldInsufficientMovement, nameEMPTY, nameTOO_LONG, nameINVALID,
    nameDUPLICATE, nameChanged, nameCannotFound, nameCannotFoundOnRiver,
    equipmentOpen, equipWeapons, unequipWeapons, equipHorses, unequipHorses,
    equipTools, unequipTools, equipmentConfirm, equipmentCancel, equipmentCost,
    equipmentReturn, equipmentChanged, equipmentUNIT_UNAVAILABLE,
    equipmentALREADY_SET, equipmentMISSING_GOODS, equipmentSTORAGE_FULL,
    fieldWorked, fieldChanged, fieldMissingDock, jobOpen, jobTitle, jobContext,
    jobConfirm, jobCancel, jobCurrentField, jobBestField, jobIndoor,
    jobCurrentYield, jobBestYield, jobTarget, jobPotential, jobOwlContribution,
    jobInput, jobShortage, jobStockNote, jobSpecialty, jobUnavailable,
    jobACTOR_UNAVAILABLE, jobEQUIPMENT_BLOCKED, jobCROP_UNSUPPORTED,
    jobNO_ELIGIBLE_FIELD, jobBUILDING_FULL, jobWORK_FORBIDDEN, jobChanged,
    jobNoChoices, jobDropRejected, clearOpen, clearSummary, clearConfirm,
    clearChanged, clearUNAVAILABLE, clearNO_CIVILIAN_SPECIALTY,
    clearTEACHER_COURSE, clearSCHOOL_SLOT, fortifiedMinimum, quickLoad,
    quickUnload, quickLoadQuestion, quickUnloadQuestion, quickConfirm,
    quickCancel, quickUNAVAILABLE, quickNO_STOCK, quickNO_HOLD, quickNO_GOODS,
    quickChanged, notBuilt, depotHelp, containerHelp, goodsContainerHelp,
    emptyOutside, outsideSection, harborSection, structuresSection,
    stockSection, stockLegend, surroundingSection, selectedSection,
    tileMovement, tileDefense, tileForest, tilePlowed, tileRoad, tileSmallRiver,
    tileLargeRiver, tileResource, localProduction, outputLabel, outputYield,
    outputHelp, noWorker, yieldSummary, automaticProduction, fieldUnits,
    fieldActivity, fieldPerTurn, fieldRate, fieldWorking, fieldWorkerMark,
    fieldNotWorking, fieldSelectUnit, fieldNoUnits, fieldSelectProduct,
    exportsAction, treasureAction, loadAction, unloadAction, educationHelp,
    treasureHelp, tradeRouteHelp, routeCargoHelp, loadHelp, unloadHelp,
    backHelp, moveSectionLeft, moveSectionRight, peopleHint, overviewPolitics,
    emptyCargo, emptyHarbor, emptySchool, buildingSection, schoolSection,
    studentField, studentWorkplace, overviewArea, overviewCargo, overviewPeople;

    static ColonyMsg forWorkProblem(
            final java.util.Optional<org.akropia.model.ColonyWorkProblem> problem) {
        return problem.map(value -> switch (value) {
        case INSUFFICIENT_MOVEMENT -> fieldInsufficientMovement;
        case MISSING_DOCK -> fieldMissingDock;
        case CANNOT_PRODUCE -> fieldCannotProduce;
        case OTHER_COLONY -> fieldWorked;
        default -> valueOf("work" + value.name());
        }).orElse(workUNAVAILABLE);
    }
}

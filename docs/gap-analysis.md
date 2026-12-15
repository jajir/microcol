<a id="unit-personal-names"></a>
## Vlastní jména jednotek — 6. prosince 2026

1. Každá loď a každý kolonista včetně specialistů dostane při vzniku vlastní
   jméno. Lidé používají seznam 1 000 mužských osobních jmen z řeckého prostředí,
   lodě samostatný seznam 200 názvů z mytologie, moře a přírody. Vozy, děla,
   poklady a domorodí bojovníci zůstávají u typového označení.
2. Nová jednotka dostává pseudonáhodně vybrané volné jméno, reprodukovatelné
   podle ID jednotky a obsazených jmen. Opakování obnoveného tahu nepřelosuje
   jména a pojmenování nespotřebovává bojovou náhodu. Jména jsou jedinečná
   mezi existujícími pojmenovanými jednotkami celé partie, bez rozlišení
   velikosti písmen a po normalizaci Unicode. Po vyčerpání seznamu se používá
   přípona ` 2`, pak ` 3` atd. Jméno zaniklé jednotky lze znovu použít.
3. Jméno je součást identity: nemění se při výuce, změně výstroje, povolání,
   přesunu nebo vlastníka. Uložení uchovává konkrétní jméno; načítání odmítá
   chybějící, neplatná a duplicitní jména a nevytváří za ně náhradu. Platí
   společná validace textu a limit 64 Unicode code pointů. Přejmenování hráčem
   není součástí tohoto chování.
4. Připravené scénáře a výchozí expedice mají předem přiřazená jména. Herní
   seznamy používají latinku bez diakritiky, jedno jméno na řádku, nejvýše
   12 znaků bez případné číselné přípony. Osobní jména vycházejí z
   [LGPN-Ling, Sophie Minon a spolupracovníci](https://lgpn-ling.huma-num.fr/),
   vybrána 5. prosince 2026 s předností pro více doložená jména. Jde o výběr
   z různých období a oblastí, nikoli rekonstrukci četnosti jmen. Lodní názvy
   jsou autorským tematickým výběrem pro hru.
5. Každý odkaz na konkrétního pracovníka používá vlastní jméno a přeloženou
   profesi ve formátu `jméno · profese`. Platí to pro kartu, seznamy, nabídky,
   potvrzovací dialogy, výuku, boj i hlášení tahu. Přípona `#ID` smí být
   viditelná pouze při zapnutém vývojářském režimu; nejde o součást jména.
   Obecné nabídky profesí a souhrnné počty nadále používají typové označení.
6. Historické hlášení ukládá jméno a tehdejší profesi spolu s identifikátorem.
   Pozdější změna profese, vlastníka nebo zánik pracovníka jeho text nezmění.
   Načtení individuální události bez povinné identity se odmítne; jméno se
   neodhaduje z ID ani z dnešního světa. Přepnutí F3 v otevřeném hlášení mění
   jen zobrazení diagnostického ID a neopakuje herní událost. Ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L671).

## Názvy šesti jednotek — 19. listopadu 2026

Schválené názvy jsou **Orfický telestés**, **Philosopher**, **Wayfarer**,
**Cultivator**, **Sea Raider** a **War Galley**. První název je záměrně stejný
v obou jazycích; české rozhraní ostatní překládá jako filozof, poutník,
kultivátor, mořský nájezdník a válečná galéra. Změna je pouze terminologická:
ceny, pohyb, přeprava, produkce, odbornost, boj a všechny zvláštní výjimky
zůstávají stejné. Interní identity a přibalené scénáře používají nové názvy;
staré uložené hry se nemigrují. Archivované požadavky a historická evidence
zachovávají dobové názvy, stejně jako stabilní ID funkčních scénářů.

# First-release rules gap analysis

<a id="greek-player-identities"></a>

## Greek city-states and local peoples — agreed 2026-11-02

1. [R-0402](requirements/done/R-0402.md) owns the agreed roster, narrative characteristics and initial flag directions: four Greek city-states replace the four existing colonial identities; eight local peoples replace the eight existing native identities. The complete roster and stories are maintained in that requirement, not duplicated here.
2. The collective player-facing term becomes “místní národy / local peoples”, not “tribes”. Narrative themes do not introduce bonuses or fixed diplomatic attitudes. Existing mechanics remain unchanged; identity/modifier/settlement-class mapping and the homeland story are accepted in R-0402 2.14–17, including the explicit unchanged-calendar exception.
3. Names, roster and initial Greek flag motifs are accepted decisions. Variant 03 is selected for the four powers; production artwork and local-peoples identities remain subject to the [graphics contract](graphics.md#greek-player-flags). This records intended behavior only; implementation and gameplay acceptance have not started.
4. **Amended 2026-11-03:** the user selected rectangular B1 flags, separate large and simplified small drawings, whole animals with one shared light fill, and a darker ochre field for Miletus. The new [proposal sheets](graphics.md#vlajky-b1-a-ukazky-jednotek-3-listopadu-2026) include a ship, servant and rider with upper-right vertical nation-colored tags bearing sample lowercase letters. Random letters are presentation examples only; this does not change game-state semantics. The standing graphics rule is black hand-irregular pen lines around 2 logical UI pixels and flat solid fills.
5. **Selected later on 2026-11-03:** variant 03 is the accepted large/small flag reference for all four powers. [R-0403](requirements/done/R-0403.md) owns replacing existing flags and an upper-right vertical banner for every map unit: visible but empty without an instruction, otherwise one letter identifying the actual activity. Preserve existing activity meanings; proposal letters are not random runtime states. [Current graphical decision](graphics.md#vybrane-vlajky-03).
6. **Banner answers accepted on 2026-11-03:** [the shared graphics rule](graphics.md#vybrane-vlajky-03) defines existing `s/f/p/c/r` and new `g` (go to), `t` (trade route), `w` (colony work including fishing). A retained instruction keeps its letter while waiting, paused or blocked; the detail explains why. A trade route retains `t` during travel between stops. Large/small/banner starting dimensions are 120 × 80 / 30 × 20 / 16 × 20 logical px, with approximately 2px top/right inset for the banner; visual adjustment remains implementation work. R-0403 chapter 4 has no unanswered questions; this does not start implementation or change readiness.
7. **R-0402 answers accepted on 2026-11-03:** [R-0402 2.13–17](requirements/done/R-0402.md#2-chovani) records the eight animal/color directions, complete old-to-new identity mapping with existing national profiles and settlement mechanics preserved, and homeland terminology and narrative. The original calendar exception was superseded on 2026-11-18 by the [expedition calendar](#calendar-and-starting-expeditions), including the setting around 1000 BCE. Exact artwork/palette validation remains production work; chapter 4 contains None and status remains `new`.

**2026-10-14 requirement migration:** current ownership and newer evidence for
R-0001–R-0040 are in the [migration map](requirements/migration-2026-10-14.md);
select future work from the [new backlog](requirements/backlog.md). Older source
observations below retain their audit date; they are not all current defects.
This migration does not change rule IDs, accepted policies or whole-UC acceptance.

Assessment date: 2026-10-02. Implementation baseline: [`f0fdee25824ee5f5dc50b05dfc9619e850c066c9`](https://github.com/jajir/microcol/commit/f0fdee25824ee5f5dc50b05dfc9619e850c066c9), branch `validation`.

Addendum, 2026-10-11: the [use-case acceptance catalogue](use-cases.md) turns
these rules into player journeys with separate implementation and verification
states. A fresh manual review added PROD-011 (job previews/assignment, Partial)
and SUPPORT-004 (map information/help, Unclear pending a full field audit),
bringing the inventory to **230 rules**. The original 228-rule assessment and
runtime evidence below remain historical; they have not been relabeled as a
new complete implementation audit. References for these two additions were
inspected at `fb3a9734149a8e95c8b940cfd6a479e2c04a2fe7`.

This document compares Akropia with the gameplay rules in the [downloaded Sid Meier's Colonization manual](Sid_Meiers_Colonization_manual.pdf), obtained from [Internet Archive](https://archive.org/details/Sid_Meiers_Colonization_manual). It is an implementation assessment and a backlog for reaching the requested first-release target. It does not establish that Akropia already conforms to those rules.

The assessment covers the manual's gameplay chapters and all four reference cards. Findings combine reading the manual, tracing model/UI/AI/persistence paths, inspecting existing tests, and running the model test suite. No gameplay implementation was changed during the assessment. The original assessment recorded formulas absent from the manual as open questions. The [2026-10-15 decision update](#accepted-game-rules) now supplies explicit provisional project choices, with sources and estimates distinguished.

Implementation follow-up, 2026-10-13: [R-0012–R-0018](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11906)
now implement the retained free-play menu, latest-position recovery save, two
concrete map choices, a separate player display name, fixed French content and
owned-colony keyboard entry. Colony equipment confirmation and stale-unload
recovery passed the complete model/player regression. Nation selection remains an explicit preview;
this slice does not implement national effects, difficulty profiles, European
pier equipment or a complete rival economy. The historical rule assessment and
full-UC acceptance states below remain distinct from these bounded changes.

<a id="free-play-ui-audit-2026-10-13"></a>
## Free-play UI refinement — 2026-10-13

The [functional audit](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11836) links actual
player paths to R-0016/R-0018 and R-0020–R-0025. It preserves the catalogue's
manual targets; baseline gap observations do not change a missing rule to
implemented. At that audit baseline, Europe supported passenger transfer but
lacked pier equipment controls and expert purchase. Wagon artwork was not
registered in the unit image provider, and CSS hid the colony construction
control. Menu-entry saving and fresh-session Continue refresh were separate
gaps. Each requirement owns its bounded follow-up and open questions.

Follow-up, 2026-10-14: [R-0019–R-0025](requirements/README.md#implementation-from-r-0019-authorized-2026-10-13)
are published. [R-0025](requirements/done/R-0025.md) adds shared building admission,
queue/persistence validation and a visible construction picker; targeted model
and player scenarios, the full regression and final targeted acceptance have
passed; delivery is verified as `dev-55-61789f816924`. Its visible missing-tools explanation is not a claim that the complete
advisor/event behavior of BUILD-019, all building effects or Founding Father
gates are implemented. The historical assessment table below remains distinct
from these bounded acceptance results.


R-0086 follow-up, 2026-10-17: the missing-tools report now identifies the
colony, project and current shortage each owner turn and offers guarded colony
navigation. Loading or viewing the report adds no reminder. The
[functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16028)
records passing targeted checks and full Docker regression; publication is
verified separately.
This supersedes the historical BUILD-019 notification gap, without reclassifying
unrelated building rules or claiming whole-UC acceptance.


R-0026 follow-up, 2026-10-14: [European relations](requirements/done/R-0026.md)
now have complete persisted bilateral state, model declarations/accepted peace,
routine hostility gates and a localized political report. These implement parts
of DIP-003 and DIP-007; negotiation, alliances, native/naval advisors and detailed
foreign intelligence remain open. DIP-002's atomic treaty-breaking attack is
reserved for R-0028. The [test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12696)
records targeted passes, the repaired full-run failure and final CI acceptance/publication as `dev-56-432e96b0f691`.
The diplomacy rows below retain their dated historical baseline; they are not
a statement that this newly implemented state is absent.

## Main findings

Akropia has a useful foundation for colony production, cargo, European purchases, map movement, and saved scenarios. Substantial rules work remains across the complete game:

- Combat currently uses a fixed 60% attacker-win probability and destroys the loser. Unit strengths, terrain, fortifications and political bonuses do not affect resolution.
- Native societies, diplomatic relationships, founding fathers, rebel sentiment and several unit/profession families have no working model. Independence currently requires the year 1700 and three colonies rather than 50% rebel sentiment.
- Existing systems also contain measurable differences: terrain costs are not charged on movement, ship capacities/speeds differ, pioneers do not spend tools on work, and several building requirements differ from the reference card.
- Markets use fixed prices, immigration follows a fixed turn schedule, and education lacks a functioning teaching process. Producing crosses or bells does not implement their national effects.
- Free play does not implement the manual's complete revolution victory/loss conditions, end dates or final scoring. Campaign goals are a separate behavior and do not establish free-play parity.

The 458 passing model tests establish the current implementation's tested behavior. They do not establish manual fidelity: several current tests deliberately expect the values now identified as different.

## Scope and reading guide

The target remains all gameplay rules described by the manual, across all four European nationalities and five difficulty levels. Priorities below order implementation; they do not remove lower-priority rules from that target.

| Source portion | Treatment in this analysis |
| --- | --- |
| Technical supplement, PDF 1–5 | Gameplay actions are mapped to equivalent functions in the rules tables. DOS installation/hardware requirements and exact keyboard bindings are outside the gameplay target. |
| Main manual printed 1–12 / PDF 7–18 | Setup, nation advantages, turn sequence, end conditions and scoring. |
| Printed 13–22 / PDF 19–28 | World, terrain, exploration, information and save/load. |
| Printed 23–36 / PDF 29–42 | Units, movement, equipment, cargo, orders, combat, professions and immigration. |
| Printed 37–58 / PDF 43–64 | Colonies, production, food, construction, education, storage and custom houses. |
| Printed 59–66 / PDF 65–72 | Europe travel, trade, recruitment, training and purchases. |
| Printed 67–82 / PDF 73–88 | Native nations, interactions, diplomacy and naval conflict. |
| Printed 83–94 / PDF 89–100 | Government, founding fathers, revolution and intervention. |
| Printed 95–125 / PDF 101–131 | Historical background, bibliography and credits; these are contextual material rather than additional gameplay requirements. |
| Player aid cards 1–4 / PDF 132–135 | Unit/strength data, professions, buildings, terrain/movement/production; numeric comparisons appear with the relevant rules. |

Page references use the number printed on the main manual page followed by the one-based PDF page. Main-manual PDF page = printed page + 6. The first five supplement pages and the last four aid cards have their own numbering; do not apply that offset to them. Reference-card tables were also checked visually to avoid extraction errors in numeric cells.

Gameplay information and commands must remain available, but reproducing the original illustrations, screen layout, key assignments, historical prose or epitaph presentation is outside this rules comparison. Save reliability and reports are tracked because they expose or preserve game state. [recovery and presentation](#recovery-and-presentation) records the adopted presentation and recovery policy.

Acceptance scope was separated on 2026-10-11 in the [use-case catalogue](use-cases.md#zavazna-hra-a-samostatne-nastaveni): gameplay UC-003–118, setup choices UC-001–002, and ongoing regression UC-119. This audit retains all 230 manual entries, including the original setup options as a reference; accepting gameplay does not certify those options. The setup interface can evolve independently, but nationality, persisted difficulty and their rule effects remain gameplay requirements. Opening a colony, inspecting its buildings and obtaining correct information are required functions. Pure presentation choices do not block their acceptance.

### Status and evidence

| Status | Meaning |
| --- | --- |
| Matches | The cited source implements the narrow stated behavior. This is a static match, not a claim that all edge cases or related rules passed acceptance testing. |
| Partial | Working implementation exists, but a stated rule condition or player-facing integration is incomplete. The entry identifies which layer is missing. |
| Differs | A concrete current rule/value contradicts the reference. |
| Missing | The relevant inspected production state and execution paths do not implement the stated behavior. Missing tests are never grounds for this status. Existing lower-level behavior is credited even when a complete player command is absent. |
| Unclear | Available manual or implementation evidence cannot settle the comparison; a specific question or check is identified. |

Every acceptance item is a proposed rule-derived check unless explicitly labeled as an existing test result. Existing tests are linked as evidence of their actual assertions, not automatically credited with the entire acceptance item. Runtime validation remains separately described under [Verification](#verification).

Implementation and test coverage are separate dimensions. A rule can be implemented without a UI test, and an unexecuted UI test does not make it `Partial` or `Missing`. Production GUI controllers under `src/main/java` are application code; they are distinct from TestFX tests under `akropia-test/src/test/java`. Where model behavior exists but its player command is absent, the entry credits the model and identifies the integration gap.

Each stable rule ID can be used in implementation issues and tests. Closely related effects of one absent system are occasionally grouped; their acceptance items identify the separate conditions to exercise. Reference matrices extend the rule inventory to individual numeric data cells. Cross-references between overlapping rules preserve the separate contexts, such as ordinary combat versus revolution combat.

## Coverage overview

| Area | Entries | Matches (static) | Partial | Differs | Missing | Unclear |
| --- | --- | --- | --- | --- | --- | --- |
| Setup and turn sequence | 11 | 0 | 1 | 3 | 6 | 1 |
| Map and terrain | 9 | 1 | 1 | 2 | 4 | 1 |
| Movement, equipment and pioneers | 19 | 2 | 5 | 4 | 8 | 0 |
| Cargo and automated routes | 20 | 2 | 5 | 4 | 9 | 0 |
| Colonies and production | 22 | 8 | 2 | 6 | 5 | 1 |
| Buildings and education | 25 | 3 | 3 | 7 | 12 | 0 |
| Immigration and Europe trade | 14 | 3 | 1 | 3 | 6 | 1 |
| Native relations and diplomacy | 29 | 0 | 1 | 0 | 28 | 0 |
| Combat | 16 | 1 | 5 | 3 | 7 | 0 |
| Government and revolution | 22 | 0 | 3 | 3 | 16 | 0 |
| Founding fathers | 25 | 0 | 0 | 0 | 25 | 0 |
| Endgame, scoring and supporting information | 16 | 0 | 3 | 5 | 8 | 0 |
| **Total** | **228** | **20** | **30** | **40** | **134** | **4** |

These are the original 2026-10-02 counts, excluding individual reference-matrix
cells. The 2026-10-11 additions, Z01 and the 2026-10-12 Z02 implementation brought the 2026-10-12 snapshot to
21 Matches, 31 Partial, 39 Differs, 134 Missing and 5 Unclear (230 total). Neither count is
a percentage of engineering work or release readiness. Open questions and
proposed acceptance checks remain explicit parts of the backlog.

## Rule catalogue

Terminology note, 2026-11-02: rule descriptions in this catalogue cite the original manual and keep its colonial goods and profession names (corn, sugar, tobacco, cotton, furs, rum, cigars, cloth/silk, coats, muskets, crosses, bells). Current game, code and save identifiers use the one-to-one [Mediterranean mapping](#mediterranean-goods-naming); for example manual muskets are current weapons and manual crosses/bells are current torches/owls with unchanged numbers and effects.

Bounded correction on 2026-10-17: [R-0117](requirements/done/R-0117.md) reconciles eleven current rule descriptions with source `57e16d91` and existing dated acceptance. Static classifications in those rows are updated; the historical counts above and other rows are not a fresh whole-catalogue audit.

The catalogue is organized by [setup](#setup-and-turn-sequence), [map](#map-terrain-and-exploration), [movement](#movement-and-persistent-orders), [equipment](#equipment-and-pioneers), [transport](#transport-ships-and-atlantic-travel), [routes](#automated-trade-routes), [colonies](#colony-workforce-food-and-storage), [production](#production-and-professions), [construction](#construction-upgrades-and-building-effects), [education](#education-and-skill-acquisition), [immigration](#immigration-and-european-hiring), [trade](#trade-and-the-european-market), [native relations](#native-nations-settlements-and-relations), [diplomacy](#european-diplomacy-and-rivalry), [combat](#land-combat-naval-combat-and-capture), [government](#government-taxation-and-independence), [founders](#founding-father-effects), [endgame](#end-conditions-and-scoring), and [supporting information](#supporting-persistence-and-information).

### North America reference map

1. Agreed on 2026-11-01 for [R-0221](requirements/done/R-0221.md): the geographic America choice covers **North America only, with more detail**, rather than both Americas. It is a stable authored world, separate from generated/customized geography.
2. Implementation target: 100 × 80 tiles with recognizable mainland/coastline, Alaska, Canada, Great Lakes, eastern seaboard, Florida, Gulf of Mexico, Mexico/Central America and nearby Caribbean islands. Coherent mountain/forest/climate regions and major river systems provide playable detail. Simplification is intentional; no surveyed accuracy or external dataset is promised.
3. Preserve legal Atlantic access, terrain and river rules, existing national expeditions, native settlements and home-linked braves. Every supported European nation must start legally and support landing, founding, exploration, a complete turn and Save/Continue. Repeating setup preserves geography. Cancellation must not replace the active game. This records agreed behavior, not implementation evidence.

### Setup and turn sequence

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| SETUP-001 | 7–8 / 13–14 | Start a generated New World, a geographic America map, or a world customized by geography/climate parameters. | [ButtonsPanelPresenter](../akropia-game/src/main/java/org/akropia/gui/screen/menu/ButtonsPanelPresenter.java) starts a fixed free-play campaign; [free-play.akropia](../akropia-game/src/main/resources/maps/free-play.akropia) supplies the map. Add the manual’s generation/setup choices; the editor is not a random-world generator. | Missing | Proposed: each setup choice produces a playable world; fixed seeds reproduce customized generation. |
| SETUP-002 | 8 / 14 | Choose one of five difficulty levels: Discoverer through Viceroy; difficulty changes opponents and rule parameters. | [ScreenFreePlay](../akropia-game/src/main/java/org/akropia/gui/screen/menu/ScreenFreePlay.java) offers five levels; the model persists the chosen difficulty and exposes the shared rule profile. Tory and tax integrations remain in R-0101/R-0102. | Partial | [R-0064 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13876) records profile and setup checks. Existing selection is not acceptance of every dependent rule effect. |
| SETUP-003 | 8–9 / 14–15 | Choose English, French, Spanish, or Dutch nationality and a player name. | Free-play setup offers all four European nations with independent player display names. The selected nation drives ownership, its Crown and the reference expedition; names retain the agreed Unicode validation. | Matches | See [nation-selection evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13967) and [reference-expedition evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13940), including TC24. National special effects have separate rows. |
| SETUP-004 | 8 / 14 | English colonies receive more immigrants than other nations. | [RecruitmentPool](../akropia-game/src/main/java/org/akropia/model/RecruitmentPool.java) applies the accepted English modifier to the cross threshold. Earned immigration uses national cross balances for both human and computer players; the fixed-turn grant is removed. | Matches | [R-0076](requirements/done/R-0076.md) records threshold and nationality checks. Actual Brewster selection is covered separately by [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881). |
| SETUP-005 | 9 / 15 | French nationality reduces native hostility. | European nationality is implemented and persisted, but the native-relations owner and French alarm effect remain absent. Selecting France does not implement native interaction. | Missing | Proposed: matched French/non-French actions produce the intended difference in alarm under [difficulty and national effects](#difficulty-and-national-effects). |
| SETUP-006 | 9 / 15 | Spanish attacks against native settlements gain 50%. | European nationality is implemented, but there is no real native-settlement attack integration for the Spanish bonus. Existing European combat does not establish this effect. | Missing | Proposed: isolate a Spanish settlement attack and check the +50% modifier; do not apply it to unrelated battles. |
| SETUP-007 | 9 / 15 | Dutch prices are more stable than other nations’ prices under trading pressure. | [Europe](../akropia-game/src/main/java/org/akropia/model/Europe.java) has fixed shared prices and no national market state. Static prices for everyone do not implement the Dutch advantage. | Missing | Proposed: equal-volume trading moves Dutch prices less than other markets under the response model in [difficulty and national effects](#difficulty-and-national-effects). |
| SETUP-008 | 9 / 15 | Dutch players begin with a trading vessel. | [ReferenceExpedition](../akropia-game/src/main/java/org/akropia/model/game/ReferenceExpedition.java) starts the Dutch reference expedition with a Merchantman and the other nations with a Caravel, using the agreed loadouts. Authored scenarios retain their own composition. | Matches | [R-0066 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13940) records the nation/difficulty matrix and TC24 setup checks against [accepted expeditions](#calendar-and-starting-expeditions). |
| SETUP-009 | 2, 10 / 8, 16 | The manual describes a start in 1500 and advancing the date once per complete turn. | The free-play scenario starts in 1490. [GameManager](../akropia-game/src/main/java/org/akropia/model/GameManager.java) advances the calendar after the final player; [Calendar](../akropia-game/src/main/java/org/akropia/model/Calendar.java) adds four seasons from 1600, a schedule not specified by this manual. | Differs | Verified on 2026-10-15 in [R-0051](requirements/done/R-0051.md): all bundled starts use 1490, calendar tests and TC37 cover annual/season boundaries and Continue. The accepted [calendar](#calendar-and-starting-expeditions) remains a deliberate departure from the manual. |
| TURN-001 | 10 / 16 | Natives act first, followed by England, France, Spain, and Netherlands. | [GameManager](../akropia-game/src/main/java/org/akropia/model/GameManager.java) orders a fresh roster copy by nation identity, with associated Crowns last. Native actors remain absent; [partial R-0052 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13321). | Differs | `NationalTurnOrderTest` and `TC_36_F28_national_turn_order_test` cover present actors and shuffled storage; native-turn acceptance remains open. |
| TURN-002 | 10 / 16 | Each national turn assesses Europe, then colonies, then movement/combat and management. | [Player](../akropia-game/src/main/java/org/akropia/model/Player.java).startTurn advances voyages and scheduled immigrants, then colonies, then unit activation. Preparation rejects commands and partial snapshots; European market/tax phases remain open. | Differs | `NationalTurnPreparationTest` covers arrival, immigration, birth, movement, delayed plowing benefit and Continue; [R-0052 boundary evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13413) tracks concurrent saves and failure recovery. |


### Map, terrain, and exploration

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| MAP-001 | 16–17 / 22–23; aid card 4 / 135 | Distinguish the listed terrain types, including plains, marsh, hills, mountains, fresh-water lakes, ocean, and sea lanes; tundra can be forested. | [TerrainType.TERRAINS](../akropia-game/src/main/java/org/akropia/model/TerrainType.java) contains 11 types, omitting plains, marsh, and a lake distinction. Tundra rejects trees. [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) persists those terrain codes plus trees/fields only. | Partial | Proposed: load/save every manual terrain and legal forest combination; distinguish a lake from ocean-connected water. |
| MAP-002 | Aid card 4 / 135 | Terrain and forest cover determine entry costs and defense bonuses. | [TerrainType](../akropia-game/src/main/java/org/akropia/model/TerrainType.java) has both fields but multiple constants differ; the complete static comparison below lists them. Separate from whether movement/combat applies those fields. | Differs | Proposed: table-driven comparison of every supported bare/forested terrain against aid card 4; then integration checks for actual movement and combat. |
| MAP-003 | 16–18, 44 / 22–24, 50; aid card 4 / 135 | A free colonist's baseline output depends on terrain and forest cover, with no improvement or expertise bonus in the reference chart. | [TerrainType.getBaseProduction](../akropia-game/src/main/java/org/akropia/model/TerrainType.java) and [Terrain.PRODUCTION_MODIFIERS](../akropia-game/src/main/java/org/akropia/model/Terrain.java) use a different matrix: forest food is divided by three, and supported forest lumber/fur become fixed 7/5. The audit below enumerates all discrepancies. | Differs | Proposed: compare all terrain × forest × commodity baseline cells, with no plow, road, river, bonus resource, specialist, or political modifier. Existing [TerrainTest](../akropia-game/src/test/java/org/akropia/model/TerrainTest.java) tests tree assignment, not this matrix. |
| MAP-004 | 17 / 23 | Rivers, including more productive major rivers, enhance production and speed travel along their course. | [WorldMap](../akropia-game/src/main/java/org/akropia/model/WorldMap.java), [Terrain](../akropia-game/src/main/java/org/akropia/model/Terrain.java), and [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) contain no river course/size state; production and movement have no river branch. | Missing | Proposed: represent/save river connections and size; verify along-river travel and appropriate production increases. Use the accepted river bonuses in [economy, production and education](#economy-production-and-education). |
| MAP-005 | 18–19 / 24–25 | Silver, ore, mineral, trapping, game, oasis, prime crop/timber/food, and fishery resources modify tile usefulness. | The complete tile state in [WorldMap](../akropia-game/src/main/java/org/akropia/model/WorldMap.java) and [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) has no resource overlay; [Terrain.getTerrainProduction](../akropia-game/src/main/java/org/akropia/model/Terrain.java) only considers type, trees, and fields. | Missing | Proposed: resource overlay survives save/load and increases the documented commodity or commodities; use the resource values in [economy, production and education](#economy-production-and-education). |
| MAP-006 | 18 / 24 | Mining can deplete silver, ore, and mixed mineral deposits according to their extent. | `WorldMap` stores independent mineral reserves; `ColonyField` caps the actual job bonus and `Colony.startTurn()` debits committed extraction once. Explicit remaining quantities persist through `WorldMapPo`. | Partial | [R-0128 local model/UI checks](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16918) passed on 2026-10-20; full batch acceptance remains pending. |
| MAP-007 | 14–15 / 20–21 | Exploration reveals the surrounding map; previously discovered terrain remains revealed. | [Visibility.makeVisibleMapForUnit](../akropia-game/src/main/java/org/akropia/model/Visibility.java) accumulates revealed locations; [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) reveals after each ordinary step and [Player.save](../akropia-game/src/main/java/org/akropia/model/Player.java) stores visibility. This supports permanent terrain discovery. | Matches | R-0019 targeted verification (2026-10-13): TC26 leaves the newly explored frontier and continues a saved game; VisibilityTest retains discovered cells and keeps another cell unknown. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11962). This does not establish live enemy visibility or every turn transition. |
| MAP-008 | 14–15 / 20–21 | At game start, knowledge is limited to the area surrounding the expedition; unexplored terrain remains unknown. | [Model.assureDefaultVisibility](../akropia-game/src/main/java/org/akropia/model/Model.java) initializes each owner’s local exploration. R-0069 implementation (2026-10-16) gives existing ordinary land roles sight one and scout/ship roles sight two through [AbstractUnit.getVisibleLocations](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java), independently of speed and clipped to the map. | Unclear | R-0019 targeted verification (2026-10-13): TC26 checks unknown terrain, enemy/colony disclosure, path preview and animation covering. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11962). The speed-derived formula is historical evidence. [R-0069 checks](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14138) cover current roles; De Soto joining, immediate reveal and saved continuation are now covered by [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15834). Full regression remains separately tracked. R-0070 owns the separate current-visibility policy in [exploration, work and transport](#exploration-work-and-transport). |
| MAP-009 | 19 / 25; aid card 2 / 133 | Entering a lost-city rumor may yield a benefit, nothing, or danger; a wayfarer explores rumors more effectively. | No rumor marker or resolution state exists in [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java); movement in [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) only reveals terrain/captures colonies, and [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) cannot create a wayfarer. | Missing | Proposed: resolve each explored marker once; persist its removal and resulting event; distinguish scout skill. Use the probabilities and rewards in [exploration, work and transport](#exploration-work-and-transport). |

#### Terrain reference-data audit

Source: the rendered terrain chart on aid card 4, PDF page 135, checked visually against the extracted text. The comparison covers **every chart terrain, movement cost, defense value, and production column**. Values written `a/b` mean **forested / un-forested**, in that order. The production column lists only differences as **manual → current**; all other production cells for a supported state agree with the source calculation. Missing terrain/forest states are missing across all cells, rather than numerical matches. Current values are statically derived from `TerrainType` and `Terrain.PRODUCTION_MODIFIERS`, not measured from a running colony.

| Terrain | Move cost: manual → current | Defense %: manual → current | Baseline production differences: manual → current |
| --- | --- | --- | --- |
| Plains | `2/1` → absent | `50/0` → absent | Entire row absent: food `3/4`, sugar `0/0`, tobacco `1/1`, cotton `1/2`, fur `3/0`, lumber `6/0`, ore `0/0`, silver `0/0`, fish `0/0`. |
| Grasslands | `2/1` → `2/1` | `50/0` → `50/0` | Food `3/4` → `1/4`; sugar `0/1` → `1/1`; tobacco `1/3` → `3/3`; cotton `1/2` → `2/2`; fur `2/0` → `5/3`; lumber `6/0` → `7/3`. |
| Prairie | `2/1` → `2/1` | `50/0` → `50/0` | Food `3/4` → `1/4`; tobacco `1/2` → `2/2`; cotton `1/3` → `3/3`; fur `2/0` → `5/3`; lumber `4/0` → `7/1`. |
| Savannah | `2/1` → `2/1` | `50/0` → `50/0` | Food `3/4` → `1/4`; sugar `1/3` → `3/3`; tobacco `1/2` → `3/3`; cotton `1/3` → `3/3`; fur `2/0` → `5/4`; lumber `4/0` → `7/6`. |
| Marsh | `3/2` → absent | `50/25` → absent | Entire row absent: food `2/3`, sugar `1/1`, tobacco `2/3`, cotton `0/0`, fur `2/0`, lumber `4/0`, ore `2/3`, silver `0/0`, fish `0/0`. |
| Swamp | `3/2` → `2/1` | `75/25` → `50/0` | Food `2/3` → `0/2`; sugar `2/3` → `3/3`; tobacco `0/1` → `1/1`; fur `0/0` → `5/0`; lumber `4/0` → `7/4`. |
| Desert | `1/1` → `2/1` | `50/0` → `50/0` | Food `2/2` → `0/2`; tobacco `0/1` → `1/1`; fur `2/0` → `5/2`; lumber `2/0` → `7/6`; ore `1/2` → `2/2`. |
| Tundra | `2/1` → forest absent / `2` | `50/0` → forest absent / `0` | Entire forested state absent: food 2, fur 3, lumber 4, ore 1, all other outputs 0. Bare tundra: fur `0` → `5`; lumber `0` → `2`; other bare outputs match. |
| Arctic | `2` → `2` | `0` → `0` | None: all outputs zero. |
| Hills | `2` → `1` | `100` → `0` | None: food 2 and ore 4, all others zero. |
| Mountains | `3` → `1` | `150` → `0` | None: ore 3 and silver 1, all others zero. |
| Ocean / sea lane | `1` → `1` | `0` → `0` | Same edible output of 3, represented by `GoodsType.GRAIN` rather than a separate fish commodity. The manual puts 3 in its Fish column and 0 in Fd; this naming representation alone is not counted as a behavioral gap. |

Reference correction (2026-10-19): visual reinspection of aid card 4 / PDF 135
confirms swamp fur `0/0`; the earlier audit omitted this difference from the
generic forest yield of 5. R-0124 must preserve the printed zero.

Accepted Akropia decision (2026-10-18): fresh-water lakes retain their own
terrain identity but otherwise use ordinary ocean water rules. Ships may sail
on them under the same movement/access conditions and cost as ocean; land units
need the same transport as on ocean. Colonial fishing uses the ocean baseline
of three food (the existing `GRAIN` representation), with the same dock or
higher-tier prerequisite and subsequent modifiers. A lake is not a sea-lane
exit to Europe. Water restrictions, including no forests or roads, apply.
Generated-map correction (2026-12-05): new generated worlds classify water
without an eight-direction water connection to the map edge as fresh-water
lake. Bays and diagonal sea passages remain ocean. Lake water uses the river
colour `#426F70` and retains the existing K3 ripple animation. Fishing and
movement rules remain unchanged; existing player saves are not rewritten.

Bundled-map correction (2026-10-26): lakes in the New free game templates are
surrounded by land or other lake squares; none of their eight neighbours may
be ocean or high sea. Enclosed water disconnected from the ocean is classified
as lake in these templates. [R-0302](requirements/done/R-0302.md) supersedes Original
World's connected-lake layout from [R-0287](requirements/done/R-0287.md).
The same correction applies the [inland river restriction](#r-0065-refinement)
to bundled map templates: no hills/mountains or water neighbours, including
endpoints and diagonals. On 2026-10-27, [R-0313](requirements/done/R-0313.md)
authorizes one explicit exception: Original World's large river extends from
(24, 13) to the coastal square (25, 13) for appearance work. Generated maps retain
the inland restriction. Existing saves are not rewritten, and movement on
existing water/river terrain is unchanged. See the [map catalogue](free-play-maps.md).

This resolves the lake questions in R-0123/R-0124/R-0125; it is an agreed rule,
not runtime acceptance.

Dated update (2026-10-17): [R-0093](requirements/done/R-0093.md) supersedes the historical defense discrepancies for supported terrain/forest variants, including swamp, hills and mountains. Missing plains, marsh and forested tundra remain owned by [R-0123](requirements/done/R-0123.md); baseline output and movement remain [R-0124](requirements/done/R-0124.md) and [R-0125](requirements/done/R-0125.md). The old comparison is retained as source history, not a claim that delivered corrections are still missing.

This matrix does not establish the implementation of terrain defense in combat, nor river/road/plow/special-resource bonuses. Those are separate rules. R-0119 replaces the earlier generic plow formulas with the agreed +1 to already-positive corn, sugar, cotton and tobacco on suitable cleared land. Its targeted checks pass on 2026-10-17; the full base-terrain matrix remains separately owned by R-0124.

### Movement and persistent orders

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| MOVE-001 | 25 / 31 | Units can move to any of eight neighboring squares within their allowed terrain. | [Location.getNeighbors](../akropia-game/src/main/java/org/akropia/model/Location.java), [PathFinder.find](../akropia-game/src/main/java/org/akropia/model/PathFinder.java), and [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) support adjacent and diagonal movement. Exact original keyboard shortcuts are a separate UI concern. | Matches | [CoastalPortMovementTest](../akropia-game/src/test/java/org/akropia/ai/CoastalPortMovementTest.java) verifies all eight ship-port and foot-movement directions, charges, exhaustion and map boundaries. Selected model/UI acceptance passed on 2026-10-16; [R-0054 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13570) separates this from full regression/publication. |
| MOVE-002 | 14, 25 / 20, 31 | Ground units remain on land unless transported; ships remain at sea except in coastal settlements; north/south map edges cannot be crossed. | `AbstractUnit.isPossibleToMoveAt` checks bounds and terrain; ship entry uses `Model.isOwnedCoastalPort`, delivered by R-0022. The [coastal-port rule](#coastal-port-movement) requires an own colony with a valid water neighbor. The former any-owned-colony predicate is no longer present (source inspection 2026-10-15). | Matches | [R-0054](requirements/done/R-0054.md) selected acceptance passed on 2026-10-16: 39 model checks and 16 UI-module checks, including ship entry/exit, inland rejection, range/preview, boundaries, AI and real save/load. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13570) retains the separate full CI/publication status. |
| MOVE-003 | 25 / 31; aid card 4 / 135 | Movement allowance is spent according to destination terrain, with insufficient moves ending further movement as described in the manual. | [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) always decrements by 1; `getAvailableLocations`, [UnitMove.requiredActionPoints](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/UnitMove.java), and [PathFinder](../akropia-game/src/main/java/org/akropia/model/PathFinder.java) also count steps rather than terrain cost. `Terrain.getMoveCost` is unused by this execution path. | Differs | Proposed: movement, highlighted range, and selected path use the same costs. Test the accepted expensive-terrain boundary in [exploration, work and transport](#exploration-work-and-transport). |
| MOVE-004 | 25 / 31 | A long-range destination persists across turns; named reachable friendly destinations are selectable by go-to order. | R-0130 now stores map/named targets, continues legal shared-cost steps each owner turn, and exposes named choice, pause and cancellation. | Partial — targeted local checks pass; full batch pending | [2026-10-20 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16925): 17 model cases and five TC103 scenarios, including Continue. |
| MOVE-005 | 25, 27 / 31, 33 | Waiting defers a unit until others act; skipping consumes its opportunity for the current turn without becoming a permanent order. | [Model.skipUnitTurn](../akropia-game/src/main/java/org/akropia/model/Model.java) validates the live unit/owner/action boundary and spends remaining movement. [UnitStorage](../akropia-game/src/main/java/org/akropia/model/UnitStorage.java) cycles owned on-map units with movement and no continuing work; the labeled Wait/Skip controls and Tab/Space use these operations. Existing movement persistence and owner-turn restoration provide save/resume behavior. | Matches | Agreed: [unit turn orders](#unit-turn-orders). R-0053 targeted model and TC11 acceptance passed on 2026-10-15; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13490). Full regression/publication is recorded separately. |
| MOVE-006 | 26 / 32 | Sentry suppresses routine activation, wakes when a foreign unit moves adjacent, and makes eligible units automatically board departing ships. | R-0073 adds persisted sentry, model-validated Sentry/Activate commands, automatic-selection suppression, visible adjacent foreign-movement wake-up and departure boarding through existing passenger rules. | Partial | Model and selected player regression passed; full CI and publication remain pending. See [R-0073 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299). |
| MOVE-007 | 26 / 32 | Fortification is a persistent order; its defensive benefit begins on the following turn, and the unit remains inactive until explicitly activated. | The model persists pending and effective fortification, spends movement when issuing the order, activates its defensive benefit on the following turn and clears it on explicit activation. Combat reads the shared effective order. | Matches | [R-0106 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15243) records FortifyOrderTest and TC61 timing, cancellation and saved-state checks. Full regression/publication are distinct from this static classification. |
| MOVE-008 | 27 / 33 | Activating a unit clears its persistent order so it can receive new orders. | R-0073 adds explicit activation of sentry without spending remaining movement. Selecting a map unit or canceling the pier menu does not clear its order. Other persistent orders retain their separate cancellation requirements. | Partial | Sentry activation is covered by [R-0073 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299); go-to, fortify, work and trade-route cancellation are not implied complete. |
| MOVE-009 | 27 / 33 | A player can permanently disband a selected empty unit. | Model-owned confirmation validates identity, phase, cargo and actual equipment outcome; GUI confirms retained/lost equipment and excess loss, then clears selection. Combat deletion remains separate. | Partial — targeted local checks pass; full batch pending | [2026-10-20 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16932), including TC104 cancellation, equipment, overflow and Continue. |

### Equipment and pioneers

User decision (2026-11-14): Plains and Desert allow **Plow field**, alongside
Prairie, Grassland and Savannah. All existing ownership, pioneer tools,
movement, colony, forest, river and already-plowed checks still apply. This
changes terrain eligibility, not work duration, tool consumption or crop bonuses.
See [local acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4744).


| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| UNIT-001 | 46 / 52 | Equipping a scout consumes 50 horses; a soldier consumes 50 muskets; a dragoon requires both, including equipping an existing soldier/scout with the missing item. | [UnitFreeColonist.equipWithHorses/equipWithMuskets](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java) consumes 50 and preserves the other equipment flag, with matching colony context-menu options in [PanelOutsideColonyUnit](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelOutsideColonyUnit.java). This match concerns equipment quantities/combinations, not combat strength or scout skill. | Matches | Proposed: 49/50 boundary for each item; soldier→dragoon and scout→dragoon; verify warehouse decrement, unit state, and save/reload. |
| UNIT-002 | 65 / 71 | At European docks, buy/sell 50 horses or muskets, buy 100 tools/sell remaining tools, and change the immigrant's equipment accordingly. | Equipment methods in [UnitFreeColonist](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java) require an owned colony at a map location. [PanelPortPierUnit](../akropia-game/src/main/java/org/akropia/gui/screen/europe/PanelPortPierUnit.java) supplies drag-to-ship only, with no equipment menu. | Missing | Proposed: buy/sell dockside equipment at current prices, update gold and equipment atomically, reject unaffordable purchases. Missionary ordination is assessed with religion. |
| PION-001 | 46 / 52 | Creating a pioneer requires at least 20 tools and supplies as many available tools as possible, up to 100. | `UnitFreeColonist` validates the 20-tool minimum before equipment exchange and transfers at most 100. The existing colony dialog consumes the shared availability check. | Partial | R-0118 targeted acceptance on 2026-10-17: all 54 selected model/UI checks passed, including the 19/20 boundary, stale stock and Continue; full batch regression remains pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| PION-002 | 26 / 32 | Only a tool-carrying pioneer may plow a suitable non-forested square; each completed improvement expends 20 tools. | R-0119 validates live ownership, tools, clear unplowed terrain and movement; completion charges once after four/two owner updates, with explicit cancellation and persisted progress. | Partial | Targeted model and TC15/TC18 checks pass on 2026-10-17; full batch regression/publication remain pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| PION-003 | 26 / 32 | A pioneer can clear forest for 20 tools, yielding some lumber, changing agricultural potential, and permanently removing timber/fur production from that cleared land. | R-0120 validates and confirms clearing, completes once after four/two owner updates, charges 20 tools and delivers 20 lumber to the current eligible colony with capacity handling. Cleared terrain and loss feedback persist. | Partial | Targeted model and TC73 checks pass on 2026-10-17; full batch regression/publication remain pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| PION-004 | 27 / 33 | A pioneer can build a road on a square without one for 20 tools; roads speed travel. | `UnitType.canBuildRoad` is a capability flag, but [UnitActionType](../akropia-game/src/main/java/org/akropia/model/unit/UnitActionType.java), [WorldMap](../akropia-game/src/main/java/org/akropia/model/WorldMap.java), and [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) provide neither an executable road order nor road state. | Missing | Proposed implementation: create/persist a road on any non-sea terrain under the [accepted rule](#exploration-work-and-transport), charge 20 tools once, reject repeat work and sea tiles, and apply road movement consistently in execution/path planning. |
| PION-005 | 27 / 33 | Roads increase ore, fur, and timber output; mountain silver only gains a road benefit when a silver deposit is present. | `Terrain.PRODUCTION_MODIFIERS` now adds +1 to positive ore/fur/lumber and mountain silver with an explicit SILVER or MIXED_MINERALS overlay, before worker and political modifiers. | Partial | [R-0122 targeted local checks](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16910) passed on 2026-10-20, including preview, actual production and Save/Continue. Full batch acceptance remains pending. |
| PION-006 | Aid card 2 / 133 | Hardy pioneers clear, plow, and build roads faster than other colonists doing those jobs. | R-0119 verifies ordinary/hardy plowing at four/two owner updates, including TC18_04/05 and Continue. R-0120 also verifies four/two-update clearing in TC73; roads remain R-0121. | Partial | Full batch regression and the road lifecycle remain pending; use the accepted 4/4/2 and 2/2/1 durations. |

### Transport, ships, and Atlantic travel

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| UNIT-003 | Aid card 1 / 132 | Naval roster includes caravel, merchantman, galleon, sea raider, frigate, and man-o-war, with distinct movement/cargo roles. | R-0108 registers all six ships, adds European purchases for caravel/merchantman/sea raider and uses war galley in the existing Crown carrier event. The latter is not purchasable. | Partial | Selected model/player journeys pass; full CI/publication and the separately owned naval/sea raider/royal-force rules remain pending. See [R-0108 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13911). |
| UNIT-004 | Aid card 1 / 132 | Moves / holds: caravel 4/2, merchantman 5/4, galleon 6/6, sea raider 8/2, frigate 6/4, man-o-war 6/6. | R-0108 implements these six ordinary movement/capacity values in the shared unit types and cargo views. Save/load and European voyage journeys are covered for all six types. | Partial | Model and selected Docker UI checks pass; complete CI acceptance remains pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13911). |
| CARGO-001 | 42–43, 62 / 48–49, 68 | A goods hold contains up to 100 units of one commodity; transfers respect free capacity and source stock. | `CargoSlot` clamps Europe purchases before charging and enforces the 100-unit invariant in shared addition/restoration. Existing warehouse/carrier clamps remain; market confirmation rejects a chosen amount that no longer fits or has an incompatible commodity. | Partial | R-0132: all 115 selected checks passed on 2026-10-17, including model boundaries/conservation, invalid restore, stale purchase/cancel and Continue; full batch regression pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| CARGO-002 | 26, 42 / 32, 48 | A colonist occupies one ship hold even when equipped with horses, guns, or tools. | [CargoSlot.store](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java) stores one unit per slot; equipment remains in [UnitFreeColonist](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java), not in additional holds. | Matches | Existing `test_store_unit` in [CargoSlotTest](../akropia-game/src/test/java/org/akropia/model/CargoSlotTest.java) covers basic occupancy. Proposed: equipped variants retain all equipment through loading, transit, save/reload, and unloading. |
| CARGO-003 | 42–43 / 48–49 | Wagons carry goods only; colonists/artillery cannot ride in them, and ships/wagons cannot be carried as ordinary passengers. | Shared gameplay admission rejects non-storable carriers; lower-level slot admission also validates passenger role, ship destination, slot relation and ownership during restore. Existing wagon goods and ordinary ship-passenger paths remain intact. | Partial | R-0133: all 184 targeted checks passed on 2026-10-17, including direct/adjacent rejection, invalid restore and TC31_07 wagon-to-ship rejection/Continue. Full batch regression pending; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| CARGO-004 | 26 / 32 | Artillery uses one ship hold; a treasure train requires six holds. | [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) has neither artillery nor treasure train, and [CargoSlot](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java) assigns a unit to exactly one slot with no multi-hold reservation. | Missing | Proposed: one artillery fits one empty hold; treasure requires six available holds and releases all six on unload/destruction; reject insufficient capacity. |
| CARGO-005 | 26 / 32 | A unit on adjacent land can board a ship with a free hold. | [AbstractUnit.embarkFromLocation](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) and `getFirstUnitToEmbarkAt` implement neighboring loading with same-owner/free-slot checks, but also permit the forbidden wagon destination in CARGO-003. | Partial | Existing [UnitColonistEmbarkTest](../akropia-game/src/test/java/org/akropia/model/UnitColonistEmbarkTest.java) tests neighboring loading, full slots, different owner, and distance. Proposed: retain the legal ship case while enforcing carrier restrictions. |
| CARGO-006 | 26, 43, 60, 64 / 32, 49, 66, 70 | Sentry passengers and willing new immigrants board outgoing ships; immigrants can opt out or take front priority. | R-0073 provides the shared transfer; R-0135 adds paid/earned defaults, persisted willingness and one front choice, then stable-ID ordering of eligible waiting people. Equipment, movement and hold limits remain shared. | Partial — targeted R-0135 checks pass; full batch pending | [2026-10-20 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16940), including recruitment, dock controls, departure and Continue. |
| CARGO-007 | 26 / 32 | Original manual: passengers automatically disembark when their ship enters a coastal settlement. Akropia overrides this rule by agreement on 2026-11-21: passengers remain aboard until explicitly ordered ashore. | Entering an owned coastal colony preserves passengers, equipment, points and goods aboard; existing individual port transfers remain available. A passenger unable to disembark does not block ship entry. | Partial | Implementation updated on 2026-11-21; local acceptance is recorded in [passenger arrival evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2267). Historical R-0136 acceptance remains in its archived requirement. |
| CARGO-008 | 26 / 32 | A player can make landfall and choose passengers individually, including leaving some aboard. | [GameModelController.disembark](../akropia-game/src/main/java/org/akropia/gui/event/model/GameModelController.java) sends all passengers with action points to the same target. [AbstractUnit.disembarkToLocation](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) supports an individual move, but the map interaction lacks the selection described by the manual. | Partial | Proposed: land one of two eligible passengers and retain the other; activate passengers individually for different adjacent destinations. |
| CARGO-009 | 42–43, 62 / 48–49, 68 | Goods can move between warehouse and carrier, between carriers, and in player-selected partial quantities. | [CargoSlot.storeFromColonyWarehouse/storeFromCargoSlot](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java) and [ColonyWarehouse.moveToWarehouse](../akropia-game/src/main/java/org/akropia/model/ColonyWarehouse.java) implement generic full/partial transfers. [UnitWagon](../akropia-game/src/main/java/org/akropia/model/unit/UnitWagon.java) is a real cargo holder supported by the factory, so wagon cargo logic exists. Colony.getUnitsInPort and the colony dock UI list only ships, while getUnitsOutSideColony excludes cargo holders; this leaves wagon access absent from that UI. Ship/warehouse and Europe quantity-selection paths are wired. The gap is wagon UI integration, not absent transfer logic. | Partial | Existing [CargoSlotTest](../akropia-game/src/test/java/org/akropia/model/CargoSlotTest.java) covers source/destination balances and capacity. Proposed UI check: transfer 17 from a stack of 60 between two carriers and then back to the warehouse.  Also exercise wagon loading/unloading through the colony UI. |
| CARGO-010 | 43 / 49 | Quick-load ranked eligible goods and quick-unload the first goods hold at an owned colony. | R-0137 model selection rules remain, including tax-net ranking, exclusions and validated transfers. Since 2026-11-13 the colony quick-load/unload buttons and confirmation UI are removed; players use manual drag-and-drop. No implicit sale or purchase. | Partial — targeted local checks pass; full batch pending | Historical quick-dialog evidence: [2026-10-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16946). Current TC106 manual-transfer coverage: [2026-11-13](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20901). |
| CARGO-011 | 17, 60 / 23, 66 | A ship enters a sea-lane square and then moves toward the nearest east/west edge to begin the Atlantic crossing. | [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) immediately places a ship in transit on entering any `HIGH_SEA` tile, regardless of the entry direction. | Differs | Proposed: allow remaining on and moving along a lane; begin transit only on the documented outward move at both edges. |
| CARGO-012 | 14, 60 / 20, 66 | Atlantic voyages last one to four turns depending on weather, ship speed, navigator, and direction; eastward routes are usually shorter than westward routes. | R-0071 implements the agreed bounded weather/direction/edge/base-speed calculation in `AtlanticVoyageDuration`, samples once at valid departure and persists its factors. Current verification is in [R-0071 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14214); Magellan now applies the accepted modifier only at new west-edge departures to Europe; existing voyages retain their saved duration. See [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15934). | Matches | AtlanticVoyageDurationTest/AtlanticVoyageTest and TC23/TC28 cover ordinary sampled routes; TC71 covers actual Magellan joining and travel. See the linked dated evidence and [accepted formula](#exploration-work-and-transport). Final combined CI/publication remains separately tracked. |
| CARGO-013 | 60 / 66 | A ship returning from Europe reappears in the sea-lane square from which it departed. | [Ship.startTurn](../akropia-game/src/main/java/org/akropia/model/unit/Ship.java) picks a random eastern arrival location. [PlaceHighSea](../akropia-game/src/main/java/org/akropia/model/PlaceHighSea.java) stores direction/remaining turns but no departure square; [HighSea.findFirstSuitableLocation](../akropia-game/src/main/java/org/akropia/model/HighSea.java) explicitly lacks western arrival support. | Differs | Proposed: east and west departures return to their respective recorded squares, including save/reload during transit; define behavior if that square becomes occupied. |
| CARGO-014 | 60 / 66 | A ship in transit can reverse direction before arrival. | R-0072 adds a model-validated reversal offer, persisted route position/original direction, shared endpoint arrival and a localized Europe confirmation. Stale offers are rejected even after repeated reversals. | Partial | [Execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14247) records model and player checks against the agreed route-position policy; full CI remains pending. |
| CARGO-015 | 60 / 66 | Leaving Europe carries existing cargo and passengers with the ship. | [AbstractUnit.placeToHighSeas](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) changes the carrier's place without modifying [UnitWithCargo.cargo](../akropia-game/src/main/java/org/akropia/model/unit/UnitWithCargo.java); `Ship.startTurn` completes the crossing. | Matches | Proposed: preserve a goods stack and an equipped colonist across both crossing directions and save/reload in transit; automatic boarding is tracked separately in CARGO-006. |
| CARGO-016 | Technical supplement 3 / PDF 3 | A ship may discard cargo overboard. | Model-validated ship/hold/quantity confirmation is available on map sea and Atlantic transit, preserving other cargo, voyage and treasury. | Partial — targeted local checks pass; full batch pending | [R-0138 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16954), TC107 and voyage/manual-trade regressions. |

### Automated trade routes

Creation refinement agreed **2026-12-06**: transport radio buttons precede the
name and ordered stops; the first stop is the selected owned colony. Changing
transport clears every staged stop, including that colony, and retains the name.
The saved order is the displayed order. A colony–Home port cycle needs only those
two stops. For a route without a carrier, Home port return availability and its
map preview use a known departure lane reachable from the destination coastal
port, not an unrelated default map arrival square. The actual assigned ship
continues to use its recorded departure square (or its existing default when it
has never departed); this change does not teleport ships or bypass exploration,
movement, ownership or port checks. See [creation UX](ux.md#planovani-obchodnich-tras)
and [local evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L629).


**Agreed 2026-12-02 — ordinary starting stop:** creating a route includes the starting colony in the ordinary stop list, once if already explicitly selected. There is no separate saved origin or hidden approach leg. Reordering, cargo policies, replacement and removal treat this stop like every other stop. Preview and carrier travel follow the same saved cycle. Map selection and hover hit only the rendered stroke (including its outline); a single click shows the route in the right panel, and a double-click opens its editor. Overlap cycling applies only where strokes overlap.


<a id="carrier-route-assignment"></a>

**Agreed 2026-11-05 — carrier assignment ([R-0415](requirements/done/R-0415.md)):** the player selects the trade route only, with no first-stop selector. On assignment or explicit reassignment, the carrier joins at the nearest reachable stop and then follows the route's stored cyclic order. An Atlantic crossing already in progress is an executing task: no new or replacement route assignment or conflicting new task is accepted until arrival, and no replacement is queued. The current assignment remains visible with the reason why changing it is unavailable. This restriction concerns the Atlantic transit state, not all ordinary ship movement on the world map; it does not redefine existing explicit cancellation or voyage-reversal rules. These are accepted future behaviors, not implemented or runtime-verified results. They supersede manual first-stop choice for assignment; archived requirements retain their historical evidence.

**Distance definition adopted for the user-authorized R-0415 implementation, 2026-11-05:** prefer the reachable stop with the lowest actual travel movement cost under the carrier's shared route-navigation rules, rather than straight-line distance or tile count. Ignore unreachable stops; use route order to break equal costs deterministically. A stop at the carrier's current location has zero approach cost. For Europe, reuse the existing route-planning convention for reaching high seas and the real return square; do not invent or sample an Atlantic duration for this comparison. The user authorized implementation of this proposed behavior on 2026-11-05; acceptance is tracked in R-0415. If no stop can be reached, reject assignment without changing the existing order.

**Agreed 2026-11-01 (map planning):** the game chooses the fastest legal path between successive cities automatically, using the relevant carrier's movement costs rather than tile count. A longer path with lower movement cost wins. Planning and execution must share this rule; the player selects ordered stops rather than drawing tile paths. An assigned wagon selects land pathfinding and display; assigned ships select sea pathfinding and display. An unreachable leg must not fall back to the other transport kind; existing route/carrier compatibility remains binding. Without a carrier, show a grey preview only for the saved route kind: land for a land route and sea for a sea route. Never substitute the other kind when no legal path exists (user correction, 2026-11-08; [R-0430](requirements/done/R-0430.md)). Choose one equal-cost optimal path deterministically per displayed transport variant and retain it for unchanged inputs, including reopening and Continue; enumerating all optimal paths is not required. A shared preview may use one consistently chosen compatible carrier, without claiming optimality for carriers with different costs. Europe is represented by a stop in high seas, reached through the cheapest legal movement path to an accessible departure tile. This minimizes the local path cost to high seas, not a sum with sampled Atlantic voyage duration; actual crossing duration and existing return-location rules remain unchanged. These accepted decisions are captured in [R-0395](requirements/done/R-0395.md). All computed local paths are displayed using the agreed [hand-drawn map presentation](ux.md#planovani-obchodnich-tras). This is agreed behavior, not new runtime verification. Implemented behavior (2026-11-02, acceptance pending): the model's route preview and actual route travel both walk only explored squares with the shared finder and entry costs, so a carrier walks the previewed path when the cheapest one is unique. Route travel selects the lowest total entry cost under the carrier's own rules, even where a dearer route could be finished this turn; each step is then paid from the remaining movement as usual. Manual moves and other go-to orders keep their preference for a route finished this turn. A leg to Europe ends at the cheapest departure square; a return leg starts at the ship's recorded departure square or the default arrival square. The preview creates, moves and numbers no unit. Implemented behavior (2026-11-06, [R-0425](requirements/done/R-0425.md), acceptance pending): between two colonies, route travel and its preview break equal-cost ties by a direction-independent rule, fewest diagonal steps first and then an exact order of the routes' sets of undirected steps (the route holding the greatest differing step loses), so the way back uses the same squares whenever they are also cheapest in that direction and a carrier searching again mid-leg stays on them. The map draws each such connection once per transport. Movement cost still decides first in each direction; where entry costs differ by direction, such as a road on only one end, a cheaper way back over other squares remains its own drawn connection. Ordinary go-to orders and the nearest-departure search to Europe keep their previous choice among equal routes.


**Agreed 2026-11-01 (user clarification):** each actual automatic route purchase/sale or goods load/unload must appear in the owner’s turn report, with actual goods quantity and any net treasury change. A European transaction has one record covering both goods and money; zero transfers produce no successful-transfer record. Passenger transport is outside this scope. This is an agreed requirement, not verified implementation; [R-0392](requirements/done/R-0392.md) owns acceptance and save/load duplicate prevention. Implemented behavior (2026-11-01, acceptance pending): the shared stop processing records one routine report row per goods entry that actually moved during an automatic route visit. A stop the player processes explicitly from the route cargo dialog shows its result in the dialog and adds no report row. The row keeps the route name, carrier, stop number and colony as they were, so it stays readable after a later rename or removal.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| ROUTE-001 | 28 / 34 | Create a named land/sea route starting from a colony, with up to four ordered reachable destinations. | [Model](../akropia-game/src/main/java/org/akropia/model/Model.java) and its persisted [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java) contain players, map, units, colonies, calendar and events, but no route collection or itineraries; [ScreenGamePresenter](../akropia-game/src/main/java/org/akropia/gui/screen/game/ScreenGamePresenter.java) has no route editor. | Missing | Proposed: create/save/load routes, enforce four stops, and filter stops by land/sea reachability, allowing Europe for an appropriate sea route. |
| ROUTE-002 | 28 / 34 | Each stop specifies up to six commodity types to unload and up to six to load. | [UnitPo](../akropia-game/src/main/java/org/akropia/model/store/UnitPo.java) and [UnitActionType](../akropia-game/src/main/java/org/akropia/model/unit/UnitActionType.java) have no itinerary cargo instructions; existing [CargoSlot](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java) transfers are direct operations only. | Missing | Proposed: unload then load configured commodities at each stop while respecting stock/holds, and execute Europe transactions where applicable. |
| ROUTE-003 | 29 / 35 | Assign a ship or wagon to a route, automatically joining at its nearest reachable stop under the 2026-11-05 decision; repeat the itinerary until canceled. | There is no route action in [UnitActionType](../akropia-game/src/main/java/org/akropia/model/unit/UnitActionType.java), destination/route position in [UnitPo](../akropia-game/src/main/java/org/akropia/model/store/UnitPo.java), or recurring navigation in [AbstractUnit.startTurn](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java). | Missing | Proposed: carrier traverses two full cycles across turns/save-reload, starting at the selected stop; reject assignment of non-carriers. |
| ROUTE-004 | 29 / 35 | Edit/delete a route and explicitly cancel a carrier's route orders. | [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java) and [UnitPo](../akropia-game/src/main/java/org/akropia/model/store/UnitPo.java) contain no route collection or assignment; [UnitActionType](../akropia-game/src/main/java/org/akropia/model/unit/UnitActionType.java) contains no route action. Existing cargo transfer primitives do not provide editable recurring itineraries or assignment cancellation. | Missing | Proposed: changes affect subsequent stops consistently; deleting an assigned route leaves carriers in a valid state; canceling returns control to the player. |

#### Findings and verification priorities for movement and transport

- Terrain data and executed movement both differ. Correcting constants alone will not fix the one-point-per-tile movement engine or path/range calculations.
- Colony equipment and manual cargo transfer have useful foundations. Pioneer eligibility/tool consumption, carrier restrictions, ship capacities, and return positions are concrete rule mismatches that can be tested without first designing missing diplomacy or AI systems.
- Roads, rivers, special resources, persistent movement orders, and trade routes require new persistent state as well as UI/actions. A label, flag, or image asset does not establish that the rule exists.
- Existing model tests cited above were inspected as implementation evidence. Their execution status belongs to the consolidated validation log; their current expectations do not certify agreement with the manual. Every acceptance scenario labeled “Proposed” still needs a rule-derived test or gameplay check.

The [accepted rules](#accepted-game-rules) now settle the audit's numeric movement, work, resource, voyage and exploration choices, including clearing lumber, changing recipients and road eligibility. Check each audited gap against its current rule topic during individual refinement rather than treating this historical list as open decisions.

### Colony workforce, food and storage

<a id="food-presentation-2026-11-24"></a>

**Food presentation — agreed 24 November 2026.** The player-facing shared
resource is **Food** in English and **Jídlo** in Czech. Farming and fishing
supply the same stock. Ocean, lake and river food production uses a fish
icon; ordinary land food production uses grain. Both are labelled Food/Jídlo,
and source help states the amount per turn. Colony stocks, trade and cargo
use one basket-with-grain-and-fish icon and the shared name. Hovering colony
food explains that it comes from farming and fishing.

This is a presentation change: internal `GRAIN` identities, saved data,
production, consumption, growth, horse breeding and trade rules stay unchanged.
It adds no separate fish stock or restriction on horse feed. The approved
fish is proposal 03; small icons have simplified vector geometry at the same
approximately two-pixel pen width. See [artwork](graphics.md#food-artwork-2026-11-24)
and [local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1846).


The core colony economy exists: workers occupy fields/buildings, input goods feed manufacturing, warehouses store goods, food can create or kill colonists, and Europe trading changes the treasury. The largest gaps are missing town-commons production, incomplete profession/education and immigration systems, unenforced building prerequisites, and building effects represented only by definitions. All `Matches` below mean a narrow static source match; they do not claim a successful gameplay test.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| COL-001 | 39 / 45 | The town commons automatically produces food plus one terrain-dependent commodity; special resources apply except Prime Timber. | Commons baseline food and a persisted terrain-selected commodity join the shared forecast and owner update. Eligible overlays apply except Prime Timber; finite bonuses deplete only on settlement. | Partial — targeted local checks pass; full batch pending | [R-0146 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16971), TC109 and food/manufacturing/storage regressions. |
| COL-002 | 39, 44 / 45, 50 | Eight adjacent squares are workable, with at most one worker and one commodity per square. | [Colony](../akropia-game/src/main/java/org/akropia/model/Colony.java) creates eight fields; [AbstractUnit.placeToColonyField](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) rejects an occupied field; [PlaceColonyField](../akropia-game/src/main/java/org/akropia/model/PlaceColonyField.java) holds one goods type. | Matches | Static only. Proposed: fill eight fields, reject a second worker in one field, change its output without duplicating production. Overlap between colonies is COL-003. |
| COL-003 | 44 illustration / 50 | A surrounding square already used by another colony is unavailable to this colony. | [ColonyField.canAccept](../akropia-game/src/main/java/org/akropia/model/ColonyField.java) reuses global square availability; placement rechecks before mutation and [PanelColonyFields](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelColonyFields.java) uses that query for drag admission. | Matches | R-0055 is verified and published as `dev-105-3c521c5dcb9a`: live/saved shared-square invariants, six additional model boundary cases and eight player scenarios passed full CI. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13679). |
| COL-004 | 44 / 50 | Ordinary manufacturing buildings allow up to three workers simultaneously. | [Construction.build/place](../akropia-game/src/main/java/org/akropia/model/Construction.java) creates and bounds worker slots; manufacturing definitions in [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java) have three. School limits differ; see EDU-002. | Matches | Static only. Proposed: compare 0–3 workers and reject a fourth for each manufacturing family. |
| COL-005 | 36, 41 / 42, 47 | Each colonist working inside a settlement consumes two food each turn; surplus accumulates. | `Colony.getRequiredFoodPerTurn/getGoodsStats` counts two food per internal worker and excludes outside visitors. | Matches | 2026-10-16 focused turn-boundary checks verify three workers, six food consumed and two preserved outside visitors; [R-0057–R-0061 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Full integrated batch regression passed: 1325 game and 187 UI checks, zero failures/errors/skips. Verified publication: [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4). |
| COL-006 | 33, 36, 42 / 39, 42, 48 | On accumulating 200 excess food, create a free colonist and deduct 200 food. | `Colony.eatFoodAndOptionallyMakeNewColonist` creates one outside free colonist and report per full 200 food after consumption, retaining the remainder. | Matches | 2026-10-16 focused 199/200/201/399/400/401 cases verify ownership, identity, remainder and saved continuation; [R-0057–R-0061 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Full integrated batch regression passed: 1325 game and 187 UI checks, zero failures/errors/skips. Verified publication: [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4). |
| COL-007 | 41 / 47 | Stored food covers a production shortfall; one colonist dies for each turn an uncovered shortfall occurs. | `Colony.startTurn` removes one randomly selected internal worker for an uncovered shortage, recalculates survivor production and clamps remaining food shortage to zero. Final stocks and victim identity are persisted in the report. Last-resident loss resolves docked ships and removes the colony once. | Matches | 2026-10-16 focused zero/negative, survivor-output, visitor/passenger, ship-cleanup and save/continue checks pass, including TC09/TC10; [R-0057–R-0061 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Full integrated batch regression passed: 1325 game and 187 UI checks, zero failures/errors/skips. Verified publication: [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4). |
| COL-008 | 42, 57 / 48, 63 | Non-food storage is 100 per goods type initially, 200 with a warehouse and 300 with its expansion. | [ColonyWarehouse.getStorageCapacity](../akropia-game/src/main/java/org/akropia/model/ColonyWarehouse.java) implements 100/200/300 independently per tradeable goods type. | Matches | Static only. [ColonyWarehouseTest.test_getStorageCapacity](../akropia-game/src/test/java/org/akropia/model/ColonyWarehouseTest.java) contains these expectations for cotton/ore. Proposed: all goods types and both upgrade transitions. |
| COL-009 | 42 / 48 | Food reserve is at most 199; reaching 200 produces a colonist rather than increasing permanent food capacity. | Food storage retains temporary imports above 200; explicit ship/wagon confirmation explains that growth happens at the next colony update. Each complete 200 after consumption creates a colonist; settled remainder is below 200. | Matches | 2026-10-16 focused import cancellation/confirmation, stale offers, multiple births and save/continue checks pass under the accepted [timing rule](#economy-production-and-education); [R-0057–R-0061 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Full integrated batch regression passed: 1325 game and 187 UI checks, zero failures/errors/skips. Verified publication: [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4). |
| COL-010 | 43 / 49 | Unloading more than the warehouse can hold warns the player and asks how to proceed. | [PanelColonyGoods.onDragDropped](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelColonyGoods.java) uses a model preview and offers the fitting amount or cancellation; the exact command revalidates source, ownership, location and capacity before mutation. Colony UI still cannot unload wagons: [PanelDockView](../akropia-game/src/main/java/org/akropia/gui/dock/PanelDockView.java) accepts ships only. | Partial | Z01 implements non-food unloading from own ship into own colony; [model/UI evidence and remaining scope](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11507). Wagon integration remains outside Z01. Food/birth timing belongs to COL-009; production overflow is a separate operation. |
| COL-011 | 27, 38 / 33, 44 | A non-convert colonist may found a colony on land other than mountains. | [Model.canUnitBuildColony/buildColony](../akropia-game/src/main/java/org/akropia/model/Model.java) checks unit/place, action points and neighboring colonies, but does not reject mountain terrain. Native converts are absent. The adjacent-colony restriction is an implementation choice not settled by this passage. | Differs | Proposed: reject mountain/sea/convert founders; allow ordinary legal land, place the founder in the colony, and apply the accepted spacing in [economy, production and education](#economy-production-and-education). |
| COL-012 | 38 / 44 | Founding suggests an editable colony name, assigns the founder to work inside, and opens the colony display. | [DialogColonyName](../akropia-game/src/main/java/org/akropia/gui/screen/colony/DialogColonyName.java) stages the name; [Model.buildColony](../akropia-game/src/main/java/org/akropia/model/Model.java) validates and creates the colony, assigns the same founder, and returns it for opening. Clicking the title also permits owner-only renaming with immutable identity. | Matches | Z02 implementation 2026-10-12; [contract and actual verification](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11733). TC02 retains worker/production checks; TC20 covers cancellation, Unicode names, duplicates, limits, stale confirmation and save/load. Other COL-011 terrain conditions remain separate. |

### Production and professions

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| PROD-001 | 45, 47, 50–54 / 51, 53, 56–60 | The seven conversion chains are lumber→hammers, ore→tools, tobacco→cigars, cotton→cloth, sugar→rum, furs→coats and tools→muskets. | All seven mappings exist in [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java); cloth is named `CLOTH` internally. [Colony.computeSecondaryProduction](../akropia-game/src/main/java/org/akropia/model/Colony.java) accounts for inputs/outputs. Numeric and upgrade problems are separate rows. | Matches | Static mapping only. Proposed: exercise every chain with available inputs and check inventory conservation. Clarify the player-visible cloth/silk name independently of mechanics. |
| PROD-002 | 47 / 53 | Current-turn raw output is immediately available for processing; stock covers any remaining need, and unavailable inputs limit output. | [Colony.getGoodsStats/computeSecondaryProduction](../akropia-game/src/main/java/org/akropia/model/Colony.java) runs field output, then first/second conversion layers using `getInWarehouseAfter`; [Construction.getProduction](../akropia-game/src/main/java/org/akropia/model/Construction.java) limits slots by remaining input. | Matches | Static match for ordinary workers. Proposed: manual example of 3 ore produced/3 tools made leaves prior ore untouched; 6-tool demand consumes another 3 stored ore, and shortage limits output. Expert input mismatch is PROD-006. |
| PROD-003 | 33 / 39 | A free colonist normally produces three manufactured goods per turn in a basic building. | Most basic buildings use three, but the automatically supplied `SMALL_POTTERY` uses six in [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java). | Differs | Proposed: one free colonist in each original workshop with ample input yields three; audit carpenter naming and the reversed fur upgrade chain in the building matrix. |
| PROD-004 | 33 / 39 | Petty criminals produce one manufactured good per turn; indentured servants produce two. Both remain useful outdoor laborers. | Servants/criminals are registered, persistable colonist types. Shared [ConstructionSlot](../akropia-game/src/main/java/org/akropia/model/ConstructionSlot.java) applies the agreed indoor −1/−2, minimum zero, and retains ordinary outdoor yield. | Partial | RecruitmentLaborTest verifies actual 3/2/1 smithy output, input accounting and outdoor parity. Recruitment/cargo UI is in TC46; final role/job journeys and publication remain in [R-0075](requirements/done/R-0075.md). |
| PROD-005 | 34; Skills aid card 2 / 40, 133 | All listed experts are more productive at their specialty and behave as free colonists at other work. | [ConstructionSlot.getProductionModifier/getProduction](../akropia-game/src/main/java/org/akropia/model/ConstructionSlot.java) already applies indoor worker expertise to matching goods and uses multiplier 1 otherwise. However, ore-miner/blacksmith constants are excluded from [UnitType.UNIT_TYPES](../akropia-game/src/main/java/org/akropia/model/UnitType.java) and [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java), leaving those specialists unreachable through normal creation/load. [ColonyField.getProduction](../akropia-game/src/main/java/org/akropia/model/ColonyField.java) also ignores outdoor expertise. Credit the generic indoor calculation; the gaps are usable specialist types, outdoor behavior and the input mismatch in PROD-006. | Partial | Proposed: every expert in the skills matrix can be created, saved/loaded, and assigned; specialty and ordinary jobs differ as specified. Use the accepted expert multipliers in [economy, production and education](#economy-production-and-education). |
| PROD-006 | 47 / 53 | The example expert blacksmith requires six ore to make six tools; three newly mined ore plus three stored ore fulfill this need. | [ConstructionSlot.getProduction](../akropia-game/src/main/java/org/akropia/model/ConstructionSlot.java) multiplies output by expertise but consumes the unmodified per-slot input. A 2× blacksmith in the basic house can therefore produce six tools from three ore. The expert is currently unreachable through normal creation. | Differs | Proposed: enable the expert, reproduce both manual examples, and assert six-input/six-output with sufficient ore and three-input/three-output when only three ore exists. |
| PROD-007 | 33 / 39 | Native converts work outdoors and refuse manufacturing; unassigned converts return to their tribe after eight turns. | No convert unit, conversion age, or return-to-tribe state in [UnitType](../akropia-game/src/main/java/org/akropia/model/UnitType.java), [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java), or [UnitPo](../akropia-game/src/main/java/org/akropia/model/store/UnitPo.java). | Missing | Proposed: reject manufacturing assignment, allow field jobs, and compare assigning before the eight-turn deadline with leaving the convert unassigned. Native acquisition belongs to the native-relations section. |
| PROD-008 | 35, 57 / 41, 63 | Every colony produces one cross automatically, without staffing a church. | [Construction.getProduction](../akropia-game/src/main/java/org/akropia/model/Construction.java) includes unattended religious production. A new colony produces one cross without a preacher; church/cathedral replacement totals are 2/3 under R-0110. | Matches | [R-0062 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13850) verifies the automatic cross. [R-0110 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15657) covers upgrades. Construction_CHURCH_Test now expects two crosses without workers. |
| PROD-009 | 57 / 63 | Building a church increases cross production immediately; cathedral construction increases it further and improves preachers' output. | R-0110 uses unattended replacement totals 1/2/3, ordinary church/cathedral staffing 3/6, the existing expert multiplier and Penn applied once to total crosses. Preview and actual colony production share Construction.getProduction; queue completion preserves production-before-construction timing. | Partial | Model and TC67 acceptance passed; complete CI/publication remain pending. See [religious production evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15657). |
| PROD-010 | 57 / 63 | Horses breed in colonies; stables increase the breeding rate. | [Colony.startTurn/getGoodsStats](../akropia-game/src/main/java/org/akropia/model/Colony.java) shares food- and capacity-limited breeding after population growth; existing Stables/Large Stables double potential output beginning on the following update. | Partial | [R-0078](requirements/done/R-0078.md) records model/player verification against the agreed [breeding rule](#economy-production-and-education); full acceptance remains separately tracked. |
| PROD-011 | 46 / 52 | Amended 2026-11-15: one production table shows current-square yields; map submenus identify the receiving colony, while the colony view uses its own city. No player-facing best-field selection. | Shared [ProductionChoices](../akropia-game/src/main/java/org/akropia/gui/util/ProductionChoices.java), unit commands and [indoor work menu](../akropia-game/src/main/java/org/akropia/gui/screen/colony/ColonyWorkMenu.java); model validation remains authoritative. | Locally verified 2026-11-16 | [Current contract](#colony-job-choices-and-yield-previews), [current evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3418). [R-0056 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13733) records the former dialog. |

### Construction, upgrades and building effects

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| BUILD-001 | 48–49; Building aid card 3 / 54–55, 134 | Population and prerequisites gate project admission; population must also permit completion and paid rush under the [2026-11-21 agreement](#population-during-construction-and-empty-colonies-2026-11-21). | Admission, completion and paid rush share the population threshold. A below-minimum head waits without losing stocks or queue order; see the current acceptance record. | Partial | Preserve existing per-building minima; verify pause, shared hammer stock, queue order, resumed completion and blocked paid rush when implemented. |
| BUILD-002 | 49 / 55 | Hammers accumulate; buildings needing tools complete only when all required hammers and tools are available, then consume the tools. | [ColonyBuildingQueue.startTurn](../akropia-game/src/main/java/org/akropia/model/ColonyBuildingQueue.java) moves available hammers into project progress, checks both requirements, deducts the exact tools, creates/upgrades the building and removes the completed item. This gating/completion behavior is implemented in the model. The separate missing-tools notification is BUILD-019. | Matches | Static match for resource-gated completion. Proposed: meet hammers first, verify no completion with one tool short, receive the missing tool, then complete exactly once and consume the required tools. Missing notification does not mean construction itself is absent. |
| BUILD-003 | 49 / 55 | Changing construction retains already accumulated hammers and applies them to the new project. | `ColonyBuildingQueue` uses the colony warehouse HAMMERS pool. Queue entries retain identity/type/order, not personal progress; completion consumes exact costs and retains surplus. | Partial | R-0109 verifies reorder, removal, empty queues, shortages, one completion per update and Continue; see [execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14977). |
| BUILD-004 | 49 / 55 | Spend treasury gold to rush the current project, with the quoted cost and a cancel/accept decision. | `ConstructionRushQuote` and `ColonyBuildingQueue.rush` provide a bound quote and validated completion; the construction picker shows an explicit cancel/pay dialog. | Partial | R-0083 implements the agreed two-gold hammer price plus taxed Europe tools, direct project supply and stale-state rejection. Local model and player acceptance passed; full CI/publication are pending. See [rush evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15011). |
| BUILD-005 | 50–52; Building aid card 3 / 56–58, 134 | The initial carpenter's shop upgrades once to a lumber mill at 52 hammers/0 tools/population 3, doubling hammer output and lumber need. | `CARPENTERS_STAND` upgrades directly to `LUMBER_MILL` (52/0/3); ordinary input/output rises from 3/3 to 6/6. | Partial | R-0079 verifies actual completion, the same worker, stocks and Continue; see [industrial evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14744). |
| BUILD-006 | 51, 54; Building aid card 3 / 57, 60, 134 | Fur trader's house is initial; trading post costs 56 hammers/20 tools/population 3, then fur factory costs 160/100/population 6. | The initial `SMALL_POTTERY` upgrades to `POTTERY`, then `LARGE_POTTERY`; input/output budgets are 3/3, 6/6 and 6/9. | Partial | Chain admission was corrected in R-0025; R-0079 tests the agreed production budgets. Factory admission remains R-0084. |
| BUILD-007 | 52, 54; Building aid card 3 / 58, 60, 134 | Adam Smith is required before starting ironworks, luxury factories, and arsenal. | `ConstructionType.getRequiredFounder` identifies the six factories; `ColonyBuildingQueue` checks the current owner's Smith membership at admission and normal/rush completion. | Partial | R-0084 model and selected player checks passed; full CI/publication are pending; see [execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068). |
| BUILD-008 | 54 / 60 | A magazine doubles armory musket output, with corresponding tools available. | `ARMORY` uses 3 tools→3 muskets; `MAGAZINE` uses 6→6. R-0079 shares aggregate shortage limiting with the other industries. | Partial | Model tier and shortage checks are recorded in [R-0079 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14744); full UC acceptance remains separate. |
| BUILD-009 | 54 / 60 | Arsenal uses half as many tools for a given musket output as armory/magazine. | `ARSENAL` uses 3 tools→6 muskets for an ordinary worker, including tools made earlier in the same update. | Partial | R-0079 player/model checks cover the half-input ratio and real stocks; founder admission remains R-0084. |
| BUILD-010 | 55 / 61 | A dock is required to work ocean/lake squares as fisheries. | `ColonyField` requires a dock/drydock/shipyard for water production and assignment; saved water workers are validated by `Model`. | Partial | R-0080 tests rejected work, real dock construction, higher-tier fishing and saved continuity. See [R-0080](requirements/done/R-0080.md) for acceptance status. |
| BUILD-011 | 55 / 61 | A shipyard, upgraded from a drydock, enables ship construction. | Galleon and frigate projects require a completed shipyard and the shared owned-coastal-port rule, both on queue admission and completion. | Partial | R-0080 preserves the ship acquisition list agreed in R-0108 and checks actual completion plus Continue; other ship types gain no construction source. |
| BUILD-012 | 54 / 60 | Armory enables construction of artillery. | Artillery is absent from [UnitType.UNIT_TYPES](../akropia-game/src/main/java/org/akropia/model/UnitType.java), [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) and thus queue unit choices. | Missing | Proposed: add artillery with chart data; deny its construction without an armory and allow with the armory or higher military-production facility. |
| BUILD-013 | 58 / 64 | Printing press increases all colony bell output by 50%; newspaper increases it by 100%. | `Construction` sums the unattended town-hall bell and workers, then applies the replacement printing bonus and floors once. Printing structures have no separate output or staff. | Partial | R-0081 covers unchanged statesmen, actual upgrade timing, unattended output and Continue; see [printing evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14876). Later political/founder modifiers retain their own scope. |
| BUILD-014 | 58 / 64 | Peter Stuyvesant unlocks custom houses; the player selects which goods are automatically sold each turn. | R-0084 gates construction on Stuyvesant. R-0085 adds saved commodity choices, export above 100 after production/construction and before overflow, and a persisted proceeds report. | Partial | [R-0085 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100) records passing model and selected player checks; full CI/publication and actual boycott lifecycle integration remain open. |
| BUILD-015 | 53 / 59 | Superseded by the [2026-11-21 population agreement](#population-during-construction-and-empty-colonies-2026-11-21): completed fortifications do not impose a resident floor; still-empty colonies require abandonment confirmation after Next turn. | Voluntary exits no longer enforce the fortification floor. Empty cities remain during the turn; model turn completion validates the exact confirmed empty-city list before removal. | Partial | [R-0082 acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14910) remains evidence of the former rule, not of the newly agreed behavior. |
| BUILD-016 | Building aid card 3 / 134 | All building hammer/tool/population constants follow the chart. | Most numeric triples match, but the carpenter and fur chains, church tools (100 instead of 0), and fort population (40 instead of 4) differ. See the complete matrix below and [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java). | Partial | Proposed: table-driven validation of every chart row plus its upgrade predecessor. Matching constants do not establish working building effects or enforced population limits. |
| BUILD-017 | 52 / 58 | Upgrading smith house to shop and then ironworks increases tool output for the same worker with enough ore. | Ordinary input/output budgets are 3/3, 6/6 and 6/9 for house, shop and ironworks, following the agreed economy rule. | Partial | R-0079 covers each tier and ore shortages; actual tools feed muskets once in the same update. Founder admission remains R-0084. |
| BUILD-018 | 54 / 60 | Each luxury industry has two upgrades, each improving production. | All four luxury chains use agreed ordinary input/output budgets 3/3, 6/6 and 6/9. Building-wide shortages are rounded once after worker budgets are summed. | Partial | R-0079 checks every tier and a two-servant factory with 11 input→16 output; factory admission remains R-0084. |
| BUILD-019 | 49 / 55 | When a project has enough hammers but lacks required tools, an advisor informs the player and completion waits. | [ColonyBuildingQueue.startTurn](../akropia-game/src/main/java/org/akropia/model/ColonyBuildingQueue.java) correctly waits for tools (BUILD-002), but its insufficient-tools branch only contains a notification TODO and emits no event. The missing part is the advisor notification; construction gating is already implemented. | Missing | Proposed: with hammers complete and tools one short, emit the appropriate report without completing; supply the final tool and complete once. |

#### Population during construction and empty colonies — 2026-11-21

1. **Agreed 2026-11-21; implementation updated 2026-11-23, acceptance recorded separately.** Population minima apply to constructing buildings, not to retaining completed buildings or preventing residents from leaving. This supersedes the minimum-three voluntary-exit rule in BUILD-015; archived R-0082 and its verification remain historical evidence.
2. Apply each building's existing population requirement, including stockade/fort/fortress minima of 3/4/8. Preserve the admission check. If population drops below the requirement during construction, keep the project and accumulated resources, continue ordinary hammer production into the shared colony stock, but block completion and paid rush completion. Resume automatically once the population requirement is met.
3. A paused project remains at the head of the construction queue; do not skip it automatically. The player may reorder the queue. Completed buildings retain their effects below their former construction minimum; staffing, inputs and other gameplay preconditions still apply.
4. Retain the current population definition: workers assigned to this colony's buildings and working fields, including fishing workers. Visitors and passengers do not count. Remove the fortification population floor from voluntary departure, work cancellation, boarding, transfer and disbanding; retain the other conditions of those actions.
5. Reassignment must preserve the colony. Zero residents during the player's turn does not destroy it immediately, including after the last resident leaves or is disbanded. The player may assign a resident again during the same turn.
6. After the player presses Next turn, a colony that is still empty requires explicit confirmation that it is empty and will disappear. Only confirmed abandonment removes that empty colony; do not destroy it as an intermediate effect of moving or canceling a job. Disbanding the last resident is allowed and follows this same deferred colony-abandonment rule, in addition to the existing unit-disband confirmation.
7. Implemented source on 2026-11-23 adds population gating to completion/rush, removes the old voluntary-departure floor, retains empty cities and requires confirmation of the current player's exact empty-city list at turn end. Canceling the prompt does not advance the turn; repopulated or newly empty cities invalidate stale confirmation before destruction. The computer player applies the same empty-city cleanup automatically at its turn end. Empty cities survive save/load and do not produce while empty. Forced destruction unrelated to population remains a separate operation. [Acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669) distinguishes source changes from completed verification; archived R-0082 retains the former rule's history. No new requirement document was requested.

#### Building data matrix

Each triple is **hammers / tools / minimum population**. Source: Building aid card 3, PDF 134; implementations: [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java). “Same” means the stored numeric triple only. All population gates still require BUILD-001. Factory prerequisites and functional effects are assessed above. The card's population 4 for Newspaper conflicts with the prose on printed 58 saying press and newspaper can start at population 1. R-0025 accepted the chart value 4; [economy, production and education](#economy-production-and-education) preserves that decision.

| Manual building | Manual triple | Current definition / difference |
| --- | --- | --- |
| Town Hall | 0 / 0 / 1 | Same; initial. |
| Carpenter's Shop | 0 / 0 / 1 | Matches `CARPENTERS_STAND`; no separate `CARPENTERS_SHOP` constant remains (R-0025). |
| Lumber Mill | 52 / 0 / 3 | Same: `LUMBER_MILL` 52 / 0 / 3, upgraded from `CARPENTERS_STAND` ([ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8880)). |
| Blacksmith's House | 0 / 0 / 1 | Same; initial. |
| Blacksmith's Shop | 64 / 20 / 4 | Same. |
| Iron Works | 240 / 100 / 8 | Same; Smith gate missing. |
| Stockade | 64 / 0 / 3 | Same. |
| Fort | 120 / 100 / 4 | Same after R-0025 (population 4; earlier 40). |
| Fortress | 320 / 200 / 8 | Same. |
| Tobacconist's House | 0 / 0 / 1 | Same; initial. |
| Tobacconist's Shop | 64 / 20 / 4 | Same. |
| Cigar Factory | 160 / 100 / 8 | Same; Smith gate missing. |
| Weaver's House | 0 / 0 / 1 | Same; initial. |
| Weaver's Shop | 64 / 20 / 4 | Same. |
| Textile Mill | 160 / 100 / 8 | Same; Smith gate missing. |
| Rum Distiller's House | 0 / 0 / 1 | Same; initial. |
| Rum Distillery | 64 / 20 / 4 | Same. |
| Rum Factory | 160 / 100 / 8 | Same; Smith gate missing. |
| Fur Trader's House | 0 / 0 / 1 | Same triple; predecessor/successor chain corrected in R-0025. |
| Fur Trading Post | 56 / 20 / 3 | Same triple; follows the initial house in the corrected chain (R-0025). |
| Fur Factory | 160 / 100 / 6 | Same; Smith gate missing. |
| Armory | 52 / 0 / 1 | Same. |
| Magazine | 120 / 50 / 8 | Same. |
| Arsenal | 240 / 100 / 8 | Same; Smith gate and efficiency missing. |
| Dock | 52 / 0 / 1 | Same. |
| Drydock | 80 / 50 / 6 | Same; repair assessed with naval combat. |
| Shipyard | 240 / 100 / 8 | Same; construction gate differs. |
| Schoolhouse | 64 / 0 / 4 | Same; three slots instead of one, no teaching. |
| College | 160 / 50 / 8 | Same; three slots instead of two, no teaching. |
| University | 200 / 100 / 10 | Same; three slots, no teaching. |
| Warehouse | 80 / 0 / 1 | Same. |
| Warehouse Expansion | 80 / 20 / 1 | Same. |
| Stables | 64 / 0 / 1 | Same; no breeding. Extra `LARGE_STABLES` (149 / 80 / 1) is not in this manual. |
| Church | 52 / 0 / 3 | Same after R-0025 (tools 0; earlier 100). Extra initial staffed `CHAPEL` is not a chart building. |
| Cathedral | 176 / 100 / 8 | Same. |
| Printing Press | 80 / 0 / 1 | Same. |
| Newspaper | 120 / 50 / 4 | Same as chart; population 4 accepted in R-0025 and retained by the accepted economy rules. |
| Custom House | 160 / 50 / 0 | Same; R-0084 implements the Stuyvesant prerequisite; exports remain R-0085. |

### Education and skill acquisition

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| EDU-001 | 34, 56 / 40, 62 | A skilled colonist teaching for a period can pass the specialty to a free colonist, without consuming material resources. | R-0107 adds authoritative teacher/student assignments, immutable previews, saved course progress and one update per actual colony turn. Students retain identity and their ordinary job. | Partial | Implemented locally on 2026-10-17; 1784 model tests pass. Player acceptance and publication are tracked in [R-0107 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741). |
| EDU-002 | 56; Skills aid card 2 / 62, 133 | Schoolhouse/college/university allow one/two/three teachers and the corresponding skill tiers. | R-0107 limits usable school slots to 1/2/3 and applies the shared minimum-tier matrix to staff and assignment commands. | Partial | EducationTest covers all 22 skills, insufficient tiers and capacity boundaries; full UI/publication remains tracked in the [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741). |
| EDU-003 | 34, 56 / 40, 62 | Education promotes petty criminal→indentured servant→free colonist; only a free colonist then becomes a specialist. | Existing laborer identities now advance through saved four-update social stages before the skill interval, without replacing the registered unit. | Partial | R-0107 model checks cover criminal→servant→free→expert and same-update school/work priority. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741); whole-UC acceptance is separate. |
| EDU-004 | 34, 46 / 40, 52 | Clearing a specialty returns a specialist to a free colonist so another skill can be learned. | R-0147 adds validated in-place clearing through colony job choices, preserving equipment, legal work and military rank. | Partial | Targeted model and TC68_05–08 acceptance passed on 2026-10-17; full batch regression/publication remain pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| EDU-005 | 34 / 40 | A free colonist may become expert by extended experience at a particular job. | R-0107 persists productive-job history and awards expertise on the twentieth positive actual update. Changed jobs reset progress; zero output pauses it; input-limited work credits only its actual share. | Partial | 1784 model tests pass, including 19/20, save/load, input shortage and school priority. TC68 player verification is tracked in [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741). |
| EDU-006 | 33–34; Skills aid card 2 / 39–40, 133 | Natives may teach eligible free colonists/servants the marked skills, while criminals cannot live among them; some New World crop/commodity skills cannot be acquired in Europe (the passage does not enumerate the complete exclusion list). | The required population classes/native teaching path and specialist recruitment are absent; [UnitType](../akropia-game/src/main/java/org/akropia/model/UnitType.java) has no acquisition constraints. | Missing | Proposed: native-teaching choices use the marked skill list; reject criminals; establish the exact Europe-excluded subset before enforcing training/recruitment restrictions. Native consent/settlement behavior is assessed in native relations. |

#### Skills matrix

Source: Skills aid card 2, PDF 133, plus printed 34/PDF40. S/C/U are minimum schoolhouse/college/university tiers; “native” means marked teachable by natives on the card, not an exclusive acquisition route. The accepted European exclusions and tier prices are recorded in [economy, production and education](#economy-production-and-education). Blacksmith is already delivered by R-0023; [R-0074](requirements/done/R-0074.md) implements the remaining European roster and tracks actual skill acceptance separately. The matrix specifies eligibility; agreed productivity modifiers are in the shared economy rules. Per-skill test mapping: [R-0212 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9079) (written, not verified).

| Specialty | Production / role | Minimum school | Native teaching |
| --- | --- | --- | --- |
| Expert Farmer | Food from suitable land | S | Yes |
| Expert Fisherman | Food from water | S | Yes |
| Expert Fur Trapper | Furs | S | Yes |
| Expert Silver Miner | Silver | S | Yes |
| Expert Lumber Jack | Lumber | S | No marking |
| Expert Ore Miner | Ore | S | No marking |
| Master Sugar Planter | Sugar | C | Yes; Europe-excluded by agreed rules |
| Master Cotton Planter | Cotton | C | Yes; Europe-excluded by agreed rules |
| Master Tobacco Planter | Tobacco | C | Yes; Europe-excluded by agreed rules |
| Orfický telestés | Crosses | U | No marking |
| Philosopher | Liberty bells | U | No marking |
| Master Carpenter | Lumber→hammers | S | No marking |
| Master Distiller | Sugar→rum | C | No marking |
| Master Weaver | Cotton→cloth | C | No marking |
| Master Tobacconist | Tobacco→cigars | C | No marking |
| Master Fur Trader | Furs→coats | C | No marking |
| Master Blacksmith | Ore→tools | C | No marking |
| Master Gunsmith | Tools→muskets | C | No marking |
| Wayfarer | Exploration/native diplomacy expertise | S | Yes |
| Cultivator | Faster improvements | S | No marking |
| Veteran Soldier | Increased attack/defense | C | No marking |
| Jesuit Missionary | Improved missionary actions | U | No marking |

### Immigration and European hiring

Automatic dock boarding is CARGO-006; European equipment is UNIT-002 and missionary ordination is NAT-017.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| IMM-001 | 35, 64 / 41, 70 | Crosses from all colonies accumulate toward the next immigrant from the recruitment pool; religious activity affects immigration rate. | [Player](../akropia-game/src/main/java/org/akropia/model/Player.java) now settles stored national crosses in the Europe phase; each colony credits its new production for the next phase. The old fixed-turn grant is removed. | Partial | R-0076 implements threshold growth, surplus, England and shared human/computer accounting; actual acceptance and remaining founder integration are tracked in [R-0076](requirements/done/R-0076.md). |
| IMM-002 | 35, 65 / 41, 71 | The recruitment pool always holds three colonists; choosing/recruiting or an immigration event replaces the removed candidate immediately. | [RecruitmentPool](../akropia-game/src/main/java/org/akropia/model/RecruitmentPool.java) now persists three candidate tokens/types and counters; paid and earned recruitment replace their selected slot. Brewster now filters actual candidate draws and exposes frozen earned choices before colony production. | Partial | R-0075 model checks and TC46 cover base paid-passage replacement and disk continuation; see [execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14575). Brewster integration and remaining acceptance are recorded in [2026-10-17 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881). |
| IMM-003 | 35, 65 / 41, 71 | Pay passage to select a candidate immediately; debit treasury and move the chosen candidate to the docks. | [Player.recruit](../akropia-game/src/main/java/org/akropia/model/Player.java) validates candidate/price snapshots, charges once and creates one pier arrival. Europe exposes a separate three-entry recruitment dialog. | Partial | TC46 covers cancellation, duplicate confirmation, insufficient funds, stale price, Czech keyboard recruitment and saved cargo. Complete CI/publication and cross/founder integration remain tracked in [R-0075](requirements/done/R-0075.md). |
| IMM-004 | 36, 66 / 42, 72 | Royal University training purchases a selected eligible expert independently of the recruitment pool. | The 19 eligible European experts are registered, factory-created, persistable and shown in a scrollable [BuyUnitsDialog](../akropia-game/src/main/java/org/akropia/gui/screen/europe/BuyUnitsDialog.java). Planters remain excluded; purchase is independent of the candidate pool. | Partial | TC30 verifies the full EN/CZ offer and shared purchase/transport flow; TC46 checks pool independence. Real non-production skill integrations and full acceptance remain in [R-0074](requirements/done/R-0074.md). |
| IMM-007 | 66 / 72 | Repeated purchases of ships/artillery increase their European price according to demand. | [Player](../akropia-game/src/main/java/org/akropia/model/Player.java) persists per-type purchase counts and validates confirmed quotes for ships and artillery. Both use the agreed tenth-of-base increment; rejected purchases do not advance demand. | Matches | [R-0077 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14677) covers the purchase contract; [R-0095](requirements/done/R-0095.md) adds artillery and its verification. Remaining native artillery combat is separate from pricing. |

### Trade and the European market

Cargo shortcuts and partial carrier/warehouse transfers are CARGO-009/010.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| TRADE-001 | 62 / 68 | Europe has unlimited supply/demand for listed commodities, separate bid/ask prices, and buying/selling cargo changes treasury at the appropriate price. | [Europe](../akropia-game/src/main/java/org/akropia/model/Europe.java) defines bid/ask per goods type without stock limits; [CargoSlot.buyAndStoreFromEuropePort/sellAndEmpty](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java) calls [Player.buyGoods/sellGoods](../akropia-game/src/main/java/org/akropia/model/Player.java). | Matches | Static base-transaction match only; taxes, pricing dynamics, partial UI and display errors are separate rows. Proposed: buy and sell identical quantities and check stock, treasury and bid/ask selection. |
| TRADE-002 | 62 / 68 | A full cargo transaction transfers up to 100 items; partial buying/selling lets the player choose an exact smaller amount. | [PanelEuropeDockBehavior](../akropia-game/src/main/java/org/akropia/gui/screen/europe/PanelEuropeDockBehavior.java) caps the UI offer to remaining hold capacity and routes partial transactions to [MarketBuyPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketBuyPanel.java) / [MarketSellPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketSellPanel.java). Their sliders select integer quantities and confirmation invokes CargoSlot.buyAndStoreFromEuropePort or Model.sellGoods. Both the quantity-selection UI and model transactions exist. CARGO-001 separately records an unchecked lower-level empty-slot purchase API. | Matches | Static match for selecting/transacting partial quantities through the existing UI paths. Proposed runtime checks: buy/sell 1, 37, 99 and 100; a partly filled hold limits the offered quantity. Quote/tax consistency is separately credited under TRADE-004/005; it does not establish every partial-transfer boundary. |
| TRADE-003 | 63 / 69 | Sale proceeds are reduced by the current tax percentage; displayed net gain matches the transaction. | [Player.sellGoods](../akropia-game/src/main/java/org/akropia/model/Player.java) deducts percentage tax and credits net gold. [PlayerTest.test_sellGoods](../akropia-game/src/test/java/org/akropia/model/PlayerTest.java) asserts a taxed example. Shared display/settlement is credited under TRADE-004. | Matches | Static proceeds calculation only. Proposed: zero and nonzero tax, fractional-result rounding and agreement with displayed proceeds. The manual does not specify integer rounding. |
| TRADE-004 | 62–63 / 68–69 | The sell view uses the bid price and reports the actual net proceeds. | Source recheck on 2026-10-17 at `ffae3396`: [MarketSellPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketSellPanel.java) reads `getSellPrice()` and the shared [Player.quoteEuropeTrade](../akropia-game/src/main/java/org/akropia/model/Player.java) for gross/net; settlement uses the same quote. The former bid/ask and fractional-tax discrepancies in this row were historical pre-R-0020 observations. | Matches | [R-0020 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12007) records model quote cases and TC06 visible unit/total quote followed by actual sale; the full UC-057 matrix remains separate verification, not a new quote implementation. |
| TRADE-005 | 62–63 / 68–69 | Tax treatment of purchases must be consistent with the displayed ask price and the manual's general statement that transactions are taxed. | Source recheck on 2026-10-17 at `ffae3396`: [MarketBuyPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketBuyPanel.java) and [Player.buyGoods/getMaxBuyableGoods](../akropia-game/src/main/java/org/akropia/model/Player.java) use the same tax-inclusive quote and affordability limit. `GoodsTrade.getAvailableAmountFor` is a legacy ask-only helper with no production caller. The earlier discrepancy in this row was historical. | Matches | Accepted [R-0020 tax arithmetic](requirements/done/R-0020.md#4-open-questions) is purchase `floor(gross×(100+tax)/100)`; its [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12007) covers exact affordability, one-gold shortage and buy quote/settlement. Full UC-057 variants remain separately tracked. |
| TRADE-006 | 63 / 69 | Heavy sales of a commodity lower its price; little activity lets it rise. | [Europe](../akropia-game/src/main/java/org/akropia/model/Europe.java) initializes fixed prices; [GoodsTrade](../akropia-game/src/main/java/org/akropia/model/GoodsTrade.java) has setters but production transaction/turn paths do not update them. | Missing | Proposed: controlled repeated sales and low-activity turns change price in the documented direction, with bounded values and persistence. Use the accepted response formula in [economy, production and education](#economy-production-and-education). |
| TRADE-007 | 63 / 69 | Each nation's market responds to its own trade and to trade in other European ports. | A single model-wide [Europe.goodsTrades](../akropia-game/src/main/java/org/akropia/model/Europe.java) list serves every player; no nation-specific market state or cross-market propagation. | Missing | Proposed: distinguish prices and histories per nation, then show domestic and weaker/otherwise specified foreign effects; use the documented coefficient in [economy, production and education](#economy-production-and-education). |
| TRADE-008 | 63 / 69 | Economic report shows quantities bought/sold and money gained/spent by goods type, including European rivals. | National commodity accounts record actual settled purchases/sales, custom-house exports and imported rush tools. The economic report shows separate totals and revolutionary-export source detail. | Partial — targeted local checks pass; full batch pending | [R-0145 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16962), TC108 plus trade/export/rush regression. |
| TRADE-009 | 58 / 64 | Custom houses can continue European-market trade after rebellion, when ordinary access closes. | R-0085 custom-house exports use half the ordinary integer tax-net sale proceeds during independence; the ordinary home market stays closed. Boycott integration and other independence/foreign-trade acceptance remain separate. | Partial | [R-0085 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100) records passing local model/player checks, with full CI/publication pending; this does not close the whole political or foreign-trade journey. |

#### Economy policy and next verification work

The manual does not fully enumerate the skills excluded from European hiring, and does not give complete immigrant-threshold growth, candidate probabilities, recruitment/training price progression, experience/teaching duration, expert productivity multipliers, horse breeding rates, rush-construction prices, market response equations, or rounding rules. Do not treat the current constants as evidence for missing formulas. The [accepted economy rules](#economy-production-and-education) supply explicit provisional formulas; original-game fidelity remains subject to later evidence.

The [accepted economy rules](#economy-production-and-education) also settle the Newspaper population conflict (prose 1 versus chart 4), import-tax meaning, timing of food-triggered births on unloading, whether more than one birth may occur from a very large single-turn surplus, and capacity overflow treatment when equipment is returned to a full warehouse. Production overflow currently discards excess with an event; the inspected manual passages establish capacity but do not fully define that overflow algorithm.

Prioritize proposed integration checks for (1) food/warehouse boundaries and production conservation, (2) manual building matrix and prerequisite enforcement, (3) same-turn ore→tools→muskets and expert resource consumption, (4) switch-project hammer transfer and missing-tools delay, (5) crosses→pool→immigrant→ship behavior, and (6) market quote/settlement agreement. Existing mocked construction-slot tests and constant tests are useful implementation checks but do not establish these complete manual scenarios.

The economy tables delegate terrain yield numbers/resource bonuses, land-improvement timing, equipment costs inside colonies, naval travel/repair/combat, trade-route automation, native trading/diplomacy, founding-father selection, or national independence thresholds to the corresponding inventory sections; building effects that depend on them are linked here as dependencies, not declared complete.

### Native nations, settlements, and relations

The missing-system findings below come from inspecting the state and execution paths together: [Model](../akropia-game/src/main/java/org/akropia/model/Model.java) loads European `Colony` objects and generic units; [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java), [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java), and [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) have no native-settlement, homeland, attitude, mission, or contact records. `Player.make` creates human-style players or kings; the inspected `extraData` consumers handle campaign/royal-force flags, not native relations. [ArtifitialPlayersManager.initRobotPlayers](../akropia-game/src/main/java/org/akropia/gui/event/model/ArtifitialPlayersManager.java) installs only king and simple opponent AI. `GamePanelPresenter` routes map interaction to moving, combat, embarkation, and colony capture, without a native settlement interaction path. A comment mentioning natives in turn ordering is not an implemented native subsystem.

All acceptance items in these tables are proposed checks. Inspection establishes the gaps; it does not establish tested behavior for systems that are missing.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| NAT-001 | 69–71 / 75–77 | Eight native nations—Arawak, Aztec, Inca, Tupi, Cherokee, Iroquois, Sioux, Apache—have settlements and associated braves. | [Player.make](../akropia-game/src/main/java/org/akropia/model/Player.java) has no native player variant; [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) cannot construct braves. | Missing | Create/save/reload each nation and associate braves with their home settlements; advance its turn. |
| NAT-002 | 71 / 77 | Aztec/Inca cities, Cherokee/Iroquois/Arawak villages, and Tupi/Sioux/Apache camps differ in defense, wealth, and trading goods; each nation has a stronger, wealthier capital. | [Model](../akropia-game/src/main/java/org/akropia/model/Model.java) loads only `Colony` settlements; [ColonyPo](../akropia-game/src/main/java/org/akropia/model/store/ColonyPo.java) has no native settlement type or capital state. | Missing | Verify tribe-to-settlement mapping, one capital, capital identification, and distinct economic/defensive behavior; exact wealth formulas need a decision. |
| NAT-003 | 71–72 / 77–78 | Camps/villages claim a one-square homeland radius; cities claim two; using or improving unpurchased native land increases anger. | [WorldMapPo](../akropia-game/src/main/java/org/akropia/model/store/WorldMapPo.java) persists terrain/trees/fields, without land claims or purchase state; colony work and movement have no land-rights transaction. | Missing | Compare a village/city boundary; purchase a tile, save/reload, and verify its subsequent work does not cause the unpurchased-land penalty. |
| NAT-004 | 72–74 / 78–80 | Track tribal anger separately from each settlement's alarm toward each European power. Local alarm also contributes to tribal anger. | [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java) and [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java) have no relationship matrix or native alarm state. | Missing | Actions near one village change its alarm and the tribe's anger without copying identical values to every settlement or European relationship. |
| NAT-005 | 72, 74 / 78, 80 | Population, building density, proximity, weapons, nearby soldiers, and foreign missions raise local alarm. | [Player.startTurn](../akropia-game/src/main/java/org/akropia/model/Player.java) updates units/colonies and immigration; no alarm update uses these inputs. | Missing | Hold all inputs constant and vary each listed cause separately; verify directional effects and persistence. Use the accepted rates in [native and European relations](#native-and-european-relations). |
| NAT-006 | 73 / 79 | Settlement alarm display shows rate by exclamation count, current attitude by color, and another provoking European power by background color. | No native settlement state or rendering route in [GamePanelPresenter](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePanelPresenter.java); existing colony/unit interaction cannot expose this information. | Missing | Render friendly, intermediate, hostile, and rival-alarmed settlements from explicit model states; verify count and color have distinct meanings. |
| NAT-007 | 72 / 78 | Attacking native people/settlements or demanding tribute increases tribal anger; capital provocations have a larger effect; violating sacred burial grounds can trigger severe hostility. | [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) only resolves unit destruction/capture and has no relationship consequences or sacred-site state. | Missing | Verify every provocation reaches the relationship model, including retaliation and a capital case; use the accepted severity/probabilities in [native and European relations](#native-and-european-relations). |
| NAT-008 | 73–74, 78 / 79–80, 84 | Trade, gifts, missions, and time without new hostile acts reduce anger/alarm; gifts are stronger reconciliation than ordinary trade and capitals amplify reconciliation. Hostile tribes raid; improved relations can end attacks. | [SimpleUnitBehavior.tryToFight](../akropia-game/src/main/java/org/akropia/ai/SimpleUnitBehavior.java) attacks available enemies without attitude inputs; there is no native peace/raid cycle. | Missing | Starting from hostile relations, compare trade/gift/capital effects and quiet turns, then verify AI attack behavior responds to the resulting attitude. |
| NAT-009 | 74–77 / 80–83 | Entering a native settlement offers actions appropriate to the visitor's role, such as scouting, learning, trading, demanding tribute, attacking, or missionary work. | [GamePanelPresenter](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePanelPresenter.java) chooses movement/combat/capture directly; no native interaction command/menu exists in the inspected path. | Missing | Exercise one eligible and one ineligible role for every interaction; cancel without unintended movement, trade, or attack. |
| NAT-010 | 75–76 / 81–82 | A scout meeting the chief learns desired goods and teachable skill, may receive information or a gift, and risks death according to tribal mood. | Mounted colonists exist, but [UnitFreeColonist](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java) changes speed/nominal strength only; no chief/contact outcome handler is present. | Missing | Verify information disclosure and each outcome using controlled randomness; hostile/friendly inputs affect risk. |
| NAT-011 | 74–76 / 80–82 | Trade needs a loaded wagon or ship; coastal settlement access permits ships. A land introduction must precede opening trade with a new tribe. | [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) has no contact/trade entry branch; [GoodsTrade](../akropia-game/src/main/java/org/akropia/model/GoodsTrade.java) represents prices in Europe. | Missing | Reject empty cargo and first-contact ship and wagon trading; establish land contact, then admit the eligible ship/wagon. |
| NAT-012 | 75 / 81 | A settlement offers gold for wanted cargo; the player may accept, haggle, reject, or give it as a gift. Acceptance removes cargo and changes the treasury once. | [GoodsTrade](../akropia-game/src/main/java/org/akropia/model/GoodsTrade.java) stores European buy/sell prices; no native offer/haggle/gift transaction exists in the inspected trade/movement paths. | Missing | Cover all offer choices, cargo/gold conservation, and gift reconciliation; reject/cancel must not sell goods. |
| NAT-013 | 75 / 81 | After selling or gifting, the settlement offers three goods for purchase; the player chooses, negotiates or rejects, then receives cargo and pays the agreed price. | [Model.sellGoods](../akropia-game/src/main/java/org/akropia/model/Model.java) dispatches European sale events only; no native two-stage exchange or stock offers are represented. | Missing | Offer three available goods after a valid sale/gift, enforce cargo capacity/affordability, and change inventory/treasury atomically. |
| NAT-014 | 75–76 / 81–82 | Local resources influence demand. Angry tribes/highly alarmed settlements refuse trade; restless settlements refuse ships. A village does not buy the same good on consecutive expeditions, with muskets the stated exception; ship trade is less profitable than wagon trade. | [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java) has no settlement market, last-traded-good, contact, or alarm records; [GoodsTrade](../akropia-game/src/main/java/org/akropia/model/GoodsTrade.java) lacks these restrictions. | Missing | Test each refusal independently, alternating goods and the musket exception, plus ship/wagon pricing under equal conditions. Do not invent exact price formulas. |
| NAT-015 | 34, 76 / 40, 82 | Free colonists/indentured servants can learn a settlement's offered skill by living among friendly natives; petty criminals cannot, and an already skilled visitor gains no further skill. | [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) lacks servant/criminal/learned-specialty variants; there is no native education handler. | Missing | Accept an eligible unskilled visitor, reject a criminal, preserve an expert's skill, and persist the learned specialty. |
| NAT-016 | 76 / 82 | Soldiers, dragoons, and scouts may demand gold tribute; these roles and artillery may attack settlements. Conquest can produce treasure. | [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) targets units; [Colony.captureColony](../akropia-game/src/main/java/org/akropia/model/Colony.java) transfers European colonies and creates no native-conquest treasure. | Missing | Verify role eligibility, tribute outcomes/anger, native settlement conquest, and possible treasure creation. Treasure transport is assessed in the cargo section. |
| NAT-017 | 77 / 83 | Any colonist can be ordained in Europe or a colony with church/cathedral; expert missionaries can immigrate/be hired and perform missionary actions better. | [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) and [UnitPo](../akropia-game/src/main/java/org/akropia/model/store/UnitPo.java) lack missionary/expertise state and ordination; church construction alone does not provide this action. | Missing | Ordain eligible visitors in both locations, refuse ordination at a colony without the required building, and distinguish expert effects. |
| NAT-018 | 77 / 83 | A missionary can establish a mission that lowers local alarm toward its nation and can worsen alarm toward rivals; display owner and expert status. | [ModelPo](../akropia-game/src/main/java/org/akropia/model/store/ModelPo.java) has no mission association; [Player.startTurn](../akropia-game/src/main/java/org/akropia/model/Player.java) has no mission effects. | Missing | Establish, render, save/reload, and advance a mission; check its own/rival relationships separately. |
| NAT-019 | 77 / 83 | A missionary may denounce a foreign mission; native judgment kills one missionary, with relative native attitudes affecting success. | [AbstractUnit](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) supports combat/destruction but no missionary contest or relative-attitude resolution. | Missing | Force each outcome, remove exactly the losing missionary/mission, preserve the survivor, and verify attitude inputs affect the contest. |
| NAT-020 | 77 / 83 | A missionary may pay a tribe to attack a chosen European power; price depends on mission count and attitudes to requester/target. | [SimpleAiPlayer](../akropia-game/src/main/java/org/akropia/ai/SimpleAiPlayer.java) has no paid-target diplomacy; [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java) has no agreement state. | Missing | Select a target, check the quote's directional dependencies, debit only on agreement, and make native AI pursue the agreed enemy. |
| NAT-021 | 33, 93 / 39, 99 | Native people can convert and join a colony; Sepulveda increases the chance. | [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) cannot create a native convert; inspected native/combat/turn paths have no acquisition handler or conversion-age state. Work restrictions and return after eight unassigned turns are PROD-007. | Missing | Proposed: controlled conversion/nonconversion outcomes, retained native affiliation and persisted conversion age, then assignment and expiry checks. Use the provisional trigger, timing and probability in [native and european relations](#native-and-european-relations); these are Akropia policy, not established manual facts. |

### European diplomacy and rivalry

[UnitStorage.getEnemyUnitsAt](../akropia-game/src/main/java/org/akropia/model/UnitStorage.java) defines an enemy as any different owner. Together with the inspected `Player`/`PlayerPo` state and [SimpleAiPlayer](../akropia-game/src/main/java/org/akropia/ai/SimpleAiPlayer.java), this establishes the absence of a war/peace negotiation layer in the current combat execution path. Rival units existing on a map are only part of the manual's rival-colony simulation.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| DIP-001 | 79, 81–82 / 85, 87–88 | European rivals build colonial economies, expand, challenge weak opponents, and contest commerce with land/naval forces. | [R-0027](requirements/done/R-0027.md) now plans a first coastal colony using known reachable terrain and ordinary movement/landing/founding. Its reference fleet founds in three turns and survives three further turns in targeted model/UI checks, including travel continuation. R-0090 adds bounded food-first/lumber workforce decisions and targeted ten-turn model/UI production and Continue checks on 2026-10-17. General expansion, commerce and purposeful military strategy remain missing; full batch regression/publication of the workforce slice is pending. | Partial | Run a seeded rival from an initial fleet through landing, founding, production, transport, and a purposeful attack; define observable strategic criteria instead of expecting identical original AI choices. |
| DIP-002 | 81 / 87 | Attacking a rival colonist/colony or using a flagged warship against its ship declares war; sea raider attacks are treated differently. | R-0099 adds the shared sea raider attack/counterattack exception without changing European relations. Ordinary attacks retain explicit declaration; the command freezes and revalidates the actual relation before battle. | Partial | Model acceptance passed; English/Czech TC65 and full CI/publication remain pending. See [R-0099 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15526). |
| DIP-003 | 81–82 / 87–88 | War persists until peace is agreed; treaties stop hostilities but can be broken. | [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java) lacks diplomatic relationships; [SimpleUnitBehavior.tryToFight](../akropia-game/src/main/java/org/akropia/ai/SimpleUnitBehavior.java) has no treaty gate. | Missing | Save/reload war and peace, ensure peace affects AI hostility, then verify a treaty-breaking attack renews war. |
| DIP-004 | 82 / 88 | Adjacent rivals may initiate contact; scouts can visit foreign mayors. Negotiation can produce tribute, peace, or alliances, influenced by relative strength and attitude. | [GamePanelPresenter](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePanelPresenter.java) routes a foreign colony to attack/capture; no envoy/mayor/negotiation command is present in that route or opponent AI. | Missing | Trigger each contact route, offer valid responses, and verify tribute/peace/alliance outcomes and associated state/gold changes. |
| DIP-005 | 82 / 88 | With a substantial treasury (described as around 5, 000), foreign powers may offer a package of veteran mercenaries; accept/reject the whole group, with future offers possible after rejection. | [Player.startTurn](../akropia-game/src/main/java/org/akropia/model/Player.java) adds periodic immigrants but has no mercenary offers; [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) lacks the veteran/artillery roster. | Missing | Test offered bundle, insufficient gold, full acceptance, rejection without payment, and eligibility for a later offer. Exact threshold/chance remain open. |
| DIP-006 | 82 / 88 | Jan de Witt enables trade with peaceful rival colonies by loaded ship/wagon; the visitor offers cargo for barter or sale to the rival. | [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) attempts foreign-colony capture; [Model.sellGoods](../akropia-game/src/main/java/org/akropia/model/Model.java) handles Europe only. | Missing | Founder absent/present × peace/war matrix; accepted barter or sale updates both parties without capturing the colony. |
| DIP-007 | 68, 79 / 74, 85 | Advisors expose known native information, diplomatic war/peace status, and a naval inventory of cargo/location/destination; de Witt expands foreign comparative statistics. | [Screen](../akropia-game/src/main/java/org/akropia/gui/screen/Screen.java) has generic statistics/turn-report screens, while the inspected model lacks native/diplomatic state and foreign report unlocks. No equivalent advisor flow was found in the inspected UI routes. | Missing | Verify reports use only eligible/known information, list fleet cargo/destinations, and expand foreign statistics after the founder condition. |
| DIP-008 | 91 / 97 | Before Franklin, royal European wars can affect relations between colonial powers; Franklin removes that influence. This baseline is an inference from the manual's stated exemption. | [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java) has no diplomatic state and [Player.startTurn](../akropia-game/src/main/java/org/akropia/model/Player.java) processes no European war events. | Missing | Proposed under the accepted [relations policy](#native-and-european-relations): a royal-war event affects eligible colonial relations before Franklin, and cannot force that change after recruitment. The user accepted the 20-round cadence and eligible-pair selection on 2026-10-17 in that policy; runtime acceptance remains pending. |

### Land combat, naval combat, and capture

The central divergence is [AbstractUnit.isWinnerAttacker](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java): every fight uses a constant 0.6 attacker-win probability. `attack` never consults unit military strength, equipment, terrain, colony construction, veteran status, or political support. [UnitFreeColonist.getMilitaryStrenght](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java) supplies different nominal values, but those values do not reach battle resolution. This is evidence of a different combat rule, even though the UI animates battles and the model reports losses.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| COMBAT-001 | 30, 80 / 36, 86 | Attempting to enter an enemy-occupied adjacent square can initiate an immediate land/naval battle. | [AttackOrder](../akropia-game/src/main/java/org/akropia/model/AttackOrder.java) and shared `AbstractUnit.prepareAttack` validate the live adjacent known target, registered attacker, role, terrain and movement. UI confirms the actual selected defender and never walks after confirmation. | Matches | R-0028 targeted model boundaries and TC35 player paths passed; complete regression/publication remain pending in [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13003). |
| COMBAT-002 | 30 / 36 | A battle consumes the unit’s remaining movement; a unit cannot continue moving in a turn in which it has fought. | `AttackOrder.execute` exhausts both participants before the existing resolution. The surviving owner’s next ordinary turn replenishes movement. | Matches | [R-0028](requirements/done/R-0028.md) establishes this movement rule from PDF p. 36. Both controlled outcomes, ship movement, save/load and actual owner-turn advancement pass model tests; TC35/07 and /09 verify either survivor through Continue. Full regression/publication pending. |
| COMBAT-003 | Aid card 1 / 132 | Unarmed colonists, wagons, treasure trains, and cargo ships cannot initiate attacks; equipment and supported specialties determine eligibility. | Instance `Unit.canAttack` requires muskets for ordinary colonists and master blacksmiths; frigates attack ships, wagons/galleons cannot initiate. Type-level target domains remain separate from equipment. | Partial | [R-0028](requirements/done/R-0028.md) role/domain/boundary tests and TC35 pass for current types. The aid card’s Wayfarer exception and treasure/other missing types remain outside the supported roster; ordinary horses-only colonists do not acquire that specialty. Full regression/publication pending. |
| COMBAT-004 | 30–31; aid card 1 / 36–37; 132 | Resolve combat using base strengths, including soldier 2, dragoon 3, veteran soldier 3, veteran dragoon 4.5, artillery 7/5 attack/defense, and the chart's native/naval strengths. | [AbstractUnit.isWinnerAttacker](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) ignores strength and chooses by constant probability. `UnitFreeColonist.getMilitaryStrenght` reports 1.5 for armed foot and 2 for armed mounted, differing from the chart even as descriptive values. | Differs | Verify table values and that the resolution engine consumes computed attack/defense strengths. Use the provisional probability conversion in [combat and naval outcomes](#combat-and-naval-outcomes); the manual does not give the complete RNG formula. |
| COMBAT-005 | 31 / 37 | The attacker receives a 50% strength bonus. | The fixed probability in [AbstractUnit.isWinnerAttacker](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) has no modifier calculation. A 60% win chance alone cannot prove this rule for unequal strengths or combined bonuses. | Differs | With unequal base strengths, inspect the computed attack strength and confirm the 50% modifier, independent of sampled winners. |
| COMBAT-006 | 31; aid card 4 / 37; 135 | Defender terrain modifiers follow the chart: e.g. ordinary forest +50%, hills +100%, mountains +150%; marsh/swamp and cleared terrain have their own listed values. Apply the stated exception when facing natives. | [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) uses terrain only to validate access, never to calculate defense. | Missing | Table-driven checks for all terrain/forest combinations, followed by native/European opponent cases. |
| COMBAT-007 | 31 / 37 | Natives receive terrain ambush benefits attacking or defending in suitable terrain; colonial units receive the specified analogous benefit against royal regulars outside colonies during independence war. | [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) has no nationality/role/terrain/independence modifier; native and regular unit types are not constructed. | Missing | Compare eligible terrain vs open ground, colony vs countryside, and native/colonial/royal roles with independence on/off. |
| COMBAT-008 | 31 / 37 | Veteran soldiers gain 50% strength; victory may produce veterans, and trained veterans can be obtained by education or Europe. | R-0111 implements persistent military veteran status separate from civilian specialty, ordinary 25% promotion and guaranteed Washington steps. Veteran combat bases are 3/4.5 once, including purchased veterans. | Partial | Full model and TC66 player acceptance passed; complete CI/publication remain pending. See [promotion evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15570). |
| COMBAT-009 | 31 / 37 | European regulars attacking colonies receive +50% bombardment; foreign intervention can grant the colonial forces that bonus. Revolution-era colony support also supplies the stated attacker bonus. | [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) never reads colony support, intervention, or regular-unit status. | Missing | Verify bombardment qualification and attacker-popularity inputs separately, then their combination; link to government/intervention prerequisites. |
| COMBAT-010 | 31–32; aid card 1 / 37–38; 132 | Fortified units gain +50% defense; colony stockade/fort/fortress bonuses are +100%/+150%/+200%. | [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java) defines fortification buildings, but [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) ignores them. [UnitActionType](../akropia-game/src/main/java/org/akropia/model/unit/UnitActionType.java) lacks fortification state. | Partial | Check each bonus independently and its applicable combinations; fortification activation timing belongs with unit orders. |
| COMBAT-011 | 31; aid card 1 / 37; 132 | Defeated full artillery becomes damaged artillery with lower 5/3 strength. Artillery has penalties outside fortifications and fortified artillery gets +75% against native raids. | [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) cannot construct artillery; [AbstractUnit.attack](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) unconditionally destroys a losing unit. | Missing | Force an artillery defeat, retain its damaged state, and verify chart strengths and +75% raid bonus; apply the outdoor penalty in [combat and naval outcomes](#combat-and-naval-outcomes). |
| COMBAT-012 | 32 / 38 | Military defenders must be overcome before colony entry; even without them, attackers must defeat a group of colonists before ownership transfers. | [AbstractUnit.isPossibleToCaptureColonyAt](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) allows capture when no attackable map unit remains; [Colony.captureColony](../akropia-game/src/main/java/org/akropia/model/Colony.java) directly transfers workers. [UnitStorage.getEnemyUnitsAt](../akropia-game/src/main/java/org/akropia/model/UnitStorage.java) excludes workers inside fields/buildings, so no civilian-defense battle occurs. | Partial | Defended colony remains owned until defenders fall; a colony with only working civilians still resolves the manual's civilian defense before transfer. |
| COMBAT-013 | 32 / 38 | On successful capture, the colony and its inhabitants become the conqueror's and continue working. | [Colony.captureColony](../akropia-game/src/main/java/org/akropia/model/Colony.java) changes ownership of outdoor nonship units, field workers, building workers, and the colony. It also forces the capturing unit into a food field; a full set of fields makes `placeUnitToProduceFood` fail. | Partial | Verify transfer of every worker and maintained jobs, including a colony with all eight fields occupied; avoid partial transfers on an exception. Existing [TC_04_F04_loosing_battle_test](../akropia-test/src/test/java/org/akropia/test/TC_04_F04_loosing_battle_test.java) covers colony-loss reporting/escaped ships, not this full acceptance scenario. |
| COMBAT-014 | 55, 80 / 61, 86 | Naval battles can sink or damage ships and seize cargo; damaged vessels are sent automatically to the nearest repair dock, with Europe providing repair facilities. | R-0097 resolves saved two-draw naval outcomes, capacity-limited loot and passenger losses; R-0098 routes damage into persisted repair. | Partial | Model and selected TC64/TC63 player paths pass, including Continue. Full CI/publication remains pending; see [naval evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15476) and [repair evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15424). |
| COMBAT-015 | 80 / 86 | Armed ships patrol adjacent squares; passing foreign ships can be slowed or stopped, while sometimes passing undetected. Blockade positioning can obstruct harbor commerce. | [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) spends one action point and moves, without inspecting adjacent enemy patrols. Naval combat exists, but no interception/patrol consequence is calculated. | Missing | Move past an armed enemy with controlled detection outcomes and verify unchanged/reduced/exhausted moves as appropriate; test a harbor approach. Use the accepted patrol chances in [combat and naval outcomes](#combat-and-naval-outcomes). |
| COMBAT-016 | 81 / 87 | Coastal forts/fortresses control adjacent sea squares and fire on passing ships; larger fortifications and stationed artillery increase strength. | [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java) defines buildings, but [AbstractUnit.moveOneStep](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) has no coastal battery event or strength calculation. | Missing | Pass ships beside stockade/fort/fortress with and without artillery; only eligible fortifications fire and stronger setups produce the appropriate strength. |

#### Unit-strength reference matrix

Source: visually checked aid card 1 / PDF 132. A single strength applies to both roles; artillery cells give attack / defense. “May attack” follows the card's prohibitions, with actual target/role restrictions assessed in the combat rows. Current nominal strength comes from [AbstractUnit.getMilitaryStrenght](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) and [UnitFreeColonist.getMilitaryStrenght](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java); the [factory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) determines which types actually exist. R-0093/R-0095/R-0097 now use explicit combat strengths for supported armed land, artillery and naval encounters; legacy nominal values still serve other callers and unsupported roles. Ship movement/cargo data is UNIT-004; fortification values are COMBAT-010.

| Unit / role | Manual strength | May attack | Current nominal implementation |
| --- | --- | --- | --- |
| Treasure train | 0 | No | Missing |
| Wagon train | 1 | No | Nominal 1 and attack prohibited; cargo/UI gaps remain |
| Unarmed colonist | 1 | No | Nominal 1, but attack is permitted |
| Seasoned scout | 1 | Yes | Specialist missing; an ordinary mounted colonist reports 1.5 |
| Brave | 1 | Yes | Missing |
| Armed brave | 2 | Yes | Missing |
| Mounted brave | 2 | Yes | Missing |
| Mounted warrior | 3 | Yes | Missing |
| Soldier | 2 | Yes | Armed foot colonist reports 1.5 |
| Dragoon | 3 | Yes | Armed mounted colonist reports 2 |
| Veteran soldier | 3 | Yes | R-0111 uses the listed base in actual combat, preserving civilian specialty and saved rank; model and TC66 checks pass, full CI pending |
| Veteran dragoon | 4.5 | Yes | R-0111 uses the listed base in actual combat, preserving civilian specialty and saved rank; model and TC66 checks pass, full CI pending |
| Continental regular | 4 | Yes | Missing |
| Continental cavalry | 5 | Yes | Missing |
| Royal regular | 5 | Yes | Missing; REF is created as ordinary colonists |
| Royal cavalry | 6 | Yes | Missing |
| Artillery | 7 / 5 | Yes | Missing |
| Damaged artillery | 5 / 3 | Yes | Missing |
| Caravel | 2 | No | R-0097 uses base 2 in actual naval combat; targeted acceptance passes, full CI pending |
| Merchantman | 6 | No | R-0097 uses base 6 in actual naval combat; targeted acceptance passes, full CI pending |
| Galleon | 10 | No | R-0097 uses base 10 in actual naval combat; targeted acceptance passes, full CI pending |
| Sea Raider | 8 | Yes | R-0097 uses base 8 in actual naval combat; targeted acceptance passes, full CI pending |
| Frigate | 16 | Yes | R-0097 uses base 16 in actual naval combat; targeted acceptance passes, full CI pending |
| Man-o-war | 24 | Yes | R-0097 uses base 24 in actual naval combat; targeted acceptance passes, full CI pending |

The card also specifies the veteran +50% rule, artillery damage transition, and +75% artillery defense against native raids inside a fortified colony. Those are separately assessed in COMBAT-008/011. The matrix does not invent movement allowances or construction prices absent from this card.

R-0211 ledger (2026-10-23, included in the 2026-10-24 full runs): [cell evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9299); the current [coverage audit](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9513) (2026-11-02, written, not verified) adds the open-field civilian player path. Accepted on 2026-10-24 for [R-0211](requirements/done/R-0211.md): an unarmed standalone colonist or wagon defeated by a European in the open field is destroyed. This retains existing behavior; colony field-worker capture remains separate. Open-field civilian defense uses the card's base 1. The card's unarmed scout strength 1 has no open-field cell by accepted [R-0028](requirements/done/R-0028.md); the settlement exception is [R-0174](requirements/done/R-0174.md).

### Findings and accepted policy for missing manual details

- The highest dependency is a real combat model: the constant-probability resolver cannot express the manual's equipment, terrain, veteran, fortification, or revolutionary modifiers. Adding cosmetic unit/building types alone will not close these rows.
- Native societies and European diplomatic relationships need persistent model state plus turn, movement, AI, and UI integration. The current generic opponent layer cannot represent their specified behavior.
- Colony ownership transfer exists, but civilian defense is skipped. Capture also needs an all-fields-occupied acceptance case because the capturing unit is forcibly assigned to an empty field after some owners have already changed.
- The manual supplies many strengths and modifiers but does not fully specify how combined modifiers become battle probabilities, how a defender is selected from a stack, naval damage/sinking/plunder probabilities, patrol detection chances, artillery outdoor penalties, or ship repair duration. Use the [accepted combat rules](#combat-and-naval-outcomes), retaining their provisional status.
- Native alarm/anger rates and thresholds, trading prices and haggling outcomes, chief/missionary outcome probabilities, native teaching timing, and mercenary offer eligibility/probabilities are incompletely specified. Use the accepted [relations](#native-and-european-relations) and [revolution](#revolution-and-intervention) rules for these parameters.
- The battle-movement interpretation is settled in COMBAT-002: exhaust both participants, then replenish a survivor on its owner's next ordinary turn. The dated R-0028 evidence covers this slice.
- Existing combat-adjacent tests are limited. [UnitTest](../akropia-game/src/test/java/org/akropia/model/UnitTest.java) checks owner comparison and cargo placement; [UnitTypeTest](../akropia-game/src/test/java/org/akropia/model/UnitTypeTest.java) checks type lookup/equality. [TC_04_F04_loosing_battle_test](../akropia-test/src/test/java/org/akropia/test/TC_04_F04_loosing_battle_test.java) checks colony-loss UI/reporting and ship escape. Their existence is not evidence of the manual's combat formulas, diplomacy, or native rules. The consolidated verification section records execution of the model tests; the TestFX scenario was not run.

Suggested first verification additions are a deterministic strength/modifier calculator matrix, role-based attack-permission cases, defended/civilian-only/full-field colony-capture fixtures, and save/reload tests for the native/diplomatic state when those systems are introduced. Runtime gameplay scenarios should follow the same rule IDs.

### Government, taxation and independence

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| GOV-001 | 84 / 90 | The Crown begins without tax and announces later increases, allowing acceptance or protest. | R-0102 stores one colonial rate and cadence with a paused, saved accept/protest checkpoint; new games start at zero. | Partial | Targeted tax checks pass; full batch acceptance remains separate. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16440). |
| GOV-002 | 84–85 / 90–91 | Rejecting an increase destroys selected goods, increases rebel sentiment, and boycotts that commodity. | R-0102 destroys the quoted stock, credits local liberty and enforces commodity boycott on trade, equipment, rush imports and ordinary custom-house exports. | Partial | Targeted tax checks pass; full batch acceptance remains separate. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16440). |
| GOV-003 | 85 / 91 | Paying back taxes restores trade in a boycotted commodity; Fugger removes existing boycotts. | R-0102 persists commodity arrears and Fugger clears existing boycotts on actual arrival. R-0103 adds exact quote-bound payment of one debt. | Partial | Targeted tax checks pass; full batch acceptance remains separate. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16440). |
| GOV-004 | 85 / 91 | Accumulated liberty bells and population determine national rebel sentiment and each colony’s Sons of Liberty membership. | R-0100 stores colony liberty/last colonial affiliation and calculates exact local and population-weighted national support in the model, with read-only political/colony displays. | Partial | Targeted model and TC75 transfer/production/Continue acceptance passed on 2026-10-18; full second-batch regression/publication remains pending. See [R-0100 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16304). |
| GOV-005 | 86 / 92 | Colony production gains one at 50% Sons of Liberty and a further one at 100%. | R-0101 applies exact support bonuses to staffed positive-base jobs through one update snapshot and shared previews. | Partial | Targeted boundary, famine, input and percentage-order checks pass; full batch regression/publication pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16370). |
| GOV-006 | 86 / 92 | Reaching the critical Tory count reduces production by one; stated critical counts are 10 at Discoverer and 6 at Viceroy. | R-0101 derives exact Tory counts and the 10/9/8/7/6 threshold from support and difficulty, combining one −1 penalty with the bonus. | Partial | All difficulty boundaries and actual TC77 penalty/removal paths pass; full batch regression/publication pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16370). |
| GOV-007 | 86 / 92 | After founding the first colony, accumulated bells recruit founding fathers across five categories. | `Player` owns a strict saved `Congress` with frozen five-category offers, selected objective, national bells and members. New colony production credits an independent account; at most one father joins per national update. The map Congress dialog exposes selection/progress/membership. | Partial | R-0104 implements acquisition and Jones delivery; other father effects remain separately owned below. Model and selected player acceptance passed; full CI/publication are pending. See [Congress evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15033). |
| GOV-008 | 85–86 / 91–92 | Declare independence at national rebel sentiment of at least 50%, before 1800; declaration is irrevocable. | [Player](../akropia-game/src/main/java/org/akropia/model/Player.java).isPossibleToDecalareIndependence instead requires year >= 1700 and at least three colonies. It prevents a second declaration and persists the flag, but does not check sentiment. | Differs | Proposed: 49% rejects/50% permits, including before 1700 and with fewer than 3 colonies; declaration persists and cannot repeat. |
| GOV-009 | 87 / 93 | Declaring independence musters veteran soldiers into Continental units based on each colony’s rebel support; below 50% musters none. | [Player](../akropia-game/src/main/java/org/akropia/model/Player.java).declareIndependence sets a flag and emits an event; [UnitType](../akropia-game/src/main/java/org/akropia/model/UnitType.java) lacks veteran/Continental unit behavior and the event listeners do not muster troops. | Missing | Proposed: compare a Tory colony with 60% and 90–100% support; use the conversion counts in [support, production and congress](#support-production-and-congress). |
| GOV-010 | 87 / 93 | During revolution, an attacker at a colony gains support proportional to its cause: rebel percentage for rebels, Tory percentage for the Crown. | [AbstractUnit.attack/isWinnerAttacker](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) resolves actual battles but uses a fixed attacker-win probability without reading colony sentiment or declaration state. The missing rule is the support modifier, not battle execution. | Missing | Proposed: at 60% rebel support, verify rebel +60% and royal +40% modifiers independently of other bonuses. |
| GOV-011 | 87 / 93 | Independence closes the home port and Europe display. | Only [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java) and declaration eligibility consume isDeclaredIndependence in gameplay. [Player](../akropia-game/src/main/java/org/akropia/model/Player.java).buyGoods/buy and ship/Europe arrival paths have no declaration guard. The campaign displays a port-closed message but does not enforce it. | Missing | Proposed: after declaration, Europe travel, trading, hiring and purchases are unavailable, including through model APIs and saved in-transit ships. |
| GOV-012 | 87 / 93 | Custom houses continue overseas trade during revolution at 50% of normal income; Jan de Witt still permits foreign-colony trade. | R-0085 custom-house exports use half the ordinary integer tax-net sale proceeds during independence; the ordinary home market stays closed. Boycott integration and other independence/foreign-trade acceptance remain separate. | Partial | [R-0085 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100) records passing local model/player checks, with full CI/publication pending; this does not close the whole political or foreign-trade journey. |
| GOV-013 | 88–89 / 94–95 | Bells in a Crown-occupied colony increase Tory rather than rebel sentiment. | R-0100 preserves liberty and last colonial affiliation on Crown occupation; actual produced bells subtract liberty down to zero, while colonial production adds it. | Partial | Capture/occupation/liberation and saved affiliation model tests pass. Full second-batch acceptance/publication remains pending; see [R-0100 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16304). |
| GOV-014 | 5, 88 / 11, 94 | A royal expeditionary force exists before rebellion, grows, and includes regular infantry, cavalry, artillery and warships; its size is visible in Congress. | [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java).createRoyalArmyForces creates the force only after declaration, sized as min(two-thirds of the player’s military-strength score, 15). [Model](../akropia-game/src/main/java/org/akropia/model/Model.java).createRoyalExpeditionForceUnit creates ordinary COLONIST units in GALLEONs. | Differs | Proposed: persist and display the prewar force, send the documented unit families, and use the growth rates in [revolution and intervention](#revolution-and-intervention). |
| GOV-015 | 88 / 94 | Royal troops receive a 50% bombardment bonus attacking colonies; rebels can ambush them in the countryside. | No REF-specific bonuses or ambush path in attack resolution; [Model](../akropia-game/src/main/java/org/akropia/model/Model.java) does not create distinct royal troop types. | Missing | Proposed: distinguish colony assault from countryside battle and verify each modifier’s eligibility. |
| GOV-016 | 88 / 94 | On the turn after declaration, announce a bell target for foreign intervention; reaching it brings an ally. | [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java) handles only the royal invasion; [Player](../akropia-game/src/main/java/org/akropia/model/Player.java).startTurn and campaign listeners contain no intervention target or alliance state. | Missing | Proposed: announce once on the next turn, persist progress, and trigger intervention exactly once at the agreed target. |
| GOV-017 | 88–89 / 94–95 | Intervention grants controlled war galleys and ground troops, and a 50% bombardment bonus against Tory colonies. | [UnitType](../akropia-game/src/main/java/org/akropia/model/UnitType.java) lacks war galleys/Continental forces; no allied reinforcement or intervention effect exists. | Missing | Proposed: arrival at an owned port grants control and the situational bonus; persist units and intervention state. |
| GOV-018 | 89 / 95 | After rebellion begins, a sympathetic foreign power can offer paid mercenaries. | No mercenary offer, foreign diplomacy, or intervention economy path in [Player](../akropia-game/src/main/java/org/akropia/model/Player.java), [Europe](../akropia-game/src/main/java/org/akropia/model/Europe.java), and campaign listeners. | Missing | Proposed: accept/decline an offer; acceptance checks gold and delivers troops once; use the offer frequency/prices in [revolution and intervention](#revolution-and-intervention). |
| GOV-019 | 89 / 95 | Win rebellion by controlling all your colonies and reducing the REF to very few troops, including those still in Europe. | [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java).isKinngCoquered only checks royal military score < 5 after sending forces. [Default_2_mission](https://github.com/jajir/microcol/blob/88be89b442720c20beeab18b5f8dc5686ea8dd84/akropia-game/src/main/java/org/akropia/model/campaign/Default_2_mission.java) consumes this flag; [FreePlay_0_mission](https://github.com/jajir/microcol/blob/88be89b442720c20beeab18b5f8dc5686ea8dd84/akropia-game/src/main/java/org/akropia/model/campaign/FreePlay_0_mission.java) has no independence-victory evaluator. Colony recovery is not required by the flag. | Differs | Proposed: no victory while a colony is occupied or the combined REF remaining in Europe and the New World exceeds the accepted limit; use the accepted “very few” threshold in [revolution and intervention](#revolution-and-intervention). |
| GOV-020 | 89 / 95 | Lose rebellion if the REF holds all colonies. | [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) checks whether a human has zero colonies only after 15 turns, irrespective of declaration/REF; no dedicated rebellion defeat state exists. | Partial | Proposed: loss is evaluated for a rebel immediately when the REF captures the last colony. |
| GOV-021 | 89 / 95 | Lose rebellion if the REF holds every coastal colony. | [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) has no coast/port-loss check; retaining an inland colony prevents its zero-colony condition. | Missing | Proposed: losing the last port defeats the rebel even while inland colonies remain. |
| GOV-022 | 89 / 95 | Lose rebellion if REF-held colonies contain at least 90% of the total population. | [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) never evaluates occupied population share or historical colony affiliation. | Missing | Proposed: test 89/90/91% and ownership transfers; use the population denominator in [revolution and intervention](#revolution-and-intervention). |

### Founding-father effects

These entries assess recruitment and the stated father-dependent effects. The source inspection also checked generic persisted `extraData` and its production consumers: [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java) and [Default_2_mission](https://github.com/jajir/microcol/blob/88be89b442720c20beeab18b5f8dc5686ea8dd84/akropia-game/src/main/java/org/akropia/model/campaign/Default_2_mission.java) use invasion/campaign flags, with no Congress membership or founder-effect dispatch. Existing buildings, units and combat are credited separately; their existence alone does not implement recruitment or its conditional effects.

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| FATHER-001 | 90 / 96 | **Hernan Cortes:** Every conquered native settlement yields treasure, with greater amounts. | Owner in place: native treasure guarantees double ordinary and capital trains (`NativeTreasureTest`); joining is fixture-only. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Capture native settlements with and without the father; guarantee treasure and compare its greater amount in the enabled case; use the increase in [founder details](#founder-details). |
| FATHER-002 | 90 / 96 | **Francis Drake:** Sea Raider combat strengths increase 50%. | Shared naval strength adds the owner’s Drake +50% to sea raiders in either role, additive with ordinary attack. Frozen review equality includes the modifier and UI names it. | Partial | R-0179: all 75 targeted checks passed on 2026-10-17 (exact strength/odds, ownership, resolution, stale order, disk and TC64_04 Continue). Full batch regression pending; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| FATHER-003 | 90 / 96 | **John Paul Jones:** Receive a free frigate when he joins. | Jones joining creates one free frigate at home Europe or retains a pending delivery to the lowest-ID reachable owned coastal colony after independence. Membership and pending delivery persist separately. | Partial | R-0104 model tests cover the actual ship, surplus, pending delivery retry and Continue; selected player acceptance passed, with full CI/publication pending. See [Congress evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15033). |
| FATHER-004 | 90 / 96 | **Paul Revere:** An undefended attacked colony automatically arms a worker from stored muskets; losing still allows capture. | Owner in place: Revere arming, muskets, victory exits and capture after defeat (`ColonyDefenseTest`); joining is fixture-only. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Test available/no muskets and existing/no militia; check equipment consumption and capture outcome. |
| FATHER-005 | 90 / 96 | **George Washington:** Winning non-veteran soldiers/dragoons always gain status. | R-0111 reads persisted Washington membership to guarantee one eligible victory step, preserving specialty and rank after disarming. | Partial | Model and Czech expert-promotion/Continue player acceptance passed; full publication remains pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15570). |
| FATHER-006 | 91 / 97 | **Simon Bolivar:** Increase Sons of Liberty membership in every colony by 20%. | R-0100 applies 20 percentage points from the last colonial affiliation, capped at 100%, without minting bells. | Partial | Model tests cover differing founder membership across European conquest and Crown occupation. Targeted acceptance passed; full batch acceptance remains pending. See [R-0100 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16304). |
| FATHER-007 | 91 / 97 | **Benjamin Franklin:** European royal wars no longer force colonial relations; negotiation costs fall and Europeans offer peace. | Owner in place: Franklin offer timing and halved peace price (`FranklinPeaceOfferTest`, `PeaceNegotiationTest`) and Crown-war exclusion (`AllianceModelTest`); forced-war immunity is fixture-only. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Test forced-war immunity, cheaper negotiations and each rival’s peace offer separately. |
| FATHER-008 | 91 / 97 | **Thomas Jefferson:** Statesmen produce 50% more liberty bells. | [R-0180](requirements/done/R-0180.md) applies the accepted town-hall composition from the current owner's persisted membership (staffed statesmen, including laborers, only). Model and TC_97 targeted Docker acceptance passed on 2026-10-19; full batch regression/publication are pending ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16204)). | Partial | Proposed: Compare ordinary and expert statesmen under the same building and other modifiers. |
| FATHER-009 | 91 / 97 | **Thomas Paine:** All colonies gain a liberty-bell production percentage equal to the current tax rate. | [R-0180](requirements/done/R-0180.md) adds the current owner's live tax percent to unattended and staffed town-hall bells; later tax changes affect the next credit. Model and TC_97 targeted Docker acceptance passed on 2026-10-19; full batch regression/publication are pending. | Partial | Proposed: Change the tax rate and check bell output updates; use the modifier order/rounding in [founder details](#founder-details). |
| FATHER-010 | 91 / 97 | **Pocahontas:** Reset native tensions to content and halve subsequent alarm generation. | Owner in place: arrival clears tension once and positive local alarm is halved, tribal anger is not (`NativeRelationsLifecycleTest`, `NativeRelationsPressureTest`). | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Recruit under high tension, then repeat the same provocation and verify the halved increment. |
| FATHER-011 | 92 / 98 | **Adam Smith:** Permit factory-level industrial buildings. | `ConstructionType` declares the required founder; the shared queue checks the current owner at admission and normal/rush completion. Completed buildings remain intact. | Partial | R-0084 implements the gate; model and TC57 checks passed locally, with full CI/publication pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068). Custom-house export remains R-0085. |
| FATHER-012 | 92 / 98 | **Jakob Fugger:** Clear existing boycott/back-tax restrictions. | Existing founder-arrival settlement clears only that nation's current arrears once. R-0181 verifies no payment, foreign debt preservation, all-stock preservation and later protests without replay on load. | Partial — targeted local checks pass; full batch pending | [R-0181 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16981), TC110 plus Congress/tax/trade regression. |
| FATHER-013 | 92 / 98 | **Peter Minuit:** No longer require payment for native land. | Owner in place: unpaid land pressure waived on real arrival, payments kept (`NativeLandPressureTest`). | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Found/work previously priced native land without payment after recruitment. |
| FATHER-014 | 92 / 98 | **Peter Stuyvesant:** Permit custom-house construction. | `ConstructionType` declares the required founder; the shared queue checks the current owner at admission and normal/rush completion. Completed buildings remain intact. | Partial | R-0084 implements the gate; model and TC57 checks passed locally, with full CI/publication pending. See [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068). Custom-house export remains R-0085. |
| FATHER-015 | 92 / 98 | **Jan de Witt:** Permit foreign-colony trading and reveal more detailed Foreign Affairs information. | Owner in place: trade permission and locked foreign report (`ForeignColonyTradeTest`, `ForeignPowerReportTest`); model cases use fixture membership. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Check trade permission and report disclosure as separate effects. |
| FATHER-016 | 93 / 99 | **Jean de Brebeuf:** All missionaries act as experts. | Owner in place: expert missionaries (`UnitFreeColonist`, `MissionaryOrdinationTest`); membership is fixture-only. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Existing and new missionaries use expert effectiveness after recruitment. |
| FATHER-017 | 93 / 99 | **William Brewster:** Choose among three immigrants when religious unrest triggers immigration; criminals/servants cease appearing for immigration. | Actual Congress arrival replaces excluded candidate slots; later draws use the accepted 90% free-colonist/10% expert distribution. Earned human choices pause before colony production and persist across Continue. | Partial | Model and TC70 acceptance pass locally; full CI/publication remain pending. See [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881). |
| FATHER-018 | 93 / 99 | **Bartolome de Las Casas:** Convert currently existing native converts into free colonists. | Owner in place: converts freed on join (`LasCasasConvertTest`, TC143). | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Transform the current population once; do not assume future converts are covered. |
| FATHER-019 | 93 / 99 | **William Penn:** Increase cross production in all colonies by 50%. | R-0110 reads persisted Congress membership and floors 150% of aggregate crosses once, including unattended output. | Partial | Model examples, both-colony persistence and TC67 pass; complete CI/publication remain pending. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15657). |
| FATHER-020 | 93 / 99 | **Juan de Sepulveda:** Increase the probability that subjugated natives convert and join a colony. | Owner in place: conversion chance doubled (`NativeConvertTest`, `NativeConvertColonyTest`); the 100% cap is unreachable from the agreed bases. | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Use controlled randomness and the resolved modifier; preserve the eligible event conditions. |
| FATHER-021 | 94 / 100 | **Francisco de Coronado:** Reveal every currently existing colony and its immediate surroundings. | Owner in place: one-time reveal of existing colonies on joining (`CoronadoRevealTest`, TC111). | Partial — [R-0214 ledger](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8713) written, not run | Proposed: Recruit under fog; reveal current settlements once without continuously revealing later ones. |
| FATHER-022 | 94 / 100 | **Henry Hudson:** Double all fur-trapper output. | [R-0180](requirements/done/R-0180.md) doubles positive fur output for the current owner's Hudson after the existing modifiers in the shared field calculation; coats and zero-yield jobs are unchanged. Model and TC_97 targeted Docker acceptance passed on 2026-10-19; full batch regression/publication are pending. | Partial | Proposed: Compare matched ordinary/expert trappers with identical terrain and other modifiers. |
| FATHER-023 | 94 / 100 | **Sieur de La Salle:** New colonies receive a stockade automatically upon reaching population 3. | A single colony grant runs after La Salle joins, completed resident placement and capture into the new owner. It checks three internal residents, preserves higher defenses and spends no resources; restoration does not grant. | Partial | R-0184: all 59 targeted checks passed on 2026-10-17, including existing/future threshold, capture, no downgrade/duplicate and TC72 cancel/Continue. Full batch regression pending; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102). |
| FATHER-024 | 94 / 100 | **Ferdinand Magellan:** Naval movement increases by 1 and west-edge travel to Europe becomes much shorter. | Actual Congress membership adds one effective map movement point to every owned ship family, including fresh ships. New west-edge-to-Europe voyages halve the ordinary sampled duration, rounded up; other routes and ongoing voyages are unchanged. | Partial | Model and final TC71/Atlantic/layout checks passed locally; full CI/publication remain pending. See [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15934). |
| FATHER-025 | 94 / 100 | **Hernando de Soto:** Every unit sees two squares. | R-0069 now applies actual Congress membership to the shared sight query and reveals owned on-map units at arrival. The full local model suite and TC69/TC26/TC56 player checks pass, including corrected fog borders and Continue; full CI acceptance remains pending. | Partial | See [integration evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15834). The separate lost-city protection still requires its real exploration outcome owner. |

### End conditions and scoring

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| END-001 | 11, 86 / 17, 92 | At 1800, a non-revolutionary game ends scoring but may continue without further scoring. | [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) checks a fixed calendar end year and emits game-finished; [GameManager](../akropia-game/src/main/java/org/akropia/model/GameManager.java) does not represent separate scoring-ended and continued-play states. | Differs | Proposed: 1800 freezes score, offers continuation, and resumed play cannot alter the recorded result. |
| END-002 | 11, 86 / 17, 92 | An ongoing revolution can continue past 1800, but ends by 1850. | The free-play calendar ends at 1800; [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) never consults independence state when applying that deadline. | Differs | Proposed: apply the accepted 1800/1850 end and continuation rules in [end dates and scoring](#end-dates-and-scoring); declare before 1800, cross 1800 without premature loss, and stop by 1850 if unresolved. |
| END-003 | 11 / 17 | Losing the last colony ends the game only from 1600 onward. | [GameOverEvaluator](../akropia-game/src/main/java/org/akropia/model/GameOverEvaluator.java) uses numberOfPlayedTurns > 15 instead of year >= 1600. This can end a game much earlier. | Differs | Proposed: test zero colonies immediately before 1600 and at 1600 with different start years/turn counts. |
| END-004 | 11–12 / 17–18 | Quitting does not record a score; retiring calculates a result and may enter the Hall of Fame. | [ExitGameListener](../akropia-game/src/main/java/org/akropia/gui/screen/menu/ExitGameListener.java) stops the game; [ButtonsPanelPresenter](../akropia-game/src/main/java/org/akropia/gui/screen/menu/ButtonsPanelPresenter.java) and screen definitions expose no retirement or Hall-of-Fame flow. | Partial | Proposed: separate exit and retire outcomes, confirmation, and durable score recording. |
| SCORE-001 | 11 / 17 | Population contributes 1 per criminal/servant, 2 per free colonist, 4 per expert. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java).countNextTurn instead sums economy value, military score and raw gold; no final population-class scoring. | Differs | Proposed: a fixture with one of each class gives the expected population subtotal. |
| SCORE-002 | 11 / 17 | Each founding father contributes 5 points. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) has no Congress contribution and [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java) has no roster. | Missing | Proposed: 0/1/25 fathers add 0/5/125 points without counting duplicate recruitment. |
| SCORE-003 | 11 / 17 | Treasury contributes 1 point per 1000 gold. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) adds raw gold, so 1000 gold contributes 1000 rather than 1 to its current score. | Differs | Proposed: gold 0/999/1000/1999/2000 gives 0/0/1/1/2 points. |
| SCORE-004 | 11 / 17 | Each percentage point of national rebel sentiment contributes 1 point. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) has no rebel-sentiment component. | Missing | Proposed: sentiment 0/50/100 contributes 0/50/100 points. |
| SCORE-005 | 11 / 17 | Every destroyed native settlement deducts difficulty+1 points. | No native-destruction history or difficulty field in [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java); [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) has no penalty. | Missing | Proposed: vary destroyed-settlement count and all five difficulty levels. |
| SCORE-006 | 12 / 18 | Successful independence earns an order-dependent bonus: 100%, 50%, 25% for the described first/second/third cases. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) and [FreePlay_0_mission](https://github.com/jajir/microcol/blob/88be89b442720c20beeab18b5f8dc5686ea8dd84/akropia-game/src/main/java/org/akropia/model/campaign/FreePlay_0_mission.java) have no independence ranking or final victory bonus. The prose mixes declaring and achieving independence for ordering. | Missing | Proposed: use the ranking event and fourth-place behavior in [end dates and scoring](#end-dates-and-scoring) and test each stated case. |
| SCORE-007 | 12, 89 / 18, 95 | Each bell produced after foreign intervention contributes 1 point. | No intervention timestamp or post-intervention bell counter in [Player](../akropia-game/src/main/java/org/akropia/model/Player.java)/[Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java). | Missing | Proposed: exclude bells before intervention, include subsequent production, and preserve counts across saves. |
| SCORE-008 | 12 / 18 | Declaring before 1780 adds a bonus that increases for earlier declarations. | No declaration-year record or early-declaration score component in [PlayerPo](../akropia-game/src/main/java/org/akropia/model/store/PlayerPo.java)/[Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java). The manual omits the formula. | Missing | Proposed: use [end dates and scoring](#end-dates-and-scoring) to test early dates and the 1780 boundary. |
| SCORE-009 | 12 / 18 | Hall-of-Fame ranking adjusts the score for difficulty and persists the best games. | [Statistics](../akropia-game/src/main/java/org/akropia/model/Statistics.java) stores per-turn statistics inside a game; it has no cross-game leaderboard or difficulty factor. | Missing | Proposed: apply [end dates and scoring](#end-dates-and-scoring), finish several games, restart, and verify ranking and persistence; display the Hall of Fame even when the result does not qualify. |

### Supporting persistence and information

| ID | Manual (printed / PDF) | Expected rule | Current implementation and gap | Status | Acceptance / evidence |
| --- | --- | --- | --- | --- | --- |
| SUPPORT-001 | 8, 21–22 / 14, 27–28 | Save/load game state, including current turn; the original offers 8 manual slots and autosaves for the latest turn and decade. | [PersistingService](../akropia-game/src/main/java/org/akropia/gui/dialog/PersistingService.java) and [GameController](../akropia-game/src/main/java/org/akropia/gui/event/model/GameController.java) implement save/load; [TurnStartedListener](../akropia-game/src/main/java/org/akropia/gui/util/TurnStartedListener.java) writes an autosave on human-turn start through [PersistingTool](../akropia-game/src/main/java/org/akropia/model/game/po/PersistingTool.java). These are working production paths. The remaining difference is one autosave filename instead of separate turn and decade recovery points; future added rule state also needs persistence coverage. | Partial | Proposed: round-trip every implemented rule state; recover both the latest turn and decade; turning autosave off stops automatic writes. Pages 21 and 22 reverse the two slots, so use the accepted labeled recovery order in [recovery and presentation](#recovery-and-presentation) and retain both recovery points. |
| SUPPORT-002 | 85–86, 88 / 91–92, 94 | Congress reports expose sentiment, members/recruitment, and the current REF. | [Screen](../akropia-game/src/main/java/org/akropia/gui/screen/Screen.java) has statistics/goals/turn reports but no Congress view; the required state is absent. | Missing | Proposed: displayed values equal model values and do not expose unrelated hidden state. |
| SUPPORT-003 | 34–35, 41–42, 65, 68, 79–80 / 40–41, 47–48, 71, 74, 85–86 | Advisors expose labor, religion, colony economy, native relations, foreign affairs and naval status at the documented disclosure levels. | Turn reports, statistics, colony and Europe views provide some information. [Screen](../akropia-game/src/main/java/org/akropia/gui/screen/Screen.java) has no complete advisor set; missing diplomacy/profession state blocks several reports. | Partial | Proposed: build a field-level report checklist from these pages; verify totals and Jan de Witt’s disclosure gate. Layout and shortcut parity are outside this rules audit. |
| SUPPORT-004 | 16, 20–22, 79 / 22, 26–28, 85 | Inspect known terrain, units, orders, movement, treasury and colony cargo; navigate the map without issuing orders, access rules help, and see occupied-hold counts on visible foreign ships. | Added 2026-10-11. [RightPanelView](../akropia-game/src/main/java/org/akropia/gui/screen/game/components/RightPanelView.java) and [ColonizopediaDialog](../akropia-game/src/main/java/org/akropia/gui/screen/colonizopedia/ScreenColonizopedia.java) are existing information/help paths. Their complete field-level conformity, including foreign-ship disclosure, has not been reassessed; no blanket absence is claimed. | Unclear | Proposed: verify each displayed field against permitted model knowledge, distinguish view/navigation from movement, keep help consistent with accepted rules, and show foreign occupied spaces without disclosing their exact contents. Automated windows, combat preview and exact presentation choices are [recovery and presentation](#recovery-and-presentation). |

## Accepted game rules

**Accepted on 2026-10-15 — [R-0115](requirements/done/R-0115.md).** New games
start in **1490** by explicit user decision. The other choices below are accepted
**provisional Akropia policy**, available for implementation without another
balance approval. They are not claims of original-game fidelity, implemented
behavior or successful gameplay testing. Existing explicit manual values and
previously accepted decisions take precedence unless a departure is identified.
Historical audit rows above retain their dated implementation status.

This section owns the shared numbers. Active requirements incorporate applicable
behavior and link directly to these topics, keeping their own scope, dependencies
and acceptance. Accepted policy does not certify a requirement's readiness or a
whole UC; implementation and [use-case verification](use-cases.md) remain separate.
The [answer-incorporation workflow](requirements/README.md#incorporate-answers)
keeps answered questions out of the current catalogue and active requirements.

### Sources and interpretation

1. The [original manual](Sid_Meiers_Colonization_manual.pdf), also found through
   [web research](https://www.pixelwings.org/col.dir/files.dir/Sid.Meiers.Colonization.Manual.pdf),
   remains the baseline: printed 8–9 (national advantages), 21–22 (save/options),
   79 (advisor), 85–89 (politics/revolution), and the four aid cards. Its exact
   numeric rules remain as catalogued above. A remake is corroborating design
   material, not evidence that the original used the same formula.
2. National-effect research: FreeCol's [classic specification, inspected revision
   b210fe106e3f](https://github.com/FreeCol/freecol/blob/b210fe106e3f265ce6e9020e698111efb0cf614a/data/rules/classic/specification.xml)
   has English immigration-cost reduction, French alarm reduction and Dutch
   trade-pressure reduction, plus difficulty-specific government/economic
   settings. Its government limits differ from this manual's endpoints. We use
   the national-effect precedents below, but interpolate the manual's Tory
   limits instead of copying FreeCol's full difficulty table.
3. Support-formula research: FreeCol's [Colony calculation, same revision](https://github.com/FreeCol/freecol/blob/b210fe106e3f265ce6e9020e698111efb0cf614a/src/net/sf/freecol/common/model/Colony.java)
   uses 200 liberty points per rebel and divides by population. This is the
   precedent for the deliberately simpler local-support rule below; no claim
   is made that its decay, founder prices or other accounting are copied.
4. Presentation research: the manual's options and advisor descriptions support labeled
   recovery points, optional automatic reports and accessible combat information.
   They do not settle a modern layout or accessibility. The presentation choices
   below use the project's [UX](ux.md) and [visual brief](graphics.md#soucasne-zadani-vzhledu).
   No external screen artwork or original keyboard layout is required.
5. Uncited numbers below are estimates chosen for deterministic implementation
   and initial play, not research findings. Fractions remain exact until the
   explicitly named rounding step. `floor` rounds down, `ceil` rounds up and
   `clamp` limits a value to the stated interval. A turn in these policies means
   one update of the owning nation; a calendar step follows a complete round.
   Random draws use persisted game random state, stable entity ordering and
   controlled outcomes in tests; viewing/canceling a quote never draws again.

### Difficulty and national effects

1. Persist Discoverer, Explorer, Conquistador, Governor or Viceroy; default new
   games to Conquistador. Reject missing/unknown required profile data on load;
   update bundled fixtures explicitly. Use difficulty index `d = 0..4` in that
   order. Human and rival nations obey the same profile; no hidden AI resources
   or combat odds are introduced. The shared cost factor `k` is used only where
   a decision below names it; other manual values remain unchanged.

    | Difficulty | k | Tory penalty begins at | Initial gold |
    | --- | --- | --- | --- |
    | Discoverer | 0.75 | 10 | 1000 |
    | Explorer | 0.90 | 9 | 750 |
    | Conquistador | 1.00 | 8 | 500 |
    | Governor | 1.15 | 7 | 250 |
    | Viceroy | 1.30 | 6 | 0 |

2. England needs `ceil(2 × normal torch threshold / 3)` per immigrant. France
   generates half the positive local alarm of an otherwise identical nation;
   direct tribal anger is unchanged. Netherlands applies half the market pressure
   per traded unit. Preserve fractional pressure/alarm so repeated single-unit
   actions cannot erase an effect. These are FreeCol-inspired approximations;
   the English two-thirds rule is our simplification of its 33% reduction.
3. Spain retains the manual's +50% attack against native **settlements**, not all
   native units. No additional Spanish conversion advantage is adopted. Example:
   a normal 100-cross threshold becomes 67 for England; alarm +10 becomes +5
   for France; Dutch sale of 100 goods produces the price pressure of 50.

### Calendar and starting expeditions

1. **Agreed 2026-11-18:** the expedition is loosely set around 1000 BCE. The
   player-facing calendar counts from year 1 of the expedition, not BCE/AD.
   One complete round is one day; each of twelve months has seven days, making
   84 days per year. The first date is day 1, month 1, year 1, with zero elapsed days.
2. Months, in order: Hekatombaion, Metageitnion, Boedromion, Pyanepsion,
   Maimakterion, Poseideon, Gamelion, Anthesterion, Elaphebolion, Mounichion,
   Thargelion, Skirophorion. Months 1–3 are summer, 4–6 autumn, 7–9 winter and
   10–12 spring. These names borrow from the later Athenian calendar; seven-day
   months and equal 21-day seasons are deliberate game conventions, not a
   reconstruction of Greek practice around 1000 BCE. No leap months or weeks.
   Mission deadlines retain their authored number of rounds via saved `turnLimit`;
   free play has no calendar deadline. Action durations remain measured in turns.
3. A free-play game contains all four European nations, one human selection and
   the other three rivals, with matching Crowns and distinct internal identities.
   Initial European pairs are at peace. Every expedition starts aboard its own
   ship in a distinct valid eastern sea-lane cell with a reachable landing coast.
   Use the same roster at all difficulties; gold alone varies by [difficulty and national effects](#difficulty-and-national-effects).
4. Netherlands starts with a merchantman; the other nations with a caravel.
   Each carries two free colonists: one soldier with 50 weapons and one pioneer
   with 100 tools, no horses or other cargo. Equipment is carried by people and
   does not consume a third hold. No starting expert is implied. Use the manual's
   ship capacities/speeds. Native settlement placement belongs to map generation;
   this expedition decision does not require an otherwise unfinished map generator.
5. Loading retains elapsed rounds and therefore the exact day, month, season and
   year. Negative elapsed/query rounds and missing or invalid mission turn limits
   are rejected. Bundled scenarios use the current schema directly; old player
   saves are not migrated or rewritten merely by opening them. Historical queries
   use the same round-to-year conversion as the current date.
6. As agreed on 2026-11-20, the status bar shows `Summer 5 · Year 1`
   (localized), using the day of the season (1–21), not the day of the month.
   Hover help and the accessible description show the day of the Greek month
   and the next season countdown, for example `Day 5 of Metageitnion · Autumn
   begins in 10 turns.` while the short date reads `Summer 12 · Year 1`.
   Czech uses `Léto 12 · Rok 1` and `5. den Metageitnionu · Podzim začne za
   10 tahů.` The last day of a season has one turn remaining. Context help uses
   the same text in the bottom status area, without a floating tooltip. The
   calendar is informational and has no confirm/cancel action. The in-game
   identity help explains the historical setting and shortened year.
7. Early independence scoring retains its established pacing: at elapsed round `t`,
   the bonus is `max(0, 290 - min(t, 110) - max(0, t - 110) / 4)` with integer division.
   The declaration stores its exact round as well as its displayed expedition year;
   loading validates both. This changes no action duration or bonus at a given round.
8. This agreement supersedes the calendar exception in the archived R-0402
   decision and the former 1490/1600 schedule in R-0051. Those dated records remain
   historical evidence. Acceptance is recorded in
   [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3026).

### National turn processing

1. Selected on 2026-10-15 for [R-0052](requirements/done/R-0052.md): process present
   native participants first, then England, France, Spain and Netherlands. No
   absent participant receives a dummy turn. The current game has no native
   actor implementation; adding native actors must use this same ordering owner.
   Other scripted participants follow the European nations in stable internal
   identity order. Crowns act last, ordered by their associated nation's place
   above, then stable identity. Human/computer control and display names never
   change this order. Advance the calendar once after the last present actor.
2. Prepare each actor's turn once: first advance existing voyages and scheduled
   Europe arrivals/immigration; next process its colonies; finally replenish unit
   movement and progress continuing unit work before opening actions/management.
   Preserve each subsystem's own accounting rules and eligibility. This does not
   add immigration to actors currently ineligible for it or create absent tax,
   native or market systems. A completed pioneer improvement in the last stage
   therefore affects the next colony production update, not the update just run.
3. Only a completed preparation is a playable save boundary. A position saved
   before ending the previous actor's turn has not prepared the next actor; a
   position saved after preparation has already charged food, produced goods,
   advanced voyages and replenished movement. Loading either position resumes
   exactly its saved actor/date/stocks/actions and does not rerun preparation.
   Do not serialize a partially prepared turn or overwrite a valid save with it.
   A concurrent save waits for preparation; a reentrant save is refused. If
   preparation fails, refuse further actions/saves on that instance. Exit stays
   available, preserves existing files and explains how to Continue or load.
4. Notify UI/AI and permit human-turn recovery saves only after preparation.
   Opening a screen, showing a report or resuming a save does not create another
   national update or trigger a fresh-turn recovery write. Opening an existing
   save must not rewrite it; explicit saves and menu-position recovery retain
   their own triggers. Future political choices must persist their pending decision
   at the owning subsystem's boundary and resume without repeating earlier
   updates; their individual requirements own that additional state. These are
   agreed rules, not a claim of implemented or verified behavior.
5. Partial implementation on 2026-10-15 orders present actors and the existing
   preparation stages. [R-0052 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13321)
   tracks those checks. The subsequent [boundary delivery](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13413)
   implements snapshot/action rejection and recovery after failed preparation;
   its acceptance is recorded separately. In a fresh France/Dutch game,
   France now completes its first turn before Dutch control; the reference rival
   expedition still needs three rival turns and founds in calendar round 2
   (rival turns in rounds 0, 1 and 2).

### Unit turn orders

Selected for [R-0053](requirements/done/R-0053.md) on 2026-10-15. These are agreed
rules; implementation and acceptance are tracked by that requirement.

1. Wait (Tab) selects the next current-owner on-map unit with movement and no
   continuing action, preserving all movement and orders. Stable cycling wraps;
   one unit stays selected, zero eligible units clears selection.
2. Skip turn (Space) spends all of the selected eligible unit's movement and
   selects the next available unit, or clears selection. It does not end the
   national turn, advance the calendar or create a permanent order. Manual
   inspection of spent units remains possible. Save/Continue preserves zero
   movement; the next owner turn restores normal movement.
3. Both commands are visible in the toolbar with labels and explanatory
   tooltips. Changing selection cancels an unconfirmed path. Skip rejects
   stale/foreign, off-map, spent or busy units and unavailable game phases
   before mutation. Cargo, passengers, equipment and colony accounting remain
   unchanged. Zero selection and repeated commands have finite, harmless results.

### Support, production and Congress

**Current player-facing rule, 2026-11-17:** [Knowledge and Agora](knowledge.md)
replace Congress, founders and Town Hall. Human confirmation purchases an
available discovery immediately when enough national owls have accumulated.
The 25 effect parameters remain unchanged. The older recruitment terminology
and evidence below describe the predecessor and stable internal identifiers.

1. Each colony stores nonnegative local liberty `L`. Each produced owl adds
   one point; no passive decay. After a population change/update cap it at
   `200 × resident population N`. Base rebel fraction is `L / (200N)`, zero at
   `N=0`; Bolivar adds [founder details](#founder-details)'s 20 percentage points, capped at 100%. Display
   `floor(100 × fraction)`. National support is the population-weighted mean of
   exact colony fractions, floored only for display. Eligibility compares exact
   support with 50%, not a rounded display. Residents working fields/buildings
   count; outside garrisons, Europe and passengers do not.
2. Progress stays with the colony, not migrants. Example: colonies of 2 and 8
   residents with L=200 and 400 have 50% and 25%, national 30%. Move one resident
   from the first to the second: L is unchanged, local values become 100% and
   22% displayed, national remains 30%. Population loss can discard excess L at
   the cap; it cannot export owls. Occupation preserves L but Crown-produced
   owls subtract from it down to zero, strengthening Tories; liberation resumes
   additions. User decision (2026-10-17): capture by another European colonial
   nation preserves L but transfers the colony's national support contribution
   to the new nation and applies that nation's Bolivar bonus. Crown occupation
   retains the last colonial affiliation and uses that nation's Bolivar bonus,
   not the Crown's. For example, after France captures an English colony, its
   liberty counts toward France; subsequent Crown occupation retains the French
   affiliation. This is agreed behavior for [R-0100](requirements/done/R-0100.md),
   not verified runtime behavior.
3. At production start snapshot the exact support. Each staffed productive job
   gets +1 at at least 50%, +2 at 100%, otherwise zero. Tory count is
   `N − floor(N × rebel fraction)`; at [difficulty and national effects](#difficulty-and-national-effects)'s critical count apply −1 per job.
   Combine these additions once, clamp output to zero, then apply the production
   order in [economy, production and education](#economy-production-and-education). No extra −2 penalty is inferred. Unattended outputs, breeding
   and resource creation with zero base yield get no political job bonus.
   Example: Conquistador, N=10 and 20% support gives 8 Tories and −1; 50%
   support gives 5 Tories and +1. Newly produced owls affect the next production
   snapshot, preventing a same-turn bonus loop.
4. Congress independently accumulates every produced owl after the first
   colony, without subtracting from local support or applying local caps. The
   next founder costs `ceil(100 × (joined founders + 1) × k)`. Carry surplus
   forward; join at most one per national update. Offer one uniformly selected
   unjoined father per nonempty manual category (up to five), frozen until a
   choice is made; no yearly refresh. Only the chosen candidate earns progress;
   unspent owls wait while selection is pending. On joining, offer a new set.
   Example at k=1: 120 owls recruits the first founder for 100, retains 20
   toward the next 200. Recruit John Paul Jones first in the implementation
   acceptance journey: one free frigate proves a real, exactly-once effect.
5. Independence requires exact national support ≥50% and at least one owned
   coastal colony, without a calendar deadline (amended 2026-11-16). On declaration, a colony
   with support s≥50% upgrades `floor(V × s/100)` eligible veteran soldiers/
   dragoons on its tile to Continental equivalents, stable unit-ID order; below
   50% upgrades none. V includes those garrison roles, not unarmed workers or
   a unit assigned to another colony. V=5 yields 3 at 60%, 4 at 90%, 5 at 100%.
   This is once per declaration; it does not create equipment or people.

### Revolution and intervention

1. Per Crown, initial REF is `4+d` regular infantry, `2+d` cavalry, 2 artillery
   and 2 war galleys. Before declaration, each `ceil(500/k)` cumulative owls
   produced by its colonial nation adds one ground unit, cycling infantry,
   cavalry, artillery. Add a war galley whenever total ground units exceed
   six times the number of REF ships. No post-declaration growth. Persist the
   roster, growth remainder and shipped/reserve/destroyed state; destruction
   never recreates a unit. Use the manual's unit strengths and cargo capacities.
2. Maintain a rebellion colony set: colonies owned at declaration plus colonies
   acquired/founded by the rebel during the war. Track membership through capture;
   remove a destroyed colony. At each completed gameplay action/update, loss
   precedes victory: lose with no surviving colonies, all surviving colonies
   Crown-held, all surviving coastal colonies Crown-held (or none left), or
   Crown-held residents ≥90% of all current residents in this set. Count current
   internal residents on both sides, not a frozen declaration population or
   outside troops. A zero population denominator is a loss. Thus 90 of 100
   residents occupied loses; 89 does not on this condition alone.
3. Victory needs every surviving colony in the set under rebel control and
   **at most two REF ground units** alive in total, counting Europe, sea cargo
   and land. Ships alone do not count as troops. Evaluate only after declaration
   and once; at three surviving ground units there is no victory. These explicit
   set/denominator choices remain balance policy, not a historical formula.
4. On the first rebel update after declaration announce a fixed intervention
   target `ceil(500 × k)` owls; count new owls from that update onward. Deliver
   once: 2 war galleys, 4 Continental infantry and 2 Continental cavalry, at the
   lowest-ID owned reachable coastal colony. If temporarily obstructed, keep
   the delivery pending; no duplicate units or forced displacement. With no
   coastal colony, evaluate loss first. Grant the manual's +50% bombardment
   only against Tory/Crown-held colonies.
5. Every tenth rebel update, a contacted European nation at peace may offer
   2 veteran soldiers for `ceil(1000 × k)` gold; choose the lowest-ID eligible
   nation, otherwise skip that interval. Offer expires at end of the rebel turn.
   Accept atomically only with funds and a valid owned delivery port, decline
   costs nothing. Use the same pending-delivery rule as intervention.
6. At declaration home Europe closes. Ships already sailing there reverse
   using [exploration, work and transport](#exploration-work-and-transport); ships/people/goods still in the home port become inaccessible
   Crown-seized assets and count neither as rebel resources nor destroyed REF.
   Warn before confirmation. Custom-house and de Witt trade use [economy, production and education](#economy-production-and-education)/[native and european relations](#native-and-european-relations).

7. Accepted on 2026-10-18: a defeated Continental infantry/cavalry or royal
   regular infantry/cavalry unit is destroyed, including its equipment. It
   neither downgrades nor survives as a colonist, and leaves no separately
   recoverable equipment. Apply this through the shared battle outcome and
   retain destroyed REF identity for the separate roster/victory accounting.
   This decision does not alter ordinary colonial veteran loss progression.

### Founder details

Ordination decision (2026-10-19): ordination is free and does not consume movement. Colonists, including indentured servants and petty criminals, may be ordained on the European pier or outside an owned colony with a church or cathedral. Assigned workers must first leave their job. Identity, specialty and equipment are preserved. Explicit specialty-clearing remains a separate player action.

1. Keep all 25 named effects in the catalogue. Fill omissions only: Cortes
   guarantees treasure and doubles [native and european relations](#native-and-european-relations)'s base treasure amount. Bolivar gives
   a persistent **+20 percentage points**, including future colonies, capped
   at 100%; he does not create spendable Congress owls. La Salle grants a
   stockade to existing and future owned colonies at population ≥3, once per
   eligible colony; never replaces a fort/fortress with a lesser building.
2. Washington makes each eligible military victory promote one step with
   certainty: criminal → servant → free → veteran; an existing expert gains
   veteran military status without losing its civilian specialty. Ordinary
   promotion uses [combat and naval outcomes](#combat-and-naval-outcomes). Defeat does not promote, veterans do not gain another
   stage, and Continental mustering remains [support, production and congress](#support-production-and-congress). Equipment and training are
   distinct; disarming never erases veteran status.
3. Magellan gives +1 map movement to all owned ship types and halves the sampled
   **west-edge departure to Europe** duration, rounding up to a minimum of 1.
   East-edge and Europe-to-map duration are unchanged; this is an edge rule,
   not a claim that travel to Europe is westbound. An existing voyage keeps
   its departure-time duration. A west-edge 3-turn voyage becomes 2.
4. Franklin halves the [native and european relations](#native-and-european-relations) peace price, rounded up, prevents Crown-forced war,
   and prompts each contacted wartime rival to offer that priced peace at the
   next update. Pocahontas sets positive tribal anger and local alarm to zero
   on joining, then halves positive **local** alarm generation only. France
   and Pocahontas multiply: +10 becomes +2.5. Brebeuf makes existing and future
   missionaries use expert values without doubling an already expert bonus.
5. Sepulveda doubles [native and european relations](#native-and-european-relations) conversion probability, capped at 100%. Brewster
   replaces any criminals/servants still in the candidate pool once on joining
   and excludes them from future draws; existing people remain. He enables
   choosing from the three for religious immigration. Jones's free frigate
   arrives at the home port before rebellion, otherwise uses [revolution and intervention](#revolution-and-intervention)'s port
   delivery rule. Revere arms one eligible worker with 50 stored weapons only
   if no armed defender exists; choose the strongest resulting defender then
   unit ID, and do not create free equipment. User decision (2026-10-17;
   [R-0096](requirements/done/R-0096.md)): after victory the emergency defender
   keeps its weapons and joins the outside garrison on the colony tile,
   vacating its job. If it is the last resident, it instead stays inside
   with its weapons so victory cannot remove the colony. This compulsory
   combat outcome is distinct from a voluntary worker exit: the fortified-colony
   minimum does not add another exception to the agreed last-resident rule.
   Voluntary exit restrictions remain unchanged. This placement is agreed
   behavior awaiting implementation and acceptance.
6. Jefferson, Paine, Penn and Hudson use [economy, production and education](#economy-production-and-education)'s common production order, with
   the catalogue's stated effect scope. Newspaper replaces the press modifier.
   Fugger clears existing arrears/boycotts once, not future protests. Minuit
   waives future land payments without refunding earlier purchases; peaceful
   use of that land no longer causes unpaid-land alarm. De Soto sets every
   unit's sight to at least two and removes negative lost-city outcomes by
   turning them into neutral discoveries. Existing explicit convert emancipation
   and one-time colony revelation stay as stated in FATHER-018/021. Completed
   buildings survive capture; new owner membership governs future projects, not
   retroactive demolition. Revalidate an unfinished founder-gated head before
   spending resources; missing membership pauses it without losing hammers.

### End dates and scoring

1. **Amended 2026-11-16:** free play has no calendar deadlines. The former
   1600/1800/1850 restrictions and pre-1800 declaration requirement are removed.
   Players select independence, a complete Congress, domination, or any combination;
   completing any enabled objective wins. Opponents share those objectives.
   Losing the last colony eliminates an established nation at any date, while an
   expedition which never owned a colony is not eliminated. See the authoritative
   [free-play objectives](free-play-maps.md#cile-a-konec-volne-hry).

2. Independence order means **successful independence**, ordered by completion
   event sequence; stable national turn order breaks any same-round tie. Bonuses
   are +100%, +50%, +25%, +0% for first through fourth. Declaration alone awards
   none. Early-declaration points are `max(0, 1780 − declaration year)`, awarded
   only on successful independence: 1779/1780/1781 give 1/0/0.
3. Preserve SCORE-001–005 and SCORE-007. A native convert contributes 2 population
   points; count each owned living person once across colonies, map, cargo and
   accessible Europe. Let B be population + fathers + floor(gold/1000) + displayed
   national support − destroyed native settlements × (d+1) + owls produced
   after intervention. Result is `floor((max(0,B) × (1+order bonus) + early points)
   × difficulty factor)`, with factors 0.5/0.75/1/1.25/1.5. Example: B=100,
   second independence, declaration 1770, Conquistador yields 160. Without
   successful independence both bonuses are zero.
4. Keep the top ten results, higher score first, then earlier completion record;
   one entry per game-result identity. Show the result breakdown even if it
   misses the list. Retire records a result, Exit does not; canceled choices do
   neither. Later unscored play cannot replace the stored result.
5. The `scoredPlay` calendar flag distinguishes free play from authored missions.
   Missions retain their own deadlines. Free-play results freeze on victory,
   defeat or confirmed retirement; winning players may continue without scoring.
   Frozen results include enabled/completed objectives, the winner and completion
   turn. The 2026-10-23 deadline implementation is historical; its original
   evidence remains in [R-0193](requirements/done/R-0193.md).

### Recovery and presentation

1. Keep existing manual file-based save/load; do not introduce
   an eight-slot limit. Recovery choices appear **Latest position**, **Latest
   turn**, **Previous decade**, each with date/time. Latest position retains
   R-0018's menu recovery; Latest turn is the safe human-turn-start checkpoint
   after automatic updates, before human actions. Previous decade is the same
   safe checkpoint when the displayed year first crosses a multiple of ten
   (1500, 1510, …); seasons must not rewrite it four times. The initial 1490
   start is not a previous-decade checkpoint. Keep one file per checkpoint,
   atomically replacing only its own prior valid file. Autosave off suppresses
   the turn/decade writes; retain the separately agreed menu recovery behavior.
   The persisted setting defaults to on. Inspection/cancel never writes a slot;
   retain its prior valid snapshot even after starting another game and show its
   actual game date and file modification time. A failed menu-exit write reports
   failure and keeps the current game playable for retry (R-0068 refinement,
   2026-10-16).
2. Use existing map/colony/Europe/report navigation and shared controls. Advisors
   use labeled tables, numerical values and text alongside color. Support under
   50% is labeled Tory majority, exactly 50% Balanced, above 50% Rebel majority;
   the bonus activates at 50% despite the neutral label. Preserve every information
   field in UC-114 and its disclosure restrictions; visual rearrangement cannot
   remove a rule-relevant field.
3. Default automatic turn summary on. Europe arrival adds a report action;
   opening Europe automatically is an optional preference, default off. Queue
   notices until the human turn; never interrupt an attack/equipment confirmation.
   Critical rejection, famine, lost colony and endgame outcomes remain visible
   even with routine summaries off. A report offers Open location and Close,
   without spending moves or changing state. User decision (2026-10-17;
   [R-0086](requirements/done/R-0086.md)): report a project waiting for tools once
   every owner turn while its hammers are complete and its tools are short.
   Identify the colony, project and current shortage each time. Opening or
   dismissing reports and Continue do not generate another report for that
   same update; stop reminders when the project no longer waits for tools.
4. Combat confirmation displays the actual participants, strengths, modifiers
   and win chance when the resolver consumes them, with Confirm and Cancel.
   R-0093 and R-0094 must ship together for that strength-based preview; do not
   present calculated odds while actual battles still use the old fixed chance.
   Retain existing shortcuts, show them on commands, keep keyboard focus visible
   and Escape as cancel/back where applicable. No exact DOS layout is required.

### Combat and naval outcomes

1. Use aid-card base strengths, already including veteran strength (do not add
   it twice). Add applicable percentage modifiers on each side, multiply base
   once, and keep exact fractional strength. Terrain and fortification combine;
   use only the highest colony fortification. Respect the manual's native and
   revolutionary ambush exceptions. The manual's PDF p. 37 and terrain card
   PDF p. 135 specify that ordinary forest/hill/mountain defender terrain
   bonuses apply against Europeans only; natives receive that terrain bonus
   when attacking or defending in suitable terrain, and colonial units receive
   the analogous bonus against the King's regular army during independence war
   outside a colony. Use the terrain card's defense entries: forest normally
   +50% (swamp +75%), hills +100%, mountains +150%. Bare marsh/swamp and
   other terrain grant no native or rebel ambush; any applicable ordinary
   defense rule remains separate. This is the accepted
   source rule, not a newly selected numeric policy. Floor total multiplier at 0.1 for positive
   base strength; base zero stays zero. Example: ordinary attacking soldier
   2 × 1.5 = 3; ordinary defending soldier in forest and fortified is
   2 × (1+0.5+0.5) = 4. Show rounding only in the display.
2. With A,D effective strengths, attacker wins iff uniform draw `u` in [0,1)
   is `< A/(A+D)`. 3 vs 4 means 3/7; equal strengths mean 1/2. Positive A vs
   zero D wins; zero A cannot initiate; reject both-zero combat. Select the
   legal defender with highest effective defense, then stable unit ID. Both
   participants lose remaining movement as already agreed in R-0028, restored
   only on their next ordinary owner turn.
3. Ordinary eligible soldier/dragoon victory has 25% chance of one [founder details](#founder-details)
   promotion step, no promotion on defeat. A defeated dragoon loses 50 horses
   and becomes a soldier; a defeated soldier loses 50 weapons and becomes an
   unarmed survivor. Equipment is lost, not awarded to the victor. A defeated
   unarmed field worker is captured by a European opponent; colony residents
   change allegiance on capture, keeping jobs/identity, and the armed capturer
   stays outside as already agreed. Against natives, an unarmed loser dies.
4. Full artillery loses into damaged 5/3 artillery; already damaged artillery
   loses into destruction. Apply −75% outside a fortified colony and +75%
   when defending a fortified colony against native raids. Retain the card's
   full 7/5 strengths. Civilian defense is 1; Revere uses [founder details](#founder-details). Ordinary capture
   does not delete unrelated passengers, residents or full warehouses.
   Under the continuing run's delegated balance decisions (2026-10-16), use
   200 hammers and 100 tools to build artillery and one movement point per
   owner turn, unchanged by damage. These are provisional project values,
   not values verified in the manual. An artillery piece takes one ship hold,
   cannot work or carry cargo, and has no automatic damage repair. The outdoor
   penalty uses each participant's current tile and its own colony's
   stockade/fort/fortress; a personal fortify order is not colony protection.
   Native-raid bonus acceptance waits for an actual native combat role.
5. Naval combat uses the same probability calculation, then a separate draw:
   a defeated ship sinks with probability 50%, otherwise is damaged. Sinking
   destroys passengers and unplundered goods; damage preserves people. The
   victor can take goods up to its real free capacity in descending European
   sale-value order (ties goods ID, then hold); transfer whole fitting units,
   no passenger capture and no overflow duplication. Damaged-ship leftovers
   stay aboard. Merchant cargo alone gives no additional guessed combat penalty.
6. Damaged ships cannot move, fight or trade. Send them to the nearest reachable
   owned drydock/shipyard by sea distance, ties colony ID; otherwise home Europe
   if open. The off-map repair transfer takes 1 owner update, then repair takes
   3 at a drydock or 2 at shipyard/Europe, free. Cargo stays aboard and inaccessible
   until completion. Revalidate a lost destination before arrival; choose another
   by the same rule. With none available the damaged ship sinks and reports its
   losses. Existing captured-port ships retain their earlier escape/capture rule;
   this procedure applies only to ships damaged in battle.
   Continuation detail selected under the authorized run (2026-10-17): check
   destination eligibility before each transfer/repair progress step. Reroute
   from the original damage location; a changed destination starts a fresh
   one-update transfer and its full repair interval. Arrival does not also
   spend the first repair update. An upgrade at an otherwise eligible current
   destination does not shorten its already-started repair interval.
7. An armed hostile patrol adjacent to a moved ship checks once per mover step,
   using the strongest patrol then ID: 50% undetected, 25% loses one remaining
   move, 25% loses all. No automatic battle. A hostile coastal fort/fortress fires
   once per ship per owner round when it enters adjacent sea: strength 4/6 plus
   2 per full artillery or 1 per damaged artillery on the colony tile. Use
   A/(A+D) against ship defense; a hit damages and sends it for repair, a miss
   does nothing. Stockades do not fire. Save/load does not repeat a shot.
8. Sea Raiders may attack non-allied foreign ships without changing peace to war;
   either side may attack a non-allied foreign sea raider on the same diplomatic exception.
   Alliance and post-termination attack restrictions still apply.
   This is no immunity to ordinary combat. Retain observed owner information,
   but do not reveal an otherwise unknown national identity through the attack.
   Confirmation states that this sea raider action does not declare war; normal
   frigate-versus-ordinary-ship attacks retain treaty-breaking confirmation.

### Native and European relations

Native redesign agreed on **2026-11-20**. The following rules supersede the
older NAT catalogue and archived requirements where those describe tribal
anger, settlement alarm, native trade, teaching, chief visits, permanent
missions, tribute, mission contests or paid incitement. Implemented behavior
and local acceptance are recorded in the [test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510).

Implementation defaults awaiting the follow-up answers: converts remain permanently,
including unemployment and a lost friendship; disturbing a burial ground costs
3 favour; Peter Minuit, Pocahontas and Juan de Sepulveda are excluded from new
founder offers because their sole old effects no longer exist. These defaults
are not additional confirmed decisions or verified acceptance results.

1. Each native nation has one integer favour, from 1 through 10, toward each
   participating colonial nation. Initial favour is 5. There is no separate
   settlement alarm, passive decay, population pressure or armed-unit pressure.
   Settlements of the same nation share these relationships.
2. Favour 1–3 is hostile. A unique highest favour of at least 8 establishes
   friendship; a tie establishes no friendship. Each native nation has at most
   one friend. Other relationships are neutral unless military assistance
   makes the colonial nation an enemy of the native nation's friend.
3. An eligible missionary visits an adjacent known native settlement. The
   confirmation shows the national favour changes. Confirmation consumes the
   missionary and changes favour once: +1 toward its owner and −1 toward every
   other participating colonial nation; effective experts use 2 instead of 1.
   Clamp each result to 1–10. Cancellation and stale confirmation change
   nothing. A missionary may visit hostile nations and nations allied with a
   rival. No permanent mission or competing resident missionary remains.
4. Friendship is recomputed immediately after an influence change. Attacking a
   native unit or settlement subtracts 3 favour toward the attacker, once per
   initiated attack, regardless of result. Destruction adds no second penalty.
5. Each native nation supplies one convert during each forty consecutive
   native turns of friendship. Draw its arrival turn once per forty-turn
   period, persist that draw and progress, and reset the period when friendship
   ends or changes owner. Deliver to an owned colony reachable by land; without
   a valid destination, that arrival is skipped rather than banked. Loading or
   viewing information never draws again or advances the period.
6. Native military assistance targets the friend's wartime enemies within
   seven squares (Chebyshev distance) of a settlement of that native nation.
   Ordinary legal movement, visibility, movement costs and combat still apply;
   this is not an instant ranged attack. Hostile native nations can likewise
   attack hostile colonial units in that area. Native units never attack
   missionaries, including missionaries of an enemy.
7. Land ownership and the native claim are separate. A land square can belong
   to one colonial player, to its native claimant, or to nobody. A colonial
   title retains the native nation that originally claimed it. Merely querying
   ownership never changes the world or reveals undiscovered information.
8. Friendly native land can be acquired without payment. Neutral native land
   must be purchased before founding, working or improving it. Hostile nations
   neither sell land nor allow new use. Purchased land remains the player's
   permanently, including after hostility; do not charge again or confiscate it.
   Retain the existing purchase price and claim-radius rules.
9. When friendship ends, free native land remains colonial only while occupied
   by that player's unit. A colony center and a working colonist count as
   occupation. Return an unoccupied square to the native claimant immediately,
   and continue checking after later departures. Paid land is exempt. Native
   land restrictions do not prevent a missionary's diplomatic visit.
10. Remove native trade, haggling, gifts of trade cargo, native teaching, chief
    encounters, tribute, paid incitement and contests over resident missions.
    Rivalry is expressed through missionary influence and the friendship rule.
    Keep ordinary military attacks and conquest as separate explicit actions.
11. The map details and native advisor show the nation, favour and current
    friend. The map also distinguishes land owner from native claim. Do not
    present retired trade, teaching or alarm information as active gameplay.

European diplomacy retains its separate rules:

8. European contact requires a visible adjacent foreign unit or colony; use
   soldiers, dragoons or scouts for tribute, any colonist for peace/alliance.
   AI accepts peace for `ceil(200 × max(1, rival military strength / max(1, own
   military strength)))` gold, Franklin halves it. Strength is the sum of base
   military strengths of living armed land units, excluding ships/civilians.
   Tribute once per pair per 10 turns pays min(200, rival gold) only if demander's
   strength is at least twice the rival's; otherwise refusal without war.
   No repeated charge on cancel/rejection. Neutral basic relation reports remain
   visible before contact, as already agreed.
9. Alliance requires peace, contact and no tribute/attack between the pair in
   the last 10 turns; AI accepts for 200 gold. It forbids attacks, grants reciprocal
   passage (no colony ownership/workforce access), and obliges both to enter war
   against an aggressor attacking either; no free units, cargo or map disclosure.
   Explicit termination yields peace, with a 5-turn wait before declaring war.
   Crown-forced wars occur only through the separate event, suppressed by Franklin;
   they end conflicting alliances before applying war. User decision (2026-10-17;
   [R-0089](requirements/done/R-0089.md)): once every 20 complete rounds, select
   one random non-warring European colonial pair whose members are both before
   independence and both without Franklin. Skip the event if no pair qualifies.
   Count rounds, not each nation's turn; save/Continue must not repeat the event.
   User decision (2026-10-18): units already sharing a tile retain their positions
   when an alliance ends, including Crown-forced war or mutual-defense changes.
   They may depart; no new shared entry is permitted without an alliance.
   Combat uses ordinary adjacent tiles after separation, never a same-tile attack.
   Save/Continue preserves lawful existing overlap without relocation, deletion,
   ownership changes or renewed passage privileges. This is agreed behavior,
   pending implementation and acceptance in R-0089.
   Player attacks retain the
   existing explicit treaty-breaking confirmation and model validation.

### Rival colony workforce

1. User decision (2026-10-17; [R-0090](requirements/done/R-0090.md)): after founding,
   the rival prioritizes food sufficient to sustain its colony, then assigns
   spare workers to legal lumber jobs. Use only its known world and the same
   job, ownership and shared-square rules as a human. If food cannot be
   sustained, use the best available legal food jobs and finish the turn
   without creating supplies; no famine immunity or optimal strategy is promised.
2. The reference acceptance horizon is ten turns after founding: in a suitable
   deterministic scenario the colony survives and produces real food and lumber.
   Save/Continue preserves actual workers and stocks. This is an agreed AI
   policy and acceptance target, not a verified result. Trade and second-colony
   expansion retain their separate decisions in [R-0091](requirements/done/R-0091.md)
   and [R-0092](requirements/done/R-0092.md).

### Rival trade and supplies

1. Accepted by the user on 2026-10-19 for R-0091: retain 50 lumber in the
   colony and depart only with at least 50 exportable lumber. Load no more
   than actual surplus and legal hold capacity; sell through ordinary taxed
   European trade. Buy tools toward a colony target of 50 while retaining
   200 gold, counting tools already in transit. Return without invented
   supplies if none is affordable.
2. Revalidate colony/carrier ownership, trade permission, stock and capacity
   before each operation. A blocked route or transfer ends the finite turn
   and retries next owner turn; destroyed or captured objectives are retired.
   Save/Continue preserves the objective and actual cargo without replaying
   sales. This is agreed AI policy, not verified implementation.

### Generated-world wizard — 2026-11-09

1. [R-0437](requirements/done/R-0437.md) supersedes the first-version setup controls for interactive new worlds: four sizes (width × height) 90 × 60, 120 × 80, 150 × 100 and 180 × 120; one landmass, big islands or archipelago; editable random text seed of 1–64 Unicode code points. Climate is temperate and land share is 40%. Existing river and resource rules remain in force.
2. World choices precede player difficulty, nation and independent player name. Back retains drafts; cancel creates nothing. The saved seed, world settings and generator version identify the reproducible geography; player name and difficulty do not change it. Fixed scenarios remain separately selectable.
3. Native settlement density scales with suitable land, subject to existing spacing, valid terrain and founding-access checks. Exact generation algorithms remain implementation choices. The preceding numeric reference profile remains available to direct model callers; its historical acceptance does not verify the new wizard.

### Generated-world first version

1. On 2026-10-19 the user approved preparing R-0065 with the reference map's
   fixed dimensions, cold/temperate/warm climate, low/medium/high land share,
   and an explicit reproducible seed. Terrain, river and resource frequencies
   now follow the [accepted distribution bounds](#r-0065-refinement). Native population
   depends on the existing native identity/home requirements. The original controls decision did not establish numerical distributions;
   the linked 2026-10-20 refinement does. Neither establishes completed generation.

### Economy, production and education

Authored resource-overlay placement decision (2026-10-19): all land resource kinds may occur on any land terrain; fishery is valid only on ocean or lake, not the high-seas transit lane. Generated natural distribution remains R-0065. Food and fish use the existing GRAIN commodity; no separate fish inventory is introduced.

1. Aid-card cells remain authoritative, including zero/exceptional terrain cells
   and Newspaper population **4**, already accepted in R-0025. Use no smoothing
   or inferred positive yield on barren terrain. For missing resource quantities
   use 100 bonus units for pure silver and 200 for pure ore; mixed deposits have
   independent reserves of 200 silver and 200 ore under the [2026-10-20 decision](#r-0128-refinement). Only the matching bonus
   extracted consumes its own reserve, and the last extraction is capped by it. Resource
   discovery/loading never replenishes it. River squares instead use the [2026-10-26 river rule](#river-corridors);
   on non-river land, roads add +1 to positive ore/clay/lumber and
   mountain silver only with a silver deposit. Plow adds +1 to positive food/
   olives/wool/grapes on suitable cleared land. These are chosen additions,
   not replacements for explicit aid-card bonuses. Where no resource bonus is
   explicitly printed, use +2 to the named resource output: silver, ore, both
   for mixed minerals, clay for clay pit, lumber for prime timber, the named
   crop for prime crop, food for game/oasis/prime food, fish for fishery. Treat
   that overlay as part of the base before job modifiers; only an explicit
   resource overlay may introduce its named output on a zero-yield terrain.
2. Production order: base tile/building yield and flat terrain additions →
   profession modifier → [support, production and congress](#support-production-and-congress) per-job political addition → percentage modifiers
   added together, except explicitly doubling effects multiply the result →
   floor once → cap by real inputs. An expert doubles its job's ordinary output;
   servants/criminals have −1/−2 on indoor jobs (minimum zero), ordinary outdoor
   output; converts get +1 outdoors, −1 indoors, and cannot do manual-forbidden
   jobs. Experts on another job use ordinary output. Bonuses never manufacture
   goods from zero base yield. Print/Paine/Penn affect unattended eligible output
   too; Jefferson only staffed statesman output. Example: staffed owls 3,
   expert ×2, political +1, press +50%, Jefferson +50%, tax/Paine +20% gives
   floor(7×2.2)=15; newspaper replaces press, giving floor(7×2.7)=18.
3. Ordinary worker manufacturing pairs input→output are carpenter 3→3, lumber
   mill 6→6; smith house/shop/ironworks 3→3, 6→6, 6→9; luxury house/shop/factory
   3→3, 6→6, 6→9 for all four chains; armory/magazine/arsenal 3→3, 6→6, 3→6.
   Expert doubles the throughput budget, retaining the ratio. Given an output
   budget O, available input I and ratio r, actual output is
   `min(O, floor(I×r))`, consume `ceil(actual/r)`; no output means no input.
   A factory with 5 input and ordinary budget 9 yields 7, consumes 5. Apply
   input shortage once per building aggregate, not separately discarding each
   worker's fractions. Manufacture in dependency order, with stable building ID
   tie-break; each producer runs once. Keep the previously accepted
   smith-house expert baseline 6 ore→6 tools.
4. Unattended torches: initial colony/chapel 1, church 2, cathedral 3 total
   (replacement tiers, not cumulative). Staffed ordinary preacher adds 3 per
   person in a church and 6 in a cathedral; expert doubles those staffed
   values. Keep existing staffing limits; one ordinary preacher gives 5/9
   total before Penn, then floor(5×1.5)=7 or floor(9×1.5)=13. Town hall supplies 1 unattended
   owl plus 3 per ordinary statesman before modifiers. Large Stables remains
   an explicit nonmanual extension with the **same** breeding effect as Stables;
   no deletion or invented second historical bonus in this refinement.
5. Colony update: predict food using current residents; if production plus
   stock minus 2 per resident is negative, select one random internal resident
   as in R-0059, remove them, set opening food stock to zero and recompute all
   production/consumption from survivors; clamp resulting food at zero without
   a second death. The deceased contributes nothing to the committed update.
   Preview warns that the victim/result is variable; the final report identifies
   actual loss/stocks. Zero does not kill. Last-resident famine leaves an empty
   colony under the [deferred abandonment rule](#population-during-construction-and-empty-colonies-2026-11-21).
   Confirmed abandonment destroys its buildings/warehouse and leaves outside
   troops on the tile. Move
   seaworthy docked ships with their cargo to a legal adjacent water tile,
   ordered by coordinates; friendly ships may share it, enemy occupancy excludes
   it. If no legal water neighbor exists, destroy those ships/cargo with an
   explicit loss report. Clear work/route references. Repairing
   ships revalidate their destination under [combat and naval outcomes](#combat-and-naval-outcomes). No conquest escape rule applies.
6. After consumption, grow `floor(food/200)` new free colonists, spend 200 each
   and retain 0..199. Imported food waits until the next colony update and may
   temporarily exceed 199; confirmation shows this. Effective post-consumption
   stock 199/200/201 gives 0/1/1 births and 199/0/1 food; 399/400/401 gives
   1/2/2 and 199/0/1. Newborns do not produce/eat until next update. Then breed
   horses with at least 2 existing horses: min(2, floor(stock/2)) per update,
   doubled with stables, limited by remaining food (1 per new horse) and free
   horse capacity. Pay only for actual new horses. No breeding during famine. Forced famine/combat losses may take a fortified
   colony below three; voluntary removals still may not. Keep its fortification
   unless the colony itself is destroyed.
7. Nonfood storage stays 100/200/300. Player transfers keep Z01's explicit
   overflow confirmation; automatic production/export is computed before final
   capacity clamping, with discarded excess reported. Custom house exports
   only selected tradable goods above a retained 100 units, after consumption,
   production, construction and breeding. Boycotts block that commodity normally;
   during revolution export uses half the normal tax-net proceeds and bypasses
   the closed home port/boycott, with no duplicate rounding or hidden stock loss.
8. Retain R-0020: purchase `floor(gross×(100+tax)/100)`, sale
   `floor(gross×(100−tax)/100)`; fixed unit purchases are untaxed. Retain master
   blacksmith 2200. Other missing expert prices: schoolhouse-tier 1000, college
   2000, university 3000; exclude olive growers, grape growers and shepherds from European
   purchase and immigration, retaining the other native-teachable experts as
   eligible. This is the chosen formerly uncertain exclusion list. Existing
   positive ship/artillery base prices remain; missing bases caravel 1000,
   merchantman 2000, galleon 3000, sea raider 2000, frigate 5000, artillery 500;
   war galleys cannot be bought. A type's nth prior purchase adds `n×ceil(base/10)`
   to its next price, no shared demand group or arbitrary cap; reject arithmetic
   overflow before charging.
9. Maintain three candidates. Each replacement draws free colonist 60%, servant
   20%, criminal 10%, eligible expert 10% (uniform within the expert list in item 8 of [economy, production and education](#economy-production-and-education)).
   Brewster reallocates the excluded 30% to free colonists. Base passage cost
   `ceil((200+20p)×k)` for p prior paid passages, independent of unit type;
   after settling any pending earned immigration, price is
   `max(50, ceil(base passage × (1 − min(torches,target)/target)))`.
   Paid passage does not consume torch progress or increment earned-immigrant
   count. Cross target for e previously earned immigrants is
   `ceil((100+25e)×k)`, then England's [difficulty and national effects](#difficulty-and-national-effects) factor. At update, consume each
   reached threshold, carry surplus, select a random pool slot without Brewster
   or prompt with him; freeze pending choices and resume sequentially. At k=1,
   230 torches earns two immigrants (100+125), leaves 5 toward 150. Remove the
   old periodic grant when this mechanism is implemented. Under the agreed
   [national turn order](#national-turn-processing), settle stored national
   torches in the Europe-arrival phase before colony production. Credit each
   colony's actual new torch production once later in that preparation; a target
   reached by that production is settled in the next national arrival phase.
   Opening Europe or resuming a save never settles immigration.
10. Dynamic market starts at each commodity's existing quote and spread (missing
    tradable quotes use bid 2, ask 4). Signed pressure increases on sales,
    decreases on purchases: full quantity in own market and one quarter in
    each other European market, multiplied by the receiving market's Dutch
    factor. Each +100/−100 pressure lowers/raises bid by 1, retain remainder,
    bid bounded 1..20, ask=bid+initial spread. At the bound discard outward
    pressure so it cannot accumulate indefinitely. Per update move bid one
    step toward its initial value only if no trade affected that commodity
    since its last update. Settle each transaction at its confirmed quote,
    then update all affected markets; never reprice a half-completed trade.
11. Every `max(5,20−3d)` colonial updates after first colony, propose tax +2
    percentage points (cap 75), starting from zero. Pause that nation's actions
    at the demand until accept/protest; save preserves the pending choice.
    Protest chooses the largest sale-value tradable stock in an owned colony,
    tie goods/colony ID, destroys up to 100 units, and boycotts that commodity.
    With no such stock only acceptance is available. Protest adds 100 local
    liberty in that colony (subject to cap), no Congress credit. Arrears for
    that commodity are `max(100, 2×destroyed quantity×quoted bid at protest)`;
    a later price does not change them. Payment clears that commodity only,
    and insufficient gold leaves all state unchanged. Fugger clears all existing
    arrears once. No additional undisclosed sentiment multiplier.
12. Construction stores one colony hammer pool, not progress per queue item.
    Changing/removing/reordering the head retains the pool, including building
    ↔ unit changes. Complete at most one head per update; spend its hammer/tool
    costs, retain surplus, revalidate completion gates. Empty queue retains
    hammers. Rush quote = 2 gold per missing hammer plus the tax-inclusive current
    Europe ask quote for missing tools, consuming available tools first; buy
    missing tools directly for this project, not into a possibly full warehouse.
    Require access to home Europe for rush purchases; during rebellion disable
    rush. Keep population a start-only gate and the existing final tool check.
    Example: 30 hammers missing, 5 tools missing at ask 3/tax 10 costs
    60+floor(15×1.1)=76. Cancel/stale quotes do not debit anything.
13. Education takes 4/6/8 owner updates for schoolhouse/college/university skill
    tiers, 4 per criminal→servant→free step; preserve 1/2/3 teachers and explicit
    teacher eligibility. One teacher/student pair, a removed teacher pauses
    progress and replacement with the same skill resumes; changing skill resets
    progress, leaving the colony cancels it. A free colonist becomes expert after
    20 productive updates in the same job; changing jobs resets this experience,
    merely pausing retains it. School and work completion in one update produce
    one skill, school first. No learning from a zero-output job or UI inspection.

### Exploration, work and transport

**Completed pioneer work (agreed 2026-11-18):** when plowing, road building
or forest clearing successfully finishes at the start of an owner turn, the
worker receives its full current movement allowance, including applicable
speed bonuses, and can immediately move or receive another order. Work duration,
tool charges and terrain/lumber effects are unchanged. Ongoing work consumes
the turn's movement. Manual cancellation and stale/invalid work do not refund
movement. Completion notices therefore describe a worker that can act now.
Verification is recorded in [the functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21498).


1. Sight uses Chebyshev distance (all eight neighbors): ordinary land units 1,
   scouts/wayfarers 2, ships 2; De Soto sets a minimum of 2 for units.
   User decision (2026-10-17; [R-0070](requirements/done/R-0070.md)): an owned colony
   supplies present sight over its own tile and all eight neighboring tiles
   even when every resident is inside and no unit stands on the map. Colony
   sight belongs to its current owner; explored terrain remains remembered
   after that sight is lost. Reveal the initial expedition's surroundings.
   User decision (2026-11-06; [R-0424](requirements/done/R-0424.md)): a new free-play
   expedition also remembers its continuous legal sea arrival route from the
   eastern European departure area to its starting ship, so G can offer the
   return immediately. Reveal only this route as remembered terrain, without
   extending current sight or exposing foreign units or live colony information.
   Apply this during new-game creation, never by repairing a loaded save;
   automatic travel still requires explored terrain. Retain explored terrain; current
   foreign units are visible only within present sight, no hidden updates to
   remembered intelligence. Remember a discovered colony location and last-seen
   owner/date, labeled stale outside sight; do not retain actionable ghost units
   or refresh unseen ownership, buildings, cargo or population. This supersedes R-0019's temporary speed-derived
   radius for future R-0069/R-0070 work, not its verified historical behavior.
2. On departure draw weather w uniformly from {−1,0,+1}, persist it. Voyage
   duration = `clamp(2 + w + westward + edge − fast, 1, 4)`, westward=1 for
   Europe-to-map and 0 for map-to-Europe, edge=1 for west-edge departure
   to Europe else 0, fast=1 if base ship speed≥6 else 0 (exclude Magellan's
   movement increment). Apply Magellan afterward as [founder details](#founder-details). Example: caravel
   from east edge to Europe 1/2/3 turns equally, fast ship 1/1/2; west-edge
   caravel to Europe 2/3/4. Europe departures use edge=0 and westward=1,
   giving caravel 2/3/4; thus eastward travel is usually faster. New navigation/ship bonuses require an explicit
   decision; there is no hidden skill multiplier.
3. Persist voyage length D and position x from its source, advancing one per
   owner update. Reversing toward source takes x further updates; reversing
   again takes D−x. No new weather draw, cargo change or full-duration reset.
   D=4, after one update x=1 → reverse, 1 to source; reverse again before the
   next update → 3 to destination. At x=0 return to source without advancing
   the turn. Arrival at an occupied return tile waits offshore until legal;
   it neither attacks nor chooses another undisclosed tile.
4. Terrain costs follow the card. If cost exceeds full allowance, a unit with
   its **full** allowance may make that one legal step and finish at zero;
   otherwise insufficient points reject the step without movement. Full 1
   entering cost 3 succeeds once; remaining 1 of full 3 cannot pay cost 2.
   Connected roads or a connected river segment cost 1/3 move, in either
   direction; use exact thirds throughout execution, previews and routing.
   Soldiers, dragoons and artillery may issue fortify with positive movement,
   spending all remaining moves; its bonus begins next owner turn. Cancel
   removes the order/bonus without restoring spent movement.
5. Ordinary clear/plow/road work takes 4/4/2 owner updates; cultivator takes
   2/2/1. Starting requires at least 20 tools and positive moves, consumes the
   current movement, and first progress is the next owner update. Deduct 20
   tools only on completion. Explicit cancel discards incomplete progress,
   changes no terrain/tools and restores no spent movement. Completed effects
   remain; save/load keeps progress. Confirm an expected lumber result before
   starting, with cancel leaving the unit unchanged. User decisions on
   2026-10-17: at clearing completion, select the nearest **current** owned
   colony within two squares, tie by ID, even if the previewed colony was lost
   or changed owner. Store up to its current warehouse capacity and discard
   any excess; if no owned colony qualifies, discard all 20 lumber. Clear the
   forest and spend 20 tools normally in either case, without a second
   confirmation or pause. A capacity increase before completion can fit more
   lumber; it never restores discarded lumber afterward. Generate a discarded-
   lumber notification for the next turn and persist it across Continue without
   repeating disposal. This is accepted Akropia behavior, not verified
   original Colonization parity.
   User decision on 2026-10-17: roads may be built on every terrain except sea,
   including coastal colony tiles; sea tiles reject road work. The current
   `TerrainType.isSea` distinction marks water; the accepted 2026-10-18
   [lake rule](#terrain-reference-data-audit) includes lakes in the same
   no-road restriction as ordinary ocean.
6. Lost-city ordinary outcomes are empty 40%, gold 25%, recruit 15%, expedition
   lost 10%, burial site 10%. Seasoned scout: 30/35/25/5/5%. Gold is 200–500
   uniformly in whole gold; recruit is one free colonist on the explored tile;
   expedition lost removes only the explorer; burial site applies [native and european relations](#native-and-european-relations) anger
   to the nation of the nearest native settlement, uniformly choosing one settlement on a distance tie with persisted game randomness, none if absent. De Soto converts either bad
   outcome to empty. Consume the rumor once; save/load never rerolls it.
7. Quick load chooses highest current tax-net sale value per unit, excluding
   horses/tools/weapons, ties goods ID, fills compatible partial holds first,
   then empty holds in index order; no hidden future-price prediction. Jettison
   selects one hold and quantity with confirmation, never other holds/passengers.
   Disband requires an empty carrier; unload passengers/goods first. Cancel
   preserves everything. Explicit immigrant boarding priority precedes other eligible waiting passengers; select the rest by stable
   ID up to actual available holds and leaves the rest waiting. Sentry boarding
   uses R-0022 costs: same port/pier zero, adjacent land-to-ship one passenger
   move and no ship move, so an adjacent zero-move passenger cannot board.
   Visible foreign movement to an adjacent square wakes a sentry immediately,
   preserving current movement (including zero) and returning manual control.
8. Route edits apply at the next stop, while cancel/delete immediately returns
   assigned carriers to manual orders without changing their location or
   voyage progress. An inaccessible/lost stop pauses the carrier and reports
   the reason; do not spin or silently substitute a port. At a stop unload
   before loading, up to actual capacity and configured stock; full/empty
   transfers are explicit no-ops, failed market quotes do not consume resources.
   Persist current stop and pending edited route so Continue repeats no transfer.

### Refinement decisions — 2026-10-20

1. The user accepted the 38 numbered proposals in this chat, with explicit corrections for mixed reserves, burial ties, turn notifications, disband equipment and a 20-turn paid native target. These are agreed Akropia rules and provisional balance choices, not original-game parity claims or runtime evidence. The numbers below preserve that answer mapping.
2. This refinement does not change requirement readiness or start gameplay implementation. Technical implementation details explicitly delegated within the bounds remain in chapter 3; unresolved narrow choices remain in the owning requirement and [open-point index](requirements/open-points.md).

#### R-0065 refinement

1. Answer **1** — Generated geography: Use low/medium/high land shares of 25/40/55%, each with a tolerance of five percentage points, with most land in one to three large connected masses and remaining islands. Climate shifts cold/warm latitude bands; terrain forms coherent regions. Rivers start on flat land beside uplands and run without loops towards a dry coastal buffer; the main river has 8–16 tiles, shorter rivers have 3–7. As clarified on 2026-10-26 in [R-0301](requirements/done/R-0301.md), no generated river tile, including either endpoint, may be a hill/mountain or touch water in any of the eight directions. The coastal tile itself stays dry; existing saves and authored maps are not regenerated. Approximately 10% of suitable tiles receive a resource: minerals preferentially hills/mountains; timber/game/trapping forests; oasis desert; crops naturally productive terrain; fish coastal water or lakes. Exact terrain weights and generation algorithms are delegated implementation choices within these limits, checked with fixed seeds. Preserve already agreed dimensions, controls, seed reproducibility, legal arrival lanes and native-world dependencies.
2. Owner: [R-0065](requirements/done/R-0065.md); acceptance and unresolved follow-ups remain there.

#### R-0092 refinement

1. Answer **2** — Second-colony expansion: After releasing a founder, retain at least two residents (or the higher existing fortified-colony minimum), nonnegative food balance and food stock covering five turns of remaining residents’ consumption. Use a spare unarmed colonist, available legal transport and a known legal site. In a prepared reference scenario with site and transport available, establish the second colony within 20 owner turns; this is a test horizon, not a universal in-game deadline.
2. Owner: [R-0092](requirements/done/R-0092.md); acceptance and unresolved follow-ups remain there.

#### R-0128 refinement

1. Answer **3** — Independent mineral reserves: A pure silver deposit retains 100 bonus units and a pure ore deposit 200. A mixed deposit instead has two independent reserves: 200 silver and 200 ore. Extracting one resource never consumes the other: after all 200 silver bonus units are mined, all untouched 200 ore bonus units remain. Cap each actual bonus extraction by its own remaining reserve, retain baseline terrain production and persist both counts independently. No ore-first allocation of a shared reserve applies.
2. Owner: [R-0128](requirements/done/R-0128.md); acceptance and unresolved follow-ups remain there.

#### R-0129 refinement

1. Answer **4** — Burial-site distance ties: Find the nearest native settlement to the disturbed burial tile; if several settlements are equally near, choose one uniformly using the persisted game random state and apply the agreed anger to its nation. Select among settlements, not uniformly among nations. Record the one resolved choice so Continue or inspection cannot reroll it; with no native settlement apply no anger.
2. Owner: [R-0129](requirements/done/R-0129.md); acceptance and unresolved follow-ups remain there.

#### R-0130 refinement

1. Answer **5** — Interrupted go-to orders: Try another legal path to the same destination first. If none exists, pause the order, retain its destination and recheck on the next owner turn; allow explicit cancellation. A named destination that disappears or becomes hostile cancels the order. Report the pause/cancellation and its reason in persisted turn notifications, without restoring movement or advancing on load.
2. Owner: [R-0130](requirements/done/R-0130.md); acceptance and unresolved follow-ups remain there.

#### R-0131 refinement

1. Answer **6** — Disband equipment: On confirmed disbanding in an owned colony, return all actual equipment, including tools, horses and muskets, to that colony; outside an owned colony all equipment is lost. Confirmation shows exact quantities retained and lost. If warehouse capacity is exceeded, discard only the excess after explicit overflow confirmation; cancel changes nothing. Carrier cargo/passengers must still be unloaded first. Do not invent equipment.
2. Owner: [R-0131](requirements/done/R-0131.md); acceptance and unresolved follow-ups remain there.

#### R-0135 refinement

1. Answer **7** — Boarding priority: A player-explicitly prioritized willing immigrant boards before other eligible waiting passengers. Then use stable-ID order for the remaining eligible waiting groups together, retaining normal movement and hold limits; an opted-out immigrant does not board automatically.
2. Owner: [R-0135](requirements/done/R-0135.md); acceptance and unresolved follow-ups remain there.

#### R-0137 refinement

1. Answer **8** — Quick-transfer locations: Initially offer quick load/unload only between an owned colony and a ship or wagon. Europe continues to use explicit purchase/sale, and carrier-to-carrier transfers remain manual. Quick loading therefore never implicitly spends gold; retain the accepted tax-net ranking and partial-hold order.
2. Owner: [R-0137](requirements/done/R-0137.md); acceptance and unresolved follow-ups remain there.

#### R-0138 refinement

1. Answer **9** — Atlantic jettison: Permit confirmed jettison of a selected hold quantity during an Atlantic crossing as well as on map sea tiles. Change only cargo, never crossing duration, direction or other holds/passengers.
2. Owner: [R-0138](requirements/done/R-0138.md); acceptance and unresolved follow-ups remain there.

#### R-0139 refinement

1. Answer **10** — Unique route names: Route names must be unique within one player under normalized case-insensitive comparison after trimming surrounding Unicode whitespace; different players may reuse a name. Preserve internal spaces, accents and punctuation and the shared 64-Unicode-code-point limit. Stable route identity remains independent of the name.
2. Owner: [R-0139](requirements/done/R-0139.md); acceptance and unresolved follow-ups remain there.

#### R-0140 refinement

1. Answer **11** — Route goods priority: Unload before loading, and process each configured goods list in the player-visible top-to-bottom order. Allow the player to reorder entries and label this order as priority when hold space, warehouse capacity or money is insufficient.
2. Owner: [R-0140](requirements/done/R-0140.md); acceptance and unresolved follow-ups remain there.

#### R-0145 refinement

1. Answer **12** — Revolutionary custom-house accounting: Count actual quantities and net revenue from revolutionary custom-house exports in that nation/commodity trade totals, with an explicit revolutionary-custom-house source label. This accounting does not reopen home Europe or alter the agreed export calculation.
2. Owner: [R-0145](requirements/done/R-0145.md); acceptance and unresolved follow-ups remain there.

#### R-0146 refinement

1. Answer **13** — Town commons yield: Explicitly reuse the ordinary-worker baseline of the actual center terrain as the commons rule: food plus its highest positive nonfood raw-resource output, without profession bonuses. Select and persist that second commodity at founding from terrain baseline, using a fixed commodity order for ties; if no positive second output exists, produce none. Then apply the matching eligible resource effect, retaining the Prime Timber exception; a resource does not create an unrelated output. Derive and publish the complete commons table from the shared baseline instead of introducing an independent formula. Exact tie-order enumeration remains an implementation detail to document before readiness.
2. Owner: [R-0146](requirements/done/R-0146.md); acceptance and unresolved follow-ups remain there.
3. Implementation tie order, fixed before development on 2026-10-20: `OLIVES`, `GRAPES`, `WOOL`, `CLAY`, `LUMBER`, `ORE`, `SILVER`, following their existing raw-goods order. Choose the first highest positive terrain baseline. Forest presence is part of the actual center terrain; founding does not clear it. Persist the chosen commodity (or explicit none), rather than reselecting it on load or after terrain changes.
4. The derived table below is the ordinary unattended terrain baseline, before eligible overlays. It reuses `TerrainType` values, not an independent production matrix. Commons have no worker/profession bonuses; roads, plowing, rivers and worker political modifiers do not enter this terrain-baseline rule. Matching renewable overlays add their existing positive-output bonus, except Prime Timber adds nothing. Matching finite ore bonuses use the shared reserve cap and depletion, debited only on the committed owner update, never previews or loading.

| Center terrain | Open: food / second output | Forested: food / second output |
| --- | --- | --- |
| Grassland | 4 / grapes 3 | 3 / lumber 6 |
| Prairie | 4 / wool 3 | 3 / lumber 4 |
| Savannah | 4 / olives 3 | 3 / lumber 4 |
| Plains | 4 / wool 2 | 3 / lumber 6 |
| Marsh | 3 / grapes 3 | 2 / lumber 4 |
| Swamp | 3 / olives 3 | 2 / lumber 4 |
| Desert | 2 / ore 2 | 2 / clay 2 |
| Tundra | 3 / ore 2 | 2 / lumber 4 |
| Arctic | 0 / none | Not applicable |
| Hill | 2 / ore 4 | Not applicable |
| Mountain, ocean, high sea, lake | No legal colony center; founding rules unchanged | Not applicable |

5. Savannah's olives/wool tie selects olives, marsh's grapes/ore tie selects grapes, and forested desert's clay/lumber tie selects clay. An overlay cannot select a different commodity or create a zero-baseline output. The saved selection remains stable; yield uses the current center terrain's baseline for that selected commodity. These are refined rules, not runtime evidence.


#### R-0149 refinement

1. Answer **14** — Convert inactivity: Accumulate the convert’s unassigned turns across its lifetime up to the accepted eight-turn expiry. Assignment pauses the count but never resets it; a brief job cannot renew the deadline. Persist accumulated inactivity across Continue.
2. Owner: [R-0149](requirements/done/R-0149.md); acceptance and unresolved follow-ups remain there.

#### R-0150 refinement

1. Answer **15** — Settlement defense: Apply an additive settlement defense bonus to actual defenders: camp 0%, village 25%, city 50%, plus 25 percentage points for a capital. A capital city therefore gives 75%. This does not create nonexistent defenders; explain the settlement bonus separately in battle preview.
2. Owner: [R-0150](requirements/done/R-0150.md); acceptance and unresolved follow-ups remain there.

#### R-0152 refinement

1. Answer **16** — Overlapping homeland claims: Give each claimed tile one owning settlement: nearest settlement, then stable settlement ID. That owner receives purchase money and local effects. One purchase permanently satisfies that European player’s unpaid-use obligation on the tile, even if a later claim-owner change occurs; do not charge a hidden second claim.
2. Owner: [R-0152](requirements/done/R-0152.md); acceptance and unresolved follow-ups remain there.

#### R-0155 refinement

1. Answer **17** — Alarm rate legend: Show no exclamation mark for zero/decreasing alarm change, one for positive change up to 2 points per update, two for change above 2 through 5, and three above 5. Show a separate falling indication and the exact signed change in accessible text. This rate indication does not replace the agreed current-attitude thresholds.
2. Owner: [R-0155](requirements/done/R-0155.md); acceptance and unresolved follow-ups remain there.

#### R-0156 refinement

1. Answer **18** — Native ties and patrol: Among equally near reachable legal enemies, choose stable target ID. Without a target, return toward home and patrol reachable neighboring tiles in a fixed documented coordinate order, no farther than two tiles from home; without a legal step end the turn. Retain current hostility and knowledge restrictions. Paid targeting follows R-0166: for 20 native turns pursue the nearest known reachable target of the paid nation beyond the ordinary two-tile raid/home-patrol radius, using only known legal paths; without a reachable known paid target, use ordinary behavior.
2. Owner: [R-0156](requirements/done/R-0156.md); acceptance and unresolved follow-ups remain there.

#### R-0157 refinement

1. Answer **19** — Initial native teaching skill: At map creation prefer native-teachable skills matching locally productive resources and select uniformly among those candidates with the map seed. If no such candidate exists, choose uniformly from the complete accepted native-teachable list. Persist the selected skill; visits and reload never change it.
2. Owner: [R-0157](requirements/done/R-0157.md); acceptance and unresolved follow-ups remain there.

#### R-0159 refinement

1. Answer **20** — Native local production and expeditions: Compute local production potential from the center and eight neighboring tiles, using baseline yields and natural resource bonuses, without European professions, buildings or land improvements. Use the accepted supply/demand ranking. If fewer than three sale goods are naturally producible, show unavailable remaining slots rather than inventing stock. A trading expedition ends when that carrier physically leaves the settlement, not on closing a dialog or ending a turn; retain the village consecutive-good and muskets exception.
2. Owner: [R-0159](requirements/done/R-0159.md); acceptance and unresolved follow-ups remain there.

#### R-0161 refinement

1. Answer **21** — Haggling on native purchases: Allow one request for a 10% discount on the complete purchase quote: acceptance 50% at content and 25% at uneasy relations. Failure preserves the original offer. Round a positive final total upward to whole gold and persist the quote and draw so reopening cannot reroll. Keep ordinary admission, stock, capacity and gold checks.
2. Owner: [R-0161](requirements/done/R-0161.md); acceptance and unresolved follow-ups remain there.

#### R-0162 refinement

1. Answer **22** — Tribute force scope: Count the demander plus its own soldiers, dragoons and scouts on the eight adjacent settlement tiles, excluding passengers and allied or distant troops. Sum base combat strengths without offensive terrain bonuses. Compare with actual defenders inside the settlement including the agreed settlement defense bonus; retain cooldown, payment caps and provocation on either confirmed result.
2. Owner: [R-0162](requirements/done/R-0162.md); acceptance and unresolved follow-ups remain there.

#### R-0164 refinement

1. Answer **23** — Mission conversion interruptions: Pause the conversion clock during hostile updates and resume it when nonhostile. Three eligible updates, a hostile interruption and two eligible updates produce one fifth-update attempt. Do not reset progress or bank missed attempts; preserve the existing conversion probability and no-colony behavior.
2. Owner: [R-0164](requirements/done/R-0164.md); acceptance and unresolved follow-ups remain there.

#### R-0166 refinement

1. Answer **24** — Paid native target lifetime: A successful incitement target persists for 20 turns of that native nation, replacing the proposed ten-turn lifetime. Prefer legal known targets of the paid European power; if no eligible paid target exists, use ordinary hostile-target/patrol behavior. End the order when the target nation ceases to exist or relations fall below hostile; a new successful incitement replaces the old target. During those 20 native turns, pursue the nearest known reachable target of the paid nation beyond the ordinary two-tile raid/home-patrol radius, using only known legal paths. This grants no hidden-map knowledge; with no reachable known paid target, use ordinary behavior.
2. Owner: [R-0166](requirements/done/R-0166.md); acceptance and unresolved follow-ups remain there.

#### R-0167 refinement

1. Answer **25** — Foreign-colony barter: One barter transaction exchanges one incoming commodity for one outgoing commodity at player-chosen quantities. Value incoming goods at the host’s Europe bid and outgoing goods at its Europe ask, settling the difference in actual gold paid by the appropriate side without the visitor’s home tax. Show both goods and the gold balance before confirmation; validate both stocks, capacities and treasuries before changing either side.
2. Owner: [R-0167](requirements/done/R-0167.md); acceptance and unresolved follow-ups remain there.

#### R-0168 refinement

1. Answer **26** — Foreign comparison metrics: Military strength is the sum of base strengths of living armed land units; naval strength is the sum of base strengths of armed ships; trade strength is net European-sale revenue over the last ten turns of that nation. De Witt reveals these actual aggregates only for contacted powers, not unknown nations or unit locations. Preserve the already agreed basic neutral relations overview before contact.
2. Owner: [R-0168](requirements/done/R-0168.md); acceptance and unresolved follow-ups remain there.

#### R-0169 refinement

1. Answer **27** — Peacetime mercenary offers: Every tenth own turn before rebellion, if treasury is at least 5000 gold, make one offer draw with probability 25%. Offer two veteran soldiers for ceil(1000 × difficulty coefficient), from the lowest-ID contacted European at peace. The offer expires at turn end; the player chooses an owned delivery port, and blocked delivery follows the accepted pending intervention-delivery policy. Keep the already accepted rebel offers unchanged.
2. Owner: [R-0169](requirements/done/R-0169.md); acceptance and unresolved follow-ups remain there.

#### R-0170 refinement

1. Answer **28** — European land strategy: A known wartime enemy within two tiles of a colony gives defense priority. Move available armed defenders without removing a worker necessary for food. Leave at least one defender in each threatened colony before sending an offensive force; attack only at a computed win probability of at least 60%. Rank reachable known targets by distance, then higher win probability, then stable ID. This policy does not initiate war against peaceful rivals. Prepared reference scenarios require defense response within three turns and an offensive battle within ten, without inventing resources or targets.
2. Owner: [R-0170](requirements/done/R-0170.md); acceptance and unresolved follow-ups remain there.

#### R-0171 refinement

1. Answer **29** — European naval strategy: Prefer visible unarmed hostile carriers, then armed legal targets with at least 60% win probability; break equal priority by distance and then stable ID. Without a target patrol known sea within five tiles of an owned port without knowledge of hidden cargo or routes. A prepared scenario with reachable commerce must produce an encounter within ten turns. Retain the existing sea raider attack exception and alliance restrictions.
2. Owner: [R-0171](requirements/done/R-0171.md); acceptance and unresolved follow-ups remain there.

#### R-0172 refinement

1. Answer **30** — Multiple-colony scheduling: Priority is famine prevention, immediate defense, completion of ongoing transport, supplies, export, then expansion. Prepare at most one new colony concurrently, only when every existing colony has nonnegative food balance, five turns of food-consumption reserve and its agreed tool supply target met; retain R-0092 founder/population safeguards. Verify a 40-turn prepared multi-colony scenario with two colonies, one transport disruption/recovery and founding a third.
2. Owner: [R-0172](requirements/done/R-0172.md); acceptance and unresolved follow-ups remain there.

#### R-0173 refinement

1. Answer **31** — Native battlefield and defeat: Use the defender’s tile as the battlefield for both participants’ native ambush terrain calculation, retaining the accepted printed bonus values. A defeated native brave of any equipment variant is destroyed with its equipment, without a European-style downgrade or surviving colonist.
2. Owner: [R-0173](requirements/done/R-0173.md); acceptance and unresolved follow-ups remain there.

#### R-0174 refinement

1. Answer **32** — Native conquest dependents: Rehome surviving external braves to the nearest surviving settlement of the same nation, ties by stable ID; without one they remain living homeless braves and do not use a home patrol. End the mission and teaching; release the missionary and pupil without a completed skill to their nearest legal tile, using fixed coordinate ties, and report their death if no legal tile exists. Remove the destroyed settlement’s claim; another existing settlement may inherit an overlap, preserving previously purchased use rights.
2. Owner: [R-0174](requirements/done/R-0174.md); acceptance and unresolved follow-ups remain there.

#### R-0175 refinement

1. Answer **33** — Treasure redemption: Own-galleon delivery to home Europe pays the normal current tax but no transport fee. Royal pickup first deducts half the face value as transport charge, then applies normal tax to the remainder. Show the exact net proceeds for explicit confirmation in an owned coastal colony; collect on the next owner turn only if the train remains eligible. Declaration closes both redemption routes; existing trains remain movable but cannot be redeemed through an invented new buyer, and declaration warns of this consequence. Preserve the ordinary whole-transaction rounding convention and exactly-once removal/payment.
2. Owner: [R-0175](requirements/done/R-0175.md); acceptance and unresolved follow-ups remain there.

#### R-0176 refinement

1. Answer **34** — Sea Raider patrol eligibility: A sea raider may passively intercept foreign nonallied shipping even at peace when it could legally attack that ship; interception itself does not declare war. Other armed vessels intercept only declared wartime enemies, retaining the single strongest-patrol/ID rule.
2. Owner: [R-0176](requirements/done/R-0176.md); acceptance and unresolved follow-ups remain there.

#### R-0177 refinement

1. Answer **35** — Coastal-event order: After a legal ship step, eligible coastal forts fire in stable colony-ID order, each under its own once-per-ship/round limit. Stop remaining events as soon as a hit sends the ship to repairs. If the ship remains, resolve one patrol interception under the accepted strength/ID selection; do not duplicate either event on Continue.
2. Owner: [R-0177](requirements/done/R-0177.md); acceptance and unresolved follow-ups remain there.

#### R-0183 refinement

1. Answer **36** — Coronado reveal radius: Reveal each currently existing colony tile and all eight immediate neighbors once when Coronado joins. Remember terrain under normal fog rules; this is not permanent surveillance of foreign units or later colonies.
2. Owner: [R-0183](requirements/done/R-0183.md); acceptance and unresolved follow-ups remain there.

#### R-0186 refinement

1. Answer **37** — Crown dispatch policy: On each royal turn fill all available transport-capable war galleys from actual reserves, cycling infantry, cavalry, artillery within actual hold capacity. Target the nearest known rebel coastal colony with a legal landing, ties by stable ID and then coordinates. Recompute a blocked route at most once per turn; after three unsuccessful turns try another target, otherwise wait safely. A prepared clear-route scenario must demonstrate landing and attack within ten royal turns, without teleporting or duplicating reserves.
2. Owner: [R-0186](requirements/done/R-0186.md); acceptance and unresolved follow-ups remain there.

#### R-0196 refinement

1. Answer **38** — Post-intervention scoring start: Begin eligible post-intervention score bells when the help target is earned, not when delayed allied forces physically arrive. Do not count the bells consumed to reach that target again; a blocked port does not delay subsequent score accumulation.
2. Owner: [R-0196](requirements/done/R-0196.md); acceptance and unresolved follow-ups remain there.

### Review after playtesting

These are validation and tuning tasks, not missing rules or prerequisites for
implementation against the accepted policies. Record concrete observations before
changing a value; historical formula fidelity remains unproven.

| Topic | Evidence to gather | When to revisit |
| --- | --- | --- |
| Difficulty and politics | Waiting time and challenge across difficulty, immigration, support and founder curves. | First multi-nation economy/politics playthrough |
| Revolution and combat | Fairness of REF growth, intervention, naval losses and repair across five difficulties. | First complete rebellion and controlled naval journeys |
| Founders | Combined effects of Bolivar, production stacking and conversion. | Each effect's acceptance, then combined-founder play |
| Scoring | Rewards for early declarations and long post-intervention wars. | First complete scoring comparisons |
| Recovery and reports | Player understanding of recovery labels, 50% support wording and report defaults. | Actual observation of recovery/report journeys |
| Relations | Useful alternatives among alarm, diplomacy, teaching and trade choices. | First native and European diplomacy playthroughs |
| Economy and transport | Economic rates, food surpluses, stocks, voyage/work pacing, exploration rewards and the provisional equal Stables/Large Stables effect. Record any discrepancy with a specific card cell or reproducible example. | First integrated production/transport journeys |

If implementation exposes missing behavior, record the exact initial state and
unanswered outcome in the owning requirement. Incorporate its eventual answer
into the relevant rule topic and remove the question. Preserve manual deviations
as such; do not relabel historical `Differs` entries as `Matches` to conceal them.


## Implementation order

The [ten work areas](requirements/areas.md) added on 2026-10-13 map every
catalogue ID to one primary area. Select an area and settle its relevant
structure before refining small R requirements. Menu/navigation preparation
comes before assuming the current free-play entry is the final design.
The dependency order below remains a rules implementation guide, not a separate
execution queue. Classification does not update any implementation status.

For deliverable work packages, playable milestones, UX/art dependencies and
ready-to-refine task briefs, use the [implementation plan](implementation-plan.md).
This page remains the authoritative catalogue of manual comparisons and accepted game rules.

All listed rules remain in the requested release target. The order below reduces dependency rework; it is not a proposal to release with the remaining gaps.

| Order | Work package | Dependencies and completion evidence |
| --- | --- | --- |
| 1 | Establish the rules baseline and executable reference data. Use the accepted constants/interpretations for the first work packages; add nation/difficulty and profession/role state. | SETUP, UNIT, EDU, reference matrices. Parameterized tests should compare independent manual fixtures with runtime data, not values read back from the same constants. Round-trip new state through save/load. |
| 2 | Correct the core colony and transport loop: movement costs, terrain yields, equipment/tools, cargo, food, storage, production and build prerequisites. | MOVE, PION, CARGO, COL, PROD, BUILD. Begin with warehouse boundaries and full/partial cargo because these already have useful model tests; then verify interacting production inputs and turn order. |
| 3 | Implement professions, education, cross-based immigration, dynamic European markets and transport automation. | EDU, IMM, TRADE, ROUTE, TURN. A small colony must produce, export, import, recruit and educate with rule-correct accounting over multiple turns. |
| 4 | Replace the combat resolver and add the complete unit roles, fortification, damage/repair and capture behavior. | UNIT, COMBAT, production/equipment. Deterministic strength and eligibility tests precede stochastic outcomes; include civilian-only and fully staffed captured colonies. |
| 5 | Add native state, land rights, diplomacy, missions, native trade and rival economic behavior. | NAT, DIP, MAP, COMBAT, EDU. State transitions must affect movement/actions/AI, not just reports; include multi-nation save/load scenarios. |
| 6 | Connect political production, Congress and all 25 founders; implement taxation, boycotts and national modifiers. | GOV-001–007, FATHER, preceding subsystems. Test recruitment exactly once and each effect both before and after joining, including interacting modifiers. |
| 7 | Complete the revolution, intervention, victory/loss, final score and continuation behavior. | GOV-008–022, END, SCORE. A free-play game must reach all winning/losing conditions without relying on campaign-specific flags. |
| 8 | Validate integrated play and information/persistence across the full ruleset. | All rule IDs, SUPPORT. Run boundary and interaction tests plus seeded scenarios across nations/difficulties; cover reports, saved in-progress actions and deterministic replay of random outcomes where applicable. |

For each work package: link the affected rule IDs, implement and test it, record the verification command/result and assessed commit, then update only the rows supported by that evidence. Large missing systems should be divided into concrete implementation issues after their state and dependency design is agreed.

## Verification

The baseline was inspected at the commit above. Source, tests, scenario data, AI and persistence paths were considered together. This matters because many constants and building names exist without their behavior being connected.

### Production-code recheck

On 2026-10-02, all 227 entries from documentation commit [`70b6b017`](https://github.com/jajir/microcol/commit/70b6b017ed666c584eef81ea8d00706164bc078d) were rechecked against production model, AI, controller/event, scenario and persistence paths. The gameplay source is unchanged from the implementation baseline. The original implementation/gap cells already cited 76 distinct files under `src/main`, including 45 model files; no `Missing` entry relied on a UI-test reference. The recheck looked for executable behavior and its callers, including behavior without UI tests, rather than treating test inventory as feature inventory.

Examples of implemented functionality established directly from production source:

| Implemented behavior | Production execution evidence |
| --- | --- |
| Food consumption, births and famine | [Colony.startTurn/eatFoodAndOptionallyMakeNewColonist/produceNewColonist](../akropia-game/src/main/java/org/akropia/model/Colony.java) consumes food, handles surplus/shortage and creates colonists. |
| Construction completion and upgrades | [ColonyBuildingQueue.startTurn](../akropia-game/src/main/java/org/akropia/model/ColonyBuildingQueue.java) accumulates hammers, gates completion on tools, consumes tools and creates the project. |
| Partial-quantity European trading | [MarketBuyPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketBuyPanel.java) and [MarketSellPanel](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketSellPanel.java) submit selected amounts to actual [CargoSlot](../akropia-game/src/main/java/org/akropia/model/CargoSlot.java)/[Player](../akropia-game/src/main/java/org/akropia/model/Player.java) transactions. |
| Individual passenger landing | [AbstractUnit.disembarkToLocation](../akropia-game/src/main/java/org/akropia/model/AbstractUnit.java) validates and lands one passenger; the remaining CARGO-008 gap is choosing individuals through the map interaction, whose controller currently unloads all eligible passengers. |
| Equipment changes and persistence | [UnitFreeColonist](../akropia-game/src/main/java/org/akropia/model/unit/UnitFreeColonist.java) equips horses/muskets and saves that state; [UnitFactory](../akropia-game/src/main/java/org/akropia/model/unit/UnitFactory.java) restores it. |
| Declaration and royal invasion | [Player.declareIndependence](../akropia-game/src/main/java/org/akropia/model/Player.java) changes state and emits events; [KingRobotPlayer](../akropia-game/src/main/java/org/akropia/ai/KingRobotPlayer.java) creates and lands forces, pursues colonies and fights. Manual thresholds, force composition and victory rules still have documented differences. |
| Save/load and autosave | [PersistingService](../akropia-game/src/main/java/org/akropia/gui/dialog/PersistingService.java), [GameController](../akropia-game/src/main/java/org/akropia/gui/event/model/GameController.java) and [TurnStartedListener](../akropia-game/src/main/java/org/akropia/gui/util/TurnStartedListener.java) provide working player and turn-triggered persistence paths. |

The recheck made four status corrections: BUILD-002 and TRADE-002 now credit their narrowly stated implemented behavior as `Matches`; MOVE-009 and CARGO-016 are `Partial` because removal primitives exist while complete player commands remain absent. BUILD-019 separately records the missing construction notification, bringing the inventory to 228 entries. Other wording now explicitly credits order reset, selection cycling, wagon cargo transfers, indoor expertise, staffed religious production, colony founding, factory/custom-house construction and autosave.

This was a static source recheck, with no gameplay changes or new test run. The earlier observed test results below remain separate evidence. A `Matches` classification does not claim new runtime coverage, and a missing or unexecuted UI test does not establish missing functionality.

### Commands and observed results

Run from the repository root. The explicit test flags ensure the request is not mistaken for a test-skipping build.

```sh
mvn -B -pl akropia-game -am test \
  -DskipTests=false -Dmaven.test.skip=false
```

Observed on Maven 3.9.12 / Maven-selected OpenJDK 25.0.2: **590 tests, 0 assertion failures, 2 errors, 0 skipped; build failed**. Both errors were `ImageCacheTest` (`test_existingImage` and `test_two_getImage_returns_same_image_instance`) with `No toolkit found`. The other 588 tests passed. This is not a green full-module run and does not exercise the separate TestFX module.

A clean build with the project's Java 11 target and only the model package was then run:

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@11/libexec/openjdk.jdk/Contents/Home \
  mvn -B -pl akropia-game -am clean test \
  -Dmaven.test.skip=false -DskipTests=false \
  '-Dtest=%regex[org/akropia/model/.*Test.class]' \
  -Dsurefire.failIfNoSpecifiedTests=false
```

Observed on OpenJDK 11.0.30: **458 tests across 52 model test classes, 0 failures, 0 errors, 0 skipped; build succeeded**. On another workstation, point `JAVA_HOME` at its JDK 11 installation. The clean build compiled the inspected source before running these tests.

### What those tests establish

| Existing evidence | Observed result and limit |
| --- | --- |
| [ColonyWarehouseTest](../akropia-game/src/test/java/org/akropia/model/ColonyWarehouseTest.java) | 35 passing cases for current storage behavior. This does not settle the manual's food reserve/spoilage timing. |
| [CargoSlotTest](../akropia-game/src/test/java/org/akropia/model/CargoSlotTest.java) | 47 passing cases for current slot operations. Missing ship types, treasure transport and wagon passenger restrictions need distinct checks. |
| [PlayerTest](../akropia-game/src/test/java/org/akropia/model/PlayerTest.java) | 7 passing cases for gold and buy/sell operations. No national market, boycott or rebel-sentiment coverage. |
| [ColonyTest](../akropia-game/src/test/java/org/akropia/model/ColonyTest.java), [ColonyFieldTest](../akropia-game/src/test/java/org/akropia/model/ColonyFieldTest.java) | 8 and 6 passing cases respectively. Food assignment/consumption and selected production calculations are narrower than the full colony rule set. |
| [ConstructionTypeConstantTest](../akropia-game/src/test/java/org/akropia/model/ConstructionTypeConstantTest.java) | 8 passing cases. Current constants and structural consistency are not a complete comparison to the building card. |
| [UnitColonistOnMapTest](../akropia-game/src/test/java/org/akropia/model/UnitColonistOnMapTest.java), [UnitColonistEmbarkTest](../akropia-game/src/test/java/org/akropia/model/UnitColonistEmbarkTest.java) | 10 and 16 passing cases. Movement/embarkation availability is narrower than terrain-cost, route and all-unit acceptance. |
| [HighSeaTest](../akropia-game/src/test/java/org/akropia/model/HighSeaTest.java), [CalendarTest](../akropia-game/src/test/java/org/akropia/model/CalendarTest.java) | 2 and 3 passing cases. Existing calendar/transit choices are not thereby validated against the manual. |
| [TestFX scenarios](../akropia-test/src/test/java/org/akropia/test) and [saved fixtures](../akropia-test/src/test/scenarios) | Inspected where relevant; **not executed in this assessment**. Full interactive play, visual information availability and end-to-end victory are unverified. |

### Acceptance coverage still needed

1. **Rule boundaries:** movement-point exhaustion, cargo full/partial loads, warehouse capacity−1/capacity/capacity+1, 199/200 food, population/build prerequisites, tool minimums, 49/50/99/100% sentiment, 1599/1600 and 1799/1800/1850.
2. **Interactions:** same-turn input/output production, equipment entering/leaving a colony, famine and the last resident, construction and tools consumed elsewhere, market changes with tax, founders with expert/building/political bonuses, colony capture with workers/cargo, native land work with missions/diplomacy, and wartime custom-house commerce.
3. **Persistence:** save during travel, pioneer work, construction, recruitment, teaching, diplomacy and revolution; reload and ensure no duplicated one-time effects or lost restrictions.
4. **Random behavior:** expose a controllable randomness source; verify strengths and modifiers directly, and test possible outcomes with controlled draws. Avoid flaky tests that infer a rule from a few sampled fights.
5. **Integrated scenarios:** found and grow a colony, run a complete trade/education loop, conduct native diplomacy, fight and repair ships, then declare independence and exercise each victory/loss branch. Repeat the relevant nation/difficulty variants.

A rule becomes behaviorally verified only when its cited acceptance scenario has run against the recorded implementation commit. Completion of this document does not mean those future implementation and acceptance tasks are complete.

## River corridors

1. **Adopted on 2026-10-26**, [R-0290](requirements/done/R-0290.md), MAP-004/005/006:
   rivers remain land overlays, but cannot share their square with forest,
   plowing, a colony or a native settlement. Neighboring colonies may work a
   river under normal ownership and single-worker rules. Roads are allowed;
   crossing artwork uses a compact bridge without a new construction project.
2. Fishing replaces all ordinary production on a river: 3 food on a small river,
   4 on a large river, only where the bare terrain has positive food production.
   Mountain/arctic sources therefore yield no food. No dock is required.
   Expert fishermen double fishing; farmers do not. Existing other worker and
   political modifiers apply. Fish use the existing food stock. No passive
   adjacency/irrigation bonus, plow bonus, road production bonus or former
   +1/+2 river bonus is added to these outputs.
3. Silver and ore are the only river resources: respectively 2 and 1 units
   before expertise/politics. Reserves start at 100 silver or 200 ore and use
   the existing final-output cap/depletion rules. No deposit means no mineral
   production, including mountains/hills; exhaustion leaves zero mineral output.
   A worker chooses fishing or mining, not both. Fish need no resource overlay.
4. Generated river squares have independent 15% silver, 5% ore and 80% no-deposit
   probabilities. Non-river resources keep their existing roughly 10% allocation
   and family distribution. Fixed maps approximate those shares deliberately;
   Original World's 23 river squares receive four silver and one ore deposit.
   Relocate incompatible forests/resources while preserving a viable starting
   location, timber access and the complete landscape inventory.
5. Connected river movement stays one third of a point in either direction;
   road discounts do not stack and unconnected crossing gives no river discount.
   Ships cannot sail through river land. Underlying terrain movement/defense
   remains, without a removed forest's costs or defense bonus.
6. Reject incompatible authored/saved combinations rather than modifying a
   player's save on opening it. Save/Continue preserves jobs and remaining
   deposits without another production update. UI previews and AI use the same
   model rules. These values are adopted starting balance; review their effect
   on inland/coastal settlement and early food after playtesting. Adoption alone
   is not runtime acceptance or publication evidence.

## Coastal port movement

1. Accepted through R-0022 on **2026-10-13**, retained during R-0054 refinement
   on **2026-10-15**: an own colony is a ship port when at least one valid square
   among its eight neighbors is water. Diagonals and isolated lakes qualify;
   ocean connectivity is not required. Ordinary founding spacing still applies,
   even though scripted test saves may contain adjacent colonies.
2. Sailing one square into or out of the port spends one ship movement point.
   Cargo, passenger identity, equipment and passenger movement are retained;
   entering the port does not itself perform the separate passenger-landing
   action. By agreement on 2026-11-21, CARGO-007 keeps passengers aboard
   until an explicit individual transfer; this supersedes the historical
   automatic arrival unloading implemented by R-0136.
3. An inland colony or ordinary land is not a sailing destination. The map may
   still offer a passenger-landing action when a carried person can legally
   disembark; this does not allow the carrier onto that square. Invalid sailing
   steps and canceled previews preserve the ship and its load. A legal port
   position and remaining movement survive save/load.
4. The shared model predicate serves movement, routes and AI. These are agreed
   rules and inspected implementation; fresh player-path acceptance is tracked
   by [R-0054](requirements/done/R-0054.md), separately from this rule description.


<a id="workers-on-world-map"></a>

**Colony drag-and-drop clarification, agreed 2026-11-21:** direct transfer
between colony jobs, or from a working field to the town's outside area,
does not require a separate cancel-work command. Validate destination and
movement before replacing the old assignment. A refused release for lack of
movement opens a modal explanation and preserves the worker's job, location,
movement and stocks. Map movement commands retain their explicit-cancellation
rule. The [population and empty-city rule](#population-during-construction-and-empty-colonies-2026-11-21) applies to the same transfer paths. See [verification](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669).

**Direct passenger-to-work assignment, agreed 2026-12-07:** in the colony
screen, dragging a colonist from an owned ship in that same coastal port onto
an available field assigns work without a separate unloading gesture. Validate
passenger eligibility, the destination, land rights, equipment storage and the
whole movement price before changing cargo or employment. The same-port
unloading portion is free; the field journey uses the existing terrain/road
movement rules, including their full-movement exception. Ship movement is
unchanged. Rejection or canceling the land question leaves the passenger,
equipment, movement and warehouse untouched. Successful assignment returns
carried equipment once and frees its hold. The shared indoor-work path likewise
uses the free same-port transfer. Arrival alone still leaves passengers aboard.
[Local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22283).

**All colony workplaces and rejection reasons, agreed 2026-12-10:** the same
cargo-to-work gesture applies to available indoor jobs, eligible teaching and
outdoor production including fishing. Existing profession, dock, movement,
land and equipment rules still apply. The model supplies the actual rejection
reason before any transfer; the UI explains that reason and the next step
instead of claiming that the worker or job changed. A full building is an
explainable refused destination. The source of the reported Emporion failure
was reproduced with older local model classes; the current model accepted the
same saved passenger directly into the carpenter job. This is model evidence,
not confirmation of the user's executable revision or a published update.
[Implementation and acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L456).


## Colony workers on the world map

1. **Agreed future behavior, corrected 2026-11-03:** [R-0405](requirements/done/R-0405.md) is being refined, not implemented. Outdoor workers are visible/selectable on their actual world squares with land-work commands on the map and in the colony; fishing uses the colony controls described in item 8. Indoor building workers and the internal garrison remain inside the colony view; genuinely outside units appear on the map/Outside colony.
2. For land work, move onto the actual working square, then assign work. All map movement, including return to town, follows normal terrain costs and the unit's remaining movement points. There is no fixed one-point return cost and no special same-turn ban on another working square. With no movement points a worker cannot move to another square, but may start work on the square already occupied, including after spending the last point to arrive. Assignment itself preserves remaining points. Under [R-0414](requirements/done/R-0414.md), agreed 2026-11-04, a map movement command cannot end the job: explicitly cancel work in the context menu before moving.
3. The first yield is settled on the following Next turn, only for the final still-valid job. Assignment does not immediately add goods and canceled jobs leave no deferred harvest. Changing crop on the same square or jobs inside the town costs no movement; returning workers may take an available indoor job. This does not make movement between the town and its surrounding squares free.
4. Work assigned from a colony interior supplies that colony. For land work, map context commands repeat each eligible job once per eligible own colony in reach, explicitly naming its recipient. Fishing is assigned through the receiving colony as described in item 8. There is no hidden nearest/home-town selection. A world square still supports at most one outdoor worker and one producing colony. The world map labels only the selected worker with the receiving town, for example “Pracuje pro Utrecht”; update or remove that label when the assignment or selection changes. As agreed on 2026-11-03 after visual review, only the selected worker has this text to prevent overlapping labels; every working unit retains its `w` task sign. In another colony’s surrounding-area preview, a square worked for a different colony is completely covered by a plain gray tile, hiding terrain, worker, yield and receiving-town label. It is unavailable for assignment. Restore the ordinary preview when the square is released, based on current state. This masking applies only to the colony preview; ordinary visibility of the worker and receiving-town label on the world map remains unchanged.
5. Only people currently working for a colony consume its food, including outdoor and building workers. The receiving colony feeds its worker. Idle units inside or outside a town consume no colony food; presence or a former home alone does not create upkeep.
6. Land-work cancellation and return are available from either UI. Fishing commands are accessed through the colony. Cancellation alone does not relocate the worker. When ordinary movement cannot return the unit, it stays on its square, without teleportation. Map, colony and AI share the same assignment, position, recipient and movement balance; save/load must preserve these without duplicated yield or refreshed points.
7. An eligible own soldier on the same square defends the worker first; town walls do not automatically protect surrounding fields. Existing attacker eligibility remains the baseline. [R-0096](requirements/done/R-0096.md) already covers independent field-worker capture. After conquest of their supplying town, outdoor workers retain the former owner's control but lose home and work; land workers remain in place and fishermen undergo the emergency relocation in item 11. This future rule supersedes transferring outdoor workers with the town. Internal resident capture and independent field capture keep their existing rules.
8. **Agreed fishing interaction, 2026-11-03:** a Dock in the receiving colony enables local fishing within its working reach. The same worker appears in a working boat on the water square, without free naval travel. Assign fishing in that colony. Under [R-0414](requirements/done/R-0414.md), agreed 2026-11-04, a single map click only selects the worker; a double click opens its colony. Cancel work is available from the worker context menu and performs the paid return to its colony. A tooltip explains where fishing is managed. Production and food belong to that colony. Fishing assignment remains a colony operation; map cancellation is the explicit paid return.
9. Each voluntary fisherman transfer from colony to a valid water working square, between valid water working squares, or back to the colony costs one movement point. Zero points prevents the transfer. Canceling fishing now requires this paid return; if it is unavailable, the job, position and movement remain unchanged. This does not grant navigation beyond the receiving colony’s working reach.
10. Only ships otherwise eligible to attack may attack a fisherman on water. A defeated fisherman is captured by the attacker and put into that attacking ship’s cargo as a transported person if its normal capacity allows it. End the former job and colony affiliation and change the captured person’s owner. If the ship cannot carry the person, the fisherman drowns and is removed; do not discard existing cargo to make room. An eligible own combat ship on the same square defends the fisherman first, using the shared combat rules for defender selection.
11. On loss of the supplying colony or local fishing access, automatically relocate the fisherman to the nearest free land square outside any town. Retain the former owner, remove work/home and set remaining movement to zero; the survivor becomes an ordinary idle land unit controlled from the map. This is an explicit emergency exception to voluntary movement and also works from zero remaining points. If no eligible free land exists, the fisherman drowns and is removed.
12. Both drowning outcomes notify the player who lost the person once when the outcome is resolved. Explain whether defeat with no room on the attacking ship or loss of fishing access with no free land caused the loss, and identify the location/colony as applicable. The outcome must be understandable without sound. Capture, evacuation and drowning leave no stale worker, job, production or food consumption; loading a save must not replay a resolved notification. Existing yields, manufacturing ratios, storage, work reach and diplomacy remain the baseline unless an agreed rule above changes them.

## Shared colony working squares

For the selected future change [R-0405](requirements/done/R-0405.md), see [workers on the world map](#workers-on-world-map). Actual movement and on-square assignment replace the old center/job-only entry condition. The colony interior selects its own recipient; map commands explicitly offer each eligible receiving colony. A single producing colony per world square remains required. The existing implementation and historical evidence below are not acceptance of R-0405.

1. Agreed for [R-0055](requirements/done/R-0055.md) on 2026-10-16: each world square may supply outdoor production to at most one colony, regardless of owner. The eight local field slots do not grant separate rights to the same square. Releasing a worker makes that square available again, subject to the existing founding availability rules (valid map square, no colony center and no foreign map unit).
2. Assignment requires a registered colonist of the colony’s owner during that owner’s prepared turn, already working inside that colony or standing at its center. No remote transfer between colonies is allowed. Validate the target, crop and every equipment return before changing the old job or either warehouse. Reject stale or invalid actions without partial changes. Moving the last resident between jobs inside the same colony preserves it; canceling a drag changes nothing.
3. Changing the crop keeps the same worker and square, with exactly one output contribution. The UI obtains admissible destinations from the model, explains unavailable shared squares and rechecks state when applying a drag or crop selection. The current job-selection contract is [below](#colony-job-choices-and-yield-previews).
4. Saved assignments must be unambiguous: one outdoor worker per world square, one job reference per worker, an existing worker of the matching owner, and agreement between its saved place and its field reference. Reject contradictory data before exposing or replacing the game. Do not relocate workers, discard conflicting records or modify the file being opened. Valid saves retain identities, crops and unique production. Load and Continue explain a validation failure, retain the current game and stay on the current screen.
5. These are agreed rules and the resolved persistence policy, not a claim of verified implementation. Current acceptance belongs to R-0055 and its linked evidence; manufacturing capacity and fortified-colony resident limits remain separately tracked.

## Colony job choices and yield previews

1. **Amended 2026-11-15:** outdoor production uses the same table in the
   selected colony-field panel and the unit context menus in both screens.
   Commodity order is stable; each row shows the selected worker's output
   on the current square. Choosing a commodity never chooses or moves to
   a different square. The player-facing best-field option and Choose work
   dialog are removed. Internal AI job evaluation is not a player command.
2. The map groups production under the receiving colony's name. A shared
   eligible square can offer multiple colonies. A colony screen offers only
   its own colony, never assignment to its neighbor. The model retains
   global field occupancy, owner, identity and movement checks.
3. Ordinary unit commands are shared between the map and colony views;
   their availability depends on unit state. Outdoor reassignment uses
   explicit dragging or movement with normal terrain costs. Changing crop
   on the same square or changing indoor jobs retains existing movement rules.
4. Producing buildings retain their direct assignment choices and capacities.
   Their previews show potential output and input requirements, including
   shortages; they do not promise a net warehouse increase. Input stock alone
   does not invalidate assignment or consume production inputs immediately.
5. Stale worker, source job, destination or potential output is rejected before
   mutation. A failed indoor drop reports the rejection without selecting an
   alternate slot or opening a replacement job dialog. Clearing specialty has
   a separate confirmation and retains its existing model restrictions.
6. Current interaction and verification are linked from
   [unit-work UX](ux.md#volba-prace-kolonisty-r-0056).
   [R-0056](requirements/done/R-0056.md) and its
   [2026-10-16 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13733)
   record the previous dialog; those historical results are not rewritten.

### Local diagnostic logs

1. Updated by explicit agreement on 2026-11-18: keep local diagnostic logs outside saved games, with three rotating files and a 5 MiB rotation threshold. Preserve standard Java stack traces including messages, causes and suppressed exceptions without filtering or truncation; a single record may exceed the threshold. Player text or paths present in exception messages are retained. Nothing is transmitted automatically. See [local diagnostics](diagnostics.md) for the authoritative behavior and evidence.



## Mediterranean goods naming

1. **Agreed 2026-11-01:** [R-0394](requirements/done/R-0394.md) owns the complete CS/EN mapping and project-wide terminology change following the Greek artwork. Grain, olives, grapes, wool (sheep icon), clay, olive oil, wine, cloth, amphorae and weapons replace their corresponding colonial goods one-to-one. The other goods retain their meanings.
2. The user's corrected answer explicitly preserves **all existing game rules**, including production ratios, prices, yields, terrain conditions, specialist bonuses, equipment, trade, immigration and political effects. Torches replace crosses only in naming/appearance; owls replace bells likewise. They remain non-tradeable production measures, not research or currency. Wool is a commodity, not a new animal unit.
3. Existing rule and test IDs remain stable. Historical manual terminology and evidence retain their historical meaning; current implementation terminology changes with R-0394. The [accepted game rules](#accepted-game-rules) use the current names; the rule catalogue cites the manual with a terminology note.
4. **Implementation written 2026-11-02, not yet verified:** the current identifiers are `GRAIN`, `OLIVES`, `GRAPES`, `WOOL`, `CLAY`, `OLIVE_OIL`, `WINE`, `CLOTH`, `AMPHORAE`, `WEAPONS`, `TORCHES` and `OWLS`. Professions: `MASTER_OLIVE_GROWER`, `MASTER_GRAPE_GROWER`, `MASTER_SHEPHERD`, `EXPERT_CLAY_DIGGER`, `MASTER_OIL_MAKER`, `MASTER_WINEMAKER`, `MASTER_POTTER`, `MASTER_WEAPONSMITH`. Building tiers: `SMALL_WINERY`/`WINERY`/`LARGE_WINERY`, `SMALL_OIL_PRESS`/`OIL_PRESS`/`LARGE_OIL_PRESS`, `SMALL_POTTERY`/`POTTERY`/`LARGE_POTTERY`. Resources: `CLAY_PIT`, `PRIME_WOOL`, `PRIME_GRAPES`, `PRIME_OLIVES`; their compact saved map codes `tr`, `pc`, `pt`, `ps` are unchanged. Verification results belong to the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5944).

<a id="r-0396-ship-destinations"></a>

### Named ship destinations — agreed 2026-11-02

1. [R-0396](requirements/done/R-0396.md) captures a single Go to voyage to Europe or an owned port, continued across owner turns and save/load. Arrival ends the order and adds one persisted Turn report entry identifying ship and destination. Loading never advances travel or duplicates events. Implementation and targeted checks are recorded in the [R-0396/R-0398 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19673); final acceptance is tracked there separately.
2. If no legal alternative path exists, or the destination port disappears or ceases to be owned, end this ship order and wait for a new player order. Report ship, destination and specific reason once. For this named ship journey this supersedes R-0130's automatic retry after a temporary blockage; other go-to variants retain their existing rules. Exhausted movement points are normal turn waiting, not a failed voyage. No automatic combat, trade, unloading or return journey is introduced.


<a id="ship-voyage-notifications"></a>
### Ship voyage notifications — agreed 2026-11-03

1. [R-0406](requirements/done/R-0406.md) refines the notification contract: a single ordered voyage reports actual arrival at its chosen destination once, identifying ship and destination. Passing through another port produces no arrival notification.
2. Automatic-route arrivals, including scheduled stops, produce no player-facing arrival notification. Internal arrival events may remain and are ignored by the notification presentation.
3. Inability to reach the selected destination remains visible for both single voyages and automatic routes, with ship, destination and a specific reason, including loss of destination ownership where existing access rules forbid arrival. Normal movement exhaustion is not failure; the same unresolved obstruction must not repeat the same warning every turn.
4. Evaluate the actual outcome after relevant state transitions; a transient idle state must not imply that an automatically continuing ship needs orders. Cancellation or replacement is not a failed voyage. Loading must not duplicate processed notifications. This is agreed behavior awaiting R-0406 implementation and acceptance, not new runtime evidence.

<a id="route-editor-2026-11-06"></a>

### Route editor proposal — agreed details, 2026-11-06

1. [R-0421](requirements/done/R-0421.md) captures the requested Stations / Carriers / Goods editor and agreed behavior. The user subsequently authorized implementation with Claude Code on 2026-11-06. Implementation passed local acceptance on 2026-11-06; archived R-0139–R-0142 evidence remains historical. Current checks are recorded in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20171).
2. Confirmed by the user on 2026-11-06: the touch-and-go versus wait-until-unloaded/loaded mode applies to the whole route, not separately to each stop. Waiting must respect warehouse capacity and available stocks; a mixed stop requires completion of both unloading and loading.
3. Confirmed by the user on 2026-11-06: loading follows the colony goods icon order until the carrier is full, without per-good quotas or equal allocation. The user also confirmed fixed icon order for unloading. This supersedes freely reordered loading and unloading priorities for the proposed editor; unload-before-load remains.
4. Cells cycle ignore → load → unload → ignore for each destination and transportable good. The matrix therefore has one instruction per good at a stop. The same matrix includes the existing home port for sea routes: loading buys and unloading sells. Sell before buying, use fixed icon order for both, and preserve existing prices, taxes and trade preconditions. Insufficient money can keep a carrier waiting in the wait-until-complete mode; touch-and-go performs available legal transactions and continues.
5. Confirmed by the user on 2026-11-06: remove both the four-stop limit and the six-goods-per-direction limit. Keep legal destinations, carrier capacity and one instruction per commodity; these decisions do not create unlimited cargo capacity.
6. Confirmed by the user on 2026-11-06: do not add a one-off Continue now command. The player can change the route mode or remove the carrier from the route. Loading priority was additionally confirmed as fixed colony icon order.
7. Confirmed by the user on 2026-11-06: top up partially filled holds of goods marked for loading to their actual capacity. Ignored cargo stays aboard and occupies capacity. Filling available capacity is sufficient; loading every selected commodity is not required. At an unload-only stop, leave after unloading all designated cargo without requiring a full carrier, as soon as movement allows. A stop with no instructions has no transfer condition to wait for.
8. All three final questions were answered on 2026-11-06. R-0421 is `done`; the subsequent implementation request authorizes the work. Answers and implementation authorization do not themselves establish runtime acceptance or distribution publication.

### Route editor direct editing — agreed 2026-11-16

1. Each completed station, cargo or mode edit applies immediately through the existing model operation. Back/Escape and switching routes preserve it; there is no whole-route Save/Cancel stage. Invalid edits restore stored settings with a reason. Editing orders does not execute transfers or movement, and carriers retain the existing next-stop adoption rule.
2. The one-off stop-processing form is removed. Automatic routes and ordinary manual cargo/market operations remain available. The [current UX contract](ux.md#trade-route-direct-editing) owns layout, icon behavior and navigation; [verification evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21269) records actual acceptance.

### Carrier destination and route deletion — agreed 2026-11-17

1. Each carrier's Destination dropdown lists the route stops in travel order. Selecting a stop immediately changes only that carrier's target from its current position. Movement and stop processing still follow normal turn rules. Choosing the current town processes its ordinary cargo instructions at the next route processing opportunity; an already processed visit cannot repeat transfers.
2. Removing the selected destination redirects the carrier to the next surviving stop in the previous cyclic order, wrapping after the last stop. After reaching the selected destination, normal route order resumes. The existing prohibition on removing the final stop remains.
3. Delete trade route opens a modal confirmation. Confirm deletes and releases carriers under the existing rules; Cancel, Escape and closing the dialog leave the route intact. These decisions supersede the former destination link and two presses on Delete. See the [UX contract](ux.md#trade-route-direct-editing) and [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21284).

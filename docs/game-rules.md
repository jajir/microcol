# Akropia game rules

The [catalogue](#rule-catalogue) identifies 230 rules from the
[manual](Sid_Meiers_Colonization_manual.pdf). The manual column gives printed
and PDF page numbers. Its terminology and baseline values describe the
reference game. **Akropia decisions take precedence**, including the
[expedition calendar](#calendar-and-starting-expeditions),
[objectives](free-play-maps.md#cile-a-konec-volne-hry) and
[goods names](#mediterranean-goods-naming). For observable expectations and
test coverage, follow the rule IDs in [use cases](use-cases.md).

## Greek city-states and local peoples

<a id="greek-player-identities"></a>

The founding city finances the expedition, trades with the new settlement
and expects tribute and loyalty. The settlement can seek independence as a
polis. The optional [illustrated prologue and guide](ux.md#contextual-advice)
present the player as the heir of the wealthy House of the Leontids.
King Kallistratos has the merchant Ariston murdered and orders his heir
to found colonies for the king’s profit. Ariston’s friend, the captain
Philon of Paros, son of Damon, returns the family signet and advises the
expedition. These fictional characters do not alter the selected city,
starting wealth, tribute rules or victory conditions. The following profiles
preserve the mechanics of the reference factions.

| City-state | Reference profile | Effect | Expedition |
| --- | --- | --- | --- |
| Athens | England | Lower immigration threshold | Secure grain and safe ports for a growing city. |
| Corinth | Netherlands | Milder price changes and a better starting merchant ship | Balance trade and the settlers' desire for self-government. |
| Miletus | Spain | 50% attack bonus against local settlements | Build lasting ties along new sea routes. |
| Phocaea | France | Half the local alarm increase | Sail west and secure supplies, ports and agreements far from home. |

Use “local peoples” (místní národy) for the eight communities. A settlement
class determines defense and local alarm range. It describes a settlement,
never the development or political attitude of an entire people.

| People | Reference identity | Settlement | Setting |
| --- | --- | --- | --- |
| Egyptians | Aztec | City | River agriculture and port access |
| Etruscans | Inca | City | Independent Italian communities |
| Phoenicians | Arawak | Settlement | Maritime trade and coastal trading posts |
| Thracians | Cherokee | Settlement | Northern Aegean land and road agreements |
| Illyrians | Iroquois | Settlement | Adriatic bays and mountain passes |
| Libyans | Tupi | Camp | Coexistence along the North African coast |
| Scythians | Sioux | Camp | Trade between the Black Sea and inland steppe |
| Arabs | Apache | Camp | Oases, water access and caravan routes |

## Colony names and identity (Z02)

<a id="colony-identity"></a>

1. Click the colony name or use the keyboard to rename it during the owner's
   turn. Founding and renaming use the same modal dialog with the proposed or
   current name selected. Offer another name, cancel or confirm. Enter confirms,
   Escape cancels. Only confirmation changes the model. Open a newly founded colony.
2. Trim surrounding Unicode whitespace, normalize to NFC and require 1–64 Unicode
   code points. Preserve internal spaces, accents and punctuation. Reject control
   characters, invalid surrogate sequences and normalized case-insensitive
   duplicates anywhere in the game. A colony can keep its own name. Mark the
   field, explain the error and disable confirmation.
3. Human and AI suggestions use the same ordered list of 100 Greek names,
   from Massalia, Emporion and Alalia to Naukratis. After the first pass add
   suffix 2 to each name, then 3 and so on. Skip names already in use or
   suggested in this dialog. Suggestions reserve nothing. Existing names stay intact.
4. Revalidate the founder, ownership, turn and name on confirmation. A changed
   or missing target leaves all state untouched. Allocate a nonnegative integer
   ID from a game-wide sequence starting at zero, separate from unit IDs.
   Reject overflow. Cancellation consumes no ID. Renaming and capture preserve
   the ID and destroyed colonies never release IDs for reuse.
5. JSON stores each `id` and the game-wide `nextColonyId` even with no colonies
   left. Restore workers by colony ID. Messages keep the ID and a snapshot of
   the name so that history survives renaming and destruction.
6. The default for all player-entered text is 64 Unicode code points after
   trimming surrounding Unicode whitespace. Use the current JSON schema for
   bundled scenarios and fixtures. Reject missing or invalid required identity
   data. Loading an existing save never rewrites it.

## Warehouse capacity (Z01)

For COL-010 and CARGO-001/009, if a ship carries 100 non-food units and
the warehouse holds 99 of 100, offer to unload one or cancel. Confirmation
leaves 100 in storage and 99 aboard. Cancellation changes neither quantity.
A full warehouse accepts nothing. Recheck the requested quantity and available
space at confirmation. Never discard leftover cargo implicitly.

<a id="unit-personal-names"></a>
## Vlastní jména jednotek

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
   Načtení individuální události bez povinné identity se odmítne. Přepnutí F3
   mění pouze zobrazení diagnostického ID a neopakuje herní událost.

## Názvy šesti jednotek

Schválené názvy jsou **Orfický telestés**, **Philosopher**, **Wayfarer**,
**Cultivator**, **Sea Raider** a **War Galley**. První název je záměrně stejný
v obou jazycích; české rozhraní ostatní překládá jako filozof, poutník,
kultivátor, mořský nájezdník a válečná galéra. Změna je pouze terminologická:
ceny, pohyb, přeprava, produkce, odbornost, boj a všechny zvláštní výjimky
zůstávají stejné. Interní identity a přibalené scénáře používají nové názvy;
staré uložené hry se nemigrují.

## Rule catalogue

Terminology note, 2026-11-02: rule descriptions in this catalogue cite the original manual and keep its colonial goods and profession names (corn, sugar, tobacco, cotton, furs, rum, cigars, cloth/silk, coats, muskets, crosses, bells). Current game, code and save identifiers use the one-to-one [Mediterranean mapping](#mediterranean-goods-naming); for example manual muskets are current weapons and manual crosses/bells are current torches/owls with unchanged numbers and effects.

The catalogue is organized by [setup](#setup-and-turn-sequence), [map](#map-terrain-and-exploration), [movement](#movement-and-persistent-orders), [equipment](#equipment-and-pioneers), [transport](#transport-ships-and-atlantic-travel), [routes](#automated-trade-routes), [colonies](#colony-workforce-food-and-storage), [production](#production-and-professions), [construction](#construction-upgrades-and-building-effects), [education](#education-and-skill-acquisition), [immigration](#immigration-and-european-hiring), [trade](#trade-and-the-european-market), [native relations](#native-nations-settlements-and-relations), [diplomacy](#european-diplomacy-and-rivalry), [combat](#land-combat-naval-combat-and-capture), [government](#government-taxation-and-independence), [founders](#founding-father-effects), [endgame](#end-conditions-and-scoring), and [supporting information](#supporting-persistence-and-information).

### North America reference map

1. The geographic America choice covers **North America only, with more detail**, rather than both Americas. It is a stable authored world, separate from generated/customized geography.
2. Implementation target: 100 × 80 tiles with recognizable mainland/coastline, Alaska, Canada, Great Lakes, eastern seaboard, Florida, Gulf of Mexico, Mexico/Central America and nearby Caribbean islands. Coherent mountain/forest/climate regions and major river systems provide playable detail. Simplification is intentional; no surveyed accuracy or external dataset is promised.
3. Preserve legal Atlantic access, terrain and river rules, existing national expeditions, native settlements and home-linked braves. Every supported European nation must start legally and support landing, founding, exploration, a complete turn and Save/Continue. Repeating setup preserves geography. Cancellation must not replace the active game. This records agreed behavior, not implementation evidence.

### Setup and turn sequence

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| SETUP-001 | 7–8 / 13–14 | Start a generated New World, a geographic America map, or a world customized by geography/climate parameters. |
| SETUP-002 | 8 / 14 | Choose one of five difficulty levels: Discoverer through Viceroy; difficulty changes opponents and rule parameters. |
| SETUP-003 | 8–9 / 14–15 | Choose English, French, Spanish, or Dutch nationality and a player name. |
| SETUP-004 | 8 / 14 | English colonies receive more immigrants than other nations. |
| SETUP-005 | 9 / 15 | French nationality reduces native hostility. |
| SETUP-006 | 9 / 15 | Spanish attacks against native settlements gain 50%. |
| SETUP-007 | 9 / 15 | Dutch prices are more stable than other nations’ prices under trading pressure. |
| SETUP-008 | 9 / 15 | Dutch players begin with a trading vessel. |
| SETUP-009 | 2, 10 / 8, 16 | The manual describes a start in 1500 and advancing the date once per complete turn. |
| TURN-001 | 10 / 16 | Natives act first, followed by England, France, Spain, and Netherlands. |
| TURN-002 | 10 / 16 | Each national turn assesses Europe, then colonies, then movement/combat and management. |

### Map, terrain, and exploration

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| MAP-001 | 16–17 / 22–23; aid card 4 / 135 | Distinguish the listed terrain types, including plains, marsh, hills, mountains, fresh-water lakes, ocean, and sea lanes; tundra can be forested. |
| MAP-002 | Aid card 4 / 135 | Terrain and forest cover determine entry costs and defense bonuses. |
| MAP-003 | 16–18, 44 / 22–24, 50; aid card 4 / 135 | A free colonist's baseline output depends on terrain and forest cover, with no improvement or expertise bonus in the reference chart. |
| MAP-004 | 17 / 23 | Rivers, including more productive major rivers, enhance production and speed travel along their course. |
| MAP-005 | 18–19 / 24–25 | Silver, ore, mineral, trapping, game, oasis, prime crop/timber/food, and fishery resources modify tile usefulness. |
| MAP-006 | 18 / 24 | Mining can deplete silver, ore, and mixed mineral deposits according to their extent. |
| MAP-007 | 14–15 / 20–21 | Exploration reveals the surrounding map; previously discovered terrain remains revealed. |
| MAP-008 | 14–15 / 20–21 | At game start, knowledge is limited to the area surrounding the expedition; unexplored terrain remains unknown. |
| MAP-009 | 19 / 25; aid card 2 / 133 | Entering a lost-city rumor may yield a benefit, nothing, or danger; a wayfarer explores rumors more effectively. |

#### Terrain reference-data audit

The terrain chart is on aid card 4 (PDF 135). These are the base values in
[TerrainType](../akropia-game/src/main/java/org/akropia/model/TerrainType.java)
before workers, improvements, rivers and resources. Pairs show forested / open
values. A single value applies to terrain without a forest option. Omitted
products yield zero. Water produces food through fishing.

| Terrain | Movement | Defense % | Base products |
| --- | --- | --- | --- |
| Grassland | 2/1 | 50/0 | grain 3/4, olives 0/1, grapes 1/3, wool 1/2, clay 2/0, lumber 6/0 |
| Prairie | 2/1 | 50/0 | grain 3/4, grapes 1/2, wool 1/3, clay 2/0, lumber 4/0 |
| Savannah | 2/1 | 50/0 | grain 3/4, olives 1/3, grapes 1/2, wool 1/3, clay 2/0, lumber 4/0 |
| Plains | 2/1 | 50/0 | grain 3/4, grapes 1/1, wool 1/2, clay 3/0, lumber 6/0 |
| Marsh | 3/2 | 50/25 | grain 2/3, olives 1/1, grapes 2/3, ore 2/3, clay 2/0, lumber 4/0 |
| Swamp | 3/2 | 75/25 | grain 2/3, olives 2/3, grapes 0/1, lumber 4/0 |
| Desert | 1/1 | 50/0 | grain 2/2, grapes 0/1, wool 1/1, ore 1/2, clay 2/0, lumber 2/0 |
| Tundra | 2/1 | 50/0 | grain 2/3, ore 1/2, clay 3/0, lumber 4/0 |
| Arctic | 2 | 0 | None |
| Hill | 2 | 100 | grain 2, ore 4 |
| Mountain | 3 | 150 | ore 3, silver 1 |
| High Sea | 1 | 0 | grain 3 |
| Ocean | 1 | 0 | grain 3 |
| Lake | 1 | 0 | grain 3 |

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
lake in these templates. The [inland river restriction](#generated-geography)
also applies to bundled templates. Rivers avoid hills, mountains and adjacent
water, including diagonals and endpoints. Original World has one exception,
from (24, 13) to coastal square (25, 13). See [map definitions](free-play-maps.md).

### Movement and persistent orders

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| MOVE-001 | 25 / 31 | Units can move to any of eight neighboring squares within their allowed terrain. |
| MOVE-002 | 14, 25 / 20, 31 | Ground units remain on land unless transported; ships remain at sea except in coastal settlements; north/south map edges cannot be crossed. |
| MOVE-003 | 25 / 31; aid card 4 / 135 | Movement allowance is spent according to destination terrain, with insufficient moves ending further movement as described in the manual. |
| MOVE-004 | 25 / 31 | A long-range destination persists across turns; named reachable friendly destinations are selectable by go-to order. |
| MOVE-005 | 25, 27 / 31, 33 | Waiting defers a unit until others act; skipping consumes its opportunity for the current turn without becoming a permanent order. |
| MOVE-006 | 26 / 32 | Sentry suppresses routine activation, wakes when a foreign unit moves adjacent, and makes eligible units automatically board departing ships. |
| MOVE-007 | 26 / 32 | Fortification is a persistent order; its defensive benefit begins on the following turn, and the unit remains inactive until explicitly activated. |
| MOVE-008 | 27 / 33 | Activating a unit clears its persistent order so it can receive new orders. |
| MOVE-009 | 27 / 33 | A player can permanently disband a selected empty unit. |

### Equipment and pioneers

User decision (2026-11-14): Plains and Desert allow **Plow field**, alongside
Prairie, Grassland and Savannah. All existing ownership, pioneer tools,
movement, colony, forest, river and already-plowed checks still apply. This
changes terrain eligibility, not work duration, tool consumption or crop bonuses.

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| UNIT-001 | 46 / 52 | Equipping a scout consumes 50 horses; a soldier consumes 50 muskets; a dragoon requires both, including equipping an existing soldier/scout with the missing item. |
| UNIT-002 | 65 / 71 | At European docks, buy/sell 50 horses or muskets, buy 100 tools/sell remaining tools, and change the immigrant's equipment accordingly. |
| PION-001 | 46 / 52 | Creating a pioneer requires at least 20 tools and supplies as many available tools as possible, up to 100. |
| PION-002 | 26 / 32 | Only a tool-carrying pioneer may plow a suitable non-forested square; each completed improvement expends 20 tools. |
| PION-003 | 26 / 32 | A pioneer can clear forest for 20 tools, yielding some lumber, changing agricultural potential, and permanently removing timber/fur production from that cleared land. |
| PION-004 | 27 / 33 | A pioneer can build a road on a square without one for 20 tools; roads speed travel. |
| PION-005 | 27 / 33 | Roads increase ore, fur, and timber output; mountain silver only gains a road benefit when a silver deposit is present. |
| PION-006 | Aid card 2 / 133 | Hardy pioneers clear, plow, and build roads faster than other colonists doing those jobs. |

### Transport, ships, and Atlantic travel

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| UNIT-003 | Aid card 1 / 132 | Naval roster includes caravel, merchantman, galleon, sea raider, frigate, and man-o-war, with distinct movement/cargo roles. |
| UNIT-004 | Aid card 1 / 132 | Moves / holds: caravel 4/2, merchantman 5/4, galleon 6/6, sea raider 8/2, frigate 6/4, man-o-war 6/6. |
| CARGO-001 | 42–43, 62 / 48–49, 68 | A goods hold contains up to 100 units of one commodity; transfers respect free capacity and source stock. |
| CARGO-002 | 26, 42 / 32, 48 | A colonist occupies one ship hold even when equipped with horses, guns, or tools. |
| CARGO-003 | 42–43 / 48–49 | Wagons carry goods only; colonists/artillery cannot ride in them, and ships/wagons cannot be carried as ordinary passengers. |
| CARGO-004 | 26 / 32 | Artillery uses one ship hold; a treasure train requires six holds. |
| CARGO-005 | 26 / 32 | A unit on adjacent land can board a ship with a free hold. |
| CARGO-006 | 26, 43, 60, 64 / 32, 49, 66, 70 | Sentry passengers and willing new immigrants board outgoing ships; immigrants can opt out or take front priority. |
| CARGO-007 | 26 / 32 | Original manual: passengers automatically disembark when their ship enters a coastal settlement. Akropia overrides this rule by agreement on 2026-11-21: passengers remain aboard until explicitly ordered ashore. |
| CARGO-008 | 26 / 32 | A player can make landfall and choose passengers individually, including leaving some aboard. |
| CARGO-009 | 42–43, 62 / 48–49, 68 | Goods can move between warehouse and carrier, between carriers, and in player-selected partial quantities. |
| CARGO-010 | 43 / 49 | Quick-load ranked eligible goods and quick-unload the first goods hold at an owned colony. |
| CARGO-011 | 17, 60 / 23, 66 | A ship enters a sea-lane square and then moves toward the nearest east/west edge to begin the Atlantic crossing. |
| CARGO-012 | 14, 60 / 20, 66 | Atlantic voyages last one to four turns depending on weather, ship speed, navigator, and direction; eastward routes are usually shorter than westward routes. |
| CARGO-013 | 60 / 66 | A ship returning from Europe reappears in the sea-lane square from which it departed. |
| CARGO-014 | 60 / 66 | A ship in transit can reverse direction before arrival. |
| CARGO-015 | 60 / 66 | Leaving Europe carries existing cargo and passengers with the ship. |
| CARGO-016 | Technical supplement 3 / PDF 3 | A ship may discard cargo overboard. |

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
movement, ownership or port checks. See [creation UX](ux.md#planovani-obchodnich-tras).

**Agreed 2026-12-02 — ordinary starting stop:** creating a route includes the starting colony in the ordinary stop list, once if already explicitly selected. There is no separate saved origin or hidden approach leg. Reordering, cargo policies, replacement and removal treat this stop like every other stop. Preview and carrier travel follow the same saved cycle. Map selection and hover hit only the rendered stroke (including its outline); a single click shows the route in the right panel, and a double-click opens its editor. Overlap cycling applies only where strokes overlap.

<a id="carrier-route-assignment"></a>

**Carrier assignment.** The player chooses a route. The game selects the first stop. On assignment or explicit reassignment, the carrier joins at the nearest reachable stop and then follows the route's stored cyclic order. An Atlantic crossing already in progress is an executing task: no new or replacement route assignment or conflicting new task is accepted until arrival, and no replacement is queued. The current assignment remains visible with the reason why changing it is unavailable. This restriction concerns the Atlantic transit state, not all ordinary ship movement on the world map; it does not redefine existing explicit cancellation or voyage-reversal rules.

**Choosing the nearest stop:** prefer the reachable stop with the lowest actual travel movement cost under the carrier's shared route-navigation rules, rather than straight-line distance or tile count. Ignore unreachable stops; use route order to break equal costs deterministically. A stop at the carrier's current location has zero approach cost. For Europe, reuse the existing route-planning convention for reaching high seas and the real return square; do not invent or sample an Atlantic duration for this comparison. If no stop can be reached, reject assignment without changing the existing order.

**Map planning.** The game chooses the fastest legal path between successive cities automatically, using the relevant carrier's movement costs rather than tile count. A longer path with lower movement cost wins. Planning and execution must share this rule; the player selects ordered stops rather than drawing tile paths. An assigned wagon selects land pathfinding and display; assigned ships select sea pathfinding and display. An unreachable leg must not fall back to the other transport kind; existing route/carrier compatibility remains binding. Without a carrier, show a grey preview only for the saved route kind: land for a land route and sea for a sea route. Never substitute the other kind when no legal path exists. Choose one equal-cost optimal path deterministically per displayed transport variant and retain it for unchanged inputs, including reopening and Continue; enumerating all optimal paths is not required. A shared preview may use one consistently chosen compatible carrier, without claiming optimality for carriers with different costs. Europe is represented by a stop in high seas, reached through the cheapest legal movement path to an accessible departure tile. This minimizes the local path cost to high seas, not a sum with sampled Atlantic voyage duration; actual crossing duration and existing return-location rules remain unchanged. All computed local paths are displayed using the agreed [hand-drawn map presentation](ux.md#planovani-obchodnich-tras).

The model's route preview and actual route travel both walk only explored squares with the shared finder and entry costs, so a carrier walks the previewed path when the cheapest one is unique. Route travel selects the lowest total entry cost under the carrier's own rules, even where a dearer route could be finished this turn; each step is then paid from the remaining movement as usual. Manual moves and other go-to orders keep their preference for a route finished this turn. A leg to Europe ends at the cheapest departure square; a return leg starts at the ship's recorded departure square or the default arrival square. The preview creates, moves and numbers no unit.

Between two colonies, route travel and its preview break equal-cost ties by a direction-independent rule, fewest diagonal steps first and then an exact order of the routes' sets of undirected steps (the route holding the greatest differing step loses), so the way back uses the same squares whenever they are also cheapest in that direction and a carrier searching again mid-leg stays on them. The map draws each such connection once per transport. Movement cost still decides first in each direction; where entry costs differ by direction, such as a road on only one end, a cheaper way back over other squares remains its own drawn connection. Ordinary go-to orders and the nearest-departure search to Europe keep their previous choice among equal routes.

**Automatic transfers.** Each actual load, unload, purchase or sale produces one row per goods entry in the owner's turn report. Include the quantity and net treasury change, combining both in a single record for a European transaction. Preserve the route name, carrier, stop number and colony as they were at the time. Reopening a save must not duplicate the entry. Passenger transport and zero transfers produce no goods entry. See the [route editor](#route-editor) for automatic stop handling.

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| ROUTE-001 | 28 / 34 | Create a named land or sea route starting from a colony. The manual limits it to four ordered destinations. The [route editor](#route-editor) allows more. |
| ROUTE-002 | 28 / 34 | The manual allows six goods per direction per stop. Akropia allows one instruction per good and stop, subject to [cargo capacity](#route-editor). |
| ROUTE-003 | 29 / 35 | Assign a ship or wagon to a route, automatically joining at its nearest reachable stop under the 2026-11-05 decision; repeat the itinerary until canceled. |
| ROUTE-004 | 29 / 35 | Edit/delete a route and explicitly cancel a carrier's route orders. |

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
approximately two-pixel pen width. See [artwork](graphics.md#food-artwork-2026-11-24).

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| COL-001 | 39 / 45 | The town commons automatically produces food plus one terrain-dependent commodity; special resources apply except Prime Timber. |
| COL-002 | 39, 44 / 45, 50 | Eight adjacent squares are workable, with at most one worker and one commodity per square. |
| COL-003 | 44 illustration / 50 | A surrounding square already used by another colony is unavailable to this colony. |
| COL-004 | 44 / 50 | Ordinary manufacturing buildings allow up to three workers simultaneously. |
| COL-005 | 36, 41 / 42, 47 | Each colonist working inside a settlement consumes two food each turn; surplus accumulates. |
| COL-006 | 33, 36, 42 / 39, 42, 48 | On accumulating 200 excess food, create a free colonist and deduct 200 food. |
| COL-007 | 41 / 47 | Stored food covers a production shortfall; one colonist dies for each turn an uncovered shortfall occurs. |
| COL-008 | 42, 57 / 48, 63 | Non-food storage is 100 per goods type initially, 200 with a warehouse and 300 with its expansion. |
| COL-009 | 42 / 48 | Food reserve is at most 199; reaching 200 produces a colonist rather than increasing permanent food capacity. |
| COL-010 | 43 / 49 | Unloading more than the warehouse can hold warns the player and asks how to proceed. |
| COL-011 | 27, 38 / 33, 44 | A non-convert colonist may found a colony on land other than mountains. |
| COL-012 | 38 / 44 | Founding suggests an editable colony name, assigns the founder to work inside, and opens the colony display. |

### Production and professions

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| PROD-001 | 45, 47, 50–54 / 51, 53, 56–60 | The seven conversion chains are lumber→hammers, ore→tools, tobacco→cigars, cotton→cloth, sugar→rum, furs→coats and tools→muskets. |
| PROD-002 | 47 / 53 | Current-turn raw output is immediately available for processing; stock covers any remaining need, and unavailable inputs limit output. |
| PROD-003 | 33 / 39 | A free colonist normally produces three manufactured goods per turn in a basic building. |
| PROD-004 | 33 / 39 | Petty criminals produce one manufactured good per turn; indentured servants produce two. Both remain useful outdoor laborers. |
| PROD-005 | 34; Skills aid card 2 / 40, 133 | All listed experts are more productive at their specialty and behave as free colonists at other work. |
| PROD-006 | 47 / 53 | The example expert blacksmith requires six ore to make six tools; three newly mined ore plus three stored ore fulfill this need. |
| PROD-007 | 33 / 39 | Native converts work outdoors and refuse manufacturing; unassigned converts return to their tribe after eight turns. |
| PROD-008 | 35, 57 / 41, 63 | Every colony produces one cross automatically, without staffing a church. |
| PROD-009 | 57 / 63 | Building a church increases cross production immediately; cathedral construction increases it further and improves preachers' output. |
| PROD-010 | 57 / 63 | Horses breed in colonies; stables increase the breeding rate. |
| PROD-011 | 46 / 52 | Amended 2026-11-15: one production table shows current-square yields; map submenus identify the receiving colony, while the colony view uses its own city. No player-facing best-field selection. |

### Construction, upgrades and building effects

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| BUILD-001 | 48–49; Building aid card 3 / 54–55, 134 | Population and prerequisites gate project admission; population must also permit completion and paid rush under the [2026-11-21 agreement](#population-during-construction-and-empty-colonies-2026-11-21). |
| BUILD-002 | 49 / 55 | Hammers accumulate; buildings needing tools complete only when all required hammers and tools are available, then consume the tools. |
| BUILD-003 | 49 / 55 | Changing construction retains already accumulated hammers and applies them to the new project. |
| BUILD-004 | 49 / 55 | Spend treasury gold to rush the current project, with the quoted cost and a cancel/accept decision. |
| BUILD-005 | 50–52; Building aid card 3 / 56–58, 134 | The initial carpenter's shop upgrades once to a lumber mill at 52 hammers/0 tools/population 3, doubling hammer output and lumber need. |
| BUILD-006 | 51, 54; Building aid card 3 / 57, 60, 134 | Fur trader's house is initial; trading post costs 56 hammers/20 tools/population 3, then fur factory costs 160/100/population 6. |
| BUILD-007 | 52, 54; Building aid card 3 / 58, 60, 134 | Adam Smith is required before starting ironworks, luxury factories, and arsenal. |
| BUILD-008 | 54 / 60 | A magazine doubles armory musket output, with corresponding tools available. |
| BUILD-009 | 54 / 60 | Arsenal uses half as many tools for a given musket output as armory/magazine. |
| BUILD-010 | 55 / 61 | A dock is required to work ocean/lake squares as fisheries. |
| BUILD-011 | 55 / 61 | A shipyard, upgraded from a drydock, enables ship construction. |
| BUILD-012 | 54 / 60 | Armory enables construction of artillery. |
| BUILD-013 | 58 / 64 | Printing press increases all colony bell output by 50%; newspaper increases it by 100%. |
| BUILD-014 | 58 / 64 | Peter Stuyvesant unlocks custom houses; the player selects which goods are automatically sold each turn. |
| BUILD-015 | 53 / 59 | Superseded by the [2026-11-21 population agreement](#population-during-construction-and-empty-colonies-2026-11-21): completed fortifications do not impose a resident floor; still-empty colonies require abandonment confirmation after Next turn. |
| BUILD-016 | Building aid card 3 / 134 | All building hammer/tool/population constants follow the chart. |
| BUILD-017 | 52 / 58 | Upgrading smith house to shop and then ironworks increases tool output for the same worker with enough ore. |
| BUILD-018 | 54 / 60 | Each luxury industry has two upgrades, each improving production. |
| BUILD-019 | 49 / 55 | When a project has enough hammers but lacks required tools, an advisor informs the player and completion waits. |

#### Population during construction and empty colonies — 2026-11-21

1. Population minima apply to constructing buildings, not to retaining completed buildings or preventing residents from leaving.
2. Apply each building's existing population requirement, including stockade/fort/fortress minima of 3/4/8. Preserve the admission check. If population drops below the requirement during construction, keep the project and accumulated resources, continue ordinary hammer production into the shared colony stock, but block completion and paid rush completion. Resume automatically once the population requirement is met.
3. A paused project remains at the head of the construction queue; do not skip it automatically. The player may reorder the queue. Completed buildings retain their effects below their former construction minimum; staffing, inputs and other gameplay preconditions still apply.
4. Retain the current population definition: workers assigned to this colony's buildings and working fields, including fishing workers. Visitors and passengers do not count. Remove the fortification population floor from voluntary departure, work cancellation, boarding, transfer and disbanding; retain the other conditions of those actions.
5. Reassignment must preserve the colony. Zero residents during the player's turn does not destroy it immediately, including after the last resident leaves or is disbanded. The player may assign a resident again during the same turn.
6. After the player presses Next turn, a colony that is still empty requires explicit confirmation that it is empty and will disappear. Only confirmed abandonment removes that empty colony; do not destroy it as an intermediate effect of moving or canceling a job. Disbanding the last resident is allowed and follows this same deferred colony-abandonment rule, in addition to the existing unit-disband confirmation.

#### Building data matrix

The reference card (PDF 134) gives hammers / tools / minimum population.
The [building definitions](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java)
apply the agreed Newspaper minimum of four.

| Manual building | Manual triple |
| --- | --- |
| Town Hall | 0 / 0 / 1 |
| Carpenter's Shop | 0 / 0 / 1 |
| Lumber Mill | 52 / 0 / 3 |
| Blacksmith's House | 0 / 0 / 1 |
| Blacksmith's Shop | 64 / 20 / 4 |
| Iron Works | 240 / 100 / 8 |
| Stockade | 64 / 0 / 3 |
| Fort | 120 / 100 / 4 |
| Fortress | 320 / 200 / 8 |
| Tobacconist's House | 0 / 0 / 1 |
| Tobacconist's Shop | 64 / 20 / 4 |
| Cigar Factory | 160 / 100 / 8 |
| Weaver's House | 0 / 0 / 1 |
| Weaver's Shop | 64 / 20 / 4 |
| Textile Mill | 160 / 100 / 8 |
| Rum Distiller's House | 0 / 0 / 1 |
| Rum Distillery | 64 / 20 / 4 |
| Rum Factory | 160 / 100 / 8 |
| Fur Trader's House | 0 / 0 / 1 |
| Fur Trading Post | 56 / 20 / 3 |
| Fur Factory | 160 / 100 / 6 |
| Armory | 52 / 0 / 1 |
| Magazine | 120 / 50 / 8 |
| Arsenal | 240 / 100 / 8 |
| Dock | 52 / 0 / 1 |
| Drydock | 80 / 50 / 6 |
| Shipyard | 240 / 100 / 8 |
| Schoolhouse | 64 / 0 / 4 |
| College | 160 / 50 / 8 |
| University | 200 / 100 / 10 |
| Warehouse | 80 / 0 / 1 |
| Warehouse Expansion | 80 / 20 / 1 |
| Stables | 64 / 0 / 1 |
| Church | 52 / 0 / 3 |
| Cathedral | 176 / 100 / 8 |
| Printing Press | 80 / 0 / 1 |
| Newspaper | 120 / 50 / 4 |
| Custom House | 160 / 50 / 0 |

### Education and skill acquisition

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| EDU-001 | 34, 56 / 40, 62 | A skilled colonist teaching for a period can pass the specialty to a free colonist, without consuming material resources. |
| EDU-002 | 56; Skills aid card 2 / 62, 133 | Schoolhouse/college/university allow one/two/three teachers and the corresponding skill tiers. |
| EDU-003 | 34, 56 / 40, 62 | Education promotes petty criminal→indentured servant→free colonist; only a free colonist then becomes a specialist. |
| EDU-004 | 34, 46 / 40, 52 | Clearing a specialty returns a specialist to a free colonist so another skill can be learned. |
| EDU-005 | 34 / 40 | A free colonist may become expert by extended experience at a particular job. |
| EDU-006 | 33–34; Skills aid card 2 / 39–40, 133 | Natives may teach eligible free colonists/servants the marked skills, while criminals cannot live among them; some New World crop/commodity skills cannot be acquired in Europe (the passage does not enumerate the complete exclusion list). |

#### Skills matrix

The skills card (PDF 133) and printed page 34 give the minimum school tier
(S schoolhouse, C college, U university). A native teaching mark is one route
to a skill. See the [hiring and education rules](#economy-production-and-education).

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

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| IMM-001 | 35, 64 / 41, 70 | Crosses from all colonies accumulate toward the next immigrant from the recruitment pool; religious activity affects immigration rate. |
| IMM-002 | 35, 65 / 41, 71 | The recruitment pool always holds three colonists; choosing/recruiting or an immigration event replaces the removed candidate immediately. |
| IMM-003 | 35, 65 / 41, 71 | Pay passage to select a candidate immediately; debit treasury and move the chosen candidate to the docks. |
| IMM-004 | 36, 66 / 42, 72 | Royal University training purchases a selected eligible expert independently of the recruitment pool. |
| IMM-007 | 66 / 72 | Repeated purchases of ships/artillery increase their European price according to demand. |

### Trade and the European market

Cargo shortcuts and partial carrier/warehouse transfers are CARGO-009/010.

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| TRADE-001 | 62 / 68 | Europe has unlimited supply/demand for listed commodities, separate bid/ask prices, and buying/selling cargo changes treasury at the appropriate price. |
| TRADE-002 | 62 / 68 | A full cargo transaction transfers up to 100 items; partial buying/selling lets the player choose an exact smaller amount. |
| TRADE-003 | 63 / 69 | Sale proceeds are reduced by the current tax percentage; displayed net gain matches the transaction. |
| TRADE-004 | 62–63 / 68–69 | The sell view uses the bid price and reports the actual net proceeds. |
| TRADE-005 | 62–63 / 68–69 | Tax treatment of purchases must be consistent with the displayed ask price and the manual's general statement that transactions are taxed. |
| TRADE-006 | 63 / 69 | Heavy sales of a commodity lower its price; little activity lets it rise. |
| TRADE-007 | 63 / 69 | Each nation's market responds to its own trade and to trade in other European ports. |
| TRADE-008 | 63 / 69 | Economic report shows quantities bought/sold and money gained/spent by goods type, including European rivals. |
| TRADE-009 | 58 / 64 | Custom houses can continue European-market trade after rebellion, when ordinary access closes. |

### Native nations, settlements, and relations

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| NAT-001 | 69–71 / 75–77 | Eight native nations—Arawak, Aztec, Inca, Tupi, Cherokee, Iroquois, Sioux, Apache—have settlements and associated braves. |
| NAT-002 | 71 / 77 | Aztec/Inca cities, Cherokee/Iroquois/Arawak villages, and Tupi/Sioux/Apache camps differ in defense, wealth, and trading goods; each nation has a stronger, wealthier capital. |
| NAT-003 | 71–72 / 77–78 | Camps/villages claim a one-square homeland radius; cities claim two; using or improving unpurchased native land increases anger. |
| NAT-004 | 72–74 / 78–80 | Track tribal anger separately from each settlement's alarm toward each European power. Local alarm also contributes to tribal anger. |
| NAT-005 | 72, 74 / 78, 80 | Population, building density, proximity, weapons, nearby soldiers, and foreign missions raise local alarm. |
| NAT-006 | 73 / 79 | Settlement alarm display shows rate by exclamation count, current attitude by color, and another provoking European power by background color. |
| NAT-007 | 72 / 78 | Attacking native people/settlements or demanding tribute increases tribal anger; capital provocations have a larger effect; violating sacred burial grounds can trigger severe hostility. |
| NAT-008 | 73–74, 78 / 79–80, 84 | Trade, gifts, missions, and time without new hostile acts reduce anger/alarm; gifts are stronger reconciliation than ordinary trade and capitals amplify reconciliation. Hostile tribes raid; improved relations can end attacks. |
| NAT-009 | 74–77 / 80–83 | Entering a native settlement offers actions appropriate to the visitor's role, such as scouting, learning, trading, demanding tribute, attacking, or missionary work. |
| NAT-010 | 75–76 / 81–82 | A scout meeting the chief learns desired goods and teachable skill, may receive information or a gift, and risks death according to tribal mood. |
| NAT-011 | 74–76 / 80–82 | Trade needs a loaded wagon or ship; coastal settlement access permits ships. A land introduction must precede opening trade with a new tribe. |
| NAT-012 | 75 / 81 | A settlement offers gold for wanted cargo; the player may accept, haggle, reject, or give it as a gift. Acceptance removes cargo and changes the treasury once. |
| NAT-013 | 75 / 81 | After selling or gifting, the settlement offers three goods for purchase; the player chooses, negotiates or rejects, then receives cargo and pays the agreed price. |
| NAT-014 | 75–76 / 81–82 | Local resources influence demand. Angry tribes/highly alarmed settlements refuse trade; restless settlements refuse ships. A village does not buy the same good on consecutive expeditions, with muskets the stated exception; ship trade is less profitable than wagon trade. |
| NAT-015 | 34, 76 / 40, 82 | Free colonists/indentured servants can learn a settlement's offered skill by living among friendly natives; petty criminals cannot, and an already skilled visitor gains no further skill. |
| NAT-016 | 76 / 82 | Soldiers, dragoons, and scouts may demand gold tribute; these roles and artillery may attack settlements. Conquest can produce treasure. |
| NAT-017 | 77 / 83 | Any colonist can be ordained in Europe or a colony with church/cathedral; expert missionaries can immigrate/be hired and perform missionary actions better. |
| NAT-018 | 77 / 83 | A missionary can establish a mission that lowers local alarm toward its nation and can worsen alarm toward rivals; display owner and expert status. |
| NAT-019 | 77 / 83 | A missionary may denounce a foreign mission; native judgment kills one missionary, with relative native attitudes affecting success. |
| NAT-020 | 77 / 83 | A missionary may pay a tribe to attack a chosen European power; price depends on mission count and attitudes to requester/target. |
| NAT-021 | 33, 93 / 39, 99 | Native people can convert and join a colony; Sepulveda increases the chance. |

### European diplomacy and rivalry

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| DIP-001 | 79, 81–82 / 85, 87–88 | European rivals build colonial economies, expand, challenge weak opponents, and contest commerce with land/naval forces. |
| DIP-002 | 81 / 87 | Attacking a rival colonist/colony or using a flagged warship against its ship declares war; sea raider attacks are treated differently. |
| DIP-003 | 81–82 / 87–88 | War persists until peace is agreed; treaties stop hostilities but can be broken. |
| DIP-004 | 82 / 88 | Adjacent rivals may initiate contact; scouts can visit foreign mayors. Negotiation can produce tribute, peace, or alliances, influenced by relative strength and attitude. |
| DIP-005 | 82 / 88 | With a substantial treasury (described as around 5, 000), foreign powers may offer a package of veteran mercenaries; accept/reject the whole group, with future offers possible after rejection. |
| DIP-006 | 82 / 88 | Jan de Witt enables trade with peaceful rival colonies by loaded ship/wagon; the visitor offers cargo for barter or sale to the rival. |
| DIP-007 | 68, 79 / 74, 85 | Advisors expose known native information, diplomatic war/peace status, and a naval inventory of cargo/location/destination; de Witt expands foreign comparative statistics. |
| DIP-008 | 91 / 97 | Before Franklin, royal European wars can affect relations between colonial powers; Franklin removes that influence. This baseline is an inference from the manual's stated exemption. |

### Land combat, naval combat, and capture

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| COMBAT-001 | 30, 80 / 36, 86 | Attempting to enter an enemy-occupied adjacent square can initiate an immediate land/naval battle. |
| COMBAT-002 | 30 / 36 | A battle consumes the unit’s remaining movement; a unit cannot continue moving in a turn in which it has fought. |
| COMBAT-003 | Aid card 1 / 132 | Unarmed colonists, wagons, treasure trains, and cargo ships cannot initiate attacks; equipment and supported specialties determine eligibility. |
| COMBAT-004 | 30–31; aid card 1 / 36–37; 132 | Resolve combat using base strengths, including soldier 2, dragoon 3, veteran soldier 3, veteran dragoon 4.5, artillery 7/5 attack/defense, and the chart's native/naval strengths. |
| COMBAT-005 | 31 / 37 | The attacker receives a 50% strength bonus. |
| COMBAT-006 | 31; aid card 4 / 37; 135 | Defender terrain modifiers follow the chart: e.g. ordinary forest +50%, hills +100%, mountains +150%; marsh/swamp and cleared terrain have their own listed values. Apply the stated exception when facing natives. |
| COMBAT-007 | 31 / 37 | Natives receive terrain ambush benefits attacking or defending in suitable terrain; colonial units receive the specified analogous benefit against royal regulars outside colonies during independence war. |
| COMBAT-008 | 31 / 37 | Veteran soldiers gain 50% strength; victory may produce veterans, and trained veterans can be obtained by education or Europe. |
| COMBAT-009 | 31 / 37 | European regulars attacking colonies receive +50% bombardment; foreign intervention can grant the colonial forces that bonus. Revolution-era colony support also supplies the stated attacker bonus. |
| COMBAT-010 | 31–32; aid card 1 / 37–38; 132 | Fortified units gain +50% defense; colony stockade/fort/fortress bonuses are +100%/+150%/+200%. |
| COMBAT-011 | 31; aid card 1 / 37; 132 | Defeated full artillery becomes damaged artillery with lower 5/3 strength. Artillery has penalties outside fortifications and fortified artillery gets +75% against native raids. |
| COMBAT-012 | 32 / 38 | Military defenders must be overcome before colony entry; even without them, attackers must defeat a group of colonists before ownership transfers. |
| COMBAT-013 | 32 / 38 | On successful capture, the colony and its inhabitants become the conqueror's and continue working. |
| COMBAT-014 | 55, 80 / 61, 86 | Naval battles can sink or damage ships and seize cargo; damaged vessels are sent automatically to the nearest repair dock, with Europe providing repair facilities. |
| COMBAT-015 | 80 / 86 | Armed ships patrol adjacent squares; passing foreign ships can be slowed or stopped, while sometimes passing undetected. Blockade positioning can obstruct harbor commerce. |
| COMBAT-016 | 81 / 87 | Coastal forts/fortresses control adjacent sea squares and fire on passing ships; larger fortifications and stationed artillery increase strength. |

#### Unit-strength reference matrix

Aid card 1 (PDF 132) gives a single strength for both roles except where
artillery attack and defense differ. See also the [combat rules](#combat-and-naval-outcomes).

| Unit / role | Manual strength | May attack |
| --- | --- | --- |
| Treasure train | 0 | No |
| Wagon train | 1 | No |
| Unarmed colonist | 1 | No |
| Seasoned scout | 1 | Yes |
| Brave | 1 | Yes |
| Armed brave | 2 | Yes |
| Mounted brave | 2 | Yes |
| Mounted warrior | 3 | Yes |
| Soldier | 2 | Yes |
| Dragoon | 3 | Yes |
| Veteran soldier | 3 | Yes |
| Veteran dragoon | 4.5 | Yes |
| Continental regular | 4 | Yes |
| Continental cavalry | 5 | Yes |
| Royal regular | 5 | Yes |
| Royal cavalry | 6 | Yes |
| Artillery | 7 / 5 | Yes |
| Damaged artillery | 5 / 3 | Yes |
| Caravel | 2 | No |
| Merchantman | 6 | No |
| Galleon | 10 | No |
| Sea Raider | 8 | Yes |
| Frigate | 16 | Yes |
| Man-o-war | 24 | Yes |

The card also specifies the veteran +50% rule, artillery damage transition, and +75% artillery defense against native raids inside a fortified colony. Those are separately assessed in COMBAT-008/011. The matrix does not invent movement allowances or construction prices absent from this card.

### Government, taxation and independence

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| GOV-001 | 84 / 90 | The Crown begins without tax and announces later increases, allowing acceptance or protest. |
| GOV-002 | 84–85 / 90–91 | Rejecting an increase destroys selected goods, increases rebel sentiment, and boycotts that commodity. |
| GOV-003 | 85 / 91 | Paying back taxes restores trade in a boycotted commodity; Fugger removes existing boycotts. |
| GOV-004 | 85 / 91 | Accumulated liberty bells and population determine national rebel sentiment and each colony’s Sons of Liberty membership. |
| GOV-005 | 86 / 92 | Colony production gains one at 50% Sons of Liberty and a further one at 100%. |
| GOV-006 | 86 / 92 | Reaching the critical Tory count reduces production by one; stated critical counts are 10 at Discoverer and 6 at Viceroy. |
| GOV-007 | 86 / 92 | After founding the first colony, accumulated bells recruit founding fathers across five categories. |
| GOV-008 | 85–86 / 91–92 | Declare independence at national rebel sentiment of at least 50%, before 1800; declaration is irrevocable. |
| GOV-009 | 87 / 93 | Declaring independence musters veteran soldiers into Continental units based on each colony’s rebel support; below 50% musters none. |
| GOV-010 | 87 / 93 | During revolution, an attacker at a colony gains support proportional to its cause: rebel percentage for rebels, Tory percentage for the Crown. |
| GOV-011 | 87 / 93 | Independence closes the home port and Europe display. |
| GOV-012 | 87 / 93 | Custom houses continue overseas trade during revolution at 50% of normal income; Jan de Witt still permits foreign-colony trade. |
| GOV-013 | 88–89 / 94–95 | Bells in a Crown-occupied colony increase Tory rather than rebel sentiment. |
| GOV-014 | 5, 88 / 11, 94 | A royal expeditionary force exists before rebellion, grows, and includes regular infantry, cavalry, artillery and warships; its size is visible in Congress. |
| GOV-015 | 88 / 94 | Royal troops receive a 50% bombardment bonus attacking colonies; rebels can ambush them in the countryside. |
| GOV-016 | 88 / 94 | On the turn after declaration, announce a bell target for foreign intervention; reaching it brings an ally. |
| GOV-017 | 88–89 / 94–95 | Intervention grants controlled war galleys and ground troops, and a 50% bombardment bonus against Tory colonies. |
| GOV-018 | 89 / 95 | After rebellion begins, a sympathetic foreign power can offer paid mercenaries. |
| GOV-019 | 89 / 95 | Win rebellion by controlling all your colonies and reducing the REF to very few troops, including those still in Europe. |
| GOV-020 | 89 / 95 | Lose rebellion if the REF holds all colonies. |
| GOV-021 | 89 / 95 | Lose rebellion if the REF holds every coastal colony. |
| GOV-022 | 89 / 95 | Lose rebellion if REF-held colonies contain at least 90% of the total population. |

### Founding-father effects

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| FATHER-001 | 90 / 96 | **Hernan Cortes:** Every conquered native settlement yields treasure, with greater amounts. |
| FATHER-002 | 90 / 96 | **Francis Drake:** Sea Raider combat strengths increase 50%. |
| FATHER-003 | 90 / 96 | **John Paul Jones:** Receive a free frigate when he joins. |
| FATHER-004 | 90 / 96 | **Paul Revere:** An undefended attacked colony automatically arms a worker from stored muskets; losing still allows capture. |
| FATHER-005 | 90 / 96 | **George Washington:** Winning non-veteran soldiers/dragoons always gain status. |
| FATHER-006 | 91 / 97 | **Simon Bolivar:** Increase Sons of Liberty membership in every colony by 20%. |
| FATHER-007 | 91 / 97 | **Benjamin Franklin:** European royal wars no longer force colonial relations; negotiation costs fall and Europeans offer peace. |
| FATHER-008 | 91 / 97 | **Thomas Jefferson:** Statesmen produce 50% more liberty bells. |
| FATHER-009 | 91 / 97 | **Thomas Paine:** All colonies gain a liberty-bell production percentage equal to the current tax rate. |
| FATHER-010 | 91 / 97 | **Pocahontas:** Reset native tensions to content and halve subsequent alarm generation. |
| FATHER-011 | 92 / 98 | **Adam Smith:** Permit factory-level industrial buildings. |
| FATHER-012 | 92 / 98 | **Jakob Fugger:** Clear existing boycott/back-tax restrictions. |
| FATHER-013 | 92 / 98 | **Peter Minuit:** No longer require payment for native land. |
| FATHER-014 | 92 / 98 | **Peter Stuyvesant:** Permit custom-house construction. |
| FATHER-015 | 92 / 98 | **Jan de Witt:** Permit foreign-colony trading and reveal more detailed Foreign Affairs information. |
| FATHER-016 | 93 / 99 | **Jean de Brebeuf:** All missionaries act as experts. |
| FATHER-017 | 93 / 99 | **William Brewster:** Choose among three immigrants when religious unrest triggers immigration; criminals/servants cease appearing for immigration. |
| FATHER-018 | 93 / 99 | **Bartolome de Las Casas:** Convert currently existing native converts into free colonists. |
| FATHER-019 | 93 / 99 | **William Penn:** Increase cross production in all colonies by 50%. |
| FATHER-020 | 93 / 99 | **Juan de Sepulveda:** Increase the probability that subjugated natives convert and join a colony. |
| FATHER-021 | 94 / 100 | **Francisco de Coronado:** Reveal every currently existing colony and its immediate surroundings. |
| FATHER-022 | 94 / 100 | **Henry Hudson:** Double all fur-trapper output. |
| FATHER-023 | 94 / 100 | **Sieur de La Salle:** New colonies receive a stockade automatically upon reaching population 3. |
| FATHER-024 | 94 / 100 | **Ferdinand Magellan:** Naval movement increases by 1 and west-edge travel to Europe becomes much shorter. |
| FATHER-025 | 94 / 100 | **Hernando de Soto:** Every unit sees two squares. |

### End conditions and scoring

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| END-001 | 11, 86 / 17, 92 | At 1800, a non-revolutionary game ends scoring but may continue without further scoring. |
| END-002 | 11, 86 / 17, 92 | An ongoing revolution can continue past 1800, but ends by 1850. |
| END-003 | 11 / 17 | Losing the last colony ends the game only from 1600 onward. |
| END-004 | 11–12 / 17–18 | Quitting does not record a score; retiring calculates a result and may enter the Hall of Fame. |
| SCORE-001 | 11 / 17 | Population contributes 1 per criminal/servant, 2 per free colonist, 4 per expert. |
| SCORE-002 | 11 / 17 | Each founding father contributes 5 points. |
| SCORE-003 | 11 / 17 | Treasury contributes 1 point per 1000 gold. |
| SCORE-004 | 11 / 17 | Each percentage point of national rebel sentiment contributes 1 point. |
| SCORE-005 | 11 / 17 | Every destroyed native settlement deducts difficulty+1 points. |
| SCORE-006 | 12 / 18 | Successful independence earns an order-dependent bonus: 100%, 50%, 25% for the described first/second/third cases. |
| SCORE-007 | 12, 89 / 18, 95 | Each bell produced after foreign intervention contributes 1 point. |
| SCORE-008 | 12 / 18 | Declaring before 1780 adds a bonus that increases for earlier declarations. |
| SCORE-009 | 12 / 18 | Hall-of-Fame ranking adjusts the score for difficulty and persists the best games. |

### Supporting persistence and information

| ID | Manual (printed / PDF) | Expected rule |
| --- | --- | --- |
| SUPPORT-001 | 8, 21–22 / 14, 27–28 | Save/load game state, including current turn; the original offers 8 manual slots and autosaves for the latest turn and decade. |
| SUPPORT-002 | 85–86, 88 / 91–92, 94 | Congress reports expose sentiment, members/recruitment, and the current REF. |
| SUPPORT-003 | 34–35, 41–42, 65, 68, 79–80 / 40–41, 47–48, 71, 74, 85–86 | Advisors expose labor, religion, colony economy, native relations, foreign affairs and naval status at the documented disclosure levels. |
| SUPPORT-004 | 16, 20–22, 79 / 22, 26–28, 85 | Inspect known terrain, units, orders, movement, treasury and colony cargo; navigate the map without issuing orders, access rules help, and see occupied-hold counts on visible foreign ships. |

## Accepted game rules

Use the following decisions where the manual leaves behavior unspecified or
Akropia deliberately differs. Provisional values can be reviewed after
playtesting. Rule adoption alone provides no verification evidence.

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

### National turn processing

Z03 covers TURN-001/002 and the [expedition calendar](#calendar-and-starting-expeditions).

1. Process present
   native participants first, then England, France, Spain and Netherlands. No
   absent participant receives a dummy turn.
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
   updates.

### Unit turn orders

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

[Progressive disclosure](ux.md#progressive-disclosure) applies to game controls,
shortcuts and their help topics. Knowledge becomes accessible when the human
player founds the first colony. Losing that colony leaves the tree accessible.

**Current player-facing rule, 2026-11-17:** [Knowledge and Agora](knowledge.md)
replace Congress, founders and Town Hall. Human confirmation purchases an
available discovery immediately when enough national owls have accumulated.
The 25 effect parameters retain their values. The catalogue uses the
reference names so that each original effect keeps its stable ID.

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
   affiliation.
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
   unit ID, and do not create free equipment. User decision (2026-10-17): after victory the emergency defender
   keeps its weapons and joins the outside garrison on the colony tile,
   vacating its job. If it is the last resident, it instead stays inside
   with its weapons so victory cannot remove the colony. This compulsory
   combat outcome is distinct from [voluntary worker departure](#population-during-construction-and-empty-colonies-2026-11-21).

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
   turn.

### Recovery and presentation

1. Keep existing manual file-based save/load; do not introduce
   an eight-slot limit. Recovery choices appear **Latest position**, **Latest
   turn**, **Previous decade**, each with date/time. Latest position retains
   the position saved on return to the menu. Latest turn is the safe human-turn-start checkpoint
   after automatic updates, before human actions. Previous decade is the same
   safe checkpoint when the displayed year first crosses a multiple of ten
   (1500, 1510, …); seasons must not rewrite it four times. The initial 1490
   start is not a previous-decade checkpoint. Keep one file per checkpoint,
   atomically replacing only its own prior valid file. Autosave off suppresses
   the turn/decade writes; retain the separately agreed menu recovery behavior.
   The persisted setting defaults to on. Inspection/cancel never writes a slot;
   retain its prior valid snapshot even after starting another game and show its
   actual game date and file modification time. A failed menu-exit write reports
   failure and keeps the current game playable for retry.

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
   without spending moves or changing state. User decision (2026-10-17): report a project waiting for tools once
   every owner turn while its hammers are complete and its tools are short.
   Identify the colony, project and current shortage each time. Opening or
   dismissing reports and Continue do not generate another report for that
   same update; stop reminders when the project no longer waits for tools.
4. Combat confirmation displays the actual participants, strengths, modifiers
   and win chance when the resolver consumes them, with Confirm and Cancel.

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
   participants lose remaining movement, restored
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

The following rules take precedence over the manual’s NAT entries for
relations with local peoples. Favour replaces tribal
anger and settlement alarm. See the [player journeys](use-cases.md#domorode-narody)
for the corresponding scenarios and coverage.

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
   they end conflicting alliances before applying war. User decision (2026-10-17): once every 20 complete rounds, select
   one random non-warring European colonial pair whose members are both before
   independence and both without Franklin. Skip the event if no pair qualifies.
   Count rounds, not each nation's turn; save/Continue must not repeat the event.
   User decision (2026-10-18): units already sharing a tile retain their positions
   when an alliance ends, including Crown-forced war or mutual-defense changes.
   They may depart; no new shared entry is permitted without an alliance.
   Combat uses ordinary adjacent tiles after separation, never a same-tile attack.
   Save/Continue preserves lawful existing overlap without relocation, deletion,
   ownership changes or renewed passage privileges.

   Player attacks retain the
   existing explicit treaty-breaking confirmation and model validation.

### Rival colony workforce

1. User decision (2026-10-17): after founding,
   the rival prioritizes food sufficient to sustain its colony, then assigns
   spare workers to legal lumber jobs. Use only its known world and the same
   job, ownership and shared-square rules as a human. If food cannot be
   sustained, use the best available legal food jobs and finish the turn
   without creating supplies; no famine immunity or optimal strategy is promised.
2. The reference acceptance horizon is ten turns after founding: in a suitable
   deterministic scenario the colony survives and produces real food and lumber.
   Save/Continue preserves actual workers and stocks. This is an agreed AI
   policy and acceptance target, not a verified result.

### Rival trade and supplies

1. Accepted by the user on 2026-10-19 for rival trading: retain 50 lumber in the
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

### Generated-world wizard

1. The new-world wizard offers four sizes (width × height) 90 × 60, 120 × 80, 150 × 100 and 180 × 120; one landmass, big islands or archipelago; editable random text seed of 1–64 Unicode code points. Climate is temperate and land share is 40%. Existing river and resource rules remain in force.
2. World choices precede player difficulty, nation and independent player name. Back retains drafts; cancel creates nothing. The saved seed, world settings and generator version identify the reproducible geography; player name and difficulty do not change it. Fixed scenarios remain separately selectable.
3. Native settlement density scales with suitable land, subject to existing spacing, valid terrain and founding-access checks. Exact generation algorithms remain implementation choices. The preceding numeric reference profile remains available to direct model callers; its historical acceptance does not verify the new wizard.

### Economy, production and education

Authored resource-overlay placement decision (2026-10-19): all land resource kinds may occur on any land terrain; fishery is valid only on ocean or lake, not the high-seas transit lane. This placement rule applies to authored maps. Generated maps use their own distribution. Food and fish use the existing GRAIN commodity; no separate fish inventory is introduced.

1. Aid-card cells remain authoritative, including zero/exceptional terrain cells
   and Newspaper population **4**. Use no smoothing
   or inferred positive yield on barren terrain. For missing resource quantities
   use 100 bonus units for pure silver and 200 for pure ore; mixed deposits have
   independent reserves of 200 silver and 200 ore under the [2026-10-20 decision](#independent-mineral-reserves). Only the matching bonus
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
   and remove them, set opening food stock to zero and recompute all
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
8. For purchase use `floor(gross×(100+tax)/100)`, sale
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

1. Sight uses Chebyshev distance (all eight neighbors): ordinary land units 1,
   scouts/wayfarers 2, ships 2; De Soto sets a minimum of 2 for units.
   User decision (2026-10-17): an owned colony
   supplies present sight over its own tile and all eight neighboring tiles
   even when every resident is inside and no unit stands on the map. Colony
   sight belongs to its current owner; explored terrain remains remembered
   after that sight is lost. Reveal the initial expedition's surroundings.
   User decision (2026-11-06): a new free-play
   expedition also remembers its continuous legal sea arrival route from the
   eastern European departure area to its starting ship, so G can offer the
   return immediately. Reveal only this route as remembered terrain, without
   extending current sight or exposing foreign units or live colony information.
   Apply this during new-game creation, never by repairing a loaded save;
   automatic travel still requires explored terrain. Retain explored terrain; current
   foreign units are visible only within present sight, no hidden updates to
   remembered intelligence. Remember a discovered colony location and last-seen
   owner/date, labeled stale outside sight; do not retain actionable ghost units
   or refresh unseen ownership, buildings, cargo or population.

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
   costs the following amounts: same port/pier zero, adjacent land-to-ship one passenger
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

### Additional rules and balance decisions

<a id="refinement-decisions-2026-10-20"></a>

#### Generated geography

Use low/medium/high land shares of 25/40/55%, each with a tolerance of five percentage points, with most land in one to three large connected masses and remaining islands. Climate shifts cold/warm latitude bands; terrain forms coherent regions. Rivers start on flat land beside uplands and run without loops towards a dry coastal buffer; the main river has 8–16 tiles, shorter rivers have 3–7. No generated river tile, including either endpoint, may be a hill/mountain or touch water in any of the eight directions. The coastal tile itself stays dry; existing saves and authored maps are not regenerated. Approximately 10% of suitable tiles receive a resource: minerals preferentially hills/mountains; timber/game/trapping forests; oasis desert; crops naturally productive terrain; fish coastal water or lakes. Exact terrain weights and generation algorithms are delegated implementation choices within these limits, checked with fixed seeds. Preserve already agreed dimensions, controls, seed reproducibility, legal arrival lanes and native-world dependencies.

#### Second-colony expansion

After releasing a founder, retain at least two residents, nonnegative food balance and food stock covering five turns of remaining residents’ consumption. Use a spare unarmed colonist, available legal transport and a known legal site. In a prepared reference scenario with site and transport available, establish the second colony within 20 owner turns; this is a test horizon, not a universal in-game deadline.

#### Independent mineral reserves

A pure silver deposit retains 100 bonus units and a pure ore deposit 200. A mixed deposit instead has two independent reserves: 200 silver and 200 ore. Extracting one resource never consumes the other: after all 200 silver bonus units are mined, all untouched 200 ore bonus units remain. Cap each actual bonus extraction by its own remaining reserve, retain baseline terrain production and persist both counts independently. No ore-first allocation of a shared reserve applies.

#### Burial-site distance ties

Find the nearest native settlement to the disturbed burial tile; if several settlements are equally near, choose one uniformly using the persisted game random state and apply the agreed anger to its nation. Select among settlements, not uniformly among nations. Record the one resolved choice so Continue or inspection cannot reroll it; with no native settlement apply no anger.

#### Interrupted go-to orders

Try another legal path to the same destination first. If none exists, pause the order, retain its destination and recheck on the next owner turn; allow explicit cancellation. A named destination that disappears or becomes hostile cancels the order. Report the pause/cancellation and its reason in persisted turn notifications, without restoring movement or advancing on load.

#### Disband equipment

On confirmed disbanding in an owned colony, return all actual equipment, including tools, horses and muskets, to that colony; outside an owned colony all equipment is lost. Confirmation shows exact quantities retained and lost. If warehouse capacity is exceeded, discard only the excess after explicit overflow confirmation; cancel changes nothing. Carrier cargo/passengers must still be unloaded first. Do not invent equipment.

#### Boarding priority

A player-explicitly prioritized willing immigrant boards before other eligible waiting passengers. Then use stable-ID order for the remaining eligible waiting groups together, retaining normal movement and hold limits; an opted-out immigrant does not board automatically.

#### Quick-transfer locations

Initially offer quick load/unload only between an owned colony and a ship or wagon. Europe continues to use explicit purchase/sale, and carrier-to-carrier transfers remain manual. Quick loading therefore never implicitly spends gold; retain the accepted tax-net ranking and partial-hold order.

#### Atlantic jettison

Permit confirmed jettison of a selected hold quantity during an Atlantic crossing as well as on map sea tiles. Change only cargo, never crossing duration, direction or other holds/passengers.

#### Unique route names

Route names must be unique within one player under normalized case-insensitive comparison after trimming surrounding Unicode whitespace; different players may reuse a name. Preserve internal spaces, accents and punctuation and the shared 64-Unicode-code-point limit. Stable route identity remains independent of the name.

#### Route goods priority

Unload before loading, and process each configured goods list in the player-visible top-to-bottom order. Allow the player to reorder entries and label this order as priority when hold space, warehouse capacity or money is insufficient.

#### Revolutionary custom-house accounting

Count actual quantities and net revenue from revolutionary custom-house exports in that nation/commodity trade totals, with an explicit revolutionary-custom-house source label. This accounting does not reopen home Europe or alter the agreed export calculation.

#### Town commons yield

Explicitly reuse the ordinary-worker baseline of the actual center terrain as the commons rule: food plus its highest positive nonfood raw-resource output, without profession bonuses. Select and persist that second commodity at founding from terrain baseline, using a fixed commodity order for ties; if no positive second output exists, produce none. Then apply the matching eligible resource effect, retaining the Prime Timber exception; a resource does not create an unrelated output. Derive and publish the complete commons table from the shared baseline instead of introducing an independent formula. Exact tie-order enumeration remains an implementation detail to document before readiness.

Implementation tie order, fixed before development on 2026-10-20: `OLIVES`, `GRAPES`, `WOOL`, `CLAY`, `LUMBER`, `ORE`, `SILVER`, following their existing raw-goods order. Choose the first highest positive terrain baseline. Forest presence is part of the actual center terrain; founding does not clear it. Persist the chosen commodity (or explicit none), rather than reselecting it on load or after terrain changes.
The derived table below is the ordinary unattended terrain baseline, before eligible overlays. It reuses `TerrainType` values, not an independent production matrix. Commons have no worker/profession bonuses; roads, plowing, rivers and worker political modifiers do not enter this terrain-baseline rule. Matching renewable overlays add their existing positive-output bonus, except Prime Timber adds nothing. Matching finite ore bonuses use the shared reserve cap and depletion, debited only on the committed owner update, never previews or loading.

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

Savannah's olives/wool tie selects olives, marsh's grapes/ore tie selects grapes, and forested desert's clay/lumber tie selects clay. An overlay cannot select a different commodity or create a zero-baseline output. The saved selection remains stable; yield uses the current center terrain's baseline for that selected commodity. These are refined rules, not runtime evidence.

#### Convert inactivity

Accumulate the convert’s unassigned turns across its lifetime up to the accepted eight-turn expiry. Assignment pauses the count but never resets it; a brief job cannot renew the deadline. Persist accumulated inactivity across Continue.

#### Settlement defense

Apply an additive settlement defense bonus to actual defenders: camp 0%, village 25%, city 50%, plus 25 percentage points for a capital. A capital city therefore gives 75%. This does not create nonexistent defenders; explain the settlement bonus separately in battle preview.

#### Overlapping homeland claims

Give each claimed tile one owning settlement: nearest settlement, then stable settlement ID. That owner receives purchase money and local effects. One purchase permanently satisfies that European player’s unpaid-use obligation on the tile, even if a later claim-owner change occurs; do not charge a hidden second claim.

#### Native ties and patrol

Among equally near reachable legal enemies, choose stable target ID. Without a target, return toward home and patrol reachable neighboring tiles in a fixed documented coordinate order, no farther than two tiles from home; without a legal step end the turn. Retain current hostility and knowledge restrictions.

#### Foreign-colony barter

One barter transaction exchanges one incoming commodity for one outgoing commodity at player-chosen quantities. Value incoming goods at the host’s Europe bid and outgoing goods at its Europe ask, settling the difference in actual gold paid by the appropriate side without the visitor’s home tax. Show both goods and the gold balance before confirmation; validate both stocks, capacities and treasuries before changing either side.

#### Foreign comparison metrics

Military strength is the sum of base strengths of living armed land units; naval strength is the sum of base strengths of armed ships; trade strength is net European-sale revenue over the last ten turns of that nation. De Witt reveals these actual aggregates only for contacted powers, not unknown nations or unit locations. Preserve the already agreed basic neutral relations overview before contact.

#### Peacetime mercenary offers

Every tenth own turn before rebellion, if treasury is at least 5000 gold, make one offer draw with probability 25%. Offer two veteran soldiers for ceil(1000 × difficulty coefficient), from the lowest-ID contacted European at peace. The offer expires at turn end; the player chooses an owned delivery port, and blocked delivery follows the accepted pending intervention-delivery policy. Keep the already accepted rebel offers unchanged.

#### European land strategy

A known wartime enemy within two tiles of a colony gives defense priority. Move available armed defenders without removing a worker necessary for food. Leave at least one defender in each threatened colony before sending an offensive force; attack only at a computed win probability of at least 60%. Rank reachable known targets by distance, then higher win probability, then stable ID. This policy does not initiate war against peaceful rivals. Prepared reference scenarios require defense response within three turns and an offensive battle within ten, without inventing resources or targets.

#### European naval strategy

Prefer visible unarmed hostile carriers, then armed legal targets with at least 60% win probability; break equal priority by distance and then stable ID. Without a target patrol known sea within five tiles of an owned port without knowledge of hidden cargo or routes. A prepared scenario with reachable commerce must produce an encounter within ten turns. Retain the existing sea raider attack exception and alliance restrictions.

#### Multiple-colony scheduling

Priority is famine prevention, immediate defense, completion of ongoing transport, supplies, export, then expansion. Prepare at most one new colony concurrently, only when every existing colony has nonnegative food balance, five turns of food-consumption reserve and its agreed tool supply target met; retain founder and population safeguards. Verify a 40-turn prepared multi-colony scenario with two colonies, one transport disruption/recovery and founding a third.

#### Native battlefield and defeat

Use the defender’s tile as the battlefield for both participants’ native ambush terrain calculation, retaining the accepted printed bonus values. A defeated native brave of any equipment variant is destroyed with its equipment, without a European-style downgrade or surviving colonist.

#### Native conquest dependents

Rehome surviving external braves to the nearest surviving settlement of the same nation, ties by stable ID; without one they remain living homeless braves and do not use a home patrol. End the mission and teaching; release the missionary and pupil without a completed skill to their nearest legal tile, using fixed coordinate ties, and report their death if no legal tile exists. Remove the destroyed settlement’s claim; another existing settlement may inherit an overlap, preserving previously purchased use rights.

#### Treasure redemption

Own-galleon delivery to home Europe pays the normal current tax but no transport fee. Royal pickup first deducts half the face value as transport charge, then applies normal tax to the remainder. Show the exact net proceeds for explicit confirmation in an owned coastal colony; collect on the next owner turn only if the train remains eligible. Declaration closes both redemption routes; existing trains remain movable but cannot be redeemed through an invented new buyer, and declaration warns of this consequence. Preserve the ordinary whole-transaction rounding convention and exactly-once removal/payment.

#### Sea Raider patrol eligibility

A sea raider may passively intercept foreign nonallied shipping even at peace when it could legally attack that ship; interception itself does not declare war. Other armed vessels intercept only declared wartime enemies, retaining the single strongest-patrol/ID rule.

#### Coastal-event order

After a legal ship step, eligible coastal forts fire in stable colony-ID order, each under its own once-per-ship/round limit. Stop remaining events as soon as a hit sends the ship to repairs. If the ship remains, resolve one patrol interception under the accepted strength/ID selection; do not duplicate either event on Continue.

#### Coronado reveal radius

Reveal each currently existing colony tile and all eight immediate neighbors once when Coronado joins. Remember terrain under normal fog rules; this is not permanent surveillance of foreign units or later colonies.

#### Crown dispatch policy

On each royal turn fill all available transport-capable war galleys from actual reserves, cycling infantry, cavalry, artillery within actual hold capacity. Target the nearest known rebel coastal colony with a legal landing, ties by stable ID and then coordinates. Recompute a blocked route at most once per turn; after three unsuccessful turns try another target, otherwise wait safely. A prepared clear-route scenario must demonstrate landing and attack within ten royal turns, without teleporting or duplicating reserves.

#### Post-intervention scoring start

Begin eligible post-intervention score bells when the help target is earned, not when delayed allied forces physically arrive. Do not count the bells consumed to reach that target again; a blocked port does not delay subsequent score accumulation.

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

## River corridors

1. For MAP-004/005/006, apply these river placement rules.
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

1. An owned colony is a ship port when at least one valid square
among its eight neighbors is water. Diagonals and isolated lakes qualify;
   ocean connectivity is not required. Ordinary founding spacing still applies,
   even though scripted test saves may contain adjacent colonies.
2. Sailing one square into or out of the port spends one ship movement point.
   Cargo, passenger identity, equipment and passenger movement are retained;
   entering the port does not itself perform the separate passenger-landing
   action. By agreement on 2026-11-21, CARGO-007 keeps passengers aboard
   until explicit individual transfer.

3. An inland colony or ordinary land is not a sailing destination. The map may
   still offer a passenger-landing action when a carried person can legally
   disembark; this does not allow the carrier onto that square. Invalid sailing
   steps and canceled previews preserve the ship and its load. A legal port
   position and remaining movement survive save/load.
4. Movement, automatic routes and AI use the same port eligibility rule.

<a id="workers-on-world-map"></a>

**Colony drag-and-drop clarification, agreed 2026-11-21:** direct transfer
between colony jobs, or from a working field to the town's outside area,
does not require a separate cancel-work command. Validate destination and
movement before replacing the old assignment. A refused release for lack of
movement opens a modal explanation and preserves the worker's job, location,
movement and stocks. Map movement commands retain their explicit-cancellation
rule. The [population and empty-city rule](#population-during-construction-and-empty-colonies-2026-11-21) applies to the same transfer paths.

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

**All colony workplaces and rejection reasons, agreed 2026-12-10:** the same
cargo-to-work gesture applies to available indoor jobs, eligible teaching and
outdoor production including fishing. Existing profession, dock, movement,
land and equipment rules still apply. The model supplies the actual rejection
reason before any transfer; the UI explains that reason and the next step
instead of claiming that the job changed. A full building is one such reason.

## Colony workers on the world map

1. Outdoor workers are visible/selectable on their actual world squares with land-work commands on the map and in the colony; fishing uses the colony controls described in item 8. Indoor building workers and the internal garrison remain inside the colony view; genuinely outside units appear on the map/Outside colony.
2. For land work, move onto the actual working square, then assign work. All map movement, including return to town, follows normal terrain costs and the unit's remaining movement points. There is no fixed one-point return cost and no special same-turn ban on another working square. With no movement points a worker cannot move to another square, but may start work on the square already occupied, including after spending the last point to arrive. Assignment itself preserves remaining points. A map movement command cannot end the job: explicitly cancel work in the context menu before moving.
3. The first yield is settled on the following Next turn, only for the final still-valid job. Assignment does not immediately add goods and canceled jobs leave no deferred harvest. Changing crop on the same square or jobs inside the town costs no movement; returning workers may take an available indoor job. This does not make movement between the town and its surrounding squares free.
4. Work assigned from a colony interior supplies that colony. For land work, map context commands repeat each eligible job once per eligible own colony in reach, explicitly naming its recipient. Fishing is assigned through the receiving colony as described in item 8. There is no hidden nearest/home-town selection. A world square still supports at most one outdoor worker and one producing colony. The world map labels only the selected worker with the receiving town, for example “Pracuje pro Utrecht”; update or remove that label when the assignment or selection changes. As agreed on 2026-11-03 after visual review, only the selected worker has this text to prevent overlapping labels; every working unit retains its `w` task sign. In another colony’s surrounding-area preview, a square worked for a different colony is completely covered by a plain gray tile, hiding terrain, worker, yield and receiving-town label. It is unavailable for assignment. Restore the ordinary preview when the square is released, based on current state. This masking applies only to the colony preview; ordinary visibility of the worker and receiving-town label on the world map remains unchanged.
5. Only people currently working for a colony consume its food, including outdoor and building workers. The receiving colony feeds its worker. Idle units inside or outside a town consume no colony food; presence or a former home alone does not create upkeep.
6. Land-work cancellation and return are available from either UI. Fishing commands are accessed through the colony. Cancellation alone does not relocate the worker. When ordinary movement cannot return the unit, it stays on its square, without teleportation. Map, colony and AI share the same assignment, position, recipient and movement balance; save/load must preserve these without duplicated yield or refreshed points.
7. An eligible own soldier on the same square defends the worker first; town walls do not automatically protect surrounding fields. Existing attacker eligibility remains the baseline. After conquest of their supplying town, outdoor workers retain the former owner's control but lose home and work; land workers remain in place and fishermen undergo the emergency relocation in item 11. This future rule supersedes transferring outdoor workers with the town. Internal resident capture and independent field capture keep their existing rules.
8. **Agreed fishing interaction, 2026-11-03:** a Dock in the receiving colony enables local fishing within its working reach. The same worker appears in a working boat on the water square, without free naval travel. Assign fishing in that colony. A single map click only selects the worker; a double click opens its colony. Cancel work is available from the worker context menu and performs the paid return to its colony. A tooltip explains where fishing is managed. Production and food belong to that colony. Fishing assignment remains a colony operation; map cancellation is the explicit paid return.
9. Each voluntary fisherman transfer from colony to a valid water working square, between valid water working squares, or back to the colony costs one movement point. Zero points prevents the transfer. Canceling fishing now requires this paid return; if it is unavailable, the job, position and movement remain unchanged. This does not grant navigation beyond the receiving colony’s working reach.
10. Only ships otherwise eligible to attack may attack a fisherman on water. A defeated fisherman is captured by the attacker and put into that attacking ship’s cargo as a transported person if its normal capacity allows it. End the former job and colony affiliation and change the captured person’s owner. If the ship cannot carry the person, the fisherman drowns and is removed; do not discard existing cargo to make room. An eligible own combat ship on the same square defends the fisherman first, using the shared combat rules for defender selection.
11. On loss of the supplying colony or local fishing access, automatically relocate the fisherman to the nearest free land square outside any town. Retain the former owner, remove work/home and set remaining movement to zero; the survivor becomes an ordinary idle land unit controlled from the map. This is an explicit emergency exception to voluntary movement and also works from zero remaining points. If no eligible free land exists, the fisherman drowns and is removed.
12. Both drowning outcomes notify the player who lost the person once when the outcome is resolved. Explain whether defeat with no room on the attacking ship or loss of fishing access with no free land caused the loss, and identify the location/colony as applicable. The outcome must be understandable without sound. Capture, evacuation and drowning leave no stale worker, job, production or food consumption; loading a save must not replay a resolved notification. Existing yields, manufacturing ratios, storage, work reach and diplomacy remain the baseline unless an agreed rule above changes them.

## Shared colony working squares

The colony interior assigns work to its own colony. Map commands offer each eligible receiving colony. See [workers on the world map](#workers-on-world-map) for movement and assignment.

1. Each world square may supply outdoor production to at most one colony, regardless of owner. The eight local field slots do not grant separate rights to the same square. Releasing a worker makes that square available again, subject to the existing founding availability rules (valid map square, no colony center and no foreign map unit).
2. Apply the [movement and assignment rules](#workers-on-world-map) during the owner’s prepared turn. Recheck worker ownership, target, crop and equipment return before changing the old job or warehouse. Reject stale actions without partial changes. A canceled drag changes nothing.
3. Changing the crop keeps the same worker and square, with exactly one output contribution. The UI obtains admissible destinations from the model, explains unavailable shared squares and rechecks state when applying a drag or crop selection. The current job-selection contract is [below](#colony-job-choices-and-yield-previews).
4. Saved assignments must be unambiguous: one outdoor worker per world square, one job reference per worker, an existing worker of the matching owner, and agreement between its saved place and its field reference. Reject contradictory data before exposing or replacing the game. Do not relocate workers, discard conflicting records or modify the file being opened. Valid saves retain identities, crops and unique production. Load and Continue explain a validation failure, retain the current game and stay on the current screen.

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
   [unit-work UX](ux.md#volba-prace-kolonisty).

### Local diagnostic logs

1. Updated by explicit agreement on 2026-11-18: keep local diagnostic logs outside saved games, with three rotating files and a 5 MiB rotation threshold. Preserve standard Java stack traces including messages, causes and suppressed exceptions without filtering or truncation; a single record may exceed the threshold. Player text or paths present in exception messages are retained. Nothing is transmitted automatically. See [local diagnostics](diagnostics.md) for the authoritative behavior and evidence.

## Mediterranean goods naming

Use the following names throughout the game. Trading, recipes, profession
bonuses and equipment costs retain their meanings.

| Manual | Akropia |
| --- | --- |
| Corn | Grain |
| Sugar | Olives |
| Tobacco | Grapes |
| Cotton | Wool |
| Furs | Clay |
| Rum | Olive oil |
| Cigars | Wine |
| Silk | Cloth |
| Coats | Amphorae |
| Muskets | Weapons |
| Crosses | Torches |
| Bells | Owls |

 the Current identifiers are `GRAIN`, `OLIVES`, `GRAPES`, `WOOL`, `CLAY`, `OLIVE_OIL`, `WINE`, `CLOTH`, `AMPHORAE`, `WEAPONS`, `TORCHES` and `OWLS`. Professions: `MASTER_OLIVE_GROWER`, `MASTER_GRAPE_GROWER`, `MASTER_SHEPHERD`, `EXPERT_CLAY_DIGGER`, `MASTER_OIL_MAKER`, `MASTER_WINEMAKER`, `MASTER_POTTER`, `MASTER_WEAPONSMITH`. Building tiers: `SMALL_WINERY`/`WINERY`/`LARGE_WINERY`, `SMALL_OIL_PRESS`/`OIL_PRESS`/`LARGE_OIL_PRESS`, `SMALL_POTTERY`/`POTTERY`/`LARGE_POTTERY`. Resources: `CLAY_PIT`, `PRIME_WOOL`, `PRIME_GRAPES`, `PRIME_OLIVES`; their compact saved map codes `tr`, `pc`, `pt`, `ps` are unchanged.

<a id="r-0396-ship-destinations"></a>

### Named ship destinations — agreed 2026-11-02

1. A player orders a single Go to voyage to Europe or an owned port, continued across owner turns and save/load. Arrival ends the order and adds one persisted Turn report entry identifying ship and destination. Loading never advances travel or duplicates events.
2. If no legal alternative path exists, or the destination port disappears or ceases to be owned, end this ship order and wait for a new player order. Report ship, destination and specific reason once. A named ship journey does not retry automatically after temporary blockage. Other go-to variants keep their own rules. Exhausted movement points are normal turn waiting, not a failed voyage. No automatic combat, trade, unloading or return journey is introduced.

<a id="ship-voyage-notifications"></a>
### Ship voyage notifications — agreed 2026-11-03

1. A single ordered voyage reports actual arrival at its chosen destination once, identifying ship and destination. Passing through another port produces no arrival notification.
2. Automatic-route arrivals, including scheduled stops, produce no player-facing arrival notification. Internal arrival events may remain and are ignored by the notification presentation.
3. Inability to reach the selected destination remains visible for both single voyages and automatic routes, with ship, destination and a specific reason, including loss of destination ownership where existing access rules forbid arrival. Normal movement exhaustion is not failure; the same unresolved obstruction must not repeat the same warning every turn.
4. Evaluate the actual outcome after relevant state transitions; a transient idle state must not imply that an automatically continuing ship needs orders. Cancellation or replacement is not a failed voyage. Loading must not duplicate processed notifications.

<a id="route-editor-2026-11-06"></a>

### Route editor

1. The route editor groups stops, carriers and goods. Changes take effect directly.
2. Touch-and-go versus wait-until-unloaded/loaded mode applies to the whole route, not separately to each stop. Waiting must respect warehouse capacity and available stocks; a mixed stop requires completion of both unloading and loading.
3. Unload before loading. Both operations follow the colony’s goods icon order. Load until the carrier is full, without quotas or equal allocation.
4. Cells cycle ignore → load → unload → ignore for each destination and transportable good. The matrix therefore has one instruction per good at a stop. The same matrix includes the existing home port for sea routes: loading buys and unloading sells. Sell before buying, use fixed icon order for both, and preserve existing prices, taxes and trade preconditions. Insufficient money can keep a carrier waiting in the wait-until-complete mode; touch-and-go performs available legal transactions and continues.
5. The route has no four-stop or six-goods limit. Destinations must be legal, and the carrier’s capacity still applies.
6. To leave a waiting stop, the player can change the route mode or remove the carrier from the route.
7. Confirmed by the user on 2026-11-06: top up partially filled holds of goods marked for loading to their actual capacity. Ignored cargo stays aboard and occupies capacity. Filling available capacity is sufficient; loading every selected commodity is not required. At an unload-only stop, leave after unloading all designated cargo without requiring a full carrier, as soon as movement allows. A stop with no instructions has no transfer condition to wait for.

### Route editor direct editing — agreed 2026-11-16

1. Each completed station, cargo or mode edit applies immediately through the existing model operation. Back/Escape and switching routes preserve it; there is no whole-route Save/Cancel stage. Invalid edits restore stored settings with a reason. Editing orders does not execute transfers or movement, and carriers retain the existing next-stop adoption rule.
2. The one-off stop-processing form is removed. Automatic routes and ordinary manual cargo/market operations remain available. The [current UX contract](ux.md#trade-route-direct-editing) owns layout, icon behavior and navigation.

### Carrier destination and route deletion — agreed 2026-11-17

1. Each carrier's Destination dropdown lists the route stops in travel order. Selecting a stop immediately changes only that carrier's target from its current position. Movement and stop processing still follow normal turn rules. Choosing the current town processes its ordinary cargo instructions at the next route processing opportunity; an already processed visit cannot repeat transfers.
2. Removing the selected destination redirects the carrier to the next surviving stop in the previous cyclic order, wrapping after the last stop. After reaching the selected destination, normal route order resumes. The existing prohibition on removing the final stop remains.
3. Delete trade route opens a modal confirmation. Confirm deletes and releases carriers under the existing rules; Cancel, Escape and closing the dialog leave the route intact. See the [route controls](ux.md#trade-route-direct-editing).

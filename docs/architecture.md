## Důvody odmítnutí práce z lodě — 10. prosince 2026

`model.ColonyWorkProblem` pojmenovává důvod odmítnutí pracovního přesunu.
`Colony` vlastní způsobilost pracovníka a vrácení výstroje;
`ConstructionSlot` a `ColonyField` přidávají podmínky konkrétního místa.
Způsobilost učitele se ověřuje i před vystoupením z lodě; dotazy na výukové
kurzy nadále vyžadují skutečné obyvatele kolonie.
Dotazy `canAccept` i zobrazené důvody používají stejnou kontrolu.
`gui.screen.colony` pouze překládá výsledek; nepřebírá pravidla pohybu,
profese ani skladové kapacity. Odpovědnosti balíčků se nemění.
[Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L456).

## Identita pojmenovaných jednotek — 6. prosince 2026

`model.UnitNames` vlastní oba katalogy, výběr volného jména a validaci textu
s globální jedinečností. `model.unit.UnitFactory` při vzniku přiřadí jméno
z volných položek; při obnově použije výhradně uloženou identitu.
`AbstractUnit` jméno uchovává nezávisle na typu a vlastníkovi, `UnitPo` je ukládá.
`Model.make` ověřuje všechny uložené názvy před vytvořením živých jednotek.
`ReferenceExpedition` vytváří pojmenované počáteční jednotky; připravené
scénáře mají aktuální schéma bez migrace hráčských save. GUI zobrazuje identitu
spolu s přeloženým typem. `gui.LocalizationHelper` formátuje konkrétní
jednotku a podmiňuje diagnostické ID sdíleným `DeveloperMode`.
Individuální události v `model.turnevent` uchovávají také jméno a profesi
v okamžiku události; `TurnEventPo` je ukládá a načtení je validuje.
Hlášení nepotřebuje dohledávat již zaniklou jednotku. Balíčky ani směr závislostí se nemění.
[Pravidla](gap-analysis.md#unit-personal-names),
[přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L671).

## Správa běžné partie bez kampaní — 26. listopadu 2026

1. `model.game` vlastní `GameModel`, vytvoření a obnovu partie přes
   `GameModelDao` a převod výsledků na zprávy přes `GameEvents`.
   `model.game.po` vlastní obálku uložení, archiv, metadata a obnovu.
   Balíčky `model.campaign`, jeho úložiště postupu a `gui.screen.campaign`
   byly odstraněny, stejně jako registry misí a jejich dílčí cíle.
2. Herní pravidla nadále vlastní společný model. `GameEvents` posílá
   `EventGameFinished` a `EventShowMessages`; GUI `GameEventListener`
   zobrazuje výsledek, zaznamenává skóre a vrací hlavní menu.
   `GameVictoryCue` rozhoduje o zvuku vítězství. Nová závislost modelu
   na GUI nevzniká. Panel cílů ukazuje běžné cíle nezávislosti.
3. Výukové mapy nejsou distribuované prostředky. Tři staré světy jsou
   ponechány pouze jako testovací fixture; obecné autorské scénáře,
   demo a editor map zůstávají podporované.

# Odpovědnosti Java balíčků

Tento přehled určuje, kam v Akropia patří nová změna a které části mají
spolupracovat. Před zadáním práce vybrat vlastníka pravidla a dotčené balíčky
z této mapy; není potřeba pokaždé znovu odvozovat rozdělení celé hry ze zdrojů.
Konkrétní metody a jejich volající je před úpravou stále nutné přečíst.

**Mapa založená na stavu k 11. říjnu 2026; hranice modelu aktualizována
13. října 2026 v [R-0011](requirements/done/R-0011.md).** Mapa vychází ze zdrojů revize
[`dba28604`](https://github.com/jajir/microcol/commit/dba286043459eef872f5ef561e0da753417cdb3e).
Popisuje současné umístění kódu a hranice pro další změny. Známé odchylky
jsou uvedené níže; samotný zápis je neodstraňuje.

## Kalendář výpravy — 18. listopadu 2026

`model.Calendar` vlastní sedmidenní měsíce, rok o 84 dnech, období a převod
historických kol na roky. `model.store.CalendarPo` uchovává výslovný limit
kol mise nezávisle na zobrazovaných rocích. GUI datum pouze překládá a zobrazuje;
první tah mise se rozpoznává podle počtu odehraných kol. `Player` ukládá rok
i přesné kolo vyhlášení nezávislosti; `ResultScore` zachovává bonus podle kol.
Zmrazený `GameResult` i položka `HallOfFameEntry` ukládají vedle roku také
`declarationTurn`; při načtení počítají bonus z tohoto kola, nikoli z roku.
Odpovědnosti balíčků se nemění. Viz
[pravidla kalendáře](gap-analysis.md#calendar-and-starting-expeditions).

## Domorodá přízeň a vlastnictví půdy — 20. listopadu 2026

Místní alarm a hněv národa nahrazuje jediná tabulka
`model.NativeFriendships`. Tento model vlastní přízeň, jedinečného přítele,
jednorázový účinek misionáře a uložený čtyřicetikolový interval konvertitů.
`LandOwnership` odděluje jediného vlastníka políčka od domorodého nároku a
trvalého zaplacení. `Model` validuje akce před mutací a spojuje práva s pohybem,
koloniemi a prací; UI a AI čtou stejné dotazy. `store.NativeFriendshipPo` a
`store.LandOwnershipPo` ukládají tento stav bez migrace starších hráčských save.
Starší popisy rušených mechanismů níže jsou historické; aktuální kontrakt je v
[pravidlech vztahů](gap-analysis.md#native-and-european-relations).
Lokální přejímku dokládá [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510); plná regrese je samostatná.

## Dokončení stavebního projektu — 23. listopadu 2026

`ColonyBuildingQueue` po běžném i placeném dokončení vysílá modelovou
`ColonyProjectCompletedEvent` s kolonií a dokončeným projektem. Událost následuje
až po změně budovy či vytvoření jednotky, odečtení surovin a odebrání projektu
z fronty; u nákupu také po zaplacení a aktualizaci evropského obchodu.
Odmítnutá operace ani nedokončená stavba ji nevysílají.
`ModelListenerImpl` doručuje událost vlastních kolonií na JavaFX vlákně,
při zpracování tahu až po jeho dokončení. `PanelColonyStructures` vymění
kartu dokončené rodiny budov a obnoví produkční údaje ostatních karet.
`ColonyPanel` obnoví související zásoby, pole, jednotky, přehledy a otevřenou
frontu. Pokladna nadále používá `GoldWasChangedEvent`. Model nezná GUI;
odpovědnosti balíčků se nemění. Přejímku zaznamenává
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2127).

## Kam patří nová změna

| Otázka | Vlastník |
| --- | --- |
| Co hra dovoluje, kolik akce stojí a jak změní svět? | `model` a jeho příslušné podbalíčky. |
| Kterou povolenou akci zvolí počítačový hráč? | `ai`. |
| Jak člověk akci najde, vyvolá, zruší a uvidí výsledek? | `gui` a příslušná obrazovka. |
| Co musí zůstat zachované po uložení a načtení? | Herní objekty spolu s `model.store`; obálka hry v `model.game.po`. |
| Jak vznikne partie a její výsledek? | `model.game`; společná pravidla zůstávají v modelu. |
| Jak se text přeloží a jak se vybere obrázek? | `i18n`, respektive `gui.image`; význam herního výsledku zůstává v modelu. |
| Jak ověříme pravidlo a skutečnou cestu hráče? | Modelové testy a `akropia-test` podle [funkčního kontraktu](functional-tests.md). |

**Stav hráče patří do modelu pro člověka i robota.** `Player`, `PlayerHuman`
a `PlayerKing` popisují hráče a jeho herní stav. Strategie počítače patří do
`ai`, rozhodnutí člověka přichází přes UI. Povolení akce a její účtování mají mít
jednu společnou implementaci, kterou používá tlačítko, klávesa i AI.
Název `PlayerHuman` dnes neznamená výhradně člověka: `Player.make` tuto třídu
vytváří i pro počítačové kolonizační hráče podle příznaku `isComputer`.

### Platnost herní akce a výjimky

Model ověří všechny herní podmínky před první změnou stavu. Neplatné množství,
vlastnictví, poloha, zdroj nebo kapacita vyvolají výjimku; zamítnutá akce
nesmí provést část převodu. Používat existující výjimky a kontroly modelu
(`IllegalArgumentException`, případně `IllegalStateException`), bez vazby
na GUI. Chybějící programový argument zůstává chybou volajícího.

UI předem získá dovolené možnosti z modelu, omezí nabídku a zabrání potvrzení
neplatné akce. Nevytváří vlastní kopii výpočtu pravidla. Zrušení nevolá
měnící operaci. Model při provedení zkontroluje živý stav znovu; pokud se
během dialogu změnil, UI převod neprovede a vysvětlí výsledek. Zachytává
konkrétní očekávané zamítnutí, nikoli libovolnou programovou výjimku.

Každá měněná podmínka má modelové hraniční testy a odpovídající ochranu
skutečné cesty hráče v UI. Test modelu dokládá výjimku i nezměněný stav;
UI test dokládá omezenou nabídku, zrušení či srozumitelné odmítnutí a zásoby.

```text
gui: volba člověka ───┐
                     ├──> model: ověření a provedení akce
ai: volba počítače ───┘
```

Existujícím příkladem je pohyb: [GameModelController](../akropia-game/src/main/java/org/akropia//gui/event/model/GameModelController.java)
i [SimpleAiPlayer](../akropia-game/src/main/java/org/akropia//ai/SimpleAiPlayer.java)
volají `Model.moveUnit`. Diagram vyjadřuje hranici pro herní operace;
neznamená, že všechny současné akce už používají totožnou cestu.

### Evropské vztahy a životní cyklus hry

Implementované [R-0026](requirements/done/R-0026.md) ukládá jeden vztah míru/války
pro každou neuspořádanou dvojici kolonizačních hráčů. `Model` kontroluje živou
hru, aktuálního aktéra a registrované objekty hráčů; `EuropeanRelations` vlastní
úplnost dvojic a očekávaný předchozí stav. `model.store` uchovává interní klíče
hráčů, nikoli upravitelné zobrazované názvy. Královské hráče určuje jejich role.
Chybějící vztahy se při načítání nedoplňují odhadem.
R-0087 přidává uloženou nepotvrzenou mírovou nabídku v téže dvojici.
`Model` určuje viditelný sousední kontakt kolonisty, sílu armád a cenu;
`PeaceOffer` drží podmínky nabídky. Potvrzení znovu ověří kontakt, válku,
síly, pokladny a Franklina před jediným převodem zlata a uzavřením míru.
Členství Franklina při vstupu do běžné aktualizace hráče připraví nabídky
až po aktualizaci kolonií a jednotek. Existující nabídku v libovolném směru
zachová. Uložený `TurnEventPeaceOffer` pouze oznamuje novou nabídku;
zobrazení hlášení ani Continue nevyjednává a nepřevádí zlato.
GUI nabízí potvrzení, zrušení a odložení; načtení samo nabídku nepřijme.
R-0089 rozšiřuje stejného vlastníka o spojenectví, nabídku za 200 zlata,
historii skutečné agrese a čekání po ukončení. `Model` plánuje důsledky obrany
spojence před mutací boje; událost královské války zpracuje `GameManager` po
ukončení celého kola. Uložené číslo zpracovaného kola brání opakování při Continue.
`EuropeanRelations` drží pro bývalé spojence doklad společného pole;
`UnitStorage` ověřuje každou dvojici vlastníků přes pravidlo modelu. Doklad
povoluje zachování existující pozice při načtení, nikoli nový vstup. Ukládání
vynechá pole, kde již obě strany nestojí; načítání odmítne neplatné doklady.
Tyto cesty se ověřují v cílených testech R-0089; plná regrese náleží hranici dávky.
R-0088 používá stejný kontakt a vojenskou sílu pro tribut. `EuropeanRelations`
ukládá samostatný návrh tributu a poslední potvrzený požadavek dvojice;
`Model` před platbou ověří roli, deset tahů čekání i nezměněné podmínky.
Potvrzené odmítnutí zahájí stejné čekání, ale nemění zlato ani vztah.
Sdílený dotaz `Model.areHostile` odděluje diplomatické oprávnění od obsazení
polí cizími jednotkami. Cizí mírová jednotka nadále brání vstupu a vylodění.
Králové nemají evropský záznam míru/války; dotaz pro ně zachovává dosavadní
nepřátelství k cizím vlastníkům a vznik/řízení královských sil zůstává v cestě
vzpoury. AI používá stejné útočné a pohybové dotazy jednotek jako modelový
příkaz. Potvrzené porušení smlouvy útokem propojuje rozpracované R-0028,
jak je popsáno níže.
Před vstupem do dobývaného přístavu `Colony` naplánuje únik všech cizích
nepřátelských lodí. Neutrální obsazení nebo chybějící bezpečné sousední moře
útok odmítnou před losem, spotřebou pohybu či změnou vlastníka. AI používá
tentýž útočný dotaz jako hráč. Samotný pohyb cizí kolonii nedobývá;
převzetí následuje pouze po vyhraném boji. Dobývající jednotka zůstává na mapě.


`GameManager` odlišuje zahájení, dosažený herní konec a zahození instance přes
`Model.stop()`. Zastavení zneplatní další akce před oznámením posluchačům;
zahájený stav zůstává dostupný pro čtení a uložení. Výsledek herního konce
se ukládá jako `gameFinished`, aby načtení nepovolilo další tah. Samotné
zahození instance se neukládá: běžnou rozehranou pozici lze načíst do nové
instance. Integrace AI/UI a výsledky ověření jsou vedené v R-0026; tento popis
není potvrzením dokončení celého požadavku.


### Daňové rozhodnutí a bojkot (R-0102)

`Player` vlastní jediný `TaxState` kolonizačního národa: sazbu, četnost
požadavků, čekající rozhodnutí a dluhy podle zboží. Královský adaptér čte
stejnou sazbu. `TaxDemand` a `TaxProtest` popisují potvrzovaný výsledek;
model znovu ověřuje jeho platnost před změnou zásoby, podpory a dluhu.
`GameManager` rozlišuje uložitelnou pauzu po přistěhovalectví a před produkcí.
Vyřešení daně pokračuje zbývající přípravou, neopakuje příchody ani aktualizace.
`model.store` ukládá výslovná současná data; načtení nedoplňuje chybějící stav.

Bojkot kontrolují skutečné operace nákupu/prodeje, vybavení a dovozu nástrojů
pro dokončení stavby. Aritmetická cenová nabídka zůstává dostupná také pro
revoluční výjimku celnice; běžný vývoz bojkot respektuje. GUI zobrazuje společné
modelové možnosti, odložení a návrat k rozhodnutí. R-0103 přidává
`TaxArrearsQuote` a modelovou platbu jediného dluhu: ověřuje aktéra, částku,
generaci požadavku a pokladnu. Dluh odstraní před oznámením změny zlata,
aby posluchač viděl úplný výsledek a nemohl stejnou platbu opakovat.
`BackTaxDialog` zobrazuje nabídku, zrušení a očekávané zamítnutí; ceny trhu
nemění již uloženou výši dluhu.
Cílené ověření a hranice přijetí jsou vedené u [R-0102](requirements/done/R-0102.md).

### Prozkoumaný terén a současný dohled (R-0070)

`Visibility` uchovává trvale prozkoumaný terén. `Player.isCurrentlyVisible`
odvozuje současný dohled ze živých vlastních jednotek a okolí vlastních kolonií;
`Player` vlastní poslední pozorování cizích kolonií v neměnném `ColonySighting`.
`Model` aktualizuje pozorování při herních změnách, zatímco dotazy GUI jsou
jen pro čtení. `model.store.ColonySightingPo` ukládá polohu, název, vlastníka
a tah pozorování; načtení nepřepisuje údaje o skrytých koloniích živým stavem.
Mapa, panel a tooltip používají stejný povolený pohled. Cizí jednotky se mimo
dohled nezobrazují; zapamatovaná kolonie má označení posledního pozorování.
`Player.getObservedOccupiedHolds` (R-0205) je společný čtecí dotaz pro počet
obsazených prostorů cizí lodi v současném dohledu; nevrací náklad ani pasažéry.
`model.FleetReport` (R-0202) z něj čte počet obsazených prostorů jen u viditelných
cizích lodí a své lodě popisuje přes `LaborLocation`, `PlaceHighSea`,
`PlaceShipRepair` a `CargoSlot`; přehled nic nevytváří ani nepřesouvá.
Filtrování událostí brání skrytým pohybům a cizím bojům prozradit neviditelná
místa animací. Útočný dotaz modelu požaduje současný dohled.
Stav ověření vede [R-0070](requirements/done/R-0070.md).

### Uložená obtížnost (R-0064)

`model.Difficulty` a neměnná hodnota v `Model` jsou společným zdrojem obtížnosti
pro všechny národy a budoucí pravidla. `ModelPo` ukládá její identitu;
chybějící nebo neznámá hodnota se odmítá před výměnou rozehrané hry.
`GameModelDao` nastaví volbu nové partie před sestavením modelu, zatímco
`LocalizationHelper` pouze překládá názvy pro nastavení a herní panel.
Nové partie mají výchozí Conquistador; načtené hry nemají náhradní výchozí
hodnotu. Číselné účinky a stav ověření mají své vlastní požadavky;
[R-0064](requirements/done/R-0064.md) přijímá pouze volbu a kontinuitu profilu.

### Volitelné cíle freegame — 2026-11-16

`model.FreePlayObjectives` vlastní neměnný výběr cílů, průběžné dotazy a uloženou
historii získání a ztráty poslední kolonie. `Model` vyhodnocuje cíle všech národů
na dokončených akčních hranicích; `GameManager` přeskočí vyřazené národy a uzavře
jediný výsledek. `ObjectiveResult` uchovává neměnná metadata cílů vedle skóre v
`GameResult` a `HallOfFameEntry`. `model.store` ukládá jejich hodnoty, UI pouze
zobrazuje společné dotazy. Freegame nemá hranice 1600/1800/1850; kalendář může
ukončit pouze časově omezenou misi. [Pravidla](free-play-maps.md#cile-a-konec-volne-hry).

### Ukončení a odchod ze volné hry (R-0194)

`Model.getRetirementQuote` nabízí ukončení (Retire) jen v běžící bodované volné
hře, pro lidskou koloniální velmoc na jejím tahu a bez čekající volby, i když
svou vzpouru už vyhlásila. Mise a dokončená hra ji nenabízejí; vzpoura, kterou už rozhodl konec, ji také nenabízí. Ukončení
rozhlášené vzpoury zmrazí aktuální skóre bez bonusu za nezávislost.
`RetirementQuote` je neměnný náhled: u živé hry je to aktuální `ResultScore`,
u nepřerušeného pokračování zmrazený výsledek s původní identitou. `Model.retire`
před změnou porovná náhled s živým stavem; zastaralé nebo opakované potvrzení
vyvolá výjimku bez zápisu. Živé ukončení zmrazí jediný `GameResult` se stavem
`FINAL` a důvodem `REASON_RETIRED`; pokračování zachová zmrazený výsledek. Odchod
(Exit) zůstává beze změny a nezapisuje žádné skóre. Ověření je vedené v
[R-0194](requirements/done/R-0194.md) a [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17438).

### Kruhové automatické ukládání (R-0432)

`model.game.po.SavedGames` vlastní společný adresář, validaci ručních
názvů a výběr z deseti automatických slotů. `SaveMetadataPo` uchovává pořadí
úspěšného automatického zápisu ve stejném archivu. `GameModelDao` zapisuje
snímek atomicky přes `GameModelPoDao`; nenásledují kopie posledního tahu ani
desetiletí. `PersistingService` zachovává bezpečnou hranici tahu, potvrzení
ručního přepsání a Pokračovat. Pravidla a stav přejímky vlastní
[R-0432](requirements/done/R-0432.md) a [pravidla ukládání](save-load-navigation.md#nazvy-a-adresare-schvalene-8-listopadu-2026).

### Bezpečné odmítnutí načítané hry (R-0067)

`GameModelPoDao` čte soubor bez oprav a zápisu. `GameModelDao` kontroluje
povinnou strukturu; `Cargo` odmítá prázdné položky a `WorldMapPo` neúplnou
či nesprávně rozměrnou mřížku terénu. DAO sestaví kandidáta běžným modelovým načtením ještě před
výměnou rozehrané hry. `GameController` převádí chyby čtení, JSON a odmítnutá
data na existující lokalizovaný dialog a neúspěšný výsledek. Načíst/Pokračovat
pak ponechají předchozí obrazovku a umožní další pokus. Chyby spuštění již
sestaveného kandidáta leží mimo tento blok; nejsou hlášené jako vadný soubor.
[Evidence R-0067](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14021) odlišuje
ověřené případy od úplné přejímky.

### Referenční výpravy (R-0066)

`model.game.ReferenceExpedition` sestavuje nový model ze samotného terénu,
obtížnosti a identity `EuropeanNation`. Nepřebírá jednotky, kolonie ani průzkum
zdrojového scénáře. Před sestavením ověří čtyři odlišné východní námořní starty
s vodní cestou k pobřeží. Vlastnictví, vybavení, náklad a mírové vztahy používají
běžné modelové struktury; pořadí tahů a AI zůstávají společné.
`GameModelDao` tuto cestu vybírá pouze pro `FreePlayMap.REFERENCE`.
Tři autorské scénáře se načítají dál beze změny. R-0063 předává z nabídky typovaný národ přes aplikační a herní řadič do DAO.
Autorské scénáře přijímají pouze Nizozemsko; nekompatibilní volba se odmítne
před výměnou rozehrané hry. Referenční profil přijímá všechny čtyři národy.
Jméno hráče zůstává nezávislé na interním národním klíči. Stav ověření uvádí
[evidence R-0066](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13940).

### Kandidáti a placená cesta do kolonií (R-0075)

`RecruitmentPool` patří jednomu koloniálnímu hráči a drží tři tokeny
kandidátů, jejich typy a samostatné počty placených a získaných přistěhovalců.
`RecruitmentOffer` je neměnný snímek konkrétního poolu a ceny; `Player.recruit`
před jedinou změnou ověřuje živou hru, vlastníka, kandidáta, cenu, peníze
a dostupnost nových identit. Výsledkem je jedna jednotka na molu a výměna
jediného kandidáta. Nákup odborníka používá nadále oddělenou operaci `buy`.
`RecruitmentPo` a `RecruitmentCandidatePo` ukládají explicitní stav;
načtení nikdy nelosuje náhradní kandidáty. Novou nabídku vytvářejí pouze
cesty zahájení nové hry. `UnitLaborer` zachovává služebníka/trestance přes
vybavení a přepravu; `ConstructionSlot` sdílí jejich výrobní úpravu mezi
náhledem, skutečným výstupem a spotřebou vstupů.
R-0076 doplňuje přičítání skutečného přírůstku pochodní z `Colony.startTurn`
do národního poolu a vyřízení dosažených prahů v evropské fázi příštího
`Player.startTurn`. Místní sklad pochodní zůstává evidencí produkce; jeho
kumulovaný obsah se znovu nepřičítá. Čtecí dotazy UI příchozí nevytvářejí.
Brewsterův účinek
vyžaduje skutečné členství z R-0104. Stav přejímky vede [R-0075](requirements/done/R-0075.md).

### Ceny opakovaných nákupů (R-0077)

`Player` vlastní počty nákupů podle typu a výpočet aktuální ceny; `UnitType`
zůstává zdrojem základní ceny. `PlayerPo.unitPurchaseCounts` ukládá řídkou mapu
jmen typů na počty, prázdná mapa znamená žádný nákup. Dialog předává zobrazenou
cenu do modelové operace, která ji znovu porovná před vytvořením jednotky,
změnou pokladny a počtu. Předem se ověřuje i rozsah příští ceny a identita nové
jednotky. Lodě používají růst ceny nyní; skutečný typ dělostřelectva musí při
R-0095 vstoupit do stejného pravidla. Stav ověření vede
[R-0077](requirements/done/R-0077.md).

### Evropské odbornosti (R-0074)

`UnitType.EUROPEAN_SPECIALISTS` je společný registr 19 evropsky dostupných
odborností a jejich cen. `UnitSpecialist` používá vybavení a přesuny běžného
kolonisty; existující `UnitMasterBlacksmith` zachovává svou identitu.
`UnitFactory` vytváří stejné typy při nákupu i načítání. `ColonyField` používá
terénově závislou potravinovou odbornost, `ColonyJobChoice` stejný výpočet
pro nabídku práce. Budovy dál používají společnou produkci a vstupní zásoby.
GUI pouze překládá typy a zobrazuje posuvnou nabídku; pravidla nákupu
zůstávají v `Player`. Starý nábor zůstává oddělený do R-0075.
Samotný registr neprokazuje dokončení vojenských, misionářských a dalších
neprodukčních schopností; jejich přejímku sleduje [R-0074](requirements/done/R-0074.md).

### Délka plavby přes Atlantik (R-0071)

`model.AtlanticVoyageDuration` vlastní výpočet běžné délky plavby z počasí,
směru, odjezdového okraje a základní rychlosti lodi. `AbstractUnit` losuje
počasí až po ověření odjezdu; královský transport používá stejný výpočet.
`PlaceHighSea` drží neměnné počasí a původní délku vedle zbývajících tahů.
`PlaceHighSeasPo` tyto hodnoty ukládá a `PlaceBuilderPo` odmítá neúplná nebo
nekonzistentní data. Načtení nelosuje znovu. Počet zbývajících tahů dál
zobrazuje existující evropská obrazovka; změna nevytváří druhý GUI výpočet.
[R-0071](requirements/done/R-0071.md) uchovává ověření běžného výpočtu.
Navazující Magellanův účinek používá skutečné členství v Kongresu: efektivní
mapový příděl lodí získá +1, ale běžná délka stále používá základní rychlost.
Pouze nový odjezd ze západního okraje do Evropy půlí vypočtenou délku nahoru.
Již probíhající plavba si zachová původní délku i po příchodu otce; načítání
musí přijmout takovou dřívější běžnou délku. Stav nové přejímky vede
[evidence integrace](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15934).

### Obrácení plavby (R-0072)

`Model.offerVoyageReversal` připraví potvrzovanou nabídku z registrované lodi,
aktuální plavby, polohy, směru a provozní revize. `Model.reverseVoyage` před
změnou znovu ověří běžící hru, připravený tah, vlastníka a celý snímek.
Revize brání opětovnému použití staré nabídky i po dvou otočeních. Uložený
`PlaceHighSea` odděluje původní směr od současného cíle a drží polohu na trase;
zbývající dobu odvozuje z polohy a délky. Načtení kontroluje původní faktory
R-0071 a shodu odvozeného času. `Ship.tryArriveFromHighSea` sdílí příchod
po běžném tahu i okamžitý návrat po otočení u počátku. Obsazené pobřeží dál
znamená čekání, bez dodatečného tahu nebo změny nákladu. Ověření sleduje
[R-0072](requirements/done/R-0072.md).

### Pořadí národních tahů (R-0052)

`GameManager` řadí kopii aktuálního registru podle interních národních klíčů;
králové následují podle svého národa. Nemění uložené pořadí a obnovení zachová
aktuálního aktéra. `Player.startTurn` nejprve posune plavby přes
`Ship.advanceVoyage` a vyřídí dosavadní imigraci, poté kolonie a nakonec pohyb
a jednotkové práce. `Ship` nadále vlastní pravidla plavby, `Colony` účtování
produkce a `AbstractUnit` obnovu pohybu. `GameManager` drží příznak nedokončené
přípravy; v této době model nepovolí
hráčské příkazy ani reentrantní snímek. `Model` synchronizuje zahájení, konec
tahu a tvorbu snímku na stejné instanci. Souběžný snímek počká na dokončení;
selhání přípravy ponechá instanci nehratelnou a neuložitelnou. DAO získá snímek
před otevřením souboru. GUI sdílí dotaz na připravený lidský tah pro myš,
klávesnici a další tah; při zamítnutí uložení přes `TurnPreparationException`
zachová starý soubor a umožní návrat do menu. `AbstractUnit` dokončuje běžící
práci interně, odděleně od veřejného příkazu pro novou práci.
Ověření a rozsah jsou vedené v [R-0052](requirements/done/R-0052.md);
[evidence hranice přípravy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13413)
odlišuje cílené ověření a úplnou regresi.

### Jednotkové příkazy Čekat a Vynechat tah (R-0053)

`UnitStorage` vlastní stabilní pořadí aktivních jednotek a v běžném cyklu
vyřazuje jednotky s pokračující prací. Ruční výběr na mapě nadále dovoluje
prohlédnout jednotku bez pohybu. `Model.canSkipUnitTurn` a `skipUnitTurn`
ověřují připravený tah, identitu registrovaného vlastníka i jednotky,
umístění, pohyb a nepřítomnost práce. Příkaz využívá existující `noAction`
a vyčerpá pohyb; žádný nový trvalý příznak se neukládá.
`SelectedUnitManager` vlastní výběr další jednotky a používá modelový příkaz;
GUI navíc blokuje vstup během animace. Před vyčerpáním pohybu si zachová
následující jednotku v pořadí. Výběr ruší nepotvrzený náhled trasy.
Toolbar zobrazuje přeložené ovládání a modelovou dostupnost; klávesové filtry
zpracují Tab/Space před zaměřeným tlačítkem. R-0054 doplňuje předání Escape
před zaměřeným menu: presenter událost spotřebuje pouze při rušení aktivního
náhledu pohybu, jinak zůstává dostupná menu. Přijetí příkazů eviduje
[R-0053](requirements/done/R-0053.md), ověření Escape
[R-0054](requirements/done/R-0054.md).
Načítání nejprve vytvoří dopravce kvůli vazbám nákladu a potom obnoví pořadí
registru z uložené hry. Pořadí akcí jednotek včetně královské armády se tak
pouhým Save/Continue nemění; regresi sleduje
[R-0374](requirements/done/R-0374.md).

### Potvrzení útoku (R-0028, rozpracováno)

1. `Unit.canAttack()` určuje schopnost podle aktuálního vybavení. Královská
   továrna v `Model` proto své nové vojáky vybavuje zbraněmi; nepoužívá
   výjimku pro neozbrojeného krále. Typ jednotky
   samostatně vymezuje přípustný druh cíle. `prepareAttack` pouze čte živý stav:
   aktuálního hráče, registrovanou jednotku, sousedství, známý cíl, terén, pohyb
   a vztahy. UI smí připravit mírový cíl k výslovnému vyhlášení války; běžná AI
   používá pouze již nepřátelské cíle.
2. Neměnný `AttackOrder` váže potvrzení na původní model, jednotky, vlastníky,
   polohy a očekávaný vztah. Při provedení znovu ověřuje všechny podmínky před
   vyhlášením a bojem. Nepronásleduje přesunutý cíl. Přijatý boj vyčerpá pohyb
   obou účastníků; přeživší jej obnoví při svém příštím běžném tahu.
3. Dialog zobrazuje skutečně vybraného obránce a před každým otevřením zahodí
   předchozí souhlas. Povinné potvrzení porušení míru platí i při skrytém rádci.
   GUI kontroluje výměnu modelu a překládá očekávané odmítnutí. Stav cílených
   testů, úplné regrese a publikace vlastní [R-0028](requirements/done/R-0028.md).

### Zakládání a okraj mapy (R-0027)

1. `Model.canFoundColonyAt` je sdílený dotaz na budoucí místo: kontroluje
   registrovaného zakladatele, pevninu mimo hory, rozestup kolonií a cizí
   obsazení. Nepožaduje, aby kolonista už na místě stál. Bezprostřední
   `canUnitBuildColony` navíc vyžaduje běžící hru, aktuálního vlastníka,
   umístění na mapě a zbývající pohyb. Strategie musí před čtením cíle
   respektovat hráčovu znalost mapy.
   Načtení světa zpřístupňuje každému vlastníkovi okolí jeho jednotek na mapě;
   samotné zahájení počítačového tahu neopravňuje k odhalení zbytku světa.
2. `buildColony` před přidělením ID a registrací připraví pracovní místo
   a ověří kapacitu pro vrácené vybavení. Zakladatel dostane dostupné pole
   s nejvyšším výnosem jídla; pokud žádné není, pracuje v radnici. Volba
   AI vyžadující životaschopné pobřeží není obecným zákazem zakládat na
   neúrodné pevnině. Výroba ze středu kolonie podle manuálu zůstává
   samostatnou mezerou.
3. Osm směrových slotů zůstává zachovaných i na okraji mapy. Slot mimo
   skutečnou mapu není platné pracovní místo, nevyrábí a UI jej nekreslí
   ani nepřijímá jako cíl přetažení. Počáteční umístění zakladatele nepřebírá
   pole již obhospodařované jinou kolonií; toto není tvrzení, že jsou
   vyřešené všechny ruční přesuny mezi sdílenými poli. Výsledky a zbývající
   práci vlastní [evidence R-0027](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12811).

### První kolonie soupeře (R-0027)

1. `ai.FirstColonyPlanner` je čtecí výběr dalšího kroku přes známá dosažitelná
   pole. Pobřežní místo s dostupným pevninským jídlem řadí podle vzdálenosti,
   výnosu a souřadnic. Neodhaluje mapu a neprovádí pohyb ani založení.
2. `SimpleAiPlayer` vybírá skutečného zakladatele s nejnižším ID a případnou
   vlastní loď. Provádí jednotlivé sdílené modelové akce a mezi nimi čeká na
   dosavadní animační slot. Po vylodění zakladatel musí získat nový pohybový
   bod před založením. Jakmile soupeř vlastní kolonii, tento omezený cíl končí;
   neřeší obecnou expanzi, hospodářství ani obchod.
3. Výběr se obnovuje ze stavu jednotek a uložené znalosti, bez nových
   plánovacích dat v save formátu. `AbstractRobotPlayer.stop` zneplatní i
   již zařazený callback; po zastavení nebo výměně modelu nevydá další
   modelovou akci ani `endTurn`. Model nadále validuje každý příkaz.
   Referenční průchod, úspěšnou úplnou lokální regresi a stav publikace vlastní
   [R-0027](requirements/done/R-0027.md).

### Čtení seznamu jednotek při tahu AI

`UnitStorage` používá pro často čtené členství jednotek `CopyOnWriteArrayList`.
Každý průchod vidí stabilní seznam v původním pořadí i při souběžném přidání
nebo odebrání jednotky královskou AI. Toto omezené řešení neopravňuje k
souběžnému provádění celých herních akcí a nezajišťuje konzistentní snapshot
měnitelných atributů jednotlivých jednotek. Herní validace zůstává v modelu.
Regresní důkaz a stav úplné sady uvádí [evidence R-0023](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12295).

## Model a rozhodování počítače

V následujících tabulkách jsou názvy relativní k `org.akropia` v
`akropia-game/src/main/java`. Odkaz otevírá příslušný adresář.

| Balíček | Odpovědnost a orientační třídy | Hranice pro další změny |
| --- | --- | --- |
| [kořen org.akropia](../akropia-game/src/main/java/org/akropia/) | Vstup do aplikace, nastavení nativního toolkitu před startem, JavaFX životní cyklus a sestavení závislostí: `Akropia`, `AkropiaApplication`, `ExternalModule`, výměnné vazby pro testy. UI testy přebírají nastavení přes `Akropia.configureJavaFx()`. | Pravidla a konkrétní obrazovky patří do svých balíčků. |
| [model](../akropia-game/src/main/java/org/akropia//model) | Svět, hráči, jednotky, kolonie, ekonomika, cesty a tahy: `Model`, `Player`, `AbstractUnit`, `Colony`, `GoodsTrade`, `PathFinder`, `GameManager`, `Calendar`, neměnné evropské cenové nabídky `EuropeTradeQuote`; společná topologie kontinentů a `AkropiaException`. | Autoritativní pravidla a změny stavu; nepřidávat závislosti na obrazovkách, JavaFX ani strategiích AI. Efektivní `Unit.getSightRadius` určuje dohled podle typu a výstroje; `getVisibleLocations` jej ořízne na mapu, `Visibility` uchovává objevený terén nezávisle na pohybu. |
| [model.unit](../akropia-game/src/main/java/org/akropia//model/unit) | Konkrétní druhy jednotek, továrna a jednotkové akce, například `UnitFactory`, `Ship`, `UnitActionPlowField`. Sdílené `Unit`, `AbstractUnit` a `UnitType` jsou nadále v `model`. | Schopnosti a provedení akcí; rozhodování soupeře a animace patří jinam. |
| [model.event](../akropia-game/src/main/java/org/akropia//model/event) | Události změn a přechodů modelu, včetně zrušitelných událostí před akcí; odběratelé používají `ModelListener`. | Popis herního děje bez UI ovládacích prvků. Nejde o uloženou historii zpráv pro hráče. |
| [model.turnevent](../akropia-game/src/main/java/org/akropia//model/turnevent) | Zprávy aktuálního přehledu tahu o příjezdu lodí, hladu, ztrátě kolonie a dalších výsledcích: `TurnEvent`, `TurnEventStore`. | Záznamy se ukládají s hrou, protože je nelze spolehlivě obnovit z aktuálního světa. Při ukončení tahu se zprávy hráče čistí; nejde o trvalý archiv. Zobrazení vlastní `gui.screen.turnreport`. `TurnEventCriticality` určuje kritické záznamy (hlad, ztráta či zánik kolonie), které se ukážou i při vypnutém rutinním přehledu (R-0204). |
| [model.store](../akropia-game/src/main/java/org/akropia//model/store) | Datové objekty uloženého světa a Gson převody: `ModelPo`, `UnitPo`, `CargoPo`, adaptéry akcí a typů. | Ukládaná reprezentace; výpočty herních pravidel zůstávají v modelových objektech. Tento balíček sám nezajišťuje celý souborový save/load. |
| [model.game](../akropia-game/src/main/java/org/akropia/model/game) | `GameModel` drží model a identitu partie, `GameModelDao` sestavuje a obnovuje hru, `GameEvents` převádí výsledek na zprávy; `FreePlayMap` vybírá přibalený svět a `GameModelDao.createFreePlay` jej připraví před nahrazením rozehrané hry a jen u nové volné hry nechá `Model.rememberStartingArrivalRoutes` zapamatovat příjezdovou námořní cestu výprav (R-0424); volbu `NORTH_AMERICA` sestaví `model.generation.NorthAmericaWorld`. | Obecná ekonomika, boj a pohyb patří do společného modelu. |
| [model.game.po](../akropia-game/src/main/java/org/akropia/model/game/po) | Obálka celé uložené hry: svět, identita partie a souborové čtení/zápis přes `GameModelPoDao`. | Formát a převod dat; hráčská pozice je od R-0382 ZIP s `metadata.json` (`SaveMetadataPo` s odvozeným `SaveSummaryPo`), `game.json` z téhož datového modelu a volitelným `preview.png`, autorské scénáře zůstávají prostým JSONem se samostatným čtením/zápisem; `GameModelPoDao` vynucuje limity, strukturu archivu a povinná metadata shodná s hrou (`loadPlayerGame`/`savePlayerGame`); `PersistingTool` vlastní adresář a názvy save souborů i příponu; `SavedGames` čte přehled jen z metadat, náhled vybrané pozice a vytváří cesty ručních/rychlých pozic, obálka nese volitelnou identitu rozehrané hry a název uložení; `HallOfFameDao` ukládá trvalý žebříček R-0197 do vlastního souboru vedle nich. `AutosavePolicy` vybírá bezpečné hranice automatického ukládání a `GameModelPoDao` nahrazuje soubor atomicky. `SavedGames` vybírá deset společných kruhových slotů podle pořadí úspěšného zápisu v metadatech (R-0432); `GameModelPoDao.gameplayState` dává produkční JSON herního stavu a `SaveBaseline` drží stav posledního úspěšného uložení či načtení s jeho souborem (R-0387). Výzvu k uložení a zpětnou vazbu vlastní `gui.dialog.PersistingService`. Nespouštět zde herní akce ani dialogy. |
| [ai](../akropia-game/src/main/java/org/akropia//ai) | Rozhodování evropských a královských soupeřů: `SimpleAiPlayer`, `KingRobotPlayer`, chování jednotek a volba cílů přes `ContinentTargets` nad topologií z modelu. | Volit akce nad společnými pravidly; neobcházet modelové operace a nepřidávat nové závislosti na GUI. Současné vazby na animace jsou výjimkou níže. |
| [i18n](../akropia-game/src/main/java/org/akropia//i18n) | Překladové klíče, XML resource bundles, jejich načítání, cache a kontrola úplnosti. | Překlad významu; neurčuje herní pravidla, rozložení obrazovek ani okamžik otevření dialogu. |
| [diagnostics](../akropia-game/src/main/java/org/akropia//diagnostics) | Lokální omezený záznam obnovitelných chyb: pevné události, verze a platforma, bez zpráv výjimek a hráčského textu. Popis vlastní [diagnostika](diagnostics.md). Dialogy uložení, odchodu, načtení a nedokončeného tahu uvádějí složku záznamu. | Jen zápis záznamu; nesmí přerušit hru, uložení ani načtení. Model na něj nezávisí; volají ho GUI a spouštěcí kód. |

## Uživatelské rozhraní a podpůrné služby

### Identita kolonií a textové vstupy

Implementace R-0014 odděluje `Player.getDisplayName()` od neměnného
`Player.getName()` používaného jako klíč národa/vlastnictví. Zobrazované jméno
se ukládá v existujícím `extraData`; validaci vlastní model a nastavení ji
používá před spuštěním. Náhled národa nepřepisuje identitu Nizozemska.
Modelové a hráčské cesty prošly úplnou Docker regresí; viz [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11906).


Kontrakt [Z02](implementation-plan.md#z02-zalozeni-pojmenovane-kolonie)
odděluje neměnné ID kolonie od upravitelného jména. `Model` vlastní
přidělení ID, normalizaci, jedinečnost jmen a oprávnění k přejmenování;
UI pouze připraví návrh a zobrazí výsledek či chybu. `model.store` ukládá
ID a další volné ID, `PlaceBuilderPo` podle ID obnovuje vazby pracovníků.
Zprávy tahu nesou ID i historický text jména. Samotná shoda čísel z různých
her neznamená totožnost objektů; objektové equality se tímto řezem nemění.
Přetrvávající souborové čtení/zápis zůstává v `model.game.po`.

U [sdílených pracovních polí](gap-analysis.md#shared-colony-working-squares)
`ColonyField` poskytuje dotaz na přípustnost a ověření očekávaného pracovníka;
`AbstractUnit` ověřuje přesun před změnou místa a vybavení. `Model.make`
kontroluje jednoznačnost uložených pracovních vazeb před vytvořením živých
jednotek, nezávisle na oprávnění hráče v právě probíhajícím tahu.
`GameController` nahrazuje současnou hru až po úspěšném sestavení nové;
načítací UI zachová původní obrazovku a vysvětlí odmítnutí. Validace sama
nesmí upravovat vstupní DTO ani uložený soubor.

Textové vstupy hráče jsou Unicode a mají oříznuté krajní Unicode mezery.
Dohoda z 13. října 2026 stanoví výchozí limit **64 Unicode code points** pro
jméno hráče i další budoucí textové vstupy; na délku se znovu neptáme, pokud
uživatel výslovně nepožaduje výjimku. Jedinečnost názvů kolonií je samostatné pravidlo.
Zpětná kompatibilita save souborů není nyní požadována; aktuální fixtures
mají povinné identifikátory. Podrobnosti a limity vlastní výše uvedený kontrakt.

| Balíček | Odpovědnost a orientační třídy | Hranice pro další změny |
| --- | --- | --- |
| [gui](../akropia-game/src/main/java/org/akropia//gui) | Sdílené UI služby a typy: hlavní okno, Guice vazby, barvy, pixelové souřadnice, panely jednotek, klávesové ovládání, hudba a přehrávač jediného zvuku vítězství v misi (`SuccessCuePlayer`, R-0228). | Prezentace a propojení aplikace; další ekonomické a herní výpočty patří do modelu. Hudba ani přehrávač zvuku vítězství nejsou obecnou službou herních zvukových událostí; viz [audio](audio.md). |
| [gui.background](../akropia-game/src/main/java/org/akropia//gui/background) | Dekorativní pozadí, pruhy a opakované obrazy. | Kreslení bez změn herního terénu a jeho vlastností. |
| [gui.buttonpanel](../akropia-game/src/main/java/org/akropia//gui/buttonpanel) | Sdílené panely tlačítek a předání jejich akcí, například dalšího tahu. | Pravidla zpracování tahu vlastní model. |
| [gui.dialog](../akropia-game/src/main/java/org/akropia//gui/dialog) | Dialogy a potvrzení; dnes také `ApplicationController` a `PersistingService`, které koordinují spuštění, načtení a uložení hry. | Dialog získá rozhodnutí hráče; výpočet výsledku a formát uložené hry řeší jejich vlastníci. |
| [gui.dock](../akropia-game/src/main/java/org/akropia//gui/dock) | Sdílený přístav, nákladní sloty a drag & drop; konkrétní chování dodává kolonie nebo Evropa. | Kapacita, vlastnictví a přenos musí být platné i při jiném vstupu než přetažení myší. |
| [gui.event](../akropia-game/src/main/java/org/akropia//gui/event) | Záměry UI a posluchače: založení kolonie, orání, jazyk, výběr a zobrazení. | Předat herní akci modelu; modelové události patří do `model.event`. |
| [gui.event.model](../akropia-game/src/main/java/org/akropia//gui/event/model) | Most mezi hrou a UI: `GameModelController`, `GameController`, `ModelListenerImpl`, zapojení robotů a reakce na výsledek partie včetně rozhodnutí o zvuku vítězství (`GameVictoryCue`). | Integrační balíček uvnitř GUI, nikoli druhý model. Nepřidávat sem strategie soupeřů a výpočty pravidel. |
| [gui.image](../akropia-game/src/main/java/org/akropia//gui/image) | Načítání, skládání a cache obrazů, pobřeží a kosmetických variant. | `WorldMapRandoms` vybírá obrazové varianty; negeneruje herní svět ani bojovou náhodu. |
| [gui.preferences](../akropia-game/src/main/java/org/akropia//gui/preferences) | Uživatelské nastavení a jeho JSON persistence: jazyk, hlasitost hudby a efektů, okno, animace, zobrazení a odchylky klávesových zkratek po platformách. `SettingService.load` při nedostupném úložišti vrací poslední známé nastavení (nebo výchozí hodnoty), znovu zkouší čtení a nic nepřepisuje ani nepřesouvá; `save`/`update` selhání hlásí. | Rozehraná partie a její pravidla patří do modelové persistence. Nastavení nesmí při ztrátě umístění uložených her přerušit probíhající hru. |
| [gui.shortcut](../akropia-game/src/main/java/org/akropia//gui/shortcut) | Nastavitelné klávesové zkratky: akce a kontexty, tři platformní profily, hráčovy odchylky a jediná účinná konfigurace `ShortcutController` za rozhraním `KeyboardShortcuts`; viz [klávesové zkratky](keyboard-shortcuts.md). | Rozhoduje, která akce odpovídá klávese, skládá popisky a přes `DetailNavigation` sdílí cyklický výběr položek detailu ve stávajícím pořadí seznamu. Dostupnost akce, fokus a dialogy hlídá její obsluha; pravidla zůstávají v modelu. |
| [gui.util](../akropia-game/src/main/java/org/akropia//gui/util) | Sdílené UI komponenty, dialogové základy, clipboard, fonty, animace a souborové pomůcky. | Nepřidávat nesouvisející obecné třídy. `PathPlanning` interpoluje pixely animace; herní cestu hledá `model.PathFinder`. |

## Obrazovky

Všechny tyto balíčky zajišťují prezentaci a vstup. Model vlastní herní
výsledek; UI může ukázat náhled a důvod zamítnutí, ale nemá mít další vlastní
verzi pravidla. [UX](ux.md) a [grafika](graphics.md) popisují společné požadavky.

| Balíček | Konkrétní odpovědnost |
| --- | --- |
| [gui.screen](../akropia-game/src/main/java/org/akropia//gui/screen) | Volba obrazovky, životní cyklus a hlavní kontejner. `MainPanelPresenter.stop()` ukončí aktuální obrazovku při JavaFX shutdownu; testovací fixture stejný úklid volá po každém scénáři. `MainPanelPresenter` také zaznamená skutečný původ Nastavení a Načíst hru, podle něj volí hostitele a návrat (`ReturnToOriginEvent`) a vlastní zkratky shortcut+O/S hlavního okna (R-0377). |
| [gui.screen.game](../akropia-game/src/main/java/org/akropia//gui/screen/game) | Sestavení herní obrazovky a její klávesové vstupy. |
| [gui.screen.game.components](../akropia-game/src/main/java/org/akropia//gui/screen/game/components) | Pravý panel, tlačítka, stavový řádek a údaje o poli a jednotkách; `MinimapTiles` sdílí znalost mapy minimapy s náhledem uložené hry `SavePreview` (R-0382). `TradeRoutePlanningPanel` nahrazuje pravý panel v plánovači tras (R-0395). |
| [gui.screen.game.gamepanel](../akropia-game/src/main/java/org/akropia//gui/screen/game/gamepanel) | Canvas mapy, viditelná oblast, výběr, kurzor, posun, zvýraznění cesty a animace; stav a kresba mapového plánovače obchodních tras (R-0395). |
| [gui.screen.colony](../akropia-game/src/main/java/org/akropia//gui/screen/colony) | Pracovníci, pole, sklad, budovy a přístav na obrazovce kolonie. |
| [gui.screen.colony.buildingqueue](../akropia-game/src/main/java/org/akropia//gui/screen/colony/buildingqueue) | Lokalizovaný výběr a explicitní potvrzení projektu, pořadí a odebrání z fronty. Výběr drží původní kolonii/model a kontroluje změnu zobrazeného stavu; pravidla dostupnosti, ceny a zpracování fronty zůstávají v modelu. |
| [gui.screen.europe](../akropia-game/src/main/java/org/akropia//gui/screen/europe) | Evropský přístav, nákup a nábor jednotek, zboží a přehled plavby; nabídky vybavení na molu zobrazují ceny a důvody odmítnutí z modelu. |
| [gui.screen.market](../akropia-game/src/main/java/org/akropia//gui/screen/market) | Modální nákup a prodej nad domovským přístavem a prezentace modelových cen; společný rám vlastní `gui.util.AbstractMessageWindow`. |
| [gui.screen.goals](../akropia-game/src/main/java/org/akropia//gui/screen/goals) | Zobrazení běžných herních cílů a jejich postupu. |
| [gui.screen.statistics](../akropia-game/src/main/java/org/akropia//gui/screen/statistics) | Zobrazení herních statistik, grafů, základních evropských vztahů, síně slávy (R-0197; zápis výsledku jde přes `HallOfFameDao`) a přehledu práce (R-0198; počty a místa čte `model.LaborReport`, odkaz otevírá existující obrazovky přes `LaborNavigator`) a přehledu náboženství (R-0199; výstup a postup čte `model.ReligionReport`, zobrazení nemění pochodně ani přistěhovalce) a přehledu kolonií (R-0200; populaci, zásoby, očekávaný výstup, příští stav a projekt čte `model.ColonyAdvisorReport`, otevření kolonie přes `ColonyAdvisorNavigator` ověřuje model a vlastnictví; projekt a nástroje používají stejné pravidlo jako oznámení R-0086); přehled lodí (R-0202; loďstvo, plavby, opravy a náklad čte `model.FleetReport`, cizí lodě jen počet obsazených prostorů, otevření přes `FleetNavigator` ověřuje živý přehled); potvrzení vyhlášení války se kontroluje proti původní hře a hráčům před modelovou operací. |
| [gui.screen.congress](../akropia-game/src/main/java/org/akropia//gui/screen/congress) | `ScreenCongress` v hlavním okně přes `InGamePage` (R-0332); zobrazení neměnné nabídky poznání, národních sov, ceny a získaných bonusů. `KnowledgeReference` přidává statické historické předlohy a odkazy do nápovědy. Národní podporu, členy, cíl a skutečnou REF vlastního národa čte `model.CongressReport` (R-0203) jedním dotazem bez mezipaměti. Výslovný nákup používá hlídanou operaci `Player.acquireKnowledge`; UI nelosuje ani neuděluje odměny. |
| [gui.screen.turnreport](../akropia-game/src/main/java/org/akropia//gui/screen/turnreport) | Prezentace uložených zpráv `model.turnevent`. Rutinní přehled řídí předvolba v `gui.preferences` (R-0204); kritické zprávy otevřou přehled i při jejím vypnutí. Akce Otevřít kolonii (chybějící nástroje, dokončený projekt, zahozené zboží, narození) a Otevřít Evropu ověřují aktuální hru a nic nespotřebují. `EuropeOpeningRequest` drží automatické otevření Evropy až za přehledem a zruší se při jeho opuštění (R-0204). |
| [gui.screen.menu](../akropia-game/src/main/java/org/akropia//gui/screen/menu) | Hlavní menu, navigace a nastavení volné hry (`ScreenFreePlay`); skutečná volba mapy, validovaný zobrazovaný název hráče a výslovně označený náhled národa. |
| [gui.screen.setting](../akropia-game/src/main/java/org/akropia//gui/screen/setting) | Ovládání uživatelských nastavení. |
| [gui.screen.load](../akropia-game/src/main/java/org/akropia//gui/screen/load) | Stránka Načíst hru v hlavním okně (R-0377): sdílený `gui.dialog.SavedGamesView` se seznamem vlevo a detailem s náhledem a souhrnem vpravo (R-0383) v mořské oblasti menu nebo v herním rámu podle obrazovky, která ji otevřela. Výpis, ověření a načtení zůstávají v `PersistingService`; původ a návrat vlastní `MainPanelPresenter`. |
| [gui.screen.colonizopedia](../akropia-game/src/main/java/org/akropia//gui/screen/colonizopedia) | Herní nápověda: tlačítko a klávesa H otevírají plnou hlavní obrazovku s tématy pravidel, hledáním a texty z `i18n`. `ScreenColonizopedia` používá společnou navigaci a `InGamePage`; referenční obsah čte pouze statické definice terénů, bonusů, typů jednotek, budov (včetně řad vylepšení, cen a produkce) a [poznání s historickými předlohami](knowledge.md). Odkazy předává JavaFX `HostServices` výchozímu prohlížeči. Sdílený stavový panel čte stav partie, nápověda jej nemění. Viz [R-0324](requirements/done/R-0324.md). |
| [gui.screen.editor](../akropia-game/src/main/java/org/akropia//gui/screen/editor) | Vývojářský editor map a scénářů (R-0435): vstup jen v developer mode, horní menu Nová/Otevřít/Uložit/Hrát, pravý panel nástrojů a vybraného pole, ochrana neuložených změn (`EditorActions`). Návrh drží `ModelService` odděleně od běžící hry. | Pravidla, validace a sestavení scénáře vlastní `model.generation.ScenarioDraft`; GUI jen sbírá volby a zobrazuje odmítnutí. Editor záměrně mění mapu mimo běžné herní tahy; tato cesta není vzorem provádění akcí hráče či AI. |

## Testy a ostatní adresáře

| Místo | Odpovědnost |
| --- | --- |
| [`akropia-game/src/test/java`](../akropia-game/src/test/java/) | Jednotkové a modelové testy u odpovídajících balíčků; nezávislé očekávané výsledky pravidel. |
| [`akropia-test/src/test/java/org/akropia/test`](../akropia-test/src/test/java/org/akropia/test/) | Čitelné hráčské scénáře `TC_...`, jejich příprava a očekávání předávaná metodám `verify…`; bez přímých asercí ve třídách TC. Strukturální test kontroluje toto rozdělení. |
| [`akropia-test/src/test/java/org/akropia/page`](../akropia-test/src/test/java/org/akropia/page/) | Page objects: selektory, kliknutí, souřadnice a čekání na dokončení UI; oddělené metody `verify…` obsahují aserce a čtou skutečný stav. Akce/gettery neobsahují těla asercí. Viz [funkční kontrakt](functional-tests.md#stala-a-citelna-struktura-scenaru). |
| [`akropia-test/src/test/java/org/akropia/model`](../akropia-test/src/test/java/org/akropia/model/) | Pouze příprava souběžné modelové události vyžadující package access (například zánik lodi při otevřeném dialogu). Testovaná hráčská akce nadále prochází UI; adaptér není součástí hry. |
| [`akropia-test/src/main/java/org/akropia/mock`](../akropia-test/src/main/java/org/akropia/mock/) | Náhrady UI služeb potřebné pro testovací prostředí. |
| [`akropia-test/src/test/java/org/akropia/gui/screen/game/gamepanel`](../akropia-test/src/test/java/org/akropia/gui/screen/game/gamepanel/) | Testovací přístup ke skutečnému mapovému kompozitoru; `FogFrameProbe` vloží diagnostickou animaci a zachytí výsledek. Očekávání vyhodnocuje `FogPage`, nejde o produkční vykreslovací cestu. |
| [`akropia-test/src/test/scenarios`](../akropia-test/src/test/scenarios/) | Výchozí uložené pozice a nastavení scénářů; zachovávat podle [testového kontraktu](functional-tests.md). |
| [`akropia-build-tests/src/test/java/org/akropia/build`](../akropia-build-tests/src/test/java/org/akropia/build/) | Kontroly launcheru, publikace a nativních distribucí. |
| [`akropia-game/src/main/resources`](../akropia-game/src/main/resources/) | Herní a UI prostředky, texty, mapy a obrazové podklady; použití popisují příslušné katalogy. |
| [`docs`](index.md) | Autoritativní projektová dokumentace a zdroj veřejného webu. |

Odpovědnosti Maven modulů, distribucí, launcheru a zachovaného `akropia-site`
udržuje samostatný [přehled modulů](modules.md). Balíky P01–P32 v
[implementačním plánu](implementation-plan.md) jsou členění práce; jedna funkce
může zasáhnout několik Java balíčků. Nevytvářet balíček jen podle čísla úkolu.

## Současné přesahy a jejich údržba

Implementované [R-0021](requirements/done/R-0021.md) svěřuje `HighSea` určení pobřeží
a výchozího návratového pole. `Ship` uchovává místo a směr odjezdu a řeší
příjezd v tahu vlastníka; `AbstractUnit` ověřuje odplutí před spotřebou pohybu.
`UnitPo` ukládá oba údaje společně a `UnitFactory` odmítá chybějící původ
rozpluté lodi. Evropa pouze zobrazuje zbývající tahy či čekání na uvolnění cíle.
Úplná regrese i publikace buildu `dev-49-88573a85ac03` byly ověřeny
13. října 2026. Příkazy a výsledky vlastní [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12076).

Následující vazby jsou **pozorované ve zdrojích k uvedené revizi**, nikoli
doklad čistého oddělení nebo seznam oprav nutných před každou další funkcí.

| Současný přesah | Jak postupovat při relevantní změně |
| --- | --- |
| [`AbstractRobotPlayer`](../akropia-game/src/main/java/org/akropia//ai/AbstractRobotPlayer.java) a `SimpleAiPlayer` používají `AnimationLock`/`AnimationManager` z GUI. | Při práci na AI nebo řízení tahu oddělit rozhodování a herní dokončení od čekání na obraz; zachovat pořadí akcí a ověřit oba režimy. |
| `i18n` používá `gui.util.StreamReader`. | Historické umístění čtečky prostředků; tato zbývající vazba leží mimo model. |
| Založení/spuštění/uložení aplikace je rozdělené mezi `gui.event.model`, `gui.dialog.ApplicationController` a `PersistingService`. | Při změně projít celý tok; název `dialog` dnes nezaručuje pouze zobrazování oken. |
| Podmínky orání doplňuje také [`ButtonsGamePanelController`](../akropia-game/src/main/java/org/akropia//gui/screen/game/components/ButtonsGamePanelController.java); AI při nalodění používá jiný vstup než člověk v `GameModelController`. | Při změně těchto akcí sjednotit autoritativní kontrolu a provedení v modelu; ověřit tlačítko, klávesu a AI podle dotčeného rozsahu. Zápis není nově provedená runtime reprodukce. |

Nový kód má respektovat směr `gui → model` a `ai → model`. Stávající přesahy
neopravovat plošně v nesouvisejícím úkolu ani je nerozšiřovat. Vazby modelu
na jiné herní balíčky byly v R-0011 odstraněny; ostatní uvedené přesahy zůstávají.

## Automatická hranice modelu

1. [ModelArchitectureTest](../akropia-game/src/test/java//org/akropia/ModelArchitectureTest.java)
   používá [ArchUnit](https://www.archunit.org/userguide/html/000_Index.html)
   1.5.1 v rozsahu `test`. Běží jako běžný JUnit Jupiter test při `mvn test`,
   včetně povinného CI před publikací distribucí. Není součástí hry.
2. Produkční `org.akropia.model..` nesmí záviset na žádné třídě
   `org.akropia..` mimo vlastní podstrom. Zahrnuté jsou i podbalíčky správy partie,
   persistence a událostí. Testy se neimportují a prázdný výběr selže.
   Přímé vazby na `javafx..` jsou také zakázané. Java a ostatní externí
   knihovny zůstávají povolené; jde o kontrolu závislostí
   v bytecode, nikoli řetězců pro reflexi nebo nepoužitých importů.
3. Výjimka `AkropiaException` je v `model`, souborová pomůcka `PersistingTool`
   v `model.game.po`. Topologie `Continent`, `Continents` a `ContinentTool`
   je společná; skórování a pořadí cílů v `ai.ContinentTargets` zachovává
   dosavadní rozhodování královské armády.
4. Události hry přenášejí pouze `GameMessages`. Překladové prostředky zachovávají
   původní české a anglické zprávy; `I18n` překládá enumy bez požadavku,
   aby model implementoval rozhraní překladové služby.
5. Ověření a dodání vlastní [R-0011](requirements/done/R-0011.md). Ručně lze
   spustit `mvn -pl akropia-game -am test -Dtest=ModelArchitectureTest
   -Dsurefire.failIfNoSpecifiedTests=false`. Pravidlo nemá seznam výjimek
   ani zmrazený seznam historických porušení.

### Misionářská role a odbornost (R-0163)

`UnitFreeColonist` ukládá misionářskou roli odděleně od vojenské role a civilní
odbornosti; `UnitPo.missionary` je povinný u každého kolonisty. `Model` vlastní
dotaz na přijetí i operaci vysvěcení: evropské molo nebo vlastní kolonie s
kostelem či katedrálou, bez aktivního rozkazu a bez práce uvnitř kolonie.
`UnitFreeColonist.hasEffectiveMissionaryExpertise` je jediný dotaz odbornosti
pro budoucí misijní, sporné a podněcovací akce; konverzi a ostatní akce
nevlastní. GUI pouze čte dotaz a zobrazuje důvod. Stav ověření vede
[evidence R-0163](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11469).

## Jak udržet popis platný

1. Před změnou určit vlastníka pravidla, vstup člověka/AI, ukládaný stav
   a dotčené testy. Použít [šablonu zadání](implementation-plan.md#sablona-predani-prace).
2. Při práci v existujícím balíčku přečíst jeho `package-info.java`, pokud
   existuje, a relevantní řádek této mapy. Krátké anglické popisy u hlavních
   balíčků slouží jako orientace v IDE; tato stránka vlastní celková pravidla
   a seznam přesahů.
3. Při přidání balíčku nebo změně jeho odpovědnosti aktualizovat tuto mapu
   a příslušný `package-info.java` ve stejném commitu. Nový podbalíček má mít
   konkrétní ucelenou odpovědnost; další Maven modul není automaticky potřeba.
4. V review zkontrolovat sdílení pravidel a nové závislosti. Větší přesuny
   oddělit od změn chování, zachovat save/load a existující hráčská očekávání.
   Potřebné kontroly určuje [funkční kontrakt](functional-tests.md).
5. Při odstranění zdokumentovaného přesahu aktualizovat jeho řádek;
   neudržovat druhou odlišnou mapu v zadáních, README nebo agentích instrukcích.

### Vybavení kolonisty — ověřeno 13. 10. 2026

1. `UnitFreeColonist` vlastní důvod nedostupnosti, náhled změn zásob a úplnou
   validaci před vybavením i vrácením vybavení. `ColonyWarehouse` poskytuje
   kapacitu skladu; UI nepočítá vlastní limity. Kladné hodnoty náhledu znamenají
   vrácené zboží, záporné spotřebu.
2. `DialogEquipment` zobrazuje náhled a při změně zásob vyžaduje nové potvrzení.
   Konkrétní změnu stále provádí existující modelová operace. Přesun do pracovního
   místa musí ověřit cíl před automatickým vrácením vybavení.
3. Tato změna je součástí [R-0017](requirements/done/R-0017.md). Modelové hranice a hráčské cesty prošly
   [úplnou regresí](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11906).

### Individuální přeprava pasažérů (R-0022)

1. Implementované R-0022 z 13. října 2026 soustřeďuje oprávnění a účtování převodu
   do `AbstractUnit`: `canEmbark`, `canUnitDisembarkAt` a
   `canDisembarkToEuropePier`. Mapa, přístav a AI používají stejné kontroly.
2. `Model.isOwnedCoastalPort` vymezuje vlastní kolonii sousedící s vodou v osmi
   směrech. Tento předpoklad pro R-0022 opravuje dřívější přijetí každé vlastní
   kolonie za přístav; neřeší spojitost oceánu. Uložení obnovuje vazby přes
   `PlaceBuilderPo` a nepouští herní příkazy při načítání.
3. Výběrový dialog vrací jednoho pasažéra nebo zrušení. Před potvrzeným převodem
   model znovu kontroluje živé objekty, místo, vlastnictví a kapacitu. Zápis
   obou stran vazby předchází události nalodění. Úplná regrese prošla
   lokálně i v CI (781 modelových a 98 funkčních/podpůrných případů).
   Po opravě synchronizace testovacího gesta vyšel build `dev-51-b3ba0efcf67e`. Výsledky vlastní [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12135).
4. [R-0379](requirements/done/R-0379.md) (lokálně přijato 31. října 2026) mění jen
   výběr na mapě: `GamePanelPresenter` vylodí jediného způsobilého pasažéra
   přímo, `ChoosePassengerDialog` vrací seznam zaškrtnutých pasažérů a
   `GameModelController` je vylodí postupně. Každý převod dál ověřuje
   `AbstractUnit`; první odmítnutí zastaví zbytek bez částečné změny pasažéra.

### Odbornost najatého kolonisty (R-0023)

1. Implementované R-0023 používá `model.unit.UnitMasterBlacksmith` jako konkrétní
   podtyp `UnitFreeColonist`. Typ je dostupný i při konstrukci místa a ukládá
   se přes stávající `UnitPo.type`; vybavení zůstává oddělené od odbornosti.
2. Autoritativní dostupnost nákupu a účtování vlastní `Player`. Evropský
   dialog zobrazuje typ a cenu z modelu a váže jedno potvrzení na otevřenou
   hru a hráče. Odborník se nepřidává do existující nabídky imigračních kandidátů.
3. Vybrané modelové a nákupní UI cesty i skutečná cesta odborníka do kolonie
   a kovárny včetně jejího stavového popisu i nahrazení hry během nabídky
   prošly. Úplná regrese lokálně i v CI ověřila 794 modelových a 105
   funkčních/kontrolních případů; build `dev-52-2a464170c54d` je zveřejněný. Důkazy vlastní
   [záznam testů](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12295).


### Sdílené vykládání vozů a lodí (R-0024)

1. `Colony.getUnitsInPort` poskytuje vlastní nákladní dopravce přítomné
   v kolonii jako `UnitWithCargo`, ve stejném pořadí registru. Kolonijní
   panel tento seznam používá bez raw přetypování; evropský seznam se nemění.
2. `ColonyWarehouse` zůstává jediným vlastníkem kapacity a atomického převodu.
   Obrázek a názvy doplňuje GUI; tažení ikony celé jednotky zůstává pouze
   lodní operací. Před obnovenou nabídkou množství UI překreslí aktuální
   zásoby, aby odpovídaly modelu. Pravidla pasažérů stále vyžadují loď.
3. Cílené ověření prošlo 66 modelovými a 34 funkčními/kontrolními případy.
   Úplná regrese prošla 801 modelovými a 113 funkčními/kontrolními případy.
   Po opravě obnovení popisu mapového pole prošlo úplné CI 802 modelovými
   a 114 funkčními/kontrolními případy; build `dev-54-13001e6ac6b8` je publikovaný.
   Aktuální důkazy vlastní
   [evidence R-0024](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12430).

### Hlídka a nalodění při odjezdu

Rozpracované [R-0073](requirements/done/R-0073.md) přidává do `model` kontrolované
příkazy Hlídka/Aktivovat. Trvající rozkaz vlastní `model.unit`, jeho přenos do
uložené hry `model.store`. Automatický výběr vynechává hlídku, výslovný výběr
rozkaz neruší. `AbstractUnit` propojuje odjezd lodě se stávajícími pravidly
nastoupení; kapacita, pořadí podle ID i cena pohybu zůstávají modelové operace.
Model také probouzí hlídku při viditelném cizím pohybu do sousedního pole.
Mapa a evropské molo pouze nabízejí platný příkaz a zobrazují jeho výsledek.
Stav ověření je v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299).

### Chov koní a pořadí produkce (R-0078)

`Colony` sdílí výpočet chovu mezi náhledem a provedením. Výpočet používá
původní stav koní a stájí, volné místo skladu a jídlo zbývající po spotřebě
obyvatel a narození kolonistů. Syrová výrobní bilance zůstává oddělená od
konečného náhledu, aby se odečty růstu a chovu při provedení neopakovaly.
Chov se zapíše jednou před dokončením stavební fronty; nově dokončené stáje
proto ovlivní další tah. Při hladomoru se nechová, zatímco ostatní produkce
přeživších zachovává svůj dosavadní postup. UI čte společnou bilanci bez
mutace; uložené zboží a stavby nepotřebují další schéma. Přejímku vede
[R-0078](requirements/done/R-0078.md).

### Průmyslové vstupy a výstupy (R-0079)

`ConstructionType` určuje poměr každého stupně. `ConstructionSlot` sdílí
celočíselný výpočet vstupního omezení a zaokrouhlení s celou budovou;
`Construction` nejprve sečte rozpočty všech pracovníků. Nedostatek se tak
zaokrouhlí jednou za budovu, nikoli zvlášť za každého pracovníka. Stávající
pořadí zdrojů v `Colony` zpřístupní vyrobené nástroje zbrojnímu řetězci
ve stejném tahu. Náhled i skutečný sklad používají stejné pravidlo;
načtení nevyžaduje nové schéma. Přejímku vede [R-0079](requirements/done/R-0079.md).

### Pobřežní výrobní předpoklady (R-0080)

`ColonyField` vlastní dotaz na chybějící dok pro vodní práci, společný pro
nabídku, náhled i změnu pracovního místa. Dok, suchý dok a loděnice poskytují
stejnou rybářskou způsobilost. `Model` kontroluje tentýž předpoklad uloženého
rybáře. `UnitType` a `ColonyBuildingQueue` vyžadují pro galeonu a fregatu
loděnici a stávající pobřežní pravidlo `Model.isOwnedCoastalPort`; fronta
ověřuje podmínku při přijetí i dokončení. UI překládá konkrétní modelový
důvod a nepřevádí pracovníka ani materiál při odmítnutí.
Rozsah a přejímku vede [R-0080](requirements/done/R-0080.md).

### Tisk a společná produkce sov (R-0081)

`Construction.getProduction()` počítá jednu základní sovu radnice i bez
pracovníků, přičítá příspěvky státníků a aplikuje tiskárnu (+50 %) nebo
noviny (+100 %, nahrazují tiskárnu). Zaokrouhluje dolů jednou nad celým
součtem. Stejný výsledek používá náhled i změna skladu. Dokončení stavby
probíhá po produkci, takže nový bonus platí od následující aktualizace.
Tiskové budovy nejsou dalšími producenty a nepotřebují nové schéma uložení.
Další politické a otcovské bonusy zůstávají samostatnými požadavky.
Viz [R-0081](requirements/done/R-0081.md).

### Dobrovolný odchod z opevněné kolonie (R-0082)

`Colony.canVoluntarilyLoseResident()` vlastní pravidlo minimálně tří
vnitřních obyvatel pro palisádu, pevnost a vyšší opevnění. `Unit.canLeaveColony()`
je společný dotaz pro rozhraní a validační kontroly umístění jednotky.
Přesun mezi pracemi téže kolonie nesnižuje populaci; vnější jednotky se
nezapočítávají. Dobrovolné operace ověřují pravidlo před změnou místa či
výbavy. Hlad a boj používají vlastní vynucené ztráty; nepoužívají tento zákaz.
Přeživší kolonie si ponechá opevnění i při méně než třech obyvatelích,
včetně uložení a načtení. Viz [R-0082](requirements/done/R-0082.md).

### Společná stavební práce (R-0109)

Jedinou zásobu práce vlastní sklad kolonie jako `HAMMERS`. Položky fronty
uchovávají identitu, typ a pořadí; nemají vlastní kladiva ani takové pole
v aktuálním formátu uložení. `ColonyBuildingQueue` používá stejný skladový
součet pro náhled a dokončení. Při chybějících nástrojích či předpokladech
nic neutratí; platné dokončení odečte přesnou cenu a zachová přebytek.
Za aktualizaci dokončí nejvýše první projekt. Změna, odstranění i prázdná
fronta ponechává práci ve skladu. [R-0083](requirements/done/R-0083.md) naváže
nákupem chybějících materiálů na tento společný stav.

### Zaplacené dokončení projektu (R-0083)

`ColonyBuildingQueue` vlastní neměnnou nabídku `ConstructionRushQuote`
a její potvrzení. Chybějící kladiva stojí dvě zlaté za kus; nástroje
používají společnou nákupní nabídku Evropy včetně daně. Stávající zásoby
se spotřebují pouze do ceny projektu, dokoupené materiály nejdou přes sklad.
Před změnou pokladnice, materiálů nebo fronty se znovu ověří vazba nabídky
a frontu, její stav, vlastník, zdroje, cena i předpoklady dokončení.
UI zobrazuje modelovou nabídku a vyžaduje výslovné potvrzení; samo cenu
nepočítá. Viz [R-0083](requirements/done/R-0083.md).

### Podpora nezávislosti (R-0100)

`Colony` vlastní uloženou místní svobodu a poslední koloniální příslušnost.
Skutečnou produkci sov připíše při aktualizaci kolonie; dokončený odchod
obyvatele upraví limit podle zbývajících pracovníků. Přesun mezi pracemi uvnitř
stejné kolonie limit nemění. Dobytí Evropanem mění příslušnost, královská okupace
ji zachovává a vyrobené sovy odečítá. `model.store.ColonyPo` vyžaduje obě hodnoty;
načítání nedoplňuje chybějící údaje ani neopravuje neplatný limit.
`RebelSupport` představuje přesný celočíselný zlomek včetně počtu obyvatel,
`Player` sčítá příspěvky příslušných kolonií. Bolivarův bonus pochází z jejich
koloniální příslušnosti. GUI pouze zobrazuje modelové hodnoty v politickém
přehledu a v informaci názvu kolonie; zaokrouhlení patří jen do zobrazení.
Produkční bonusy R-0101 a vyhlášení nezávislosti R-0105 mají tento výpočet použít.

### Kongres a příchod otce (R-0104)

`Player` vlastní uložený `Congress`: nabídku poznání, národní sovy,
získané bonusy a případné čekající doručení lodi. `Colony` připisuje novou
výrobu sov nezávisle na místním skladu. `Player.acquireKnowledge` před mutací
ověří dostupnost nabídky, účet, generaci a kapacitu odměny; pak ihned odečte
cenu a udělí účinek. `FounderOffer` váže potvrzení na původního hráče a generaci.
Model vytváří odměnu a uloženou zprávu; rozhraní pouze překládá a zobrazuje.
AI a dříve připravené scénáře mohou stále používat plánovaný cíl dokončený
po aktualizaci kolonií; ten není novým hráčským postupem. Continue odměny
neopakuje. Aktuální chování popisují [poznání](knowledge.md), historický
základ [R-0104](requirements/done/R-0104.md).

### Stavební podmínky otců (R-0084)

`ConstructionType.getRequiredFounder` určuje Smitha pro šest továren a
Stuyvesanta pro celnici. `ColonyBuildingQueue` ověřuje členství současného
vlastníka při zařazení i dokončení, včetně placeného dokončení. Chybějící
členství pozastaví rozpracovaný projekt bez spotřeby zásob; hotové budovy
se tímto pravidlem neodstraňují. GUI překládá společný důvod a váže
potvrzení také na snímek členství. Nevzniká další uložený příznak odemčení.
Rozsah a přejímku vede [R-0084](requirements/done/R-0084.md).

### Automatický vývoz celnicí (R-0085)

`Colony` vlastní výběr obchodovatelného zboží, ověření potvrzeného snímku
a automatický prodej přebytku nad 100. `ColonyPo.exportGoods` je povinný
explicitní seznam; nové kolonie začínají prázdné. Výroba může během přípravy
tahu dočasně přesáhnout sklad. Po spotřebě, chovu a stavbě následuje export
a až potom ořez kapacity s hlášením ztrát; běžné hráčské přesuny zůstávají
omezené kapacitou. Export před změnou ověří celou dávku a výslednou pokladnu,
použije sdílenou evropskou čistou cenu a za revoluce její polovinu.
`TurnEventCustomHouseExport` ukládá skutečné množství a příjem; GUI pouze
potvrzuje výběr a překládá uloženou zprávu. Bojkoty z R-0102 zatím nejsou
propojené; úplnou přejímku vede [R-0085](requirements/done/R-0085.md).

### Rozkaz opevnění jednotky (R-0106)

`model.unit.UnitAction` vlastní přechod z opevňování na účinné opevnění
v příští běžné aktualizaci vlastníka. `model.store` uchovává fázi; načtení ji
neposouvá. `Model` ověřuje vydání a zrušení rozkazu před změnou pohybu.
GUI používá tytéž dotazy pro povolení tlačítka a rozlišení obou fází.
Výběr jednotky neruší rozkaz. Zrušení nevrací spotřebovaný pohyb.
Implementace je rozpracovaná; výslednou bojovou sílu vlastní R-0093/R-0094.

### Výpočet obyčejného pozemního boje (R-0093/R-0094)

Implementace používá `model.CombatStrengths`
jako neměnný rozpis obou stran nabídky `AttackOrder`. Potvrzení znovu ověří
její vstupy před změnou diplomacie, pohybu a uloženého náhodného stavu. GUI
pouze překládá jednotlivé členy a zaokrouhluje jejich zobrazení. Metrika
`getMilitaryStrenght` pro diplomacii/statistiky se tím nepřeceňuje.

`Model` vlastní jediný uložený stav SplitMix64 pro boj; `model.store.ModelPo`
jej vyžaduje i při načtení. Počasí plaveb zůstává nezávislé. Prohra obyčejného
vojáka či dragouna mění vybavení, nikoli jeho identitu či polohu. Událost
rozlišuje poraženou a skutečně zničenou jednotku. Lokální přejímku a nezávislý stav publikace vede
[evidence R-0093/R-0094](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15326).

### Dělostřelectvo (R-0095)

`model.unit.UnitArtillery` vlastní poškození jedné jednotky; nemění se její
identita ani nákupní typ. `UnitPo.artilleryDamaged` je povinný pouze pro dělo.
Výroba, cenová historie, nákladní prostor a rozkaz opevnění používají stávající
modelové operace. `CombatStrengths` připojuje současné poškození a venkovní
postih ke stejnému snímku boje; GUI výsledek pouze překládá a vybírá obrázek.
Chybějící domorodá role není nahrazena kontrolou příznaku počítačového hráče.
Přejímka a její dosud chybějící návaznosti jsou vedené v [R-0095](requirements/done/R-0095.md).

### Oprava poškozené lodi (R-0098)

`PlaceShipRepair` je jediným zdrojem poškození lodi: drží původní místo,
cíl, fázi přepravy/opravy a zbývající aktualizace vlastníka. `Model` vybírá
opravnu podle průchodné vodní cesty a při ztrátě cíle znovu rozhodne;
`Player.startTurn` posouvá opravu před běžným obnovením pohybu jednotek.
`model.store` uchovává průběh bez jeho posunu při načtení.
`CargoSlot` a společné operace pasažérů brání manipulaci s nedostupným
nákladem. GUI pouze čte průběh v evropském přehledu a překládá uložené
`TurnEventShipRepair`; otevření přehledu ani zprávy neprovádí opravu.
Napojení poškození na námořní boj vlastní R-0097. Stav přejímky vede
[R-0098](requirements/done/R-0098.md).

### Námořní výsledek (R-0097)

`CombatStrengths` vlastní šest lodních základů a útočný bonus.
`AttackOrder` zmrazí `NavalCombatPreview`: náklad, tržní ceny a možné opravy.
Před dvěma uloženými bojovými losy se živý stav znovu ověří. Model přesune
jen plánovanou kořist do skutečně volných podpalubí a poté odstraní poraženou
loď nebo použije opravu R-0098. `NavalCombatOutcome` uchová výsledné ztráty,
kořist a původní polohy; GUI je nemusí dopočítávat z odstraněné jednotky.
Animace používá původní souřadnice a následné hlášení sděluje osud nákladu
včetně pasažérů. Soukromnické diplomatické výjimky vlastní R-0099.
Přejímka je vedená v [R-0097](requirements/done/R-0097.md).

### Korzárská výjimka (R-0099)

Námořní oprávnění k útoku proti korzárovi nebo korzárem patří do modelu;
nevytváří nepřátelský evropský vztah ani neotevírá útoky na pozemní jednotky.
Příkaz si pamatuje skutečný vztah zvlášť od nutnosti vyhlášení války a před
bojem jej znovu ověří. GUI jen vysvětluje výjimku a používá stejný potvrzovací
a výsledkový dialog jako ostatní útoky. Stav přejímky vede
[R-0099](requirements/done/R-0099.md).

### Vojenské povýšení (R-0111)

Civilní odbornost a veteránský vojenský stav jsou oddělené. Kolonista ukládá
veteránský příznak, zakoupený typ veterána jej má přirozeně; vybavení jej
nemaže. Sociální postup trestance a sluhy zachová registrovaný objekt a ID.
Po platném pozemním boji model vyhodnotí jediný další uložený los pro způsobilého
vítěze; Washington tento postup zaručí bez dalšího losu. Námořní a děloví
vítězové tuto větev nepoužívají; způsobilý voják porážející dělo ano. Příkaz znovu ověří vstupy hodnosti a Washingtona
před účinky. `MilitaryPromotion` zmrazí skutečný krok pro událost boje;
GUI hlásí výsledek po animaci a nevypočítává povýšení. Přesný rozsah a stav
ověření vede [R-0111](requirements/done/R-0111.md).

### Náboženská produkce (R-0110)

`ConstructionType` určuje náhradní základ kaple/kostela/katedrály a výstup
pracovního místa. `ConstructionSlot` použije existující odbornost;
`Construction.getProduction` sečte základ a pracovníky a jednou aplikuje
Pennových 150 % se zaokrouhlením dolů. Náhled kolonie i skutečný tah používají
stejný výpočet. Dokončení stavby následuje po produkci: nový náhled je okamžitý,
skutečný přírůstek nového stupně přijde v dalším tahu. Národní imigrační fond
přebírá skutečné vyprodukované pochodně. [Přejímka](requirements/done/R-0110.md).

### Výuka a odborná praxe

R-0107 přidává do `model.Colony` ověřené přiřazení učitele a žáka,
neměnné přehledy kurzů a nabídky dalšího kroku. `EducationSkills` vlastní
přijatou matici škol; GUI pouze zobrazuje nabídku modelu. Učitel obsazuje
školní místo, žák zůstává na své práci. Zrušení kurzu ponechá učitele ve
škole pro dalšího žáka; výměna učitele vyžaduje uvolnění místa.
Pokrok se připisuje jednou při aktualizaci kolonie po skutečné produkci,
výuka před odbornou praxí. Výroba s omezenými vstupy rozděluje již
vyúčtovaný výstup stabilním pořadím pracovníků. Nová odbornost zachovává
identitu objektu a vojenskou hodnost. `model.store` ukládá kurzy a historii
práce; `TurnEventEducationCompleted` uchovává dokončený výsledek pro hlášení
bez opakování výuky při zobrazení či Continue.
Implementace a skutečné kontroly jsou odděleny v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741).


### Dohled po příchodu De Sota (R-0069)

Společný dotaz jednotky odvozuje minimální dohled dvě pole ze skutečného
členství současného vlastníka v Kongresu. Specializovaný dotaz kolonisty
používá stejnou úpravu, takže vybavení nemůže bonus obejít. `Player` při
skutečném příchodu otce ihned odhalí okolí všech vlastních jednotek přímo
na mapě. Pasažéři, pracovníci a jednotky mimo mapu neodhalují samostatně.
Nevzniká další uložený bonus: členství a již objevený terén používají stávající
uložení. `MapManager` po přípravě lidského tahu obnoví vykreslené okraje
mlhy, aby nezůstaly na nově odkrytých polích. Výsledky přejímky vede [evidence R-0069](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15834).


### Brewster a přerušená příprava přistěhovalectví

Rozpracovaná návaznost R-0075/R-0076 používá členství v Kongresu jako jediný
zdroj Brewsterova účinku. `RecruitmentPool` vlastní současné tři identity,
počty a uložený příznak čekající volby. `Player` při skutečném příchodu otce
mění pouze nevhodné kandidáty; již existující lidé se nemění. Další losování
používá přijatých 90 % svobodných kolonistů a 10 % odborníků.

`GameManager` řídí výslovnou uložitelnou hranici před výrobou kolonií.
Dosavadní příprava plaveb se při Continue neopakuje; po poslední potvrzené
volbě pokračují zbývající etapy právě jednou. Běžný `TurnStartedEvent`
následuje až po dokončení, zatímco `ImmigrationChoiceRequiredEvent` žádá
jen rozhodnutí. Ostatní herní příkazy zůstávají zablokované. Uložení smí
zachytit celou čekající volbu, nikoli mezistav účtování či probíhající přípravu.
GUI používá stejné náborové okno, odlišuje bezplatnou volbu od placené cesty
a umožňuje odložení s návratem přes Evropu. Skutečné ověření vede
[evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881).

### Hlášení stavby čekající na nástroje (R-0086)

`ColonyBuildingQueue` při běžné stavební fázi připraví hlášení pro jinak
způsobilý projekt s dostatkem kladiv a nedostatkem nástrojů. Každý tah
vlastníka hlásí současný nedostatek znovu; žádný samostatný stav potlačování
se neukládá. `TurnEventConstructionWaitingForTools` zachovává kolonii,
typ projektu a tehdejší nedostatek. Načtení ani zobrazení hlášení nespouští
stavební fázi. GUI překládá snímek a před otevřením kolonie znovu ověří hru
a současné vlastnictví; otevření nemění zásoby. Stav přejímky vede
[R-0086](requirements/done/R-0086.md).


### Obrana kolonie a pracovníků (R-0096)

`Colony` vybírá ozbrojenou obranu, civilní skupinu nebo Revereho milici;
`ColonyDefense` a `AttackOrder` zmrazí skutečná pracovní místa, bojiště,
vybavení a bezpečný únik lodí. `AbstractUnit` ověří nový plán před prvním
losem a provede společné bojové účtování. Jen vyhraný boj s civilní skupinou
nebo milicí volá interní převzetí kolonie. Veřejný přímý příkaz k obsazení
byl odstraněn včetně jeho pohybových a AI volání.
Samostatný útok na pracovní pole používá stejný rozkaz, ale převádí pouze
poraženého neozbrojeného pracovníka. Dokončený odchod používá společné
účtování obyvatel, vzdělávání, limitu liberty a případné prázdné kolonie.
Revereho vítězný obránce opustí práci, pokud není posledním obyvatelem;
tato vynucená událost nemění pravidlo dobrovolného odchodu z opevnění.
`ColonyBattleOutcome` předává GUI výsledek a výslovné bojiště; animace
nevyžaduje mapovou polohu pracovníka. Přejímku vede
[R-0096](requirements/done/R-0096.md); plná regrese zůstává na hranici dávky.


### Politické výrobní bonusy (R-0101)

`PoliticalProduction` je neměnný rozpis odvozený z přesného `RebelSupport`
a obtížnosti. `Colony.startTurn` předává jediný snímek výrobním výpočtům
před i po hladomoru a účtování praxe. `ColonyField` a `ConstructionSlot`
upravují pouze obsazená místa s kladným základem, po profesní úpravě;
`Construction` následně zachová procentní bonusy a omezení vstupní surovinou.
Neobsazená výroba ani chov nejsou pracovním místem. Náhledy počítají čerstvé
hodnoty; `ColonyJobChoice` zahrne přírůstek obyvatel při příchodu pracovníka
zvenčí. GUI pouze zobrazí společný rozpis. Ukládají se vstupy podpory,
nikoli opakovaně přičítaný bonus. Stav ověření vede
[evidence R-0101](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16370).

### Nezávislost a vojenské role

R-0105 ponechává pravidla vyhlášení a plán mobilizace v `Player` a přesné
podíly v `RebelSupport`. `MilitaryRole` určuje základ síly; `UnitFreeColonist`
uchovává roli odděleně od civilní odbornosti a veteránství. `UnitPo` a
`UnitFactory` ukládají a ověřují příslušnost role a umístění jednotky.
Vstup do kolonijní práce obnoví civilní roli před oznámením přesunu.
`AttackOrder` a obrana kolonie zahrnují roli do kontroly aktuálnosti boje;
`AbstractUnit` provádí zničení a `ColonyBattleOutcome` rozlišuje zničení od
ztráty výstroje. GUI používá modelový výhled mobilizace, potvrzení a stejné
bojové výsledky. [Cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16558)
nenahrazuje dosud čekající přijetí celé druhé dávky.


## Konečné zásoby ložisek (R-0128)

`WorldMap` vlastní nezávislé zbývající zásoby stříbra a rudy pro každou konečnou
surovinu; `MineralReserve` představuje jejich neměnnou hodnotu. `WorldMapPo`
a `MineralReservePo` ukládají obě množství a při načtení odmítají chybějící,
duplicitní či neplatné údaje ložiska. Zásoby se doplní pouze při vytvoření,
nikoli načtením nebo uložením. Změna nerozšiřuje odpovědnosti GUI ani AI.

`Terrain` a `ColonyField` počítají náhled bez mutace. Příspěvek ložiska se
omezuje zbývající zásobou až po započtení profese a politických vlivů.
`Colony.startTurn()` připraví odběr podle skutečné produkce po hladomoru před
změnou dovedností a odečte jej právě jednou; celá mapa odběrů se validuje před
změnou zásob. Spotřeba vytěžené rudy v navazující výrobě není důvodem zásobu
vrátit. Vyčerpané ložisko zachová identitu i běžnou produkci podkladu.

[Průběžné ověření z 20. října 2026](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16918)
prošlo; úplná přejímka dávky zůstává samostatným krokem.

## Trvalý přesun jednotky (R-0130)

1. `Model` ověřuje zadání a zrušení rozkazu, živou identitu, vlastníka a dostupný pojmenovaný cíl. `AbstractUnit` drží cíl a stav přerušení; používá společný `PathFinder` a pravidla jednoho kroku. `GameManager` pokračuje po dokončení přípravy tahu právě aktuálního vlastníka. Načtení přes `UnitPo` pouze obnovuje a ověřuje stav; jednotkou nepohybuje.
2. GUI používá nabídku modelu a společné ovládání. Přesun z GUI běží mimo FX vlákno kvůli animacím; při dokončení přípravy tahu přímo ve FX vlákně posluchač nečeká na animaci téhož vlákna. Oznámení přerušení a zrušení používají existující turnové události. [Cílené ověření z 2026-10-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16925) nenahrazuje úplnou akceptaci dávky.

## Rozpuštění jednotky a čtení mapy (R-0131)

1. `Model` poskytuje důvod odmítnutí a neměnnou nabídku rozpuštění. Před změnou znovu ověří jednotku, vlastníka, fázi tahu, umístění, prázdný náklad a přesné vrácené či ztracené vybavení. Skutečnou výbavu poskytuje kolonista, kapacitu skladu `ColonyWarehouse`. GUI pouze potvrzuje nabídku a ztrátu přebytku; bojové zničení používá původní samostatnou cestu.
2. `UnitStorage` při mapových dotazech čte jedno zachycené umístění jednotky. Tím zamezuje chybě, kdy mezi ověřením mapového umístění a čtením souřadnic jednotka nastoupí do nákladu. Nejde o úplný transakční snímek světa. [Lokální regresní evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16932) uvádí rozsah ověření a zbývající akceptaci dávky.

## Přistěhovalci na molu (R-0135)

1. `Player` označuje nové přistěhovalce pouze při placeném náboru a příchodu získaném pochodněmi. Jednotka uchovává ochotu a případnou přednost, `Model` ověřuje změny a jedinou přednost na vlastníka. `EuropePier` poskytuje stejné pořadí jako společný sběr cestujících při odjezdu v `AbstractUnit`; GUI nevytváří vlastní pořadí ani další cestu změny nákladu.
2. `UnitPo` ukládá volby a načtení je pouze ověřuje. Nástup zruší čekající přistěhovalecký stav, takže navrácený cestující není automaticky novým přistěhovalcem. [Cílené testy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16940) nenahrazují úplnou akceptaci dávky.

## Rychlé převody nákladu (R-0137)

1. `Model` vytváří a znovu ověřuje nabídku jednoho převodu podle živé kolonie, dopravce, prostoru, množství a aktuální prodejní nabídky. Pořadí nakládky i vykládky určuje model; `CargoSlot` a `ColonyWarehouse` zůstávají vlastníky skutečné změny zásob. Nabídka nepředstavuje prodej ani nákup.
2. Ovládání kolonie ukazuje přesné podmínky a důvody odmítnutí. Rychlé příkazy mají vlastní řádek, aby neposouvaly zavírání pod název kolonie. [Lokální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16946) uvádí cílené testy a zbývající akceptaci dávky.


## Vyhození nákladu přes palubu (R-0138)

1. `Model` vlastní způsobilost lodi a nabídku `JettisonOffer`, která váže konkrétní nákladový prostor, množství a polohu či stav plavby. Před odebráním přes `CargoSlot.removeCargo` znovu ověří nabídku; běžné vykládání a obchod nadále používají vlastní omezení.
2. Sdílený `JettisonFlow` propojuje mapu a atlantické ovládání s výběrem množství a potvrzením. GUI nemění náklad přímo. Dotaz na trasu používá zachycenou polohu, aby souběžné odplutí nepřerušilo obnovu ovládání. [Cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16954) nenahrazuje úplnou akceptaci dávky.


## Evropské obchodní účty (R-0145)

1. `Europe` ukládá neměnné `EuropeTradeAccount` podle národa a komodity. `Player` započítává skutečně vypořádaný obchod, `Colony` vývoz celnice a `ColonyBuildingQueue` pouze dovezené nástroje při dokončení stavby. Nové hodnoty se vypočítají před změnou zásob či zlata; přetečení nesmí způsobit částečný obchod.
2. `EuropeanTradePanel` čte účty v existující obrazovce statistik. Revoluční celnice je označená podmnožina prodejů, nikoli další příjem. Ukládání neprovádí obchod znovu a report neodhaluje cizí náklad. [Cílená evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16962) rozlišuje modelové kontroly, skutečnou UI cestu a kontrolu snímků.


## Produkce středu kolonie (R-0146)

1. `TownCommons` vybírá druhou surovinu ze sdíleného terénního základu a určuje její uloženou identitu. `Terrain` poskytuje základ a oprávněný bonus, `Colony` připojuje výstup k existujícímu výpočtu jídla, výroby a skladů. Střed není další pracovní místo; UI čte `getTownCommonsProduction()`.
2. Výběr suroviny se při načtení neopakuje. Náhled nečerpá ložisko; při skutečné aktualizaci se čerpá pouze konečný minerální bonus. Obnovitelné zdroje ani Prime Timber nevstupují do čerpání rezerv. [Pravidlo a tabulka](gap-analysis.md#r-0146-refinement) a [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16971) rozlišují přijaté chování od dosud čekající úplné regrese dávky.


### Domorodá sídla a znalost mapy

`NativeNation`, `NativeSettlementClass`, `NativeSettlement` a `NativeSettlements`
v balíčku `model` vlastní veřejnou identitu sídel a validaci jejich umístění.
Sídla nejsou evropské `Colony` ani evropský `Player`. `Model` brání překrytí
založenou kolonií a ukládá znalost identit po jednotlivých hráčích; získává ji
skutečným dohledem, nikoli pouhým odkrytím terénu. GUI čte pouze hráči známá
sídla. `store.NativeSettlementPo` a `NativeSettlementKnowledgePo` nesou povinná
data aktuálního formátu. Základní obranný bonus a počáteční bohatství jsou
atributy pro navazující pravidla; tento základ ještě neprovádí nativní boj,
obchod ani pravidelné doplňování pokladny. Viz [R-0150](requirements/done/R-0150.md)
a [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17008).


`NativeRelations` je společným vlastníkem kmenového hněvu a místního poplachu
vůči jednotlivým evropským národům. `Model` sbírá skutečné jednotky, obyvatele
a pevnosti; `Player` spouští aktualizaci ve své přípravě tahu a jednorázové
vynulování při příchodu Pocahontas. Ukládání samo vztahy nemění. Transakce
s půdou dodávají vstup za nezaplacené užívání podle [R-0152](requirements/done/R-0152.md);
ostatní pravidla vlastní [R-0153](requirements/done/R-0153.md).

`NativeLandRights` vlastní trvalé platby a jednorázové zabrání půdy podle evropského národa a souřadnice. `Model` poskytuje neměnnou nabídku, validuje platbu před změnou zlata, práv a pokladnice sídla a sdílí výběr prvního pole mezi náhledem a založením kolonie. Platby při zakládání se provedou až společně s potvrzením jména. Dokončené využití půdy dodává vstup do `NativeRelations`; Minuit ruší pouze budoucí nezaplacené pozemkové vlivy. GUI pouze zobrazuje známé nabídky a volá model; dialog po přesunu pracovníka čeká na konec tažení. Aktuální formát ukládá povinné `nativeLandRights`, `nativeLandTakings` a pokladnici sídla. Viz [R-0152](requirements/done/R-0152.md) a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17021).

`PlayerNative` je explicitní domorodý účastník společného pořadí tahů a `UnitNativeBrave` používá společnou identitu, umístění a pohyb jednotek. Domov je uložené ID sídla téhož národa, případně explicitní stav bez domova. Nativní příprava obnovuje jednotky, ne evropskou ekonomiku; `NativeRobotPlayer` přijme vlastní oznámení tahu a vybírá legální nájezd nebo domovskou hlídku přes společné operace modelu; klidný bojovník neútočí. `GameManager` řadí domorodé národy před Evropany, zachovává společnou hranici kalendáře a uložení. Model vylučuje domorodé hráče z evropské diplomacie, obchodu a zakládání kolonií; vytvoření volné hry jim nepřidává evropské ekonomické záznamy. GUI používá znalost domovského sídla z modelu, nikoli skryté souřadnice. Viz [R-0151](requirements/done/R-0151.md) a [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17027).

`TradeRoutes` vlastní jednu uloženou kolekci tras se stabilními ID a názvy jedinečnými pro vlastníka. `TradeRouteRules` ověřuje navazující dosažitelné úseky podle známé mapy; `MovementPolicy` sdílí pravidla vstupu na políčko se skutečnými jednotkami. Náhled nevytváří živého dopravce. `Model` validuje vytvoření před změnou kolekce nebo čítače ID. Editor drží pouze rozpracované volby, které při každém novém otevření vynuluje. Aktuální formát vyžaduje `tradeRoutes` a `nextTradeRouteId`; automatické přesuny a náklad vlastní navazující požadavky. Viz [R-0139](requirements/done/R-0139.md) a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17033).

`TradeRouteStopProcessor` provádí vykládku a nakládku v uloženém pořadí prostřednictvím existujících atomických skladových a evropských transakcí. `Model` ověřuje vlastníka, dopravce a zastávku před změnou; `TradeRouteVisit` uchovává zpracovanou návštěvu přes uložení a načtení. UI pouze konfiguruje seznamy a zobrazuje výsledky. [R-0140](requirements/done/R-0140.md), [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17039).

`TradeRouteNavigator` pokračuje v uloženém přiřazení dopravce na hranici přípravy vlastníkova tahu. Používá sdílený `PathFinder` po prozkoumaných polích, běžné kroky jednotky, skutečnou plavbu přes Atlantik a existující zpracování zastávky. `TradeRouteAssignment` ukládá cíl a důvod přerušení; načtení nepřesouvá jednotku. UI čte stav a zadává modelové operace. Viz [R-0141](requirements/done/R-0141.md) a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17045).

Mapový náhled tras ([R-0395](requirements/done/R-0395.md)) vlastní model. `MovementProfile` nese pravidlo vstupu a cenu kroku buď živé jednotky, nebo typu a vlastníka bez jednotky; `PathFinder` s profilem bez jednotky hledá nejlevnější cestu bez tahového limitu stejným deterministickým Dijkstrovým algoritmem. Jízda po trase používá `PathFinder.cheapestOverall` s profilem živého dopravce: vybírá nejnižší celkovou cenu vstupů a pohyb platí až jednotlivé kroky; ruční pohyb a jdi-na dál preferují cestu dokončitelnou v tomto tahu. Mezi dvěma poli rozhoduje tento hledač (náhled i jízda po trase) shodu ceny pravidlem nezávislým na směru: nejméně šikmých kroků, pak přesné pořadí množin neorientovaných kroků, v němž prohrává cesta s největším rozdílným krokem (R-0425). Cesta zpět tak použije stejná pole, pokud jsou i v tomto směru nejlevnější; `TradeRoutePreview.getConnections` z ní dá jedno spojení, které `TradeRoutePlanningPainter.lines` kreslí jednou čarou. Hledání nejbližšího odjezdu a běžné jdi-na původní volbu nemění. `TradeRoutePlanner` z něj skládá neměnný `TradeRoutePreview` pro úseky trasy včetně návratu na první zastávku: přiřazený dopravce s nejnižším ID určuje druh, bez dopravce se použije profil vozu pro pozemní trasu nebo galeony pro námořní trasu. Odjezd do Evropy a návratové místo sdílí s navigátorem; náhled nic nemění, nevytváří jednotku ani ID. GUI (`gamepanel.TradeRoutePlanning`, `TradeRoutePlanningPainter`, `components.TradeRoutePlanningPanel`) si náhled jen načte, uloží do vyrovnávací paměti do změny tras, jednotek nebo mapy a vykreslí; úpravy volá přes stávající dialogy tras.

Přiřazení trasy uchovává přijaté zastávky každého dopravce samostatně. Změna plánu nemění probíhající úsek ani odpočet plavby; navigátor přebírá nový plán na další hranici zastávky nebo při opravě přerušené trasy. Modelové zrušení a smazání odstraňuje příkazy a související odkazy bez přesunu nákladu nebo obnovení pohybu. Viz [R-0142](requirements/done/R-0142.md) a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17051).

`RivalTradeCycle` volí omezený zásobovací cíl soupeře a používá běžné modelové přesuny, plavbu, náklad a evropské nabídky. `Player` ukládá `RivalTradeObjective` s ID kolonie, dopravce a fází; AI před akcí ověřuje aktuální vlastnictví a podmínky. Neplatné cíle vyřadí, blokované ponechá pro příští tah. GUI neřídí obchodní rozhodování. Viz [R-0091](requirements/done/R-0091.md) a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17057).

`RivalPlayerFactory` ponechává produkční volbu `SimpleAiPlayer` a umožňuje testu lidské expedice TC101 izolovat nesouvisející náhodné pohyby evropských soupeřů. Královské a domorodé roboty tato volba nemění. `ListenerManager` doručuje události nad snímkem posluchačů, takže souběžná registrace či odebrání nenaruší probíhající oznámení. Odebraný posluchač může obdržet již zahájené oznámení. Viz [regresní ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17063).

R-0092 přidává `RivalExpansionCycle` pro jedinou druhou kolonii soupeře. AI vybírá známý legální cíl a volného zakladatele podle zásob a obyvatel původní kolonie; pohyb, nalodění a založení provádí sdílený model. `Player` ukládá stabilní identitu cíle, zakladatele a případné lodi; pěší cesta loď nepotřebuje. Obchodní a zakládací úkol nesdílejí loď. Vhodná loď čekající na dostatečné zásoby neopouští přístav náhodným pohybem. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17077); úplná regrese dávky dosud čeká.

Rozpracované R-0065 přidává balíček `model.generation` pro validované nastavení a deterministické sestavení terénu, řek, zdrojů a domorodých osad/jednotek v současném modelovém schématu. GUI pouze sbírá volby a zobrazuje chyby; modelová vrstva připraví kandidáta před nahrazením hry. Integrace používá stávající `ReferenceExpedition` a `GameModelDao`. Cílené testy a vizuální kontrola prošly: [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17084). Úplná regrese dávky čeká.

[R-0221](requirements/done/R-0221.md) přidává do stejného balíčku `NorthAmericaWorld`: čte editovatelný autorský zdroj `maps/north-america.txt` (řádky terénu, řeky, domorodé osady) a skládá svět 100 × 80 přes `ReferenceExpedition`, `GeneratedNatives`, `GeneratedWorldResources`, `GeneratedRumors` a kontrolu legálních startů `GeneratedWorld`. Pomocné třídy proto pracují s rozměrem předané mapy; generovaný svět 50 × 30 zůstává beze změny. Ověření: [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5952).

Základ R-0154 ponechává výpočet domorodých vztahů v `NativeRelations`. Balíčkový modelový vstup přijímá typované dokončené výsledky `NativeRelationOutcome`; GUI a AI nesmějí měnit hněv přímo. Ukládají se zbytky prodaných zbraní a identita započtených akcí. Skutečné modelové transakce musejí před změnou ověřit své podmínky a dodat jedinečnou uloženou identitu; jejich napojení zatím čeká. Viz [ověřený rozsah](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17091).

R-0129 ukládá značky ztracených měst v mapě a vyhodnocuje je ve společném modelu po legálním vstupu průzkumníka. Model vlastní náhodu, odměny, ztrátu jednotky a pohřebiště přes `NativeRelationOutcome`; GUI pouze vykresluje viditelnou značku a uložené hlášení. Generátor přidává reprodukovatelné značky, editor je při uložení zachovává. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17097); další producenti domorodých událostí zatím čekají.

Rozpracované R-0155 přidává `gui.screen.nativesettlements` pro klávesnicově přístupný přehled známých osad. Dialog a stavový řádek čtou `NativeRelationView` poskytovaný modelem; pravidla postoje, změny alarmu a oprávnění k údajům zůstávají v modelu. Oznámení změny obnovuje prezentaci bez zápisu do vztahů. Cílené ověření prošlo; úplná regrese třetí dávky čeká. Viz [evidence R-0155](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17104).

R-0201 přidává `NativeAdvisorReport`, který `Model.getNativeAdvisorReport` sestavuje pro jednoho hráče: známé národy podle kontaktu nebo naučeného sídla a u každého naučeného sídla `NativeRelationView` a informace náčelníka až po výsledku INFORMATION nebo potvrzené opakované návštěvě (uložený příznak `informed`, původní výsledek se nemění). `gui.screen.nativesettlements` report jen čte; tlačítko mapy vycentruje sídlo až po ověření v živém modelu. Zápis je napsaný, nespuštěný; viz [evidence R-0201](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1).

R-0173 rozšiřuje společné `CombatStrengths`, `AttackOrder` a vyhodnocení boje o domorodé role, terénní léčku a obranu dělostřelectva proti skutečnému domorodému útočníkovi. Model vlastní síly, validaci před mutací, náhodu, následky porážky a jednorázový vztahový účinek. GUI pouze překládá společný rozpis. Uložená role bojovníka je povinná; AI volba nájezdu zůstává R-0156. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17111).

R-0156 ponechává volbu cíle a hlídky v `ai.NativeRobotPlayer`; `Model` poskytuje domov a postoj bojovníka, pravidla znalosti, pohybu a boje. Běžný nájezd respektuje dva čtverce a znalost vlastního národa. Placené cílení R-0166 ještě není zapojené. Viz [ověřený rozsah](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17118).

Základ R-0157 používá `NativeVisitRules` a neměnné možnosti modelu pro přehled návštěvy v `gui.screen.nativesettlements`. `MovementPolicy` brání běžnému evropskému průchodu přes sídlo; zrušení nabídky neprovádí akci. `NativeTeachableSkills` vybírá uloženou dovednost z přirozených místních výnosů, bez evropských profesí či staveb. Vlastníci jednotlivých návštěvních akcí zatím čekají. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17125).

R-0148 vlastní kurz v `NativeSettlement` a umístění žáka v `PlaceNativeCourse`. `Model` validuje přijetí a zrušení; evropská příprava tahu posouvá kurz a uděluje dovednost stejné osobě. Dokončený či zrušený kurz zachová žáka při blokovaném výstupu, bez dalšího udělení nebo obnovení výuky. GUI pouze nabízí potvrzení, průběh a zrušení; uložené hlášení oznamuje výsledek. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17132).

Základ R-0159 ponechává přirozenou nabídku a poptávku v `NativeMarketRules`, stav zásob v sídle a kontakt v `NativeContacts`. Výpravy jsou oddělené podle přepravce; ukládání zapisuje pouze skutečně otevřené výpravy bez změny živého stavu. Nativní příprava tahu doplňuje zásoby a pokladnu. `Model` validuje kontakt a vstup; GUI provádí další akci až po uzavření předchozího modálního dialogu. Skutečné převody R-0160/0161 zatím čekají. Viz [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17139).

R-0160 přidává neměnné `NativeSaleQuote` a uloženou revizi obchodu. Model kontroluje aktuální podmínky i kapacitu před změnou nákladu, zlata a vztahů; smlouvání losuje až po ověření potvrzované nabídky a výsledek ukládá do výpravy. Přijaté zboží sídla je oddělené od přirozeně doplňované nabídky. GUI zobrazuje modelové množství a cenu a potvrzuje akci až po uzavření přehledu. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17146).

R-0161 ukládá nákupní fázi a výsledek slevy do skutečné výpravy přepravce. Model dovolí po prodeji nakoupit i právě vyprázdněnému přepravci, aniž by povolil prázdnou první obchodní návštěvu. `NativePurchaseQuote` váže cenu, kapacitu, zásoby a revizi; potvrzení nejprve ověří všechny podmínky a pak převede zboží a zlato jednou. Návrat z potvrzení zachovává výběr pouze v prezentaci, potvrzený výsledek smlouvání se ukládá. Viz [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17153).

R-0158 ukládá výsledek návštěvy náčelníka podle evropského národa a sídla. `Model` kontroluje podmínky před losem a převodem; `NativeChiefRules` vlastní pravděpodobnosti. Informační výsledek rozšiřuje pouze prozkoumaný terén přes `Visibility`, nikoli aktuální dohled na cizí jednotky. GUI potvrzuje riziko a zobrazuje skutečný výsledek. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17174).

Základ R-0164 ukládá misionáře v `PlaceNativeMission`, se stejnou identitou a vazbou na sídlo. `Model` vlastní založení, validaci a aktualizaci vztahů; evropská příprava tahu posouvá jediný uložený časovač. Účinná odbornost se čte živě z role a otců zakladatelů. Pátá nehostilní aktualizace čeká na integraci konverze R-0149. GUI pouze potvrzuje podmínky a čte stav mise. Viz [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17181).

R-0149 spotřebovává pátou aktualizaci mise ve stejné přípravě tahu. Model vlastní los, legální pozemní cestu k nejbližší kolonii, původ konvertity a kumulativní nečinnost. Při návratu uvolní umístění i vazby mise/výuky; pravidla práce a výroby používají společné modelové operace. GUI čte označení a zobrazuje uložená hlášení. Viz [ověření integrace](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17188).

R-0165 drží výpočet soupeření misionářů v `NativeContestRules`; `Model` před losem ověřuje neměnnou nabídku včetně obou identit a revize mise. Přes společné umístění odstraní pouze poraženého a při vítězství převede stejného návštěvníka do mise. GUI pouze potvrzuje riziko a zobrazuje výsledek. Viz [cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17195).

### Zahraniční srovnání a znalost kontaktů (R-0168)

`Player` uchovává evropské kontakty získané skutečným dohledem nad jednotkou nebo kolonií; `PlayerPo` je ukládá. Čtení přehledu kontakt nevytváří. `Model.getForeignPowerComparisons` omezuje souhrny podle hráče, kontaktu a de Wittova členství, používá základní síly ze společného `CombatStrengths` a aktuální kolonie. `Europe` vlastní desetitahové okno čistých příjmů z evropských prodejů, uložené v `EuropePo`; okno se posouvá podle tahů příslušného národa. GUI vykresluje modelový výsledek a lokalizuje čísla, nepočítá pravidla ani neuchovává druhý zdroj ekonomických hodnot. Cílené ověření z 22. října 2026 je v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17261); úplná regrese dávky ještě čeká.

### Výkup pokladů (R-0175)

Model vytváří nabídku čistého výnosu a provádí jednorázový výkup. `UnitTreasure` ukládá potvrzený královský odvoz (identitu kolonie a částku); vlastníkova aktualizace znovu ověří polohu, vlastnictví a přístup do Evropy. Sdílený dialog v `gui.dialog` pouze zobrazuje nabídku a předává potvrzení. Obrazovky kolonie a Evropy zpřístupňují odpovídající cestu. Implementace z 22. října 2026 prošla [cíleným ověřením](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17291); úplná regrese dávky zůstává otevřená.

Obchod s cizí kolonií (R-0167) používá modelovou nabídku a atomický převod skutečného nákladu, skladu a zlata. Balíček `gui.screen.foreigncolony` zobrazuje modelové limity a potvrzení; pravidla cen a oprávnění zůstávají v modelu. [Cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17285) nenahrazuje úplnou regresi.


### Evidence královské armády (R-0185)

`model.RoyalRoster` vlastní trvalé identity a složení královské armády, stav rezervy,
odeslaných a zničených členů a zbytek vyprodukovaných sov. `PlayerKing` ji ukládá
přes `model.store`; produkce koloniálního hráče ji rozšiřuje pouze před vyhlášením
nezávislosti. Načtení ověřuje složení podle obtížnosti a cyklu růstu, nepřidává
náhrady za zničené členy. Kongres pouze čte a zobrazuje stav. Skutečnou přepravu
a propojení členů s bojovými jednotkami vlastní R-0186. Dílčí ověření je uvedeno
v [testové evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17310).


### Revoluční bojové bonusy (R-0178)

`model.CombatStrengths` určuje bombardování kolonie a přepadení v terénu podle
role, příslušné Koruny, vyhlášení nezávislosti a místa boje. Sdílený výpočet
používá náhled i rozhodnutí boje; GUI pouze zobrazuje jeho pojmenované bonusy.
`UnitFreeColonist` a `UnitPo` uchovávají původ doručeného intervenčního vojáka;
načtení odmítá příznak na nesprávné roli nebo vlastníkovi. Převzetí jednotky
a přechod do civilní práce původ ruší. Samotné doručení zůstává v R-0190.
[Dílčí ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17318)
nenahrazuje úplnou akceptaci dávky.


### Nasazení REF (R-0186)

`model` validuje odeslání a opětovné naložení skutečných královských transportů;
`RoyalRoster` váže jednotky na trvalé členy a odděluje zajetí od zničení.
`ai.KingRobotPlayer` vybírá pobřežní cíl, trasu a návrat pro zbývající rezervy,
používá sdílenou plavbu, pohyb, náklad a boj. Převzatí obyvatelé kolonie nejsou
novými členy REF. Kongres zobrazuje i zajaté členy. Uložená hra zachovává vazby,
cíl a počet neúspěšných tahů; přehled výsledků je v
[testové evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17326).


### Podpora příčiny při útoku na kolonii (R-0188)

`CombatStrengths` čte přesný zlomek podpory z `Colony.getRebelSupport()` a politickou
příslušnost kolonie. Přidává jediný útočný bonus pro příslušného povstalce nebo
Korunu; náhled i výsledek používají stejný výpočet. Snapshot uchovává identitu
vlastníků, příslušnost i zlomek, takže změna zaokrouhleně stejné podpory také
zneplatní potvrzení. GUI pouze formátuje samostatný bonus; pravidla politické
produkce se nemění. Viz [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17335).


### Cíl zahraniční pomoci po vyhlášení nezávislosti

`model.InterventionTarget` vlastní pevný cíl, skutečně vyrobené sovy a jednorázově získaný nárok. `Player` jej zahajuje před produkcí prvního povstaleckého tahu a ukládá přes `store.InterventionPo`; načtení ani zobrazení nepřičítá produkci. Kongres a hlášení tahu pouze zobrazují modelový stav. Fyzická dodávka patří do R-0190, následné skórování do R-0196. [Cílené ověření R-0189](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17356) nenahrazuje úplnou přejímku dávky.


`Model.deliverInterventionForces` nyní ověřuje získaný a dosud nevyužitý nárok, příslušnost hráče, přístupnost zvoleného přístavu a kapacitu ID před vytvořením osmi jednotek. Výběr nejnižšího ID používá geografickou dostupnost; blokace zachovává čekající stav místo přesunu do dalšího přístavu. Úspěch ukládá příznak doručení spolu s hlášením, načtení samo dodávku neprovádí. [Ověření R-0190](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17363) zatím nezahrnuje následnou integraci přednosti porážky R-0192.

### Kalendář a výsledky volné hry

Dohoda z 16. listopadu 2026 ruší kalendářní omezení freegame. Pole
`Calendar.scoredPlay` nyní rozlišuje volnou hru bez časového limitu od misí
s vlastním koncem; uložený `endYear` volnou hru neukončuje. `GameManager`
uchovává jediné skóre při výsledku a nemění ho při pokračování bez bodování.
Pravidla a odpovědnosti popisují [cíle freegame](#volitelne-cile-freegame-2026-11-16).
Historická přejímka původních lhůt zůstává v [evidenci R-0193](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17420).

### Placené skupiny veteránů (R-0169, 2026-10-23)

`Player` uchovává intervaly, nabídku a zaplacené skupiny. `Model` vybírá kontaktovaného mírového vydavatele, ověřuje potvrzení před platbou a doručuje veterány pomocí společných pravidel přístavu a blokády používaných intervencí. `MercenaryOfferDialog` zobrazuje modelovou nabídku na aktuální obrazovce; přehled evropských vztahů umožňuje návrat k nevyřízené nabídce. Modelová událost oznamuje skutečné doručení v přehledu tahu. Počítačové národy sdílejí stav nabídky, nová nákupní strategie AI není součástí změny. [Cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17384); úplná akceptace dávky čeká.

## Říční koridory a produkce (R-0290)

1. [Pravidlo řek](gap-analysis.md#river-corridors) vlastní dosavadní model:
   `Terrain` vybírá říční výnos, `ResourceOverlay` povolené kombinace a
   `WorldMap` ověřuje mapový stav. `UnitType` posuzuje odbornost podle celého
   terénu včetně řeky; náhled práce, `ColonyField` i výběr domorodých profesí
   používají stejný dotaz. Přirozené říční výnosy pro domorodé hospodářství
   nepřebírají původní zemědělské výnosy podkladového terénu.
2. Model zakládání, orby a načítání odmítá nepovolené říční kombinace před
   mutací. Generátor odstraňuje říční lesy před rozdělením zdrojů a neumisťuje
   sídla na řeku. AI používá společné dotazy pro založení i výnos. GUI pouze
   zobrazuje důvody odmítnutí, průběh toku, mostek a stávající značku naleziště.
   Odpovědnosti balíčků ani závislosti mezi vrstvami se nemění.

### Společný rám herních obrazovek (R-0307)

`gui.util.InGamePage` skládá existující ovládací prvky, posuvný obsah a
`gui.screen.game.components.StatusBar`. Jednotlivé obrazovky a dialogy dál
vlastní svůj obsah, životní cyklus, navigaci a modelové příkazy. Rám čte stav
přes stávající presenter; nevytváří herní pravidla ani závislost modelu na GUI.
Viz [R-0307](requirements/done/R-0307.md) a [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18581).

### Společná tlačítka a ikony (R-0316)

`gui.util.ActionButtons` vytváří standardní JavaFX tlačítka, přepínače a
rozbalovací tlačítka s povinnou ikonou z `gui.image.ButtonIcon`. Katalog načítá
sdílené atlasy, zatímco `gui/ToolbarControls.css` určuje jediný vzhled ovládacího
prvku. Obrazovky vybírají význam ikony a dál vlastní své akce. Jde o stávající
odpovědnost prezentačních utilit a poskytování obrázků, bez nové modelové nebo
AI závislosti. [Vizuální pravidlo](graphics.md#jednotna-papirova-tlacitka-2026-10-27)
a [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19004)
jsou autoritativní pro vzhled a přijetí.

## Průzkumný hráč mimo herní vrstvy

1. [akropia-ux-test](../akropia-ux-test/pom.xml) je samostatné vývojové nářadí podle [R-0334](requirements/done/R-0334.md). Ovládá skutečnou obrazovku přes X11 a nevolá herní model, AI ani testovací page objects. Nemění odpovědnosti Java balíčků.
2. [Provoz a evidence](ux-playtesting.md) rozlišují technické ověření nástroje, hráčská pozorování AI a běžnou regresní přejímku.

### Pracovní pole a místní rybolov — rozpracovaná integrace R-0405

1. Pracovní přiřazení nadále vlastní model. `PlaceColonyField` obsahuje jediného
   člověka, pole a vyráběné zboží; jako mapové umístění poskytuje skutečnou polohu.
   Dotazy na příslušnost ke kolonii musí rozpoznat pracovní přiřazení před obecným
   mapovým umístěním. AI nepovažuje platně pracujícího člověka za volnou jednotku.
2. `AbstractUnit` počítá cenu přesunu mezi pracemi společnými terénními pravidly;
   přiřazení na témže poli stojí nula. Místní rybolov používá schválený jeden bod.
   `ColonyJobChoice` váže mapovou nabídku na konkrétní práci a přijímající kolonii.
   GUI nabídku pouze zobrazuje a znovu vyhodnocený příkaz provádí model.
3. Podle [R-0414](requirements/done/R-0414.md) `AbstractUnit.canCancelColonyWork`
   předem ověří návrat rybáře. `cancelColonyWork` u něj provede placený návrat
   přes `returnToWorkingColony`; bez bodu nebo legálního návratu zachová práci
   i umístění. Zrušení už nevytváří nepracující `PlaceFishingGround` na vodě.
   Pozemní pracovník zůstává na místě. `hasAssignedWork` sdílí s GUI stav práce
   a rozkazů; přímý krok a nový rozkaz go-to nesmějí automaticky zrušit práci.

4. Jde o popis rozpracovaného zdroje z 2026-11-03, nikoli potvrzenou přejímku.
   Výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19701).


### Změny R-0406–R-0409 — lokálně ověřeno 2026-11-04

1. Výsledek plavby nadále vlastní model: `Ship` zaznamenává skutečný konec
   jednorázové plavby. `PlaceHighSea` uchovává, zda už oznámil zablokovaný
   návrat, aby Continue nebo další čekající tah nevydal duplicitu.
   `TradeRouteNavigator` oznamuje změnu konečného důvodu
   pozastavení. `TeService` a spouštění přehledu ignorují interní přechody mezi
   mapou a mořem; neodvozují dostupnost cíle.
2. `DialogTradeRouteCargo` používá `GameScreen` a `InGamePage`; zachovává
   modelové příkazy a uchovává místo návratu. Odpovědnosti balíčků se nemění.
3. Přesné třetiny formátuje GUI. Cena, povolení a spotřeba
   pohybu zůstávají v modelových dotazech jednotky. `canMoveStepTo` čte stejné
   podmínky jako provedení jednotlivého kroku, bez mutace. Prohlédnutí
   sousedního pole ponechává vybranou jednotku pro náhled kroku.
4. `Model.isColonyFoundingWaitingForMovement` sdílí všechny ostatní podmínky
   skutečného založení; GUI podle něj nabízí pouze vysvětlení. Nový uložený
   příznak nevzniká. [Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19915)
   byla dokončena 2026-11-04.


### Kamera hlavního pohledu (R-0412)

1. `gui.screen.game.gamepanel.VisibleAreaService` a `CanvasArea` omezují herní kameru jejím středem na hranice světa; editor zachovává původní omezení celého výřezu. `Area` převádí i záporné pixely bez výběru krajního pole. `MinimapProjection` zobrazuje průnik výřezu se světem. Modelová velikost světa, pohyb, průzkum a uložená data se nemění. [Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20117).


### Přiřazení trasy vybranému dopravci — R-0415

1. Implementace přijatá 2026-11-05: `Model.getNearestTradeRouteStop` vybírá legální zastávku přes sdílené ceny `TradeRouteNavigator.approachCost` a `PathFinder`. Stejnou volbu používá nové i původní přiřazovací UI. `Model.changeTradeRoute` ověří původní přiřazení a všechny podmínky před jeho výměnou; nezahajuje pohyb ani převody a odmítá přechod Atlantiku.
2. `DialogCarrierTradeRoute` drží pouze rozpracovaný výběr. `ButtonsGamePanel` zpřístupní stejnou operaci z karty vybraného dopravce a kontextu; `RightPanelPresenter` obnoví zobrazení po změně rozkazu. Odpovědnosti balíčků se nemění. [R-0415](requirements/done/R-0415.md) vlastní chování, [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20153) přejímku.

## Nastavení generovaného světa (R-0437)
1. `model.generation` vlastní rozměry, rozložení pevniny a stabilní převod textového seedu. Verze 2 používá nastavitelný svět; existující numerický referenční profil zůstává verzí 1 pro přímé modelové volání. Nejde o migraci uložených her.
2. `GeneratedWorldPo` uchovává původní seed, velikost, rozložení a verzi; `Model` kontroluje úplnost a shodu s uloženou mapou. Načtení nic negeneruje.
3. `ScreenFreePlay` vlastní pouze vstupy a kroky. Generování terénu běží na pozadí, vytvoření herní instance a její aktivace přes existující kontroléry probíhá na JavaFX vlákně. [R-0437](requirements/done/R-0437.md) určuje přejímku.

## Měření FPS na JavaFX vlákně — 12. listopadu 2026

`gui.util.FpsCounter` počítá dokončené snímky z `GamePanelComponent.paintFrame`.
Veřejný konstruktor používá monotónní `System.nanoTime()`; měření nemá Swing/AWT
závislost, timer ani vlastní vlákno. Volání zůstávají na JavaFX vlákně.
`start()` resetuje čas, počet snímků i FPS, `stop()` zakáže další počítání.
První snímek po uplynutí alespoň sekundy uzavře interval: celočíselné FPS jsou
počet snímků dělený skutečně uplynulými sekundami (zaokrouhlení dolů).
Další interval začíná časem tohoto snímku. Bez vykreslování zůstává poslední
hodnota; nový start nezahrnuje pauzu. `getFps()` zůstává dostupné, současní
volající jeho hodnotu nezobrazují. Balíčkový konstruktor s `LongSupplier`
slouží deterministickým testům bez čekání.

Změna odstraňuje zachycenou blokující cestu přes Swing `Timer.start()`
a inicializaci macOS AppKit. Neprokazuje absenci jiných příčin zamrznutí.
Lokální ověření popisuje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5193).

### Výběr cíle dopravce — 2026-11-17

1. `Model.getTradeRouteDestinationProblem` ověřuje vlastníka dopravce, přiřazení, aktuální trasu, dostupnost a dosažitelnost cíle prostřednictvím existujících pravidel přiřazení. `changeTradeRouteDestination` po validaci mění pouze přijaté zastávky, cíl a důvod čekání; zachovává polohu, náklad i záznam již zpracované návštěvy. `updateTradeRoute` při odebrání cíle vybere následující zbývající zastávku v cyklickém pořadí. UI z tohoto modelového kontraktu odvozuje dostupnost voleb.
2. Odpovědnosti balíčků se nemění. Editor trasy poskytuje dropdown pro každého dopravce a standardní modální potvrzení smazání. Navigace v tahu a obsluha nákladu zůstávají v modelu. [Chování](gap-analysis.md#carrier-destination-and-route-deletion-agreed-2026-11-17), [lokální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21284).


## Populace, přetažení a zánik města — 23. listopadu 2026

1. `ColonyBuildingQueue` ověřuje populační práh při zadání i dokončení stavby; stejnou překážku čte nabídka placeného dokončení. Kladiva zůstávají společnou zásobou a čekající první projekt se nepřeskakuje.
2. `Colony.populationChanged` po odchodu obyvatele upraví politické body bez zničení města. `Model.getEmptyColoniesBeforeEndTurn` vybírá prázdná města aktuálního hráče; `endTurn` znovu ověří přesný potvrzený seznam před jejich odstraněním. AI potvrdí vlastní prázdná města automaticky. Save/load zachovává prázdné město bez nového schématu.
3. `GameModelController` před výpočtem tahu zobrazí stávající `DialogDestroyColony` se seznamem prázdných měst. Zrušení nic nezmění; potvrzení předá seznam modelu. Jednotlivé přesuny již neotevírají okamžité potvrzení zániku.
4. Přímé pracovní přesuny nadále validuje `AbstractUnit`; UI čte jeho dotaz na chybějící pohyb a odloží modální vysvětlení až za nativní konec tažení. Původní práce se při odmítnutí nemění. Vlastníci balíčků ani vazby model/UI se nemění. [Pravidla](gap-analysis.md#population-during-construction-and-empty-colonies-2026-11-21), [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669).

## Přehrávání ukázek menu — 25. listopadu 2026

Balíček `gui.screen.menu.demo` vlastní definici, načtení a časování ukázky.
Každé přehrání vytváří samostatný `Model`; používá jeho validované operace,
bez připojení ke controlleru aktivní partie, ukládání nebo AI.
`DemoMapPainter` v `gui.screen.game.gamepanel` skládá společné kreslicí
vrstvy s vlastními instancemi mapových cache. Kreslicí služby přijímají
zdroj modelu a pozorovatele; běžná mapa zachovává dosavadní controller.
První scéna prošla místní přejímkou 25. listopadu 2026; viz
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1).


### Ladicí okno scén — 25. listopadu 2026

Stejný balíček obsahuje `DemoPlayback` (časová osa a rekonstrukce modelu
při posunu zpět) a `DemoStudio` (vývojářské ovládání). Menu i studio používají
`DemoView`. Parametry `--demo-studio=/cesta/k/demos`
otevřou studio místo menu. Každý podadresář obsahuje `scene.json` a soubor
uvedený v `initialState`: scénář JSON nebo uloženou hru `.akropia`.
Čtení archivů používá existující validaci `GameModelPoDao`; vstupy se nepřepisují.

Studio nabízí výběr scény, přehrávání/pauzu, stop, posuvník, sousední kroky,
rychlost, smyčku a reload. Reload obnoví oba vstupy a zachová čas v mezích
nové délky; chyba ponechá poslední načtený náhled. Panel jednotek uvádí ID
pro autorské mapování aktérů. Lokální přejímka je doložena ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21807).


Pro běžné spuštění z kořene repozitáře stačí:

```bash
bash scripts/run-demo-studio.sh
```

Skript používá existující `run-game.sh` pro volbu JDK a spuštění Maven;
parametry studia i relativní cestu ke scénám doplňuje automaticky.
Lze jej zavolat i absolutní cestou z jiného pracovního adresáře.

Pro ladění přibalené scény použijte jako adresář
`akropia-game/src/main/resources/demos` (absolutní cestu). Každý podadresář
se objeví v seznamu pod svým názvem. Soubor `initialState` musí být přímo
vedle `scene.json`; nelze odkazovat mimo adresář scény. Názvy aktérů v
`actors` se mapují na číselná ID jednotek vypsaná v dolním panelu.

Postup: připravit výchozí stav v editoru, uložit jej vedle režie, upravit
`initialState`, `actors`, `camera` a `steps`, načíst scénu a ladit
`durationMs` s tlačítkem Reload. Přepínač rychlosti mění pouze tempo
náhledu; neukládá změny do JSON. Přehrát/pauza pokračuje od aktuálního času,
Stop vrací na začátek. Přesun posuvníku a reload pozastaví přehrávání.
Kroky s nulovou délkou se provedou v pořadí scénáře na příslušné časové
hranici. Načtený počáteční stav se uchovává v paměti až do reloadu.
Modelové operace při posunu vpřed běží bez čekání; posun zpět vytvoří
nový izolovaný model. Náhodné bojové scény nejsou součástí této dodávky.

Studio nyní zobrazuje pod ovládáním jednotku pod kurzorem: alias režie, ID,
lokalizovaný typ a souřadnice políčka. Identifikace používá aktuální vykreslenou
polohu včetně rozpracované animace; na prázdném políčku ukazuje souřadnice.
Mimo mapu řádek vyprázdní. Hlavní menu zůstává neinteraktivní.
`DemoMapPainter` poskytuje také převod bodu na pole a identitu vykreslené jednotky.

Akce `animate` používá `actor`, `from`, `to` a `durationMs`. Pouze vizuálně
přesune jednotku z `from` na její již platnou modelovou polohu `to`; jiný cíl
odmítne. První scéna ji používá bezprostředně po `found`: zakladatel ID 0
plynule přejde z [25,15] na přidělené pole [25,14] během 1 200 ms. Herní
přiřazení práce zůstává součástí založení kolonie. Lokální přejímku dokládá [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21879).


## Jediný seznam zastávek obchodní trasy — 2. prosince 2026

1. `model.TradeRoute` a `model.store.TradeRoutePo` ukládají jen cyklický seznam zastávek; samostatný `startColonyId` byl odstraněn. `Model.createTradeRoute` zahrne město vybrané při založení jako běžnou zastávku, pokud v seznamu ještě není. Validace úprav i `TradeRoutePlanner` vycházejí ze sousedních zastávek tohoto seznamu, včetně návratu z poslední na první. Připravené scénáře používají aktuální schéma; migrace hráčských uložených her se nepřidává.
2. `gui.screen.game.gamepanel.TradeRoutePlanningPainter` sdílí geometrii tahů mezi kresbou a detekcí zásahu. `TradeRoutePlanning` vybírá a zvýrazňuje podle bodu na canvasu a skutečné šířky tahu včetně obrysu a námořního čárkování. Modelová políčka nadále určují cestu dopravce, nikoli klikací oblast.
3. Odpovědnosti balíčků zůstávají stejné. [Chování hráče](ux.md#planovani-obchodnich-tras), [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22025).

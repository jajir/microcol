## UC-060/065/066/114: Poutník a odmítnutí návštěvy osady — 10. prosince 2026

1. Pokus o vstup do známé sousední osady bez dostupné akce vysvětlí,
   že misie potřebuje misionáře a útok způsobilou ozbrojenou pozemní jednotku.
   TC132/01–05 ověřují hlášení v obou jazycích, zavření pomocí OK/Escape,
   zachování herního stavu a nedostupnost zrušeného UC-062. TC137/03
   pokrývá také neozbrojeného kolonistu; TC133 a ostatní TC137 zachovávají
   platnou cestu misie a útoku.
2. TC100/08–09 kontrolují český i anglický popisek poutníka v encyklopedii:
   dohled do dvou polí bez koně, výhodu při průzkumu zvěstí a omezení vstupu
   do osad. Pravidla jednotky se nemění. Skutečné výsledky vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L417).

## Přímé pracovní přesuny pasažérů — 10. prosince 2026

UC-025/032 zahrnují přetažení pasažéra z vlastní lodě v přístavu přímo do
budovy, školy či na pracovní políčko včetně rybolovu, pokud to dovolují
společná pravidla. Odmítnutí vysvětlí konkrétní překážku a zachová celý stav.
TC29/F21 TC_13–TC_17 doplňují truhlárnu, plný sklad výstroje, konvertitu a
nezpůsobilého učitele; TC_10–TC_12 nadále ověřují pracovní pole.
[Pravidla](gap-analysis.md#workers-on-world-map),
[přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L456).

## UC-006/032: odkrytí okolí pracovníkem — 7. prosince 2026

1. Po přiřazení pracovníka na okolní pole a zavření detailu kolonie se
   nově odkrytá krajina napojí na známou mapu bez původního obrysu mlhy.
   Nová hranice nadále odděluje neprozkoumaná políčka.
2. Scénář `TC26/F18/12` a stav přejímky jsou v
   [testové evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L561).

## Přímé přiřazení pasažéra k práci — 7. prosince 2026

1. UC-025 a UC-032: z nákladového prostoru vlastní lodi v přístavu kolonie
   přetáhnout kolonistu přímo na pole. TC29/F21, scénáře TC_10–TC_12,
   ověřují úspěch a Continue, odmítnutí bez pohybových bodů a obsazené pole;
   kontrolují také vybavení, zásoby, druhého pasažéra a body lodě.
2. Modelové hranice pokrývá `PassengerTransferTest`; okolní pracovní cesty
   chrání TC39/F31 a TC40/F32. [Pravidla](gap-analysis.md#workers-on-world-map),
   [výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22283).

## UC-032/038: návrat pracovníka přetažením na město — 6. prosince 2026

1. Pracovníka z okolního pole lze přetáhnout na střed mapky kolonie a vrátit
   mezi volné jednotky. Přesun používá stávající pravidla pohybu; zrušení
   tažení a odmítnutí bez pohybu ponechají původní práci. Prázdné město zůstává.
2. `TC_39_F31_shared_colony_fields_test/TC_11/13` ověřuje odmítnutí,
   zrušení i úspěšný návrat. [Průchod hráče](ux.md#odmitnute-pretazeni-pracovnika-bez-pohybu-2026-11-10),
   [přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22231).

## UC-114: čitelná nápověda Poznání — 6. prosince 2026

1. Čtení tématu Poznání vysvětluje sovy a postup získání, uvádí společná
   pravidla jednou a odděluje herní účinky od historie u všech 25 položek.
   Hledání pokrývá nový text; návrat nemění partii.
2. `TC_100_F91_colonizopedia_test` ověřuje českou i anglickou verzi,
   menší i větší okno, obrázky, odkazy, nové nadpisy a hledání.
   `TC_56_F47_congress_test` zachovává otevření tématu přímo z Poznání
   a kontrolu nezměněných sov. [Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L809).

## UC-022/114: vlastní jména jednotek — 6. prosince 2026

1. UC-022 a UC-114 doplňují trvalé jméno lodě nebo kolonisty. Typ a schopnosti
   zůstávají viditelné; výuka, převzetí a save/load nemění jméno.
   [Pravidla](gap-analysis.md#unit-personal-names).
2. `TC_20_F02_colony_names_test.TC_06_unit_names_remain_visible_after_save_and_load`
   ověřuje jméno i typ pracovníka a lodě na mapě před uložením a po načtení.
   `TC_48_F39_ship_purchase_prices_test.TC_01_cancel_buy_twice_and_continue`
   ověřuje jména nově koupených lodí, jejich jedinečnost, přístupné označení
   v přístavu a zachování při Continue. Modelové hranice kontroluje `UnitNamesTest`.
   Skutečné výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L844).

## Detail obchodní cesty — úprava rozložení 5. prosince 2026

1. UC-029/030/116: záložky mají levé odsazení a text bez podtržení,
   zastávky nemají vodorovné oddělení a mazání je dostupné v horní liště
   ze všech záložek. Potvrzení i zrušení mazání zachovávají stávající pravidla.
   TC117/06 ověřuje linku, text a fokus; TC119/03 mazání ze všech záložek,
   TC119/08 horní lištu při 1024 × 768 a TC206 akce i chybějící oddělovače.
   [Chování](ux.md#trade-route-direct-editing),
   [výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L968).

## UC-001/003/115: galerie nové hry — 5. prosince 2026

1. `TC_24_F15_free_play_setup_test/TC_15` ověřuje galerii pěti map, zalomení
   karet, horní navigaci, zachování parametrů i jména a start vybraného světa.
   `TC_16` ověřuje runtime developer mode a osobní jméno běžného hráče.
2. TC24, TC122 a TC198 zachovávají kontrolu připravených výprav, generovaných
   světů a Severní Ameriky. Stávající scénáře výběru jiného národa jej explicitně
   zapínají v developer mode. Pravidla: [volná hra](free-play-maps.md#new-game-gallery-2026-12-05);
   výsledky: [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22155).

## UC-031/033/114/119: pořadí panelů a obrázek pole — 5. prosince 2026

1. `TC_195_F227_colony_layout_test` kontroluje výchozí pořadí okolí,
   přístavu, výstavby a školy, první dvě řady v širokém okně a zachované
   ovládání v malém okně. Nadpis okolí je text; výběr pole zůstává na mapce.
2. Náhled vybraného pole je vedle mapky nad údaji o terénu, včetně
   automaticky vybraného středu. Výběr jednotek a produkce zůstává vpravo.
   Scénáře zachovávají kontrolu výroby, klávesnice, přesunů a zrušení.
3. Rozložení vlastní [UX pravidla](ux.md#colony-panel-order-2026-12-05),
   výsledky [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1106).

## UC-031/033/042/043/114/119: pevné přehledy školy a výstavby — 3. prosince 2026

1. `TC_195_F227_colony_layout_test/TC_06` kontroluje současnou viditelnost
   a pevné rozměry přehledů, menší okno, otevření obou dialogů, návrat
   a pořadí zavírání klávesou Escape.
2. `TC_68_F59_education_test/TC_09` přiřadí dvě nezávislé výuky přes dialog
   a ověří jejich přehledy i samostatné zrušení; TC_01/03 kontrolují postup
   a pozastavený kurz po odchodu učitele.
3. `TC_32_F24_construction_eligibility_test` zachovává herní aserce a ovládá
   plán v dialogu; TC_12 po změně práce plán znovu otevře, TC_13 ověřuje
   následný projekt i nedostatečnou populaci. TC_14 ověřuje pouze první čekající
   projekt bez posuvníku, prázdnou frontu, samotnou aktuální stavbu i obnovu
   po odstranění projektů; TC_05 kontroluje český text. Celá fronta zůstává
   v dialogu Plán. Školní přiřazení zůstává modelové, student nemění práci.
4. Aktuální chování popisují [UX pravidla](ux.md#fixed-colony-panels-2026-12-03),
   skutečné výsledky [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1293).
   Zjednodušení Construction má [samostatnou přejímku](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1246).
   Starší inline ovládání níže je nahrazené tímto postupem.

## Formuláře menu a klávesové zkratky — 1. prosince 2026

1. UC-001/002/114/115/119: `TC_21_F15_free_play_screen_navigation_test`
   TC17 kontroluje levé zarovnání a podklad při fokusu. `TC_84_F75_framed_settings_test`
   TC08/10–15 pokrývají menu a herní vstup do editoru, návraty a EN/CS.
   Výsledky jsou v [lokální evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1413).
2. Upřesnění šířky téhož dne měří přesnou společnou pravou hranu posuvných
   ploch a vyplnění obsahu, včetně širokého editoru kláves v TC84/12.
   Přejímku uvádí [evidence šířky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1373).


## UC-001/002/114/115/119: výška úvodního menu — 30. listopadu 2026

1. Úvodní menu používá stejně vysokou oblohu a zem, pružnou výšku moře,
   krátký odraz a nadpis bez vlnek zarovnaný spodní hranou písmen se sluncem.
   Pravidla a ovládání Pokračovat, Nová hra, Nastavení a Načíst hru zůstávají.
2. `TC_83_F74_wooden_buttons_test.TC_01_menu_navigation_uses_wooden_buttons`
   ověřuje barvy, pásy, skutečné obrysy nadpisu a slunce, pevnou délku odrazu,
   jazyky a změny velikosti. TC21/13 ověřuje náhled a nabídku; TC192/07–08
   oba hostitele nastavení a načítání. Výsledky vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1495), vzhled
   [grafická dokumentace](graphics.md#compact-menu-2026-11-30).

## Regresní opravy podle současných pravidel — 23. listopadu 2026

1. TC01 a TC101 ověřují ruční vylodění v přístavu včetně zachování pasažérů
   na lodi při příjezdu. TC132/01–05 zachovávají identifikátory, ale podle
   [aktuálních pravidel domorodých vztahů](gap-analysis.md#native-and-european-relations)
   ověřují nedostupnost zrušené návštěvy náčelníka a nezměněný herní stav.
2. Rozsah původních selhání, související scénáře a skutečné výsledky přejímky
   jsou v [regresní evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1975).
   Nová herní pravidla tento úkol nezavádí.

## UC-025/114: nápověda k ručnímu vylodění — 23. listopadu 2026
1. A-UX-006: česká i anglická nápověda a popisky rozlišují příjezd lodi,
   ruční přesun cestujícího na břeh a vyložení zboží. Postup vlastní
   [UX pravidla](ux.md#cestujici-pri-prijezdu-do-pristavu-21-listopadu-2026).
2. TC100/02, /05, TC103/06, TC195/07–08 a stávající TC29/TC38 pokrývají
   texty a související hráčskou cestu. Stav přejímky zaznamenává
   [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2061).

## UC-043/044/045: okamžitá obnova po dostavění — 23. listopadu 2026

1. Nákup dokončení aktualizuje kartu budovy, související produkci, zásoby,
   frontu a pokladnu v otevřené kolonii podle [UX kontraktu](ux.md#okamzity-vysledek-dostaveni-23-listopadu-2026).
2. `TC_55_F46_rush_construction_test/TC_01` kontroluje skutečně zobrazené
   vylepšení, zásoby a zachování ostatních karet; TC_04 vznik nové budovy.
   TC_02 zachovává odmítnutí změněné nabídky bez výměny karet.
   Běžné dostavění pokrývají `ConstructionRushTest` a TC54, dokončení jednotky
   také TC62/03. Výsledky jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2127).


## UC-114/119: neutrální potvrzení — 19. listopadu 2026

Sdílené potvrzovací akce používají [neutrální vzhled](ux.md#neutralni-potvrzovaci-tlacitka-19-listopadu-2026).
`TC_83_F74_wooden_buttons_test` / `TC_04_modal_final_actions_share_alignment_and_safe_keyboard`
ověřuje krémový podklad, hover a fokus spolu s dosavadními cestami Enter,
Space a Escape. Herní výsledky a pořadí akcí se nemění.
## UC-013/016/043/114/119: ikony a místo příjezdu v přehledu — 18. listopadu 2026

Úprava 19. listopadu 2026: ikona, popis a navigační akce jsou ve třech
zarovnaných sloupcích bez dělicích čar; rozložení kontroluje TC180/04.
Zprávy označují jednotku nebo kolonii ikonou. Návrat lodi na mapu nabízí
terčík vedoucí k zaznamenanému místu příjezdu, také po uložení a načtení.
Chování a cesta hráče jsou v [UX přehledu událostí](ux.md#prehled-udalosti-14-listopadu-2026),
scénáře a výsledky v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2836).

## Dokončení práce pionýra — 18. listopadu 2026

## UC-033/042: dostupnost vybrané stavby po přesunu pracovníka — 18. listopadu 2026

1. `TC_32_F24_construction_eligibility_test/TC_12` ponechá otevřenou
   Construction a vybraný Lumber Mill. Přetažení pracovníka mezi budovou
   a Outside colony mění populaci 3 → 2 → 3 → 2 → 3; test kontroluje
   skrytí a opětovné nabídnutí projektu, zachování fronty a následné potvrzení
   (úprava nabídky 19. listopadu 2026). TC_01 a TC_04 ověřují skrytí kvůli
   populaci, předchůdci, zakladateli a frontě i odmítnutí zastaralého potvrzení;
   nedostatek práce a nástrojů nabídku neblokuje.
2. [Chování](ux.md#dostupnost-stavby-pri-presunu-pracovnika-18-listopadu-2026)
   a [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2889)
   doplňují stávající přejímku staveb; nemění pravidlo minimální populace.


UC-019–021: po úspěšném dokončení orby, kácení nebo silnice může pracovník
hned ve stejném tahu pokračovat s plným aktuálním přídělem pohybu. Ruční
zrušení ani neplatná práce pohyb nevracejí. Pravidlo vlastní
[průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport),
konkrétní scénáře a výsledky uvádí
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21498).

## UC-005: čekání na tahy soupeřů — 17. listopadu 2026

1. Po potvrzení dalšího tahu se zobrazí neuzavíratelný modal s veslaři a
   lokalizovaným textem. Trvá alespoň dvě sekundy a do dokončení zpracování;
   následná rozhodnutí a hlášení čekají na jeho zavření. Selhání výpočtu
   uvolní čekání a nabídne informaci o obnově hry.
2. `TC_212_F28_turn_waiting_test` pokrývá rychlý i pomalý tah, blokování
   zavření, chybu a češtinu. [Pravidla UX](ux.md) a
   [stav ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3203).

## Kontext pracovníka — 16. listopadu 2026

1. UC-011/014 a pracovní cesty kolonie používají stejnou nabídku dostupných
   příkazů podle [UX kontraktu](ux.md#kontextove-prikazy-pracovnika-16-listopadu-2026).
   TC40 kontroluje dostupnou práci uvnitř i na poli, TC204 mapovou nabídku,
   TC18 nedostatek nástrojů a TC202 nemožný návrat rybáře. TC25/68/96
   kontrolují nedostupné vybavení, odstranění odbornosti a vysvěcení.
2. Výsledek lokální přejímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3330).

## UC-019/020/043/114/119: navigace z hlášení — 14. listopadu 2026

1. Z hlášení o dokončené orbě hráč přejde na zaznamenané políčko; tím
   nevydává další rozkaz. Zprávy o vlastní kolonii nabízejí její existující
   detail a zobrazení známé polohy na mapě. Pravidla ovládání a návratu jsou
   v [UX přehledu](ux.md#prehled-udalosti-14-listopadu-2026).
2. `TC_18_F01_plow_field_test.TC_09` ověřuje české tlačítko mapy, dokončené
   pole a Continue. `TC_180_F204_project_and_overflow_notices_test.TC_01–04`
   pokrývá město, odmítnutí ztracené kolonie, zachované zprávy, vzhled a
   posunutí dlouhého seznamu po návštěvě mapy i města.
3. Výsledky a rozsah místní přejímky uvádí
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3798).

## UC-043/114/119: výchozí písmo a nečinná výstavba — 14. listopadu 2026
1. [UX kontrakt](ux.md#prubeh-stavby-ve-meste-10-listopadu-2026) určuje společné výchozí písmo a návod místo pruhů pouze bez vybrané stavby. Vybraná pozastavená stavba zachovává práci i nástroje; hláška o čekání na kladiva mizí.
2. `TC_54_F45_shared_hammers_test` ověřuje prázdnou frontu, průběh a nulovou produkci; `TC_195_F227_colony_layout_test.TC_06_overviews_reorder_and_inline_editors` kontroluje návod, dědění velikosti písma a cestu do editoru. [Výsledek ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3916).

## UC-114: menu nápovědy — 14. listopadu 2026

1. Seznam témat používá samostatné kreslené karty, významové ikony 32 × 32
   a okrový podtržený výběr jako statistiky. Dlouhé názvy se zalamují.
   Vyhledávání, šipky, samostatné posouvání článku i témat a návrat do hry
   zachovávají dosavadní chování. Viz [UX pravidla](ux.md#menu-napovedy-14-listopadu-2026).
2. Ověření: `TC_100_F91_colonizopedia_test`; [stav přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4049).

## UC-114/119 a UC-113: modální tlačítka — 14. listopadu 2026

1. Společné [UX pravidlo](ux.md#tlacitka-modalnich-oken-14-listopadu-2026)
   sjednocuje dokončení a zrušení vlastních modálních oken v EN/CS.
   TC83 ověřuje společný vzhled a klávesnici, TC191/01 také pořadí tří
   tlačítek při ochraně neuložené hry. TC114/01 ověřuje výslovný výběr
   nároku na půdu před akcí a zachovává kontroly plateb a herního stavu.
2. Výsledky a další cílené scénáře uvádí [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4091).
   Tato úprava sama neuzavírá celé use cases.

## UC-114: přepsání otevřené klávesovou zkratkou — 13. listopadu 2026

1. TC191/17 ověřuje [otevření přes ⌘S/Ctrl+S](save-load-navigation.md#otevreni-ukladani-klavesovou-zkratkou-13-listopadu-2026), opakovaný stisk během ukládání, dvojklik a jediné potvrzení s návratem na mapu. Další samostatné uložení zůstává dostupné. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4956).

## UC-114/119: Plovoucí panel mapy — 14. listopadu 2026

1. `TC_196_F228_world_minimap_test.TC_07_floating_panel_keeps_map_navigation_and_minimap_available`
   ověřuje celou šířku mapy, limit 1440 px, rozměry a okraje panelu,
   centrování mimo panel, izolaci vstupu a viditelnost minimapy v nízkém
   okně i při přepnutí do plánovače. Dále ověřuje pevnou velikost minimapy,
   společné odsazení, kompaktní výšku, rámeček náhledu a minimální výšku
   okna s nejméně 120 px pro posouvání. TC196/01–06 nadále chrání navigaci,
   průzkum, fokus a vykreslování mapy.
2. TC116 zachovává tvorbu a prohlížení tras včetně českého nízkého okna;
   TC188 kontroluje vzhled a ovládání hlavní obrazovky. Výsledky vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4489).

## UC-031/033/042: přímé ovládání fronty a kompaktní panely — 13. listopadu 2026

1. TC32/11 pokrývá přidání stavby a jednotky dvojklikem, odmítnutí nedostupné
   stavby a odebrání dvojklikem se zachováním kladiv. TC51, TC57 a TC62 ověřují
   skryté položky bez budovy či člena kongresu a jejich zpřístupnění po splnění.
2. TC19 ověřuje přesun zboží se sdíleným kresleným posuvníkem; TC68/09 omezenou
   šířku školních sloupců a TC195 odstraněné čáry a zarovnání Cargo Depot.
3. Výsledky: [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4969).

## UC-114: potvrzené přepsání a návrat — 13. listopadu 2026

1. [Návrat po přepsání](save-load-navigation.md#navrat-po-potvrzenem-prepsani-13-listopadu-2026) vrací hráče do hry a potvrzuje název bez přípony. TC191/16 zahrnuje přepsání dvojklikem i opakované přepsání tlačítkem; [výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5000).

## UC-031/033/042: stavební nabídka, školní místa a detail pole — 13. listopadu 2026

1. TC32/01 ověřuje skrytí vylepšení bez dokončeného předchůdce a papírové
   pozadí obou stavebních seznamů i při focusu. Model stále ověřuje přijetí zakázky.
2. TC68/09 ověřuje učitele ve skutečných místech 1 a 3 školy, prázdné místo 2,
   dvě nezávislé výuky a jejich zrušení. TC195 ověřuje prázdnou školu,
   informace o terénu, užší volby produkce a nápovědu ve stavovém řádku.
3. Chování popisují [UX pravidla](ux.md#spodni-karty-kolonie-13-listopadu-2026),
   výsledky [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5020).

## UC-114/119: opakované Continue — 12. listopadu 2026

## UC-114/119, UC-031/033/042: karty kolonie — 13. listopadu 2026
1. TC195 kontroluje tři přepínací karty a trvale viditelné Cargo Depot, nadpis
   vybraného přepravce bez mořského pozadí, oba stavební seznamy, školní sloupce
   a zachování focusu i posuvníku po kliknutí na venkovního pracovníka.
2. TC68/09 ověřuje okamžité přiřazení dvou učitelů ve školních sloupcích a
   samostatné zrušení volbou Bez výuky; ostatní scénáře zachovávají pravidla
   průběhu, pozastavení, náhrady a odmítnutí zastaralé volby. TC106 kontroluje
   přenosy nákladu. Viz [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5098).



`TC_191_F224_session_menu_test` TC09 opakuje návrat z hlavní nabídky klávesou C,
ověřuje viditelnou hru a obnovený stav; zachovává také myší cestu, češtinu,
nepovolené modifikátory a nedostupné Continue. Měření FPS při zobrazení hry
nepoužívá Swing timer. Výsledky a hranice ověření uvádí
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5193).

## UC-114: dokončení uložení — 12. listopadu 2026

1. [Ukládací formulář](save-load-navigation.md#potvrzeni-ulozeni-a-napoveda-12-listopadu-2026) po úspěšném zápisu vrací původní obrazovku a potvrzuje název souboru. Stavová nápověda vysvětluje dvojklik na soubor a úpravu názvu.
2. `TC_191_F224_session_menu_test.TC_16_edited_save_closes_and_reports_filename_with_hover_help` pokrývá nový název, návrat, potvrzení, nápovědy a zrušené i potvrzené přepsání. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5258).

## UC-114/119: papírové ovládání souborů — 11. listopadu 2026

1. Uložení a načtení používá podtržený výběr, koše bez rámečků a odstupy
   kolem posuvníku; název ukládaného souboru má společný kreslený rám.
   Nad minimapou ukládání není titulek.
2. Pravidla vlastní [ukládání a načítání](save-load-navigation.md#rucne-kreslene-ovladani-souboru-11-listopadu-2026).
   TC191/05, TC191/12 a TC192/08 pokrývají výběr, přepsání, koše a malé
   okno v obou jazycích. Výsledky vlastní [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5331).

## UC-114/119: roztažení Load a Save — 11. listopadu 2026

1. [Rozložení a přehled](save-load-navigation.md#rozlozeni-a-prehled-pozice-11-listopadu-2026)
   ověřuje TC191/TC15 při změně velikosti obou formulářů; TC01/TC05/TC11
   kontrolují upravený přehled a zachování načítání a ukládání.
2. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20728) odlišuje
   provedené kontroly od čekající přejímky.

## UC-114/119: jednodušší načítací formulář — 2026-11-11
1. Koš v řádku s potvrzením, odstranění importu a nadbytečných nadpisů
   popisuje [UX kontrakt](ux.md#jednodussi-nacitani-11-listopadu-2026).
2. TC191/TC01, TC05 a TC11 ověřují mazání, náhled a seznam; TC192 ověřuje
   úzké anglické a české zobrazení. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5387).


## UC-114/119: správa autosavů a vzhled seznamu — 2026-11-11

1. Abecední seznam, mazání a přepis automatických pozic s upozorněním,
   zrušení potvrzení a panely bez rámečků popisují
   [pravidla ukládání](save-load-navigation.md#sprava-souboru-a-vzhled-11-listopadu-2026).
2. Ověření doplňuje `TC_191_F224_session_menu_test.TC_12_save_browser_allows_managed_files_and_uses_borderless_details`;
   stávající TC01/TC05 zachovávají ruční pozice a načítání. Výsledky jsou ve
   [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5458).

## UC-043/114/119: průběh stavby — 10. listopadu 2026

1. Změna zobrazení podle [UX kontraktu](ux.md#prubeh-stavby-ve-meste-10-listopadu-2026) zachovává pravidla projektu, společná kladiva i spotřebu nástrojů. `TC_54_F45_shared_hammers_test` TC02 ověřuje dva pruhy, nepotřebné nástroje, čistou produkci, zaokrouhlené tahy, nedostatek nástrojů a odstranění projektu. TC03 ověřuje nulovou produkci; původní TC01 zachovává dokončení, přebytky a Continue. TC32 zachovává cestu s čekáním a dodáním nástrojů. Stav přejímky: [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5531).

## UC-114: označení konfliktních zkratek — 10. listopadu 2026

1. Editor označí všechny konfliktní akce výstražným trojúhelníkem a při najetí vysvětlí kolizi ve stavovém řádku podle [pravidel zkratek](keyboard-shortcuts.md).
2. `TC_84_F75_framed_settings_test` TC10 kontroluje globální kolizi, obě ikony, anglickou zprávu a odstranění označení po opravě. TC12 kontroluje českou zprávu a odstranění označení po obnovení výchozích hodnot. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5542).

## UC-011/114/119: výběr jednotky, zásoby a Continue — 2026-11-03

## UC-114/119: seznam souborů uložených her — 2026-11-09

1. [R-0436](requirements/done/R-0436.md) omezuje katalog na přímé soubory složky `saves`, odstraňuje filtr a odděluje názvy souborů vlevo od detailů vybrané hry vpravo. TC191/11 ověřuje rozdílný název souboru a metadat i ignorované kopie; TC42, TC43 a TC191 zachovávají související načítání, obnovu a ochranu postupu. Aktuální výsledky a hranici přejímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20451).



## UC-114/119: nastavitelné klávesové zkratky — 2026-11-08

1. [R-0433](requirements/done/R-0433.md) sjednocuje klávesové příkazy a jejich výchozí platformní profily; [pravidla ovládání](keyboard-shortcuts.md) vymezují kontexty, uživatelské odchylky a editor. Testy zachovávají původní herní pravidla a potvrzení; [lokální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20332) rozlišuje model, cílené UI a smoke. Nejde o potvrzení celé regrese ani publikované distribuce.

R-0406–R-0409 jsou lokálně ověřené 2026-11-04 pro dotčené cesty UC-013/016/029 a obnovu UC-113. [Evidence přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19915) obsahuje modelové testy, 46 cílených UI a 21 smoke/support kontrol. `TC_203_F235_ship_voyage_notices_test` porovnává automatický a jednorázový příjezd; TC02 a TC87 doplňují české vysvětlení, obnovení dostupnosti a cenu kroků.

## UC-032/114/119: identity, činnost a venkovní práce — ověřeno 2026-11-03

[R-0402](requirements/done/R-0402.md), [R-0403](requirements/done/R-0403.md) a
[R-0405](requirements/done/R-0405.md) propojují řecké identity, národní vlajky,
jednotkové bannery a skutečnou mapovou polohu pracovníků. Nové scénáře
`TC_200_F232_unit_task_banners_test`, `TC_201_F233_world_workers_test` a
`TC_202_F234_local_fishing_test` pokrývají nápovědu, přidání a zrušení instrukce,
práci při nule bodů, šedé zakrytí pole jiného města a správu rybáře přes kolonii.
Navazují TC24, TC39, TC40, TC61, TC76, TC112 a stávající scénáře instrukcí.
Lokální přejímka je dokončená; výběr, skutečné výsledky a historické diagnostické běhy uvádí
[evidence integrace](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19701).


1. [R-0400](requirements/done/R-0400.md): TC106/03 kontroluje zásobu kladiv, nulové hodnoty, lokální pochodně/sovy, EN/CS a dvě velikosti; TC109/04 ověřuje záporný i kladný výhled a aktualizaci po kole a Continue.
2. [R-0401](requirements/done/R-0401.md): TC11/07 a TC11/12 ověřují konkrétní jednotku vybranou z pravého panelu, zvýraznění, zrušení náhledu, klávesový příkaz a vyčerpanou jednotku. TC11/08–09 zachovávají explicitní cíl mapového menu.
3. [R-0404](requirements/done/R-0404.md): TC191/09 ověřuje samotné C, nedostupnost, modifikátory, dialog a EN/CS proti cestě tlačítkem. Výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky); toto mapování samo není důkaz přejímky ani publikace.

# Use cases a přejímka pravidel hry

## UC-114/119: hodnoty zboží, minimapa a volba produkce pole — 2026-11-05

1. [R-0418](requirements/done/R-0418.md): spodní přehled kolonie ukazuje zásobu a nenulovou změnu na jednom řádku; pochodně a sovy jen nenulovou změnu. TC106/03 ověřuje anglicky/česky a při dvou šířkách nulovou změnu, nulovou zásobu, kladiva, kladnou změnu a zachovanou přepravu; TC195/01–02 záporné a kladné změny, barvy a úzké okno v obou jazycích; TC19/01 skrytou nulovou změnu pochodní a skrytý uložený stav sov. TC49, TC50, TC109 a TC197 zachovávají své výrobní hodnoty v novém zápisu.
2. [R-0417](requirements/done/R-0417.md): minimapa bez nadpisu začíná pravý panel a po najetí zobrazí lokalizovanou hlášku ve stavové liště. TC196/01–02 ověřují nepřítomnost nadpisu, horní pozici, hlášku a návrat běžné nápovědy v obou jazycích a viditelný fokus; navigace, tažení a průzkum zůstávají. TC192 se spouští jako kontrola rozložení hlavní obrazovky.
3. [R-0416](requirements/done/R-0416.md): detail obsazeného pole nabízí každou surovinu jednou. TC195/01, 02 a 05 ověřují jedinečnost při shodném i lepším jiném poli, EN/CS, klávesnici a setrvání pracovníka; Změna z 15. 11. 2026 sjednocuje tabulky a odstraňuje hráčskou volbu nejlepšího pole; viz [aktuální pravidla](gap-analysis.md#colony-job-choices-and-yield-previews).
4. Stav: implementováno a připraveno k přejímce; výsledky cílených UI scénářů, model/JUnit a smoke zaznamená [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5795). Nejde o přijetí celých UC.

## UC-114/119 a návazné UC-085: ověření koloniálních cest — 2026-10-31

1. [R-0374](requirements/done/R-0374.md) ověřuje změny R-0372/R-0373 a návazné cesty kolonie. TC49 kontroluje zásobu a přírůstek koní přes stabilní prvek nového přehledu; TC34 zachovává popis neprozkoumaného políčka po práci s lištou.
2. TC187 porovnává průběh války po načtení téže pozice a ověřuje návrat do otevřené hry. TC157/158 zachovávají skutečné vítězství/porážku a kontrolují pokračování podle [platného pravidla poslední načtené nebo uložené pozice](save-load-navigation.md#4-nacist-a-pokracovat), bez opakování konce.
3. Místní přejímka prošla: 4 801 modelových/JUnit, 362 vybraných UI a 21 smoke/support kontrol, bez selhání, chyb a přeskočení. Přesný výběr, výsledky, opravy a omezení uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6086); nejde o nové hodnocení celých UC ani ověření publikace.

## UC-114/119: překladiště kolonie — 2026-10-31

1. [R-0373](requirements/done/R-0373.md) pojmenovává společný prostor lodí a vozů **Překladiště**, pod jejich výběrem zachovává nákladové bedny a přesuny zboží. Oddělená sekce **Lidé vně města** následuje pod ním. Popisky vybraného nákladu rozlišují skutečný typ dopravce; evropský přístav si ponechává lodní popisky.
2. Existující `TC_195_F227_colony_layout_test` přes ověřovač rozložení nově kontroluje názvy a pořadí sekcí. Herní aserce se nemění. Testy nejsou spuštěné podle výslovného zadání; tato změna tedy nerozšiřuje ověřené přijetí celého UC. Viz [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6169).

## UC-114/119: produkce ve spodním přehledu kolonie — 2026-10-31

1. [R-0372](requirements/done/R-0372.md) přesouvá přehled zvonů a křížů dolů ke zboží a doplňuje kladiva. Všechny tři položky ukazují produkci za tah a nelze je táhnout do lodě; běžné zboží zachovává zásobu, změnu i přepravu. Horní souhrn i věta o obecních zdrojích nad zbožím se odstraní.
2. Připravený TC106/03 pokrývá názvy a hodnoty, čitelnost v češtině a angličtině při dvou šířkách okna, neúčinné pokusy o naložení produkce a úspěšný přesun rudy. TC195 kontroluje devatenáct položek a nepřítomnost odstraněných řádků; TC02 a TC109 zachovávají stejné očekávané výnosy středu v detailu vybraného políčka. UI scénáře ani smoke se v této iteraci na výslovné přání uživatele nespouštějí. Výsledky jsou oddělené v [automatických reportech](functional-tests.md#kde-hledat-vysledky).

## UC-114/119: kompaktní budovy kolonie — 2026-10-30

1. [R-0371](requirements/done/R-0371.md) implementuje vybranou variantu **Trochu těsnější**. Přehled zachovává šestnáct pozic a všechny úrovně budov, zobrazuje produkci vedle obrázku a ponechává název a pracovníky vlevo pod ním. TC195 ověřuje rozložení a čitelnost v obou jazycích i velikostech okna.
2. Cílená přejímka zahrnuje TC40 (volba práce a odmítnutí zastaralého přetažení), TC50/54 (výroba a stavba), TC53/01 (odchod z budovy), TC30/04 (odborník), TC134/05 (odmítnutí nevhodného pracovníka), TC106 (náklad) a kontrolu kontraktu stránek. Původní herní aserce zůstávají zachované; smoke je pro tento úkol výslovně vynechaný na žádost uživatele.

## UC-114/119: produkce vybraného pole kolonie — 2026-10-30

1. [R-0362](requirements/done/R-0362.md) zachovává výběr políčka bez změny partie a nahrazuje rozbalovací nabídku přímo viditelnými surovinami s modelovými výnosy. Detail políčka a panáčka má stejnou velikost jako okolní mapa. Kliknutí nebo klávesnice mění jen vybranou produkci; prázdné pole a střed nemají volby práce.
2. TC195/01–02 ověřují výběr, všechny nabízené výnosy, rozměry a obraz náhledu, prázdné pole, češtinu a úzké okno. TC195/05 doplňuje klávesnici a odmítnutí zastaralé nabídky; TC40 zachovává přístup k celkové nabídce práce. [Místní evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19513) nenahrazuje přijetí celých UC ani ověření publikace.


## Budovy Lehký nadhled — 2026-10-30

1. [R-0361](requirements/done/R-0361.md) mění kresbu všech 41 podob budov podle vybrané varianty 8. UC-114/119 a městské hráčské cesty zachovávají dosavadní ceny, výrobu, pracovní místa, jazyk a navigaci. Stávající TC100/10–11 a TC195/01–02 pořizují nové snímky a zachovávají své aserce; `BuildingArtworkTest` kontroluje skutečné vektory, rozdílné obrazy a průhledné okraje. [Přejímka včetně výslovného vynechání smoke](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6208) je samostatná od výběru vzhledu.

## Minimapa: nadpis a jemné pobřeží — 2026-10-30

1. [R-0356](requirements/done/R-0356.md), UC-114/119: vybraná prostřední varianta přidává nadpis písmem stavové lišty, odstraňuje spodní vysvětlivku a přerušovaný rámeček a jemně zaobluje pobřeží. Klávesnicový fokus podtrhuje nadpis; navigace, výřez a neznámé území zachovávají dosavadní chování.
2. TC196/01–02 ověřují anglický/český nadpis, shodný font, rozložení, odstraněnou vysvětlivku a fokus bez čárkování spolu s navigací a průzkumem. TC196/03 zachovává test tažení; geometrii pokrývá `WorldMinimapTest`. [Výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6230).

## Minimapa: tažení myší — 2026-10-30

1. [R-0355](requirements/done/R-0355.md), UC-114/119: tažení levým tlačítkem přesouvá výřez průběžně, končí uvolněním i mimo minimapu a zachovává prozkoumané území i stav jednotek.
2. `TC_196_F228_world_minimap_test#TC_03_drag_tracks_pointer_until_release_without_changing_gameplay` ověřuje průběžný posun, okraje, ukončení a ignorovaná gesta; TC196/01–02 nadále ověřují kliknutí, šipky, průzkum a českou/anglickou nápovědu. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6274).


## Vektorové zdroje budov — 2026-10-30

[R-0352](requirements/done/R-0352.md) nahrazuje rastrové zdroje všech 41 budov skutečnými SVG a odvozenými PNG. UC-114/119 a městské cesty z R-0349 zachovávají stejné chování. Stávající `TC_100_F91/TC_10–TC_11` a `TC_195_F227/TC_01–TC_02` ověřily zobrazení nové sady; úplnost vektorových zdrojů kontroluje `BuildingArtworkTest`. Místní přejímka prošla; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6309) uvádí přesný výběr a výsledky, nikoli přijetí celých UC ani ověření publikace.

## UC-114/119: budovy v nápovědě — 2026-10-30

1. [R-0351](requirements/done/R-0351.md) přidává ilustrované téma Budovy do stávající herní nápovědy. Scénáře TC10–11 v `TC_100_F91_colonizopedia_test` pokrývají všech 41 úrovní budov, ceny a pořadí podle modelu, příklady přínosů, hledání názvů v češtině a angličtině, posouvání, malé i široké okno a návrat bez změny partie.


2. Stávající TC100/01–09 zachovávají své kontroly a doplňují nové téma do seznamu v obou jazycích. Skutečné místní výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky); rozšíření nemění hodnocení celých UC-114/119 ani neprokazuje publikaci.

## Rozložení městské obrazovky — 30. října 2026

1. [R-0349](requirements/done/R-0349.md) mění prezentaci a přímou volbu produkce vybraného pole v UC-031/033/042 a zachovává převody nákladu UC-023/024/026. Nový TC195 ověřuje šestnáct rodin, aktuální úrovně, souhrn, čtení středu, výběr šipkami a explicitní změnu plodiny v angličtině a češtině.
2. Stávající scénáře pracovních přesunů, staveb, opevnění, politické výroby a obecních zdrojů prošly cílenou přejímkou. Přesný výběr, počty a zachované neúspěšné pokusy jsou ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6333).
## UC-114/119: minimapa světa — 2026-10-30

1. [R-0350](requirements/done/R-0350.md) přidává přehled celého světa s kliknutím pro přesun kamery, klávesnicí a živým rámečkem výřezu. Pravidla průzkumu z R-0070 zůstávají autoritativní; skrytá krajina ani objekty se nezobrazují.
2. `TC_196_F228_world_minimap_test` pokrývá kameru, okraje, změnu velikosti, průzkum, českou nápovědu a zachovaný herní stav; geometrické JUnit testy pokrývají i světy menší než pohled. Stávající TC26 a TC188 kontrolují průzkum a hlavní obrazovku. Výsledky jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6392); nejde o uzavření celých UC.

## UC-114/115/119: bez vyskakovacích bublin — 2026-10-29

1. [R-0345](requirements/done/R-0345.md) odstraňuje bubliny napříč aplikací. TC188 ověřuje najetí na Retire bez popupu a zachovaný stavový řádek; TC85 kontroluje ovládání navštívených obrazovek a najetí na název kolonie. Stávající diplomatické, produkční a rozkazové scénáře dál kontrolují původní hodnoty v přístupných vysvětleních.
2. Jde o změnu prezentace UC-114/115/119, nikoli o změnu pravidel nebo potvrzení kompletního pokrytí use cases. Úspěšnou místní přejímku i původní selhání zaznamenává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6418).

## UC-079/114–119: nadpisy herních pohledů — 2026-10-29

1. [R-0341](requirements/done/R-0341.md) přesouvá existující názvy vlevo do společné horní lišty, zachovává akce vpravo a na mapě přidává **Mappa Mundi**. TC188 ověřuje českou i anglickou nápovědu při najetí myší a zaměření klávesnicí, návrat kontextu a ochranu před nechtěným rozkazem jednotce.
2. TC192, TC21, TC100 a TC176 kontrolují společný rám a navigaci; TC20 zachovává přejmenování kolonie. TC11 a TC107 nadále ověřují skutečné rozkazy, zrušení a obnovu uložené hry. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6449) odděluje implementaci od výsledků místní přejímky; celý obsah jednotlivých UC tím není automaticky uzavřen.

## UC-114/115/119: společná šířka herních lišt — 2026-10-29

1. [R-0342](requirements/done/R-0342.md) zachovává navigaci a herní stav při společném limitu lišt na širokých i menších oknech. `TC_192_F225_in_game_layout_test.TC_05_wide_bars_keep_shared_limit_and_shrink_back` pokrývá mapu, přehledy, kolonii, Evropu, hranici limitu a návrat na menší okno; `TC_06_czech_wide_readers_and_settings_keep_navigation` přidává české nastavení, Kongres a nápovědu.
2. Stávající scénáře nadále ověřují skutečné akce a návraty. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6472) neuzavírá celé UC pouze na základě geometrie.

## UC-018/023–025/114/115/119: společné posuvníky — 2026-10-29

1. [R-0338](requirements/done/R-0338.md) sjednocuje oba směry posouvání s kresleným stylem nápovědy a schovává nepotřebné lišty čtyř evropských seznamů. Pravidla, výběr a náklad se nemění.
2. TC194/F226 pokrývá 43 jednotek, skutečné tažení vodorovného jezdce, nezávislé skupiny a svislé posouvání malého okna; TC06 prázdný a krátký přístav i následný obchod; TC100 svislý posuvník nápovědy; TC192 a TC191/01 ostatní obrazovky a dialogy. Skutečné výsledky patří do [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6549).

## UC-114/119: kreslené rámečky nápovědy — 2026-10-28

1. [R-0329](requirements/done/R-0329.md) zachovává otevření nápovědy, hledání,
   navigaci a návrat do hry. `TC_100_F91_colonizopedia_test` ověřuje obrysy
   obou panelů a rejstřík bez pruhování v běžném i menším okně; pískový výběr
   a podtržení zůstávají. `TC_192_F225_in_game_layout_test` zachovává kontrolu
   českého celostránkového rozložení. Výsledky jsou v automatických reportech.

## UC-018/023–025/054–059/081/114/119: evropský přístav — 2026-10-28

Zarovnání cen UC-054/055/059/119 rozšiřuje [R-0346](requirements/done/R-0346.md): TC194 měří společný střed všech 16 cen a ikon v obou jazycích a velikostech okna; TC194/03 porovnává šířku a okraje obsahu zboží s oběma lištami, TC06 zachovává nákup/prodej a TC79/01 také bojkot. [Stav přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6404) nemění stav celých UC.

1. [R-0335](requirements/done/R-0335.md) mění prezentaci přístavu a společné ikony zboží. Pravidla, ceny, stavy a existující identifikátory UC zůstávají beze změny.
2. [R-0336](requirements/done/R-0336.md) navazuje plochými bednami a průhledným výběrem; UC-026 (odhození) a UC-028 (obrat) používají nabídku konkrétní plující lodi. TC194 ověřuje její otevření myší/klávesnicí a Escape, TC44 obrat včetně zrušení a zastaralého stavu, TC107 odhození, TC154 omezení uzavřené Evropy.
3. TC194/F226 přidává přejímku zaplněných seznamů, nezávislého posouvání, konkrétní lodi/nákladu a malého okna; TC06 ověřuje i prázdné skupiny. Doplňující regrese a skutečné výsledky jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6581).

4. [R-0343](requirements/done/R-0343.md) mění pouze paletu přístavní ilustrace a odstraňuje podklad přistěhovaleckého textu. TC194 a TC06 kontrolují průhledný, viditelný údaj nad nebeskou částí; TC47 zachovává kontroly aktuálních hodnot a čekajícího přistěhovalce v češtině i angličtině. TC192 doplňuje rozložení a návrat na mapu. [Skutečné výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6439) neznamenají změnu přistěhovaleckých ani obchodních pravidel.

## UC-114/119: spodní řádek Čistá linka — 2026-10-27

1. [R-0327](requirements/done/R-0327.md) mění společný informační panel: kontext
   pod kurzorem, menší kreslené mince se stavem pokladny a AD s rokem.
   Zůstává lokalizace, dostupnost dlouhých textů a sezón, aktualizace hodnot
   i návraty mezi obrazovkami bez změn pravidel.
2. TC21/10 kontroluje rozložení, překlady a vzhled; TC188/01–02 hover/fokus
   a sezóny; TC37/01–03 datum přes hranici roku a Pokračovat; TC192/01–02
   společný panel ostatních obrazovek. Nákup/prodej a aktualizaci pokladny
   dále chrání TC06 v pevném smoke. Skutečné výsledky jsou ve
   [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6963).

## UC-008/012: obrys říčních břehů — R-0320 (2026-10-27)

1. [R-0320](requirements/done/R-0320.md) upravuje vzhled MAP-004 a UC-008/012:
   úzký tok má obtažené břehy a jediné otevřené ústí do moře, shodné na mapě
   i v náhledu vybraného pole. Pravidla pohybu, produkce, průzkumu a ukládání
   se nemění.
2. TC24/F15/12 ověřuje ústí, shodu mapy a náhledu, posun a Pokračovat.
   TC90/F81 kontroluje inkoust obou břehů a nepřerušenou vodu společně
   s dosavadními asercemi pohybu, produkce a mostů. Skutečnou přejímku vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19252).

### UC-006/114/119: náhled neobjeveného pole — 2026-10-27

1. [R-0318](requirements/done/R-0318.md) přidává TC26/F18/11: shodu mapové mlhy a
   pravého náhledu včetně otazníku, čisté okraje po změně výběru, posun, změnu
   velikosti, Pokračovat a nahrazení mlhy po průzkumu. Opravenou kontrolu
   odhaleného terénu používají také TC69 a TC111. Skutečné výsledky přejímky
   uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7368).

## UC-006/008/012: náhled řeky a ústí — 2026-10-27

1. [R-0319](requirements/done/R-0319.md) doplňuje stejný tok, ústí a most do pravého
   náhledu vybraného pole, se zachováním prozkoumaných spojů a vrstvení surovin.
2. TC90/F81/01, /03–05 a TC24/F15/12 mají doplněné kontroly náhledu při 1×/2×,
   včetně ostrůvku v sousedním moři, posunu mapy a Continue. TC26/F18/11 chrání
   přechod na neobjevené pole. Stav skutečné přejímky uvádí
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7277).

## UC-011/115: počáteční pohyb ve volné hře — 2026-10-27

1. [R-0310](requirements/done/R-0310.md) pokrývá pohyb počátečně zaměřené
   galeony v Původním světě: TC193/F15/01 (`M`) a TC193/F15/02 (tažení myší).
   TC193/F15/03–04 ověřují stejné příkazy po opětovném výběru lodi.
2. Hra vybírá vlastní jednotku na zaměřeném poli i při úvodním tahu počítače;
   povolení pohybu nadále vyžaduje tah lidského hráče. Cílená přejímka zahrnuje
   také TC11/F11 (výběr a příkazy jednotek) a TC36/F28 (hranice národních tahů).
   Skutečné výsledky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7478).

## UC-008/012: ručně kreslené řeky — 2026-10-26

1. [R-0300](requirements/done/R-0300.md) upravuje zobrazení známých řek a pořadí
   vrstev bonusů. Hráč rozpozná koryto i naleziště bez dalšího ovládání; změna
   nemá nový potvrzovací ani rušicí krok a nezpřístupňuje skryté informace.
2. TC90/F81/01 ověřuje skutečné zakřivení a zachovává pohyb; TC90/F81/04–05
   ověřují ikony stříbra/rudy nad vodou a mostem před i po Continue. Původní
   produkční, zásobové a mlhové kontroly zůstávají. TC91 zachovává ostatní
   bonusy. Skutečný výběr a výsledky uvádí [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7812).

### UC-006/114/119: nepravidelné hranice terénů — 2026-10-26

1. [R-0294](requirements/done/R-0294.md) mění kresbu barevných ploch známé souše a jejich návaznost na pobřeží. Nový TC80/F72/05 ověřuje skutečný obraz, posun a Continue; původní TC80 zachovává názvy, pohyb a rybolov na jezeře. TC26/01,02,03,09,10 zachovávají průzkum, mlhu a mřížku a TC91 bonusy a produkci.
2. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7880) uvádí skutečný výběr a výsledky. Změna nepřejímá nové herní pravidlo ani neprokazuje vzdálenou publikaci.

[R-0293 — široké rozlití vlny](requirements/done/R-0293.md), 26. října 2026: UC-114/119 používají `TC_80_F72_terrain_identity_test.TC_04_sparse_terrain_and_living_water_survive_pan_and_continue` pro dopad, rozplynutí, šestisekundovou smyčku, 100% účast dalekého moře a viditelnou statickou ukázku před i po Continue. Stav výsledků: [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7898).

## UC-008/009/012/019/021/031/032/033/034/038/119: říční koridory — 2026-10-26

1. [R-0290](requirements/done/R-0290.md) mění TC90/F81/02 na říční rybolov bez doku, zachovává TC90/F81/01 pro pohyb a doplňuje odmítnutí orby a založení kolonie. TC90/F81/03 nadále chrání mlhu; nové TC90/F81/04 a /05 ověřují těžbu stříbra/rudy, mostek, spotřebu zásob a Continue. Před potvrzením se ukazuje skutečný výnos, zrušení náhledu nic nemění a odmítnutí stavby vysvětlí omezení bez spotřeby nástrojů či pohybu.
2. Navazující TC24/F15/12 zachovává přistání a založení v Original World; výběr TC15/TC18/TC80/TC88/TC89/TC91/TC102 chrání původní orbu, terén, cesty a vyčerpávání zdrojů. Skutečné výsledky a přesné počty jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7908).

## UC-114/119: nízké vlny a trvalé daleké moře — 2026-10-26

1. [R-0289](requirements/done/R-0289.md) doplňuje TC80/F72/04 o čtyři fáze vlny,
   nepřerušené zobrazení dalekého moře a statický náhled před/po Continue.
   Zachovává scénář terénu, posunu mapy a uložení; nápovědu a neodhalování
   neznámé mapy pokrývají související TC100 a TC26. Skutečné výsledky jsou
   v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7918).

Ověřené rozměry UI (2026-10-19): [R-0251](requirements/done/R-0251.md), UC-119, TC83/TC84/TC85; přejímka v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10669).

Ověřená typografie (2026-10-19): [R-0250](requirements/done/R-0250.md), UC-119,
TC83/TC84/TC85 a plná regrese. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10721).

**Migrace požadavků 2026-10-14:** aktuální zbytek R-0001–R-0040 a novější
důkazy vlastní [mapa migrace](requirements/migration-2026-10-14.md), další práci
vybíráme z [nové řady](requirements/backlog.md). Starší auditní pozorování níže
mají platnost své uvedené revize; nejsou všechna tvrzením o aktuální chybě.
Migrace nemění ID ani nepovyšuje dílčí přejímku na hotový celý UC.

Toto je pracovní seznam toho, co musí hráč dokázat v běžné partii Akropia,
abychom mohli přijmout implementaci pravidel a přesunout hlavní pozornost na
grafiku a ladění UX. Závazná herní pravidla jsou oddělena od nastavení nové
partie a volného návrhu prezentace. Každé **UC** má stabilní ID, výchozí
situaci, kroky, očekávané výsledky a vlastní záznam implementace a ověření.

**Založeno 11. října 2026 podle [manuálu](Sid_Meiers_Colonization_manual.pdf).**
Pravidla, jejich přesné hodnoty, stránky a rozbor zdrojového kódu zůstávají v
[analýze rozdílů](gap-analysis.md). Tato stránka je autoritativní pro hráčské
scénáře a jejich přejímku; [implementační plán](implementation-plan.md) určuje
pracovní balíky a etapy. [Deset pracovních oblastí](requirements/areas.md)
určuje soustředění a přípravu další práce. Oblasti nenahrazují níže uvedené
kategorie Hra / Nastavení / Regrese. UC není nová třída ani nový Java balíček.

## Závazná hra a samostatné nastavení

**Celkem 119 UC** zůstává v jednom katalogu a odkazuje na všech 230 pravidel
rozboru. Rozdělení platí od 11. října 2026; nemění dosavadní stav implementace.
Kategorie je uvedena u každého UC, aby byla součástí předávaného zadání.

| Kategorie | Rozsah | Podmínka dokončení |
| --- | --- | --- |
| **Hra** | 116 UC, UC-003–118 | Závazné chování podle manuálu a výslovně přijatých rozhodnutí. Všechna tato UC a jejich herní varianty musí projít před přesunem hlavní práce na grafiku a UX. |
| **Nastavení** | 2 UC, UC-001–002 | Samostatně přejímané volby nové partie: nabídka map, generátor, průvodce, volba národa, jména a obtížnosti. Popsaný rozsah je výchozí návrh; lze jej později změnit výslovnou úpravou zadání a testů. Neoznačuje se automaticky za hotový při přijetí hry. |
| **Regrese** | 1 UC, UC-119 | Trvalá ochrana přijatého chování. Evidence dokládá poslední konkrétní změnu a běh; budoucí změny vyžadují nové ověření. |

**Otevřít vlastní kolonii, prohlédnout její podrobnosti a budovy, zjistit
zásoby a výrobu a vydat povolený příkaz patří do Hry.** UC-031/033/042/114
ověřují tyto schopnosti a správné informace. Rozmístění panelů, ilustrace,
ikony, klávesy a automatické otevírání oken můžeme měnit; nesmějí odstranit
potřebné informace, zpřístupnit skryté údaje nebo změnit herní důsledek.
Požadavek z manuálu tedy určuje **co hráč může a co se stane**, nikoli přesnou
kopii původních obrazovek. Prezentační rozhodnutí [obnova a prezentace](gap-analysis.md#recovery-and-presentation) neblokují přejímku Hry,
pokud zůstává funkční přístup k informacím, příkazům a obnovení pozice.

**Volba obtížnosti není totéž co její účinek.** Podoba nabídky patří do
Nastavení; národní výhody, parametry obtížnosti, jejich použití ve výpočtech
a uchování v uložené hře patří do Hry (UC-003/004/078/112/115). Všechny čtyři
národy a pět obtížností zůstávají v pravidlových testech. Dokud není hotový
výběrový průvodce, použít předem připravené pozice s výslovně určeným profilem;
za běhu test nesmí obcházet pravidla změnou modelu.

Před přejímkou určit referenční profil běžné nové hry: mapu/seed, národ,
obtížnost, rok, výpravu a tabulku přijatých parametrů s odkazy na [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects)/[kalendář a počáteční výpravy](gap-analysis.md#calendar-and-starting-expeditions)
a případná další rozhodnutí. **Tento profil zatím není uzavřený.** Musí být
hratelný z menu bez kampaně a bez vývojářských zásahů (UC-115). Více mapových
voleb a celý průvodce mohou následovat samostatně; chybějící herní pravidlo
nelze skrýt volbou jednoduššího profilu. Pozdější vlastní parametry mohou
vytvořit další režim, ale nesmějí potichu přepsat referenční pravidla a testy.

## Jak seznam používat

1. V rámci zvolené oblasti a jejího připraveného základu vybrat jedno UC
   nebo malou navazující skupinu; projít odkazovaná pravidla
   a otázky Q v rozboru. Do zadání převzít kategorii a **všechny varianty**,
   ne pouze název. U Hry určit referenční profil; prezentační návrh vést zvlášť.
2. Určit vlastníka podle [mapy balíčků](architecture.md): pravidlo v modelu,
   volba robota v AI, ovládání v GUI, uložený stav v persistenci. Funkce musí
   být dostupná v běžné volné hře, nikoli jen v demonstrační misi.
3. Připojit konkrétní existující nebo nový scénář TC, fixture a modelové testy.
   Jeden UC může potřebovat více TC; jeden TC může dokládat části více UC.
   ID **UC**, pravidel a **TC** se vzájemně nenahrazují ani nepřečíslovávají.
4. Implementovat a ověřit změnu podle [pravidel funkčních testů](functional-tests.md).
   Zachovat anglické kroky, `@Start`, page objects a výslovná očekávání v TC.
5. Když se změní chování, pokrytí nebo stav celého UC, upravit příslušnou
   položku a dotčená pravidla ve stejném commitu. Pro opakování stejných
   testů není potřeba další zápis. Neúspěšný nebo přeskočený scénář zůstává otevřený.

### Stav a evidence

V každém řádku jsou dvě nezávislé hodnoty. Zápis **? / N** je výchozí stav,
nikoli tvrzení, že daná funkce neexistuje.

| Pole | Hodnoty |
| --- | --- |
| I — implementace celého UC | **?** aktuálně neposouzeno; **0** chybí; **R** rozpracováno nebo část neodpovídá; **H** implementováno včetně všech variant jeho kategorie. I=H vyžaduje odkaz na implementační commit a kontrolu všech souvisejících požadavků. |
| V — ověření celého UC | **N** neběželo v úplném rozsahu; **B** část kritérií blokuje nerozhodnutá otázka; **F** poslední ověření selhalo; **P** všechny varianty prošly na uvedené revizi. |
| TC / pokrytí | Konkrétní třídy a metody, výchozí pozice nebo seed, ověřený rozsah a zbývající mezery. U ručního kroku reprodukovatelný postup a očekávaný výsledek. |

Například pro UC-019 chrání TC18 zahájení orby a TC15 zobrazení pohybu.
Samy nepokrývají dokončení práce ani spotřebu nástrojů. Pokud jsou pokryté
jen některé varianty, ponechte otevřené zbývající části UC. U stavu V=P
uveďte ověřenou revizi nebo odkaz na odpovídající automatický report.
Podrobnosti běhů včetně počtů a časů zůstávají v [reportech](functional-tests.md#kde-hledat-vysledky).

U UC-119 znamená úspěšná evidence ochranu na uvedené revizi, nikoli trvalé
uzavření regresního ověřování. Odkaz na stejné pravidlo z různých kategorií
neznamená, že přijetí jednoho UC přijalo i ostatní.

**Výchozí stav:** žádné UC zde není přijato jako kompletně ověřené.
Rozbor z 2. října posoudil původních 228 pravidel: 20 statických shod,
30 částečných, 40 odlišných, 134 chybějících a 4 nejasná. To je orientace pro
implementaci, ne výsledek nových scénářů. Doplnění rozboru z 11. října jsou
označena zvlášť. Existující testy dále chrání své dosavadní aserce.

Dne **15. října 2026** uživatel přijal [prozatímní herní pravidla](gap-analysis.md#accepted-game-rules). Scénáře používají jejich hodnoty a okrajové podmínky; pozdější ladění a ověření shody s originálem nejsou blokující. Stav **N** znamená, že úplné ověření neběželo. Implementační stavy a starší důkazy se nemění. Detailní návrh a technické závislosti zůstávají předmětem jednotlivých R. [R-0115](requirements/done/R-0115.md) eviduje přijetí pravidel; [R-0116](requirements/done/R-0116.md) jejich začlenění bez zodpovězených otázek.

### Společné podmínky všech scénářů

Aktérem je lidský hráč; u soupeřových akcí je výslovně uvedena AI. Test si
připraví vlastní reprodukovatelnou pozici, vlastníky, datum, obtížnost, zásoby
a jednotky. Akce hráče prochází skutečným UI, výsledek ověřuje i stav modelu.
Samotná přítomnost ikony či otevření okna nestačí.

- Pro každou volbu s potvrzením prověřit přijetí, zrušení a nesplněnou
  podmínku. Zrušená či zamítnutá transakce nic neodebere. Výslovná herní
  volba s následky, například protest proti dani, provede právě své popsané
  následky. Automatický tahový děj nemá umělou možnost zrušení.
- U množství ověřit nulu, hranici −1 / hranici / hranici +1 a vyčerpání zdroje,
  kde mají herní smysl. Kontrolovat obě strany převodu a provedení právě jednou.
- Náhodné výsledky vyvolat řízeným seedem nebo testovým zdrojem náhody;
  ověřit možné větve i vstupy výpočtu. Jedno vítězství nedokazuje pravděpodobnost.
- Stav, který trvá více tahů, uložit uprostřed děje, načíst a dokončit.
  Nesmí se ztratit postup ani zopakovat odměna. Kontrolovat také další tah.
- Člověk a AI podléhají stejným pravidlům; zvláštní výjimky národů a královské
  armády jsou výslovné. Očekávání se nečte z konstant testované implementace.
- Informace potřebná pro rozhodnutí a vysvětlení výsledku musí být čitelně
  dostupná už nyní. Výtvarné provedení, animace a podrobný UX polish následují
  po funkční přejímce; nesmí měnit očekávané herní výsledky.

## Začátek hry a tahy

Zdroj: tištěné strany 2, 7–10 / PDF 8, 13–16;
[pravidla nastavení a tahů](gap-analysis.md#setup-and-turn-sequence).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-001 — Nastavit mapu nové partie<br>SETUP-001<br>**Nastavení** | Z čistého profilu otevřít Novou hru; zvolit náhodný Nový svět, Ameriku a vlastní parametry mapy. Jednou nastavení zrušit. | Výchozí návrh Nastavení: každá volba vytvoří hratelnou volnou partii; vlastní velikost pevnin, vlhkost a klima ovlivní mapu. Stejný testový seed a nastavení reprodukují svět. Zrušení vrátí menu bez rozehrané partie. Samotný dostupný vstup do běžné hry bez kampaně přejímá Hra v UC-115. | ? / N; Pevné mapy: [R-0302](requirements/done/R-0302.md), `TC_24_F15_free_play_setup_test` ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18567)); dílčí generátor: [R-0301](requirements/done/R-0301.md), `TC_122_F113_generated_world_test`; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18556). Amerika: [R-0221](requirements/done/R-0221.md), `TC_198_F15_north_america_world_test`, `NorthAmericaWorldTest` ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5952), zatím bez výsledku). Autorský scénář vývojářského editoru: [R-0435](requirements/done/R-0435.md), `TC_210_F241_map_editor_lifecycle_test`, `TC_211_F242_map_editor_scenario_test`, `ScenarioDraftTest` ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20423), zatím bez výsledku). Celý UC zůstává nepřijatý. |
| UC-002 — Zvolit národ a obtížnost<br>SETUP-002, SETUP-003<br>**Nastavení** | Přes nastavení zahájit hru pro Anglii, Francii, Španělsko a Nizozemsko na každé z pěti obtížností; zadat vlastní jméno. | Výchozí návrh Nastavení: matice 4 × 5 startů předá vybraný národ, obtížnost a samostatné jméno do nové partie. Zrušení nic nespustí; rozmístění a způsob volby nejsou předepsané. Uchování a skutečné účinky parametrů mají vlastní povinnou přejímku Hry v UC-003/004/078/112/115. | ? / N; — |
| UC-003 — Uplatnit národní výhodu<br>SETUP-004, SETUP-005, SETUP-006, SETUP-007<br>**Hra** | V jinak stejných pozicích vyvolat imigraci, kontakt s domorodci, útok na jejich sídlo a stejný objem obchodu. | Anglie získává více přistěhovalců; Francie vyvolává menší nepřátelství; Španělsko má +50 % k útoku na domorodé sídlo, nikoli libovolný cíl; nizozemské ceny kolísají méně. Zkontrolovat každou výhodu i nepříslušný národ. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects); —  [R-0144: cílené ověření nizozemského trhu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16848); plánovaná matice 20 dvojic [R-0208](requirements/done/R-0208.md) (napsáno 23. října 2026, dosud nespuštěno; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9582)). |
| UC-004 — Zachovat herní profil a postupovat kalendářem<br>SETUP-002, SETUP-003, SETUP-008, SETUP-009<br>**Hra** | V referenčních pozicích všech 4 národů × 5 obtížností prohlédnout příslušnost, soupeře, nezávislé jméno hráče, parametry a počáteční expedici; dokončit několik celých kol včetně načtení uprostřed. | Národ, obtížnost, přijaté parametry a jméno se nezamění a přežijí uložení; parametry podle přijatých pravidel (viz [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects)) řídí příslušná pravidla, nejsou jen popisek. Výchozí datum je 1. den 1. měsíce 1. roku výpravy (84 dní za rok, dohoda 18. listopadu 2026); nizozemská obchodní loď a ostatní sestavy odpovídají rozhodnutí [kalendář a počáteční výpravy](gap-analysis.md#calendar-and-starting-expeditions). Datum postupuje jednou za celé kolo podle přijatého kalendáře, ne po každém hráči. Nezávisí na podobě výběrového UI z UC-002. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects), [kalendář a počáteční výpravy](gap-analysis.md#calendar-and-starting-expeditions); kalendářní část ověřena 2026-10-15: TC37 a modelové testy, [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13263); R-0066 lokálně ověřuje startovní sestavy 4 × 5; R-0063 přidává skutečný výběr čtyř národů a TC24 Start/Continue ([evidence R-0063](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13967)) ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13940)); plánovaná matice 20 dvojic [R-0208](requirements/done/R-0208.md) (napsáno 23. října 2026, dosud nespuštěno; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9582)); úplné účinky profilů zůstávají N |
| UC-005 — Dokončit tah ve správném pořadí<br>TURN-001, TURN-002<br>**Hra** | Připravit v jednom kole evropskou událost, výrobu, hlad a aktivní jednotky; postupně skončit tahy včetně tahu bez pohyblivé jednotky. | Domorodci → Anglie → Francie → Španělsko → Nizozemsko, nezávisle na pořadí v uloženém souboru. U národa nejprve Evropa, potom kolonie, pak pohyb/boj a správa. Každý děj právě jednou; správu lze provádět i před potvrzením konce tahu. Královské tahy a bezpečnou hranici uložení určuje [pořadí národních tahů](gap-analysis.md#national-turn-processing). | ? / N; pravidla [pořadí národních tahů](gap-analysis.md#national-turn-processing); částečná [evidence TC36 a modelu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13321); [hranice přípravy a obnova](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13413); chybějící fáze trhu a domorodců zůstávají mimo toto dílčí převzetí |

## Mapa a průzkum

Zdroj: strany 14–22 / PDF 20–28, karta PDF 135;
[mapa a referenční hodnoty](gap-analysis.md#map-terrain-and-exploration).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-006 — Odkrýt neznámý svět<br>MAP-007, MAP-008<br>**Hra** | Začít s expedicí, pohybovat se, opustit objevenou oblast a načíst uloženou hru. | Na začátku známe pouze okolí expedice, nikoli skryté soupeře. Objevený terén zůstává známý. Oddělit znalost terénu od aktuální znalosti cizích jednotek; ověřit přijatý dosah dohledu. Vlastní kolonie odkrývá své pole a osm sousedních polí i se všemi obyvateli uvnitř ([pravidlo](gap-analysis.md#exploration-work-and-transport), rozhodnutí 2026-10-17). | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); dílčí [R-0019 / TC26](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11962): neprozkoumané buňky, překryvy a Continue; R-0069 zavádí dohodnutý dohled současných rolí a ověřuje TC25/TC26 ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14138)); návaznost De Sota doplňuje TC69 ([plán a evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15834)); úplné CI a samostatná živá viditelnost R-0070 zůstávají otevřené. [R-0268: hranice mřížky a společný font tlačítek](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17761). |
| UC-007 — Použít všechny druhy terénu<br>MAP-001, MAP-002, MAP-003<br>**Hra** | Na referenční mapě bez bonusů projít a obhospodařit každý terén a dovolenou lesní variantu; uložit a načíst. | Každá buňka terén × les × komodita z karty má správnou základní produkci, cenu vstupu a obranu. Zahrnout tundru s lesem, jezera, oceán a námořní cesty. Sporné buňky vyhodnotit podle přijatých pravidel, viz [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), nikoli přepsat podle aktuálních konstant. | R / N; identita, les a jezera: [R-0123, cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16517); základní produkce: [R-0124, cílené ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16623); [R-0125, cílené ověření pohybu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16660); celý UC zůstává otevřený. |
| UC-008 — Využít řeky a zvláštní zdroje<br>MAP-004, MAP-005<br>**Hra** | Porovnat malou a velkou řeku, rybolov, stříbro/rudu a ostatní zdroje mimo řeky; pohybovat se podél toku a uložit hru. | Podle [pravidla říčních koridorů](gap-analysis.md#river-corridors) malá/velká řeka poskytuje 3/4 jídla, případně omezenou těžbu stříbra či rudy; bez lesa, orby a sídla. Platí odbornost rybáře, konečné zásoby a levnější propojený pohyb. Ostatní zdroje zůstávají mimo řeky. Směr spojení, velikost řeky, práce a zásoby přežijí Continue. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); —  [R-0126: cílené ověření řek](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16822); generování a další části UC mají vlastní požadavky.  [R-0127: cílené ověření zvláštních surovin](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16831); vyčerpávání ložisek zůstává R-0128.  [Detail výnosů terénu — schválená varianta 2 a evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2418). |
| UC-009 — Vyčerpat ložisko<br>MAP-006<br>**Hra** | Opakovaně těžit stříbrné, rudné a smíšené ložisko; kontrolní jednotka na obdobném poli pěstuje plodinu. | Konečná zásoba se těžbou vyčerpá a její bonus zmizí, základní terén zůstane. Jiná činnost ložisko nespotřebuje. Po načtení se zásoba neobnoví; velikost zásoby a rychlost čerpání jsou rozhodnutí [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-010 — Prozkoumat zvěst o ztraceném městě<br>MAP-009<br>**Hra** | Vstoupit do značky obyčejným a zkušeným průzkumníkem; řízeně vyvolat přínos, prázdný nález a nebezpečí. | Zpráva a změna světa odpovídají výsledku, značka se spotřebuje jednou. Odbornost ovlivní průzkum; načtení nevydá druhou odměnu. Konkrétní odměny, rizika a pohřebiště navazují na [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations)/[průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport). | ? / N; pravidla [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |

## Pohyb a rozkazy

Zdroj: strany 25–27 / PDF 31–33;
[pohyb](gap-analysis.md#movement-and-persistent-orders).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-011 — Přesunout jednotku o pole<br>MOVE-001, MOVE-002<br>**Hra** | Vyzkoušet osm směrů s pěší jednotkou i lodí, okraje mapy a přístav. | Pěší zůstává na souši bez přepravy; loď na vodě nebo v pobřežním sídle. Nelze překročit sever/jih ani proplout pobřežní kolonií do vnitrozemské. Neplatný krok nezmění místo ani pohyb. | H / P; [implementace df25024d](https://github.com/jajir/microcol/commit/df25024d4b3e12ca4584586a6da0d047d59c5087), TC38/01–04 a 14 modelových případů, úplná regrese a publikace prošly 2026-10-16; [evidence R-0054](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13570) |
| UC-012 — Zaplatit pohyb podle terénu<br>MOVE-003, MAP-002<br>**Hra** | Projít trasu přes rovinu, les, kopce, hory, řeku a silnici s různým zbytkem pohybu. | Provedený krok, plán cesty i zvýrazněný dosah používají stejné ceny. Vyčerpaná jednotka nepokračuje. Varianta ceny vyšší než celý tahový příděl se řídí přijatými pravidly, viz [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport). | ? / N; R-0072: modelové testy a TC44 ověřují obrácení, zrušení, zastaralé potvrzení, Continue a návrat k blokovanému pobřeží; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14247). Úplné CI čeká. [R-0125](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16660): základní terény, přesné třetiny, trasa/dosah a Save/Continue ověřeny; [R-0121](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16812): stavba, zrušení, Continue a pohyb po silnici ověřeny; řeky zůstávají R-0126.  [R-0126: cílené ověření řek](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16822); generování a další části UC mají vlastní požadavky. |
| UC-013 — Dojít na vzdálené místo<br>MOVE-004<br>**Hra** | Zadat bod vzdálený alespoň tři tahy a pojmenovaný přátelský cíl; v polovině uložit, načíst, jednou rozkaz zrušit. | Jednotka pokračuje do cíle, nepřekročí pohyb a nenabízí nedosažitelné přátelské cíle. Zrušení vrátí ruční řízení. Obsazení nebo zablokování trasy nesmí způsobit nelegální krok či nekonečný tah. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-014 — Počkat nebo vynechat pohyb<br>MOVE-005<br>**Hra** | Se třemi aktivními jednotkami použít Čekat (Tab) a Vynechat tah (Mezerník), opakovat s jednou/žádnou jednotkou, uložit a dvakrát pokračovat. | Čekající se znovu aktivuje po ostatních; vynechaná až v dalším tahu. Ani jedna volba nevytvoří trvalý rozkaz; opakované čekání nesmí ztratit jednotku z pořadí. | H / P; [implementace 79784bd7](https://github.com/jajir/microcol/commit/79784bd7515778e22650c695412e2795dece5cf2), TC11/01–04 a 12 modelových případů, úplná regrese a publikace prošly 2026-10-15; [evidence R-0053](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13490) |
| UC-015 — Držet hlídku a opevnit jednotku<br>MOVE-006, MOVE-007, MOVE-008<br>**Hra** | Vydat hlídku a opevnění, ukončit tah, přiblížit cizí jednotku, potom jednotky ručně aktivovat. | Hlídka běžně nepřekáží aktivací, cizí soused ji probudí. Opevnění dává +50 % až příští tah. Aktivace zruší rozkaz a dovolí další platnou akci; u skupiny se změní jen vybraná jednotka. Automatické nalodění viz UC-025. | ? / N; R-0073 přidává hlídku a její aktivaci; modelové testy i vybraná hráčská regrese prošly, úplné CI čeká. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299). Opevnění zůstává samostatné. |
| UC-016 — Zrušit práci nebo rozpustit jednotku<br>MOVE-008, MOVE-009<br>**Hra** | Aktivovat jednotku během orby, cesty a obchodní trasy; samostatně rozpustit vlastní jednotku, včetně nosiče s nákladem. | Rozkaz opravdu skončí, zachovají se jen dokončené účinky podle přijatých pravidel (viz [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport)). Rozpuštěná jednotka zmizí ze světa, výběru i uložené hry. Dopad na cestující a náklad odpovídá přijatým pravidlům rozpuštění; cizí jednotku rozpustit nelze. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); —  [R-0121: cílené ověření silnic](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16812); ostatní části UC zůstávají otevřené. |

## Vybavení a úpravy krajiny

Zdroj: strany 26–27, 46, 65 / PDF 32–33, 52, 71; karta PDF 133;
[vybavení a pionýři](gap-analysis.md#equipment-and-pioneers).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-017 — Vybavit kolonistu v kolonii<br>UNIT-001, PION-001<br>**Hra** | Vlastnímu kolonistovi dát koně, zbraně a nástroje ze skladu; vyzkoušet i vojáka → dragouna a průzkumníka → dragouna. | Koně/zbraně po 50, mez 49/50; nástroje: 0/1/19 odmítnout, 20/99/100/101 vybaví 20/99/100/100. Sklad klesne přesně, druhé vybavení se neztratí. Identita a dovednost kolonisty zůstávají. | ? / N; — |
| UC-018 — Změnit vybavení na evropském molu<br>UNIT-002<br>**Hra** | Na molu koupit/prodat koně a zbraně, koupit nástroje a prodat jejich zbytek; opakovat bez dostatku zlata. | Koně/zbraně po 50, nákup nástrojů 100, prodej skutečného zbytku. Souhlasí nabídka ceny, pokladna a výbava; neúspěch nic neodebere. Daň/zaokrouhlení nákupu se řídí stejným rozhodnutím jako UC-057. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-019 — Dokončit orbu<br>PION-002<br>**Hra** | Pionýr s 20/40/100 nástroji začne orat vhodné holé pole; kontrolně nevybavený kolonista, les, nevhodný a už zoraný terén. | Platný rozkaz přetrvá potřebné tahy, dokončí pole a spotřebuje 20 nástrojů právě jednou. Neplatné varianty odmítne. Po práci a načtení se změní správné výnosy. Délka a přerušení jsou [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); současné TC18/TC15 dokazují jen zahájení, ne celý UC. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); částečné testy viz níže |
| UC-020 — Vykácet les<br>PION-003<br>**Hra** | Pionýr potvrdí očekávaný výsledek kácení, dokončí práci, poté na témže poli vyrábí a případně oře; samostatně zruší před zahájením. Ověřit také zánik či změnu vlastníka náhledové kolonie během práce. | Po dokončení spotřebuje 20 nástrojů a vybere nejbližší **aktuálně** vlastní kolonii v dosahu dvou polí (shoda podle ID), i když původně náhledová kolonie zanikla či změnila vlastníka. Kapacita se posoudí tehdy: přebytek se ztratí, bez způsobilé kolonie se ztratí všech 20 dřeva; ztrátu oznámí další tah i po Continue, bez opakovaného odepsání. Nevyžaduje druhé potvrzení. Zvětšení skladu před dokončením pojme více, po něm ztrátu nevrátí. Zrušení před zahájením nic nezmění. Les trvale zmizí; pole již neposkytuje dřevo ani hlínu z lesa a jeho zemědělské výnosy se upraví. Opakované kácení ani načtení nedá další dřevo. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-021 — Postavit silnici a využít zkušeného pionýra<br>PION-004, PION-005, PION-006<br>**Hra** | Postavit silnici na různých terénech včetně pobřežní kolonie a zamítnout ji na moři; porovnat pohyb a výnos rudy, hlíny, dřeva a horského stříbra. Všechny tři práce opakovat běžným a zkušeným pionýrem. | Silnice je možná na každém terénu kromě moře, stojí 20 nástrojů jednou, uloží se a zrychlí cestu. Stříbro získá silniční bonus jen s ložiskem. Zkušený pionýr dokončí každou práci dříve při stejné spotřebě nástrojů. Přesné časy/bonusy [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education)/[průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); —  [R-0121: cílené ověření silnic](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16812); ostatní části UC zůstávají otevřené. |

## Lodě, náklad a obchodní trasy

Zdroj: strany 26, 28–29, 42–43, 59–65 / PDF 32, 34–35, 48–49, 65–71,
doplněk PDF 3, karta PDF 132;
[přeprava](gap-analysis.md#transport-ships-and-atlantic-travel) a
[trasy](gap-analysis.md#automated-trade-routes).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-022 — Provozovat všech šest lodí<br>UNIT-003, UNIT-004<br>**Hra** | Získat každou loď dovoleným nákupem, stavbou nebo událostí, pohybovat se a zaplnit náklad. | Pohyb/prostory: karavela 4/2, obchodní loď 5/4, galeona 6/6, korzár 8/2, fregata 6/4, man-o-war 6/6. Platí i po načtení; královské/intervenční lodě se neobjeví jako obyčejný předrevoluční nákup. Sílu ověřuje UC-073. | ? / N; [R-0108](requirements/done/R-0108.md): modelová matice šesti typů, TC30/08–10 a TC29/06 cíleně ověřeny; úplná regrese/publikace a související zvláštní bojová pravidla zůstávají otevřené. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13911). |
| UC-023 — Přesunout celé i částečné zboží<br>CARGO-001, CARGO-009<br>**Hra** | Přesouvat sklad ↔ loď, sklad ↔ vůz a nosič ↔ nosič; z 60 kusů zvolit 17. Prověřit prázdný i částečně plný prostor a evropský nákup. | Prostor obsahuje nejvýše 100 kusů jediného druhu. Přesun zachovává součet, respektuje zdroj i volno, nedovolí směs ani přetečení na modelovém vstupu. Meze 99/100/101; obsloužit vůz také přes kolonijní UI. | R / N; Z01 loď → sklad: [TC19 a modelové hranice](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11507); Z01 ověřeno 17 UI scénáři na c2e24ba4. [R-0024: cílené vykládání vozu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12430) i úplná regrese prošly; publikace čeká. Ostatní směry nejsou tímto řezem přijaty. |
| UC-024 — Naložit jednotky a poklad<br>CARGO-002, CARGO-003, CARGO-004, CARGO-005<br>**Hra** | Ze sousední souše nalodit obyčejného/vybaveného kolonistu, dělostřelectvo a poklad; zkusit plnou/cizí/vzdálenou loď a vůz. | Kolonista s výbavou i dělo potřebují jeden prostor; poklad šest volných prostorů. Vůz veze pouze zboží; loď ani vůz není běžný cestující. Odmítnutí nic neodebere, vyložení či zničení uvolní celou rezervaci. | ? / N; — |
| UC-025 — Automaticky nalodit a selektivně vylodit<br>CARGO-006, CARGO-007, CARGO-008<br>**Hra** | Vyplout s čekajícími lidmi v Evropě i hlídkami v kolonii; změnit pořadí a odmítnout nalodění. Připlout do pobřežního sídla a zvlášť na volné pobřeží. | Nalodí se jen oprávnění lidé podle pořadí a volných prostorů; lze posunout emigranta dopředu i vyřadit. Podle dohody 2026-11-21 zůstanou při příjezdu do vlastního pobřežního sídla cestující na palubě; hráč je vyloží jednotlivě. Také při landfall lze vybrat jednotlivé lidi a jiné nechat na palubě. Zrušení vylodění zachová náklad. | ? / N; [Ruční vylodění po příjezdu, TC38/TC29](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2267). R-0073 přidává nalodění výslovně zadaných hlídek podle ID a kapacity; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299) rozlišuje dokončené a čekající kontroly. Pořadí emigrantů a ostatní části UC tím nejsou uzavřené. |
| UC-026 — Rychle naložit, vyložit a odhodit náklad<br>CARGO-010, CARGO-016<br>**Hra** | S více druhy zásob použít rychlé naložení, opakované vyložení a odhození vybraného zboží na moři. | Nakládání vybere nejhodnotnější dostupné zboží kromě koní, nástrojů a zbraní. Vykládání zpracuje prostor za prostorem; odhození nepřidá zlato ani nezmění jiné prostory. Pořadí částečných zásob a rozsah odhození ověřit podle přijatých pravidel, viz [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport). | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-027 — Přeplout Atlantik a vrátit se<br>CARGO-011, CARGO-012, CARGO-013, CARGO-015<br>**Hra** | Na obou stranách mapy vstoupit do námořní cesty, pohybovat se podél ní, potom ven; s cestujícími a zbožím absolvovat zpáteční plavbu. | Samotný vstup do cesty nespustí přejezd, až pohyb ven. Plavba trvá 1–4 tahy podle přijatých faktorů; návrat vede na zaznamenané výchozí pole. Náklad i výbava zůstávají. Uložení uprostřed a obsazený návratový bod mají definovaný výsledek. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — Magellanovu návaznost ověřil [TC71](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15934); úplné CI/publikace čekají. |
| UC-028 — Obrátit loď během plavby<br>CARGO-014<br>**Hra** | Obrátit oba směry cesty před příjezdem a po načtení pokračovat. | Změní se cíl a správně zbývající čas podle přijatých pravidel (viz [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport)), nikoli náklad nebo vlastník. Loď nepřijede dvakrát a nevyskytuje se současně na mapě i v Evropě. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-029 — Zadat a projet obchodní trasu<br>ROUTE-001, ROUTE-002, ROUTE-003<br>**Hra** | Vytvořit pojmenovanou pozemní/námořní trasu, stanice bez pevného početního limitu a pokyn pro každý ze 16 přepravitelných druhů na každé. Přiřadit loď/vůz k trase; podle rozhodnutí 2026-11-05 automaticky zvolit nejbližší dosažitelnou zastávku bez ručního výběru ([R-0415](requirements/done/R-0415.md)). | Nabídka cílů respektuje dosažitelnost a typ dopravy, povolená námořní trasa zahrne Evropu. Vyloží a pak naloží podle zásob/kapacity; evropská transakce účtuje peníze. Každý skutečný automatický převod nebo evropský obchod má v přehledu tahu jeden řádek se skutečným množstvím a změnou zlata, po načtení stále jednou; ruční zpracování zastávky řádek nepřidá ([R-0392](requirements/done/R-0392.md), TC118). Proběhnou dva okruhy s načtením uprostřed; pěší jednotku přiřadit nelze. Mapový plánovač s nadpisem **Mappa mercatoria** ([nápověda a návrat](ux.md#prepinac-mapy-obchodnich-tras-13-listopadu-2026), TC116/05 a /06) ukáže všechny vlastní trasy, nejlevnější cesty podle skutečné pohybové ceny a důvod nenakresleného úseku; trasu lze založit z lišty a upravit z pravého panelu bez pohybu jednotek ([R-0395](requirements/done/R-0395.md), TC116 TC_05/TC_06, TC117 TC_04, TC118 TC_04, TC119 TC_07). | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-030 — Změnit a zrušit trasu<br>ROUTE-004, MOVE-008<br>**Hra** | Za běhu upravit zastávky/náklad, zrušit rozkaz jednoho nosiče a smazat přiřazenou trasu. | Změny se promítnou v určeném okamžiku, ostatní nosiče nerozbije zrušení jednoho. Po smazání nezůstanou visící odkazy ani nekonečný tah; hráč dostane zpět řízení. Nedostupná/ztracená zastávka má rozhodnutou obsluhu. | ? / N; pravidla [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |

## Kolonie, obyvatelé a výroba

Zdroj: strany 33–58 / PDF 39–64, karty PDF 133–135;
[kolonie](gap-analysis.md#colony-workforce-food-and-storage) a
[produkce](gap-analysis.md#production-and-professions).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-031 — Založit, otevřít a prohlédnout kolonii<br>COL-001, COL-011, COL-012, BUILD-016<br>**Hra** | Založit kolonii běžným kolonistou na různých pozemních terénech; změnit navržené jméno. Otevřít její detail, vrátit se na mapu a znovu otevřít; totéž po načtení. Zkusit hory, moře a domorodého konvertitu. | Platný zakladatel pracuje uvnitř své kolonie. Detail zpřístupní její jméno, obyvatele, jednotlivé existující budovy, zásoby a produkci shodné s modelem; pouhé prohlížení nic nespotřebuje. Automatické počáteční budovy odpovídají tučným řádkům karty PDF 134. Střed bez dalšího pracovníka vyrábí jídlo a druhou místní komoditu, respektuje zdroje kromě Prime Timber. Neplatné založení je odmítnuto; rozestupy ověřit podle přijatých pravidel, viz [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). Automatické otevření detailu po založení a jeho rozložení jsou volba prezentace. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); [Z02: pojmenování, identita a save/load](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11733). Dílčí kontrola pevniny/hor, okraje a neúrodného stanoviště je doložená v [R-0027](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12811). Přijetí celého UC včetně všech zakladatelů, středové výroby a budov zůstává otevřené. |
| UC-032 — Rozdělit pracovníky na pole a do dílen<br>COL-002, COL-003, COL-004<br>**Hra** | Obsazovat osm okolních polí a dílnu, měnit komoditu a přesouvat lidi; přidat sousední kolonii se sdíleným polem. | Na jednom poli jeden člověk a jedna komodita, i mezi koloniemi. V běžné výrobní budově nejvýše tři lidé; čtvrtý odmítnut. Přesun nezdvojí pracovníka ani výnos. Samostatná školní omezení platí podle UC-050. | R / N; Dokončené R-0055: osm scénářů TC_39/F31 ověřuje sdílené pole, zrušení a zastaralé akce, produkci po obnově a odmítnutí konfliktního uložení; [aktuální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13679). Doplňující hraniční matice i úplná CI prošly; publikováno v `dev-105-3c521c5dcb9a`. Samostatné pokrytí kapacity dílen zůstává otevřené, proto celý UC není uzavřen. |
| UC-033 — Vybrat práci podle výnosu<br>PROD-011<br>**Hra** | Změnit produkci stejného pracovníka přes panel pole, kontext kolonie a kontext mapy; porovnat pořadí a výnosy. Na sdíleném poli určit město z mapy, v detailu města nabídnout pouze otevřenou kolonii. | Společná tabulka zachová políčko a ukáže aktuální výnos. Samostatný Choose work ani nejlepší políčko nejsou hráčskou volbou. Přesun se zadává výslovně; společné příkazy respektují stav jednotky. Vnitřní práce a zrušení odbornosti zůstávají dostupné. | H / P; změna z 15. 11. 2026 místně ověřena 16. 11. 2026: 5 136 modelových, 128 cílených UI a 21 smoke kontrol bez chyb a přeskočení; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3418); TC40, TC195, TC201 a související produkční scénáře. [Původní přejímka R-0056](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13733) je historická. |
| UC-034 — Nakrmit kolonii a rozšířit populaci<br>COL-005, COL-006, COL-009<br>**Hra** | Produkovat jídlo s lidmi uvnitř a posádkou venku; po spotřebě připravit 199/200/201 jídla, zvlášť dovézt zásobu přes hranici. | Každý pracovník uvnitř spotřebuje 2 jídla za tah; vnější posádka se takto neúčtuje. Za 200 přebytku vznikne svobodný kolonista a 200 se odečte. Potraviny se nesmějí oříznout na 199 před vyhodnocením narození. Více porodů a okamžik po dovozu ověřit podle přijatých pravidel, viz [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | H / P; 2026-10-16, [0b0cb059](https://github.com/jajir/microcol/commit/0b0cb0593df4326754f1111f60ad63f1fde64f09): spotřeba, hranice 199/200/201/399/400/401, dovoz lodí/vozem, více narození, identita a pokračování; TC08/17/41, [přejímka R-0057–R-0061](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Úplná lokální regrese 1325 modelových + 187 UI testů prošla. |
| UC-035 — Přežít nedostatek jídla<br>COL-007<br>**Hra** | Nedostatek výroby nejprve pokrýt skladem; pak vyvolat přesnou nulu a zápornou bilanci, opakovat do posledního obyvatele. | Pokrytý deficit ani nula nikoho nezabije. Při nepokrytém nedostatku zemře jeden kolonista za tah, přijde zpráva a zůstanou platná pracovní místa/vlastnictví. Výběr oběti, pořadí dějů a poslední obyvatel mají přijatý výklad [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | H / P; 2026-10-16, [0b0cb059](https://github.com/jajir/microcol/commit/0b0cb0593df4326754f1111f60ad63f1fde64f09): nula, jedna náhodná ztráta, přepočet přeživších, konečné zásoby ve zprávě, poslední obyvatel, lodě a pokračování; TC09/10, [přejímka R-0057–R-0061](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Budoucí opravy lodí vlastní R-0098. Úplná lokální regrese prošla. |
| UC-036 — Uložit zásoby a řešit přetečení<br>COL-008, COL-010<br>**Hra** | Pro každý nepotravinový druh ověřit kapacitu bez skladu, se skladem a rozšířením; do 99/100 zásob vyložit 100 kusů. | Kapacity jsou 100/200/300. Při nadměrném vyložení hráč rozhodne; zrušení zachová loď i sklad, potvrzení provede jen schválené množství. Oddělit přetečení výroby, transfer a zvláštní pravidlo jídla; ukázat příslušné zprávy. | R / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); [Z01: kapacita a bezpečné vyložení](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11507); Z01 model i UI ověřeny na c2e24ba4; [R-0024](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12430) doplňuje cíleně ověřený vůz. Výroba a jídlo zůstávají mimo řez. |
| UC-037 — Vyrobit zboží ze surovin<br>PROD-001, PROD-002, PROD-003, PROD-006<br>**Hra** | Provést všech sedm řetězců; s volným kolonistou dát dost materiálu, potom nedostatek. Zvlášť expert kovář s 3 novými a 3 skladovanými rudami. | Dřevo→kladiva, ruda→nástroje, hrozny→víno, vlna→látka, olivy→olivový olej, hlína→amfory, nástroje→zbraně. Základní svobodný pracovník dává 3, expert z příkladu 6 nástrojů za 6 rud; s pouhými 3 rudami nejvýše 3. Nejprve se využije aktuální těžba, pak sklad, nic nevznikne bez vstupů. | R / N; řez kovářského experta přijat na [0b0cb059](https://github.com/jajir/microcol/commit/0b0cb0593df4326754f1111f60ad63f1fde64f09): 6/3/0 rud → 6/3/0 nástrojů, společná zásoba, náhled a pokračování; TC30/40 a modelové testy, [přejímka R-0057–R-0061](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Ostatní výrobní řetězce a profese tím nejsou přijaty. |
| UC-038 — Zaměstnat všechny druhy pracovníků<br>PROD-004, PROD-005<br>**Hra** | Každou profesi z karty PDF 133 přidělit na specializovanou i jinou práci; porovnat zločince, sluhu a svobodného kolonistu. | Obyčejná dílna s dostatkem vstupů dává 1/2/3; venkovní práci nepenalizovat odvozením z této řady. Každý expert má svůj účinek, mimo odbornost pracuje jako svobodný. Profese i práce přežijí uložení; číselné bonusy, které manuál neuvádí, řeší [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | R / N; řez kovářského experta přijat na [0b0cb059](https://github.com/jajir/microcol/commit/0b0cb0593df4326754f1111f60ad63f1fde64f09): 6/3/0 rud → 6/3/0 nástrojů, společná zásoba, náhled a pokračování; TC30/40 a modelové testy, [přejímka R-0057–R-0061](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823). Ostatní výrobní řetězce a profese tím nejsou přijaty. |
| UC-039 — Zaměstnat domorodého konvertitu<br>PROD-007, NAT-021<br>**Hra** | Nového konvertitu poslat na pole a do výroby; druhého nechat nezařazeného, dalšího zaměstnat před vypršením lhůty. | Na poli pracuje, výrobní práci odmítne; nezaměstnaný do osmi tahů odejde ke kmeni podle rozhodnutého okamžiku kontroly. Zaměstnání včas jej zachová. Načtení neresetuje věk konverze; kolonii založit nesmí. | ? / N; pravidla [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-040 — Produkovat pochodně<br>PROD-008, PROD-009<br>**Hra** | Porovnat kolonii bez kazatele, po kostelu a katedrále, pak s běžným a odborným kazatelem. | Každá kolonie automaticky dává jednu pochodeň za tah. Budovy i kazatelé zvyšují výstup, efekt experta je rozlišený. Zobrazený výstup souhlasí s národním přírůstkem pro imigraci; nepřičítá se dvakrát. Přesné násobky [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-041 — Chovat koně<br>PROD-010<br>**Hra** | Nechat ve skladu počáteční koně a jídlo, sledovat několik tahů se stájí i bez ní, nulovou zásobu a plný sklad. | Koně se množí podle přijatého pravidla, stáj urychlí chov; respektují se zdroje a kapacita. Počet, prahy a spotřeba jídla musí být stanoveny v [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), nikoli převzaty z náhodného chování současného kódu. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |

## Stavba a účinky budov

Zdroj: strany 48–58 / PDF 54–64 a úplná karta PDF 134;
[budovy včetně číselné matice](gap-analysis.md#construction-upgrades-and-building-effects).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-042 — Zpřístupnit správný stavební projekt<br>BUILD-001, BUILD-016<br>**Hra** | Pro každý řádek stavební karty připravit populaci těsně pod minimem a na minimu, s předchůdcem i bez něj; vybrat projekt také modelovým vstupem. | Správná cena kladiv/nástrojů, populace a předchůdce; počáteční budovy se neplatí znovu. Zvlášť kostel 52/0/3 a pevnost Fort 120/100/4. Nestačí jen správná konstanta: provedení musí podmínky vynutit. | R / N; [R-0025: modelové hranice a TC32/01–07](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12567) cíleně prošly pro reprezentované typy. Celá karta včetně chybějících budov a zakladatelů není přijata. [R-0084 / TC57](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068) lokálně ověřil podmínku členství, skutečný nábor, dokončení a Continue; úplné CI/publikace čekají. |
| UC-043 — Dokončit projekt a změnit rozestavěný<br>BUILD-002, BUILD-003, BUILD-019<br>**Hra** | Nasbírat kladiva, změnit projekt, dokončit kladiva s chybějícím posledním nástrojem, dovézt jej a ukončit tah. | Změna zachová dosavadní kladiva; bez nástrojů se nestaví a hráč dostane vysvětlení každý vlastní tah, dokud nedostatek trvá, bez dalšího vytvoření hlášení při opakovaném otevření či Continue ([pravidlo](gap-analysis.md#recovery-and-presentation), rozhodnutí 2026-10-17). Po dodání se jednou spotřebují zdroje a dokončí právě aktuální projekt. Načtení nerozmnoží budovu ani nevrátí zaplacené nástroje. | R / N; [R-0086 / TC32](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16028): hlášení v každém vlastním tahu, otevření kolonie, Continue a přesné dokončení prošly cíleně i v plné regresi. Stav celého UC zůstává oddělený. |
| UC-044 — Zaplatit urychlenou stavbu<br>BUILD-004<br>**Hra** | Otevřít nabídku dostavby rozpracovaného projektu; zrušit, přijmout s přesnou částkou, zkusit o jedno zlato méně. | Nabídka a skutečná cena souhlasí; pouze přijatá dostupná koupě dostaví aktuální projekt jednou. Změna projektu během nabídky nesmí koupit něco jiného. Cenový vzorec vyžaduje rozhodnutí [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-045 — Vylepšit výrobní řetězec<br>BUILD-005, BUILD-006, BUILD-007, BUILD-008, BUILD-009, BUILD-017, BUILD-018<br>**Hra** | Se stejnými pracovníky postupně postavit pilu, kovárnu/železárnu, všechny čtyři luxusní řetězce a zbrojní řetězec. Porovnat dostatek a nedostatek vstupů. | Pila zdvojnásobí kladiva i potřebu dřeva; malá hrnčířská dílna→hrnčířská dílna→velká hrnčířská dílna jde správným směrem. Magazine zdvojnásobí zbraně, Arsenal spotřebuje poloviční nástroje na stejný výstup. Šest továren vyžaduje Smitha. Každý upgrade má skutečný účinek a neobejde suroviny. Neudané výkony [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — [R-0084 / TC57](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068) lokálně ověřil podmínku členství, skutečný nábor, dokončení a Continue; úplné CI/publikace čekají. |
| UC-046 — Lovit ryby, opravovat a stavět lodě/děla<br>BUILD-010, BUILD-011, BUILD-012<br>**Hra** | Před/po doku přiřadit rybáře na moře i jezero; s drydock/shipyard opravovat a stavět lodě; se zbrojnicí stavět dělo. | Dok zpřístupní rybolov, drydock opravy, shipyard konstrukci oprávněných lodí v pobřežní kolonii. Dok ani drydock sám stavbu lodí neodemkne. Dělo vyžaduje armory nebo vyšší stupeň. Časy opravy viz [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes). | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); —  R-0095: TC62 lokálně ověřuje výrobu, přepravu a poškození děla; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15381). Bonus proti domorodému nájezdu a úplná publikace zůstávají otevřené. |
| UC-047 — Posílit tisk a obranu kolonie<br>BUILD-013, BUILD-015<br>**Hra** | Porovnat produkci sov po tiskárně/novinách; z kolonie s palisádou a třemi obyvateli odebrat pracovníka; vyprázdnit, znovu osídlit a potvrdit či zrušit zánik při Next turn. | Tiskárna násobí existující sovy o +50 %, noviny o +100 %, netvoří náhradního producenta. Počet obyvatel podmiňuje stavbu, nikoli odchod z hotového opevnění. Pozastavená stavba zachová zásoby; prázdné město během tahu přežije a jeho zánik vyžaduje potvrzení při Next turn. Zaokrouhlení a nucené ztráty obyvatel ověřit podle přijatých pravidel, viz [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress)/[ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-048 — Automaticky vyvážet přes celnici<br>BUILD-014, TRADE-009<br>**Hra** | Se Stuyvesantem postavit celnici, vybrat druhy exportu a dodat/vyrobit zboží; jeden druh ponechat. Opakovat po načtení i za revoluce. | Před otcem stavba není dostupná. Každý tah se prodají oprávněné vybrané zásoby za správný výnos, ostatní zůstanou; uloží se výběr. Běžný přístav při revoluci zůstává uzavřen; příjem za revoluce testuje UC-081. | R / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — [R-0084 / TC57](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068) lokálně ověřil podmínku členství, skutečný nábor, dokončení a Continue; úplné CI/publikace čekají. [R-0085 / TC58](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100) implementuje výběr a export nad rezervu včetně polovičního čistého příjmu za revoluce; cílené modelové a hráčské ověření prošlo, úplné CI/publikace a propojení bojkotu z R-0102 zůstávají otevřené. |
| UC-049 — Ověřit celou číselnou konfiguraci budov<br>BUILD-016, BUILD-001<br>**Hra** | Spustit nezávislou parametrizovanou kontrolu všech řádků karty PDF 134 a praktické hraniční stavby z UC-042. | Zahrnout i nulové náklady, populace, automatické budovy, oba sklady, stáje, školy, tisk, celnici a všechny předchůdce. Report jmenuje každý řádek; několik vybraných budov ani shoda dvou stejných konstant není úplná kontrola. | R / N; [R-0025](requirements/done/R-0025.md) ověřuje 41 explicitních položek metadat, přijetí projektů a TC32. Chybějící budovy, účinky a zakladatelé zůstávají mimo tento řez; nejde o úplnou přejímku karty. |

## Vzdělávání

Zdroj: strany 33–34, 56 / PDF 39–40, 62 a karta PDF 133;
[vzdělávání a matice profesí](gap-analysis.md#education-and-skill-acquisition).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-050 — Vyučovat odpovídající odbornost<br>EDU-001, EDU-002<br>**Hra** | Do školy/koleje/univerzity dát způsobilé učitele a žáky; vyzkoušet každou profesi, přeplnění a příliš nízký stupeň školy. | Limity učitelů 1/2/3 a minimální stupeň podle každého řádku karty. Po přijaté délce získá žák odbornost bez spotřeby materiálu. Učitel nezmizí, pokrok se uloží, upgrade neztratí platné obsazení. | R / N; R-0107 doplňuje školní kurzy, postupné sociální kroky a uložený pokrok. Celý model prošel 1784 testy; hráčské TC68 a úplná CI/publikace zůstávají v [aktuální evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741). Nejde o uzavření celého UC. |
| UC-051 — Postoupit od zločince k odborníkovi<br>EDU-003<br>**Hra** | Učit postupně zločince, sluhu a svobodného kolonistu, kontrolovat stav po každém dokončeném úseku. | Zločinec→sluha→svobodný→odborník, bez přeskočení stupně. Identita/vlastník přetrvají; nová produktivita a skórovací třída odpovídají novému stavu. | R / N; R-0107 doplňuje školní kurzy, postupné sociální kroky a uložený pokrok. Celý model prošel 1784 testy; hráčské TC68 a úplná CI/publikace zůstávají v [aktuální evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741). Nejde o uzavření celého UC. |
| UC-052 — Zrušit odbornost a naučit jinou<br>EDU-004, EDU-005<br>**Hra** | Specialistovi zrušit odbornost, učit jinou; samostatný svobodný pracovník dlouhodobě vykonává stejnou práci. | Zrušení vytvoří svobodného kolonistu při zachování identity a platné práce. Nové učení funguje; zkušenost z práce se připisuje správné profesi. Délka/pravděpodobnost a změna zaměstnání mají výklad [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-053 — Rozlišit evropské a domorodé dovednosti<br>EDU-006, NAT-015<br>**Hra** | Sestavit všechny profese označené hvězdičkou na kartě a schválený seznam dovedností nedostupných v Evropě; zkusit oba způsoby získání. | Hvězdička znamená možnost domorodé výuky, sama neznamená zákaz evropské. Zločinec se u domorodců neučí, sluha/svobodný ano; již odborný návštěvník nepřepíše schopnost. Souhlas/odmítnutí viz UC-063. | ? / N; pravidla [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |

Mapování R-0212 (2026-10-23, zapsáno, neověřeno): UC-038 a UC-050–055 mají
per-dovednostní ledger v [R-0212](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9079).
UC-050 a UC-051 používají školní řádky a postup zločinec→sluha→svobodný→odborník;
UC-052 odpovídá zrušení odbornosti (CST a TC68 TC_05–08); UC-053 porovnává
domorodou a evropskou dostupnost; UC-054 a UC-055 ověřují vyloučení plantážníků
z náboru a nákupu a ceny odborníků (SCMT, EST, TC30); UC-038 a UC-055 doplňuje
TC184 (najmutí farmáře, plavba, práce na poli, práce mimo odbornost a uložení; první běh selhal na chybném čtení fixture, oprava čeká na běh). Zbývající mezery jsou
v ledgeru; tato mapa celé UC neuzavírá.

## Imigrace a evropský obchod

Zdroj: strany 35–36, 59–66 / PDF 41–42, 65–72;
[imigrace](gap-analysis.md#immigration-and-european-hiring) a
[evropský trh](gap-analysis.md#trade-and-the-european-market).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-054 — Přilákat přistěhovalce pochodněmi<br>IMM-001, IMM-002<br>**Hra** | Ve dvou koloniích vyrábět pochodně a dosáhnout imigračního prahu; sledovat tři kandidáty a náboženský přehled. | Přírůstky tvoří jeden národní součet, po prahu přijde kandidát na molo a jeho místo v nabídce se ihned doplní. Po načtení zůstane součet i nabídka, událost se neopakuje. Více pochodní má odpovídající účinek; růst prahu [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education). | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); —; návaznost Brewstera připravuje TC70 ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881)). |
| UC-055 — Zaplatit nábor, výcvik a nákup jednotky<br>IMM-003, IMM-004, IMM-007<br>**Hra** | Vybrat jednoho ze tří kandidátů, samostatně vyškolit odborníka a opakovaně koupit loď/dělo; zkusit nedostatek peněz a zrušení. | Nábor doplní pool, výcvik jej nevyčerpá; dorazí správný člověk/jednotka. Evropsky nedostupné profese nejsou v nabídce. Každá zaplacená transakce účtuje zobrazenou cenu jednou; poptávka zdražuje další loď/dělo a cena se uloží. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); —; návaznost Brewstera připravuje TC70 ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881)). |
| UC-056 — Koupit a prodat přesné množství<br>TRADE-001, TRADE-002<br>**Hra** | S odlišnou nákupní/prodejní cenou koupit/prodat 1, 37, 99 a 100 kusů; opakovat s částečně obsazeným prostorem. | Evropa má dost nabídky/poptávky, ale platí kapacita a rozpočet hráče. Nákup používá ask, prodej bid; množství, náklad a peníze přesně souhlasí. Zrušený dialog nemá transakci. | ? / N; — |
| UC-057 — Vidět správnou cenu a daň<br>TRADE-003, TRADE-004, TRADE-005<br>**Hra** | Prodat při nulové i nenulové dani včetně zlomkového výsledku; nakoupit s přesně zobrazeným dostupným zlatem. | Čistý výnos v nabídce = přírůstek pokladny; nákup odpovídá kotované ask ceně a přijatému výkladu zdanění nákupu. Jeden zaokrouhlovací postup pro UI/model; částka o jedno zlato nižší nákup odmítne bez změny. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); — |
| UC-058 — Pohnout cenami a zkontrolovat účetnictví<br>TRADE-006, TRADE-007, TRADE-008<br>**Hra** | Prodávat stejnou komoditu opakovaně, potom neobchodovat; přidat prodej jiného národa. Otevřít ekonomický přehled. | Výprodej cenu snižuje, útlum ji může zvýšit podle přijatého modelu. Trhy jsou národní a ovlivňují se i cizím obchodem. Report pro druh/národ správně oddělí nakoupené/prodané množství a výdaje/příjmy; historie přežije načtení. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); —  [R-0143: cílené ověření národních trhů](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16839); nizozemský koeficient zůstává R-0144.  [R-0144: cílené ověření nizozemského trhu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16848). |
| UC-059 — Přijmout daň nebo protestovat<br>GOV-001, GOV-002, GOV-003<br>**Hra** | Od výchozí nulové daně vyvolat královské zvýšení; přijmout nebo odmítnout. Potom zkusit obchod bojkotovaným druhem a splatit dluh. | Přijetí uloží novou sazbu a použije ji v dalších obchodech bez protestních škod. Protest zničí vybrané zboží, zvýší odpor a zablokuje nákup i prodej daného druhu. Dostatečná platba obnoví právě jeho obchod, nedostatečná nic nezmění. Fugger ruší existující bojkoty podle UC-097; další protest může vytvořit nový. | R / N; pravidla [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education); R-0102 i splacení R-0103 cíleně ověřeny (TC78/TC79); plná regrese čeká ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16440)). |

## Domorodé národy

Pravidla byla zjednodušena dohodou **20. listopadu 2026**. Autoritativní je
[nový vztah přízně a vlastnictví půdy](gap-analysis.md#native-and-european-relations).
UC-062, UC-063 a UC-064 jsou zrušené; jejich ID se znovu nepoužijí. UC-067
již neobsahuje samostatné placené podněcování ani soupeření trvalých misií;
přetahování národa pomocí misionářů patří do UC-066. Historická evidence
zůstává historickou a neprokazuje přijetí nových pravidel.


Zdroj: strany 19, 33–34, 67–77 / PDF 25, 39–40, 73–83;
[domorodé národy a vztahy](gap-analysis.md#native-nations-settlements-and-relations).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-060 — Rozpoznat národ a získat půdu <br>NAT-001, NAT-002, NAT-003<br>**Hra** | Prohlédnout osadu a vlastníka políčka; získat půdu přítele, koupit neutrální půdu a zkusit nepřátelskou. Změnit přízeň a odejít z pole. | Jediný vlastník je oddělený od domorodého nároku. Zaplacená půda zůstává; bezplatná se po ztrátě přátelství vrací po uvolnění. Kolonie a pracující kolonista drží pole. | R / N; Nová pravidla jsou implementována a lokálně ověřena cílenými modelovými/UI scénáři a smoke sadou; [evidence 2026-11-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510). Historický rozsah katalogu a plná regrese nejsou touto přejímkou potvrzeny. |
| UC-061 — Změnit přízeň a získat vojenskou pomoc <br>NAT-004, NAT-005, NAT-006, NAT-007, NAT-008<br>**Hra** | Poslat misionáře, dosáhnout jedinečného vedení, vyvolat shodu a napadnout domorodce. Přiblížit nepřítele přítele k osadě. | Přízeň 1–10 platí pro celý národ vůči každé civilizaci; přátelství od 8 při samostatném vedení. Útok −3, pomoc v dosahu 7 polí, misionáři jsou chráněni. | R / N; Nová pravidla jsou implementována a lokálně ověřena cílenými modelovými/UI scénáři a smoke sadou; [evidence 2026-11-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510). Historický rozsah katalogu a plná regrese nejsou touto přejímkou potvrzeny. |
| UC-062 — Navštívit náčelníka <br>NAT-009, NAT-010<br>**Hra** | Zrušeno dohodou 2026-11-20. | Návštěva ani její odměny a rizika se nenabízejí. | ? / N; Historické ID zachováno. |
| UC-063 — Naučit se od domorodců <br>NAT-015, EDU-006<br>**Hra** | Zrušeno dohodou 2026-11-20. | Osady neposkytují výuku. | ? / N; Historické ID zachováno. |
| UC-064 — Obchodovat se sídlem <br>NAT-011, NAT-012, NAT-013, NAT-014<br>**Hra** | Zrušeno dohodou 2026-11-20. | Bez domorodého obchodu, smlouvání a darování nákladu. | ? / N; Historické ID zachováno. |
| UC-065 — Zaútočit na domorodé sídlo <br>NAT-016, NAT-007<br>**Hra** | Potvrdit útok nebo jej zrušit. | Zachovat boj a dobytí; přízeň klesne o 3 právě jednou za útok. Tribut je zrušen. | R / N; Nová pravidla jsou implementována a lokálně ověřena cílenými modelovými/UI scénáři a smoke sadou; [evidence 2026-11-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510). Historický rozsah katalogu a plná regrese nejsou touto přejímkou potvrzeny. |
| UC-066 — Vyslat misionáře a získat přátelství <br>NAT-017, NAT-018, NAT-021<br>**Hra** | Potvrdit nebo zrušit jednorázovou návštěvu; přetáhnout národ od soupeře; pokračovat po uložení uprostřed období přátelství. | Misionář se spotřebuje; běžný mění přízeň o 1, odborník o 2, bez trvalé mise. Jeden konvertita v každém období 40 kol přátelství, bez opakovaného losování po načtení. | R / N; Nová pravidla jsou implementována a lokálně ověřena cílenými modelovými/UI scénáři a smoke sadou; [evidence 2026-11-20](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510). Historický rozsah katalogu a plná regrese nejsou touto přejímkou potvrzeny. |
| UC-067 — Vypudit cizí misi nebo podnítit válku <br>NAT-019, NAT-020<br>**Hra** | Zrušeno dohodou 2026-11-20. | Soupeření o přízeň přechází do UC-066; vojenská pomoc do UC-061. | ? / N; Historické ID zachováno. |

## Evropští soupeři a diplomacie

Zdroj: strany 78–82 / PDF 84–88;
[evropská diplomacie](gap-analysis.md#european-diplomacy-and-rivalry).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-068 — Hrát proti fungujícímu soupeři<br>DIP-001<br>**Hra** | Ze startovní flotily nechat každého evropského soupeře rozvíjet partii s řízeným seedem; sledovat zásoby a právoplatnost akcí. | AI přistane, založí kolonii, uživí/vyrábí, přepravuje a reaguje na soupeře, dovede smysluplně bojovat. Nezískává nezdokumentované suroviny ani tahy. Pro první kolonii platí jídlo před dřevem pro volné pracovníky a referenční horizont deseti tahů po založení ([pravidlo](gap-analysis.md#rival-colony-workforce), rozhodnutí 2026-10-17). Pro další cíle před testem stanovit měřitelné výsledky a limit tahů podle obtížnosti; nepožadovat shodné tahy s původní AI. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects); [R-0027: dílčí první kolonie](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12811), tříkolový referenční průchod a Continue; obecná ekonomika/expanze a celé UC zůstávají otevřené. |
| UC-069 — Vyhlásit válku, vyjednat mír a alianci<br>DIP-002, DIP-003, DIP-004, DIP-008<br>**Hra** | Z míru napadnout jednotku/kolonii/loď; zvlášť korzárem. Vyvolat sousedský kontakt a návštěvu starosty průzkumníkem; vyjednat tribut, mír a alianci. | Běžný útok mění bilaterální vztah na válku, korzár má zvláštní režim. Mír přeruší nepřátelství AI, porušení smlouvy je obnoví; aliance může cílit Evropana i domorodý národ. Královská válka každých 20 kol vybere jednu náhodnou neválčící evropskou koloniální dvojici, oba před nezávislostí a bez Franklina; bez způsobilé dvojice se přeskočí ([pravidlo](gap-analysis.md#native-and-european-relations), rozhodnutí 2026-10-17). | R / N; pravidla [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); R-0026: TC33 (7 případů), model/AI mír–válka; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12696). [R-0087 / TC59](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15149) doplňuje potvrzovanou mírovou nabídku, odložení a Continue; ověření probíhá. [R-0088 / TC60](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15220) připravuje potvrzovaný tribut a čekací lhůtu; hráčské ověření čeká. Celá cesta útoku/příměří/aliance zůstává otevřená (R-0028, [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations)) |
| UC-070 — Přijmout žoldnéře<br>DIP-005, GOV-018<br>**Hra** | Vyvolat nabídku před revolucí i v ní; přijmout celý oddíl, odmítnout a zkusit nedostatek zlata. | Souhlas zaplatí celou nabídnutou skupinu veteránů a dodá ji jednou; odmítnutí nevylučuje budoucí nabídku. Manuál říká přibližně 5 000 zlata, nikoli přesný univerzální spouštěč. Prahy, ceny a pravděpodobnosti stanovit v [revoluce a intervence](gap-analysis.md#revolution-and-intervention). | ? / N; pravidla [revoluce a intervence](gap-analysis.md#revolution-and-intervention); — |
| UC-071 — Obchodovat s rivaly a porovnat mocnosti<br>DIP-006, DIP-007, GOV-012<br>**Hra** | Přivézt loď/vůz do cizí kolonie bez/s de Wittem a za míru/války; nabídnout vlastní náklad k výměně nebo prodeji rivalovi a otevřít poradce. | Obchod se zpřístupní pouze s otcem a mírem; dohoda změní obě zásoby/peníze bez dobytí. Přehledy respektují znalost světa; de Witt zpřístupní populaci, počet/průměrnou velikost kolonií, vojenskou/námořní/obchodní sílu. Ochotný intervenční spojenec nabízí výhodnější ceny a zboží podle rozhodnutých parametrů. | ? / N; pravidla [revoluce a intervence](gap-analysis.md#revolution-and-intervention), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); — |

## Boj a dobývání

Zdroj: strany 30–32, 79–81, 87–89 / PDF 36–38, 85–87, 93–95,
karty PDF 132 a 135;
[boj a úplná matice sil](gap-analysis.md#land-combat-naval-combat-and-capture).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-072 — Zahájit povolený útok<br>COMBAT-001, COMBAT-002, COMBAT-003<br>**Hra** | Přetáhnout vybavenou jednotku na známý sousední cíl; mírový útok potvrdit, zrušit nebo změnit stav během náhledu. Zkusit neozbrojenou roli, vzdálenost, terén a pokračování po uložení. | Podporované ozbrojené role zahájí boj; neozbrojený běžný kolonista, vůz a galeona neútočí. Oba účastníci vyčerpají pohyb a přeživší jej obnoví při příštím běžném tahu svého vlastníka. Mírový útok vyžaduje potvrzení i při skrytém rádci; starý návrh nesmí pronásledovat cíl ani změnit jinou hru. | R / N; [R-0028](requirements/done/R-0028.md), [evidence TC35/01–09](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13003). Cíleně prošlo 90 modelových/AI a 19 hráčských/kontrolních případů; úplná regrese/publikace zbývají. Celý katalog rolí včetně pokladu a ostříleného zvěda zatím není implementovaný. |
| UC-073 — Spočítat skutečnou bojovou sílu<br>COMBAT-004, COMBAT-005, COMBAT-006, COMBAT-007, COMBAT-009, COMBAT-010<br>**Hra** | Pro každou pozemní, domorodou a námořní roli z PDF 132 spočítat základ; postupně přidat terén, útok, opevnění, přepad a bombardování. | Základní útok má +50 %; opevnění +50 %, palisáda/fort/fortress +100/+150/+200 %. Platí celá terénní matice a výjimka proti domorodcům; jejich přepad a rebelský přepad proti královským mimo kolonii. Bombardování +50 % jen pro oprávněné jednotky/cíl. Síly veteránů 3 a 4,5 již obsahují +50 %, nesčítat podruhé. Výsledný výpočet používá i resolver, nejen dialog. | R / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); [R-0093/R-0094 a TC35](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15326) lokálně ověřují obyčejné vojáky/dragouny, současné legální terény, opevnění, shodný výpočet/losování a přežití se ztrátou vybavení. Veteráni, dělostřelectvo, námořní/domorodé výjimky a celé UC zůstávají otevřené. |
| UC-074 — Povýšit vojáka a poškodit dělo<br>COMBAT-008, COMBAT-011<br>**Hra** | Vyhrát/prohrát běžným vojákem, získat veterána také výukou/nákupem; prohrát plným dělem a bránit proti domorodému nájezdu. | Řízená výhra může dát veteránství, síla a uložený stav souhlasí. Dělo 7/5 se po porážce změní na poškozené 5/3. Obrana opevněné kolonie proti nájezdu má +75 % pro dělo; otevřený terén má rozhodnutý postih. | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); —  R-0095: TC62 lokálně ověřuje výrobu, přepravu a poškození děla; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15381). Bonus proti domorodému nájezdu a úplná publikace zůstávají otevřené. |
| UC-075 — Dobýt celou kolonii<br>COMBAT-012, COMBAT-013<br>**Hra** | Napadnout kolonii s armádou, pak jen s civilisty; obsadit i kolonii s osmi pracujícími poli a loděmi. | Vojenská obrana musí padnout, bez ní stále proběhne civilní obrana. Až úspěšný vstup změní kolonii i všechny obyvatele na vítěze, práce zůstanou platné. Žádný pracovník neustrne u starého vlastníka; porážka převzetí neprovede. Další tah a načtení zachovají konzistenci. | R / N; Cíleně ověřeno; plná regrese čeká na hranici dávky. [R-0096](requirements/done/R-0096.md), [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16334); TC76_01–TC76_10. |
| UC-076 — Vybojovat námořní střet a blokádu<br>COMBAT-014, COMBAT-015<br>**Hra** | Bojovat loděmi s nákladem, řízeně vyvolat potopení, poškození a ukořistění; proplouvat kolem hlídky a přístavní blokády. | Potopená loď a náklad mají přijatý osud, poškozená míří do nejbližší vhodné opravny včetně Evropy. Ukořistění respektuje kapacitu; oprava vede k návratu do služby. Hlídka může neodhalit, zpomalit či zastavit, nevytvoří trvalý neplatný stav. | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-077 — Bránit pobřeží pevností<br>COMBAT-016<br>**Hra** | Proplout kolem palisády, fortu a fortress, s dělostřelectvem i bez, potom mimo sousedství. | Sousední moře ostřelují jen oprávněné pevnosti; vyšší stupeň a děla zvyšují sílu. Palisáda nebo nesousední pole nepřebírá tento účinek. Zohlední se vztahy, výsledek a pokračování plavby podle přijatých pravidel (viz [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes)). | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |

## Politika a válka za nezávislost

Zdroj: strany 83–89 / PDF 89–95;
[vláda a revoluce](gap-analysis.md#government-taxation-and-independence).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-078 — Zvýšit podporu a změnit produktivitu<br>GOV-004, GOV-005, GOV-006<br>**Hra** | Vyrábět sovy, přidávat/přesouvat obyvatele; připravit 49/50/99/100 % místní podpory a Tory počty kolem prahu obtížnosti. | Místní a národní podpora se počítají správně a zobrazí se odděleně. Při 50 % produkce +1, při 100 % další +1. Tory postih −1 začne při dosažení 10 na Discoverer a 6 na Viceroy; mezilehlé úrovně, kombinace a zaokrouhlení ověřit podle přijatých pravidel, viz [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects)/[podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress). Přesná barva ukazatele při 50 % je prezentace [obnova a prezentace](gap-analysis.md#recovery-and-presentation); číselná hodnota musí být správná. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects), [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress); — |
| UC-079 — Získat otce zakladatele<br>GOV-007, SUPPORT-002<br>**Hra** | Po první kolonii vyrábět sovy, projít postupem výběru/příchodu otců všech pěti kategorií a otevřít Kongres. | Členství, aktuální postup a účinky přetrvají. Jednorázová odměna se nevydá znovu po načtení; cizí národ ji nedostane. Přesný výběr kandidátů a prahy jsou [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress); všech 25 účinků má samostatné UC-086–110. | R / N; [R-0104 / TC56](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15033) lokálně ověřil výběr, produkci, Jonesův příchod a Continue; ostatní účinky zůstávají samostatné. Pravidla [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress); — |
| UC-080 — Vyhlásit nezávislost a mobilizovat<br>GOV-008, GOV-009<br>**Hra** | S národní podporou 49/50 %, před rokem 1800, vyhlásit nezávislost; vyzkoušet i rok před 1700 a méně než tři kolonie. Připravit různé místní podpory. | Pod 50 % zamítnuto, od 50 % dovoleno; potvrzený čin je nevratný a neopakuje se. Veteráni se mobilizují podle místní podpory, pod 50 % žádní; přesné počty odpovídají přijatým pravidlům mobilizace. Hranici roku 1800 svázat s ukončením partie, ne obejít jiným UI. | R / N; cíleně ověřeno TC81/F73 a TC03, [R-0105 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16558); plná regrese dávky čeká |
| UC-081 — Pokračovat v hospodářství bez domovského přístavu<br>GOV-011, GOV-012, TRADE-009<br>**Hra** | Po vyhlášení zkusit Evropu, nábor, nákup i plavbu již rozjeté lodi; provozovat celnici a zahraniční obchod. | Domovský přístav a běžné evropské příkazy jsou uzavřené i v modelu. Celnice dál prodává za 50 % normálního příjmu, de Wittův obchod zůstává pod svými podmínkami. Stav lodi na Atlantiku, daňové pořadí a zaokrouhlení mají rozhodnutí; nelze obejít zákaz načtením. | R / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — [R-0085 / TC58](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100) implementuje výběr a export nad rezervu včetně polovičního čistého příjmu za revoluce; cílené modelové a hráčské ověření prošlo, úplné CI/publikace a propojení bojkotu z R-0102 zůstávají otevřené. |
| UC-082 — Čelit královské armádě<br>GOV-014, GOV-015, COMBAT-007, COMBAT-009, SUPPORT-002<br>**Hra** | Před revolucí sledovat růst REF, po ní nechat přepravit pěchotu, jízdu, děla a válečné lodě a zaútočit na kolonii i v krajině. | Kongres ukazuje skutečné síly včetně rezerv. Král používá přijaté složení/růst a legální přepravu; bombardování +50 % v útoku na kolonii, v terénu možnost rebelského přepadu. Zničené síly se svévolně neobnoví po načtení. | ? / N; pravidla [revoluce a intervence](gap-analysis.md#revolution-and-intervention), [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-083 — Získat zahraniční intervenci<br>GOV-016, GOV-017<br>**Hra** | Po deklaraci ukončit tah, zjistit cílové sovy, vyrobit těsně pod/na/nad cílem a přijmout spojeneckou flotilu. | Cíl je oznámen jednou následující tah. Dosažení přivede lodě man-o-war a vojsko pod hráčovu kontrolu do vlastního přístavu; bombardování +50 % proti Tory koloniím. Událost i stav se uloží, dodávka se neduplikuje; cíl, složení a případ bez přístavu odpovídají přijatým pravidlům intervence. | ? / N; pravidla [revoluce a intervence](gap-analysis.md#revolution-and-intervention), [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-084 — Změnit politiku okupované kolonie<br>GOV-010, GOV-013<br>**Hra** | Za revoluce bojovat o kolonii s 60% rebely, nechat ji obsadit králem, produkovat sovy a znovu dobýt. | Rebelské straně při útoku odpovídá +60 %, královské +40 %; nejde o trvalý bonus všude na mapě. Sovy pod korunou posilují Tory, po osvobození znovu správnou stranu. Stav populace a podpory se neztratí. | ? / N; pravidla [podpora, produkce a Kongres](gap-analysis.md#support-production-and-congress), [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-085 — Vyhodnotit vítězství a všechny porážky revoluce<br>GOV-019, GOV-020, GOV-021, GOV-022<br>**Hra** | Nezávisle připravit vlastnictví všech kolonií, posledního pobřežního města a 89/90/91 % obsazené populace; měnit zbytek REF v Evropě i Americe. | Výhra vyžaduje vlastní kontrolu všech kolonií a společný zbytek REF pod přijatou mezí „velmi málo“, ne nutně nulovou evropskou rezervu. Prohra nastane při všech králem držených koloniích, všech pobřežních nebo nejméně 90 % populace. Jmenovatel a souběh výsledků musí být rozhodnuté; konec nastane jednou. | ? / N; pravidla [revoluce a intervence](gap-analysis.md#revolution-and-intervention); — |

## Všech 25 otců zakladatelů

Zdroj: strany 90–94 / PDF 96–100;
[účinky otců](gap-analysis.md#founding-father-effects).
Pro **každý** řádek připravit stav bez otce, získat jej cestou UC-079,
porovnat správného i cizího vlastníka, uložit/načíst a zkontrolovat další tah.
Jednorázový účinek se nesmí opakovat. Trvalý účinek ověřit na existujících
i později získaných příslušných jednotkách/koloniích, pokud pravidlo neříká jinak.

| UC a pravidlo | Akce / změněná situace | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-086 — Hernan Cortes<br>FATHER-001<br>**Hra** | Dobýt běžné i hlavní domorodé sídlo. | Poklad vznikne vždy a je větší než bez otce při jinak stejných podmínkách; přesné zvýšení [účinky zakladatelů](gap-analysis.md#founder-details). | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-087 — Francis Drake<br>FATHER-002<br>**Hra** | Zaútočit a bránit se korzárem, kontrolně jinou lodí. | Korzáři mají +50 % bojové síly v obou rolích; jiná loď tento bonus nemá. | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-088 — John Paul Jones<br>FATHER-003<br>**Hra** | Přijmout otce a opakovaně načíst. | Hráč získá právě jednu bezplatnou fregatu se správnými parametry; pokladna neklesne. | R / N; [R-0104 / TC56](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15033) lokálně ověřil skutečnou fregatu, pokladnu a Continue; úplné CI a publikace čekají. |
| UC-089 — Paul Revere<br>FATHER-004<br>**Hra** | Napadnout kolonii s/bez stálé obrany a s/bez dostatku zbraní. | Nechráněná kolonie automaticky vyzbrojí pracovníka z vlastního skladu, pouze jsou-li zbraně. Spotřebuje správné vybavení; prohra stále umožní dobytí. Po výhře se vyzbrojený pracovník přesune do venkovní posádky; poslední obyvatel zůstane uvnitř se zbraněmi ([pravidlo](gap-analysis.md#founder-details), rozhodnutí 2026-10-17). | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes); — |
| UC-090 — George Washington<br>FATHER-005<br>**Hra** | Vyhrát/prohrát neveteránským vojákem i dragounem ze zločince/sluhy/svobodného/odborníka, zvlášť veteránem. | Každý způsobilý vítěz postoupí ve statusu; konkrétní cílové stupně jsou [účinky zakladatelů](gap-analysis.md#founder-details). Prohra ani již veterán tímto účinkem další stupeň nezíská. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-091 — Simon Bolivar<br>FATHER-006<br>**Hra** | Porovnat všechny kolonie s nízkou/vysokou podporou a později založenou kolonii. | Uplatní se zvýšení o 20 podle rozhodnutí procenta/procentní body a rozsahu, nikdy nad maximum. Přesný výklad a nové kolonie [účinky zakladatelů](gap-analysis.md#founder-details). | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-092 — Benjamin Franklin<br>FATHER-007<br>**Hra** | Vyvolat evropskou válku a jednat s každým rivalem. | Královská válka nevynutí koloniální vztah, vyjednávání je levnější a soupeři nabídnou mír za cenu; nejde o automatický bezplatný mír. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); — |
| UC-093 — Thomas Jefferson<br>FATHER-008<br>**Hra** | Zaměstnat obyčejného i odborného státníka s/bez tisku. | Státníci produkují o 50 % více sov; kombinace a zaokrouhlení odpovídají rozhodnutí. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-094 — Thomas Paine<br>FATHER-009<br>**Hra** | Po získání otce změnit daňovou sazbu. | Procentní bonus sov všech kolonií sleduje aktuální sazbu daně, ne sazbu při příchodu otce. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-095 — Pocahontas<br>FATHER-010<br>**Hra** | Získat při vysokém napětí a zopakovat stejnou provokaci. | Napětí se jednorázově uklidní na content; následný přírůstek místního alarmu je poloviční. Neodvozovat automaticky půlení každého přímého hněvu kmene. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); — |
| UC-096 — Adam Smith<br>FATHER-011<br>**Hra** | Vybrat každou ze šesti továren před/po příchodu. | Odemkne příslušné projekty, zachová předchůdce/populaci/zdroje a žádnou továrnu sám nepostaví. | R / N; [R-0084 / TC57](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068) lokálně ověřil podmínku členství, skutečný nábor, dokončení a Continue; úplné CI/publikace čekají. |
| UC-097 — Jakob Fugger<br>FATHER-012<br>**Hra** | Získat při více bojkotovaných druzích a později znovu protestovat. | Existující bojkoty/dluhy zmizí bez platby; pozdější nový bojkot může vzniknout. | ? / N; — |
| UC-098 — Peter Minuit<br>FATHER-013<br>**Hra** | Založit/pracovat na dříve placené domorodé půdě. | Platba za půdu není nutná, peníze zůstanou. Neznamená to obecnou imunitu proti domorodému hněvu z jiných příčin. | ? / N; — |
| UC-099 — Peter Stuyvesant<br>FATHER-014<br>**Hra** | Vybrat stavbu celnice před/po příchodu. | Odemkne celnici, ostatní podmínky a zaplacení stavby trvají; export má vlastní kontrolu UC-048. | R / N; [R-0084 / TC57](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068) lokálně ověřil podmínku členství, skutečný nábor, dokončení a Continue; úplné CI/publikace čekají. |
| UC-100 — Jan de Witt<br>FATHER-015<br>**Hra** | Otevřít zahraniční přehled a obchodovat s mírovou/válečnou kolonií. | Zpřístupní podrobnější srovnání i obchod jako dva samostatné účinky. Válečný stav obchod nadále zakazuje. | ? / N; pravidla [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); — |
| UC-101 — Jean de Brebeuf<br>FATHER-016<br>**Hra** | Použít starého i nového neodborného misionáře pro misi, denunciaci a podnícení války. | Všechny příslušné schopnosti mají odbornou účinnost; noví misionáři nezůstanou bez efektu. Parametry a kombinace [účinky zakladatelů](gap-analysis.md#founder-details)/[domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations). | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); [R-0163 / TC96](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11469): sdílený dotaz efektivní odbornosti je implementován, ověřeno v izolované dávce; mise, denunciace a podněcení jej teprve budou volat (R-0164–R-0166) |
| UC-102 — William Brewster<br>FATHER-017<br>**Hra** | Dosáhnout náboženské imigrace a opakovaně doplňovat kandidáty. | Hráč zvolí ze tří; budoucí imigrace nepřivádí zločince ani sluhy. Dříve přistálí lidé se tím nemažou. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-103 — Bartolome de Las Casas<br>FATHER-018<br>**Hra** | Získat otce s existujícími konvertity a potom získat nového konvertitu. | Právě existující se jednorázově stanou svobodnými kolonisty. Pozdější konvertita se tímto minulým účinkem automaticky nepřemění. | ? / N; — |
| UC-104 — William Penn<br>FATHER-019<br>**Hra** | Vyrábět pochodně v různě vybavených koloniích. | Celková produkce pochodní vzroste o 50 % ve všech koloniích; vyřešit kombinace a zaokrouhlení. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-105 — Juan de Sepulveda<br>FATHER-020<br>**Hra** | Opakovat příslušnou konverzní událost s kontrolovanou náhodou. | Pravděpodobnost příchodu konvertity se zvýší právě u oprávněného spouštěče; spouštěč a faktor odpovídají přijatým pravidlům konverze. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations); — |
| UC-106 — Francisco de Coronado<br>FATHER-021<br>**Hra** | Získat otce při skrytých existujících koloniích, potom založit další cizí kolonii. | Jednou odhalí tehdejší kolonie a jejich bezprostřední okolí; nezavede trvalé odhalování budoucích kolonií ani bez podkladu všech domorodých sídel. | ? / N; — |
| UC-107 — Henry Hudson<br>FATHER-022<br>**Hra** | Porovnat obyčejného/odborného těžaře hlíny a hrnčíře. | Výnos těžařů hlíny se zdvojnásobí; nejde o samostatné zdvojnásobení výroby amfor. Kombinace ostatních bonusů [účinky zakladatelů](gap-analysis.md#founder-details). | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-108 — Sieur de La Salle<br>FATHER-023<br>**Hra** | Založit kolonii a zvýšit populaci 2→3; prověřit starší kolonii a lepší opevnění. | Nová kolonie dostane při třech obyvatelích palisádu jednou; lepší obrana se nesníží. Palisádu získají podle přijatých pravidel i způsobilé kolonie existující před příchodem otce. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details); — |
| UC-109 — Ferdinand Magellan<br>FATHER-024<br>**Hra** | Pohybovat se každým typem lodi a plout do Evropy z obou okrajů mapy. | Všechny vlastní lodě získají +1 pohyb; západní cesta do Evropy je výrazně kratší podle přijatého výkladu. Dva různé účinky se ověří samostatně. | ? / N; pravidla [účinky zakladatelů](gap-analysis.md#founder-details), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-110 — Hernando de Soto<br>FATHER-025<br>**Hra** | Projít všemi typy jednotek střed a okraj mapy. | Dosah vidění je dvě pole; jednotka, která už viděla dvě, nedostane automaticky třetí. Odhalí se správná oblast bez překročení mapy. | ? / N; — |

## Konec hry, uložení a informace

Zdroj: strany 11–12, 16–22, 34–35, 41–42, 65, 68, 79–80, 85–89 /
PDF 17–18, 22–28, 40–41, 47–48, 71, 74, 85–86, 91–95;
[konec a skóre](gap-analysis.md#end-conditions-and-scoring),
[persistence a informace](gap-analysis.md#supporting-persistence-and-information).

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-111 — Ukončit nebo opustit partii<br>END-001, END-002, END-003, END-004<br>**Hra** | Vybrat Exit/Retire a obě volby jednou zrušit; překročit 1800 s/bez války, 1850 ve válce; ztratit poslední kolonii před/od 1600. | Exit nepočítá skóre, Retire ano, zrušení zachová partii. Bez revoluce rok 1800 uzavře skóre, další hraní jej nemění. Platí revoluční limit a ztráta poslední kolonie od 1600. Limit 1850 a pokračování po 1800 ověřit podle přijatých pravidel, viz [konec hry a skóre](gap-analysis.md#end-dates-and-scoring). Konec ani zápis výsledku se neopakuje. | ? / N; pravidla [konec hry a skóre](gap-analysis.md#end-dates-and-scoring); — |
| UC-112 — Spočítat skóre a zapsat Hall of Fame<br>SCORE-001, SCORE-002, SCORE-003, SCORE-004, SCORE-005, SCORE-006, SCORE-007, SCORE-008, SCORE-009<br>**Hra** | Ukončit známou pozici se všemi bodovanými složkami; nezávisle vyzkoušet pořadí nezávislosti, data kolem 1780 a obtížnosti. Odehrát více výsledků a restartovat aplikaci. | Populace: zločinec/sluha 1, svobodný 2, odborník 4; otec 5; každých celých 1 000 zlata 1; procento podpory 1; zničené sídlo −(obtížnost+1). Bonusy 100/50/25 %, sova po intervenci 1, časný bonus a obtížnost podle přijatých pravidel (viz [konec hry a skóre](gap-analysis.md#end-dates-and-scoring)). Konvertity, čtvrté místo a pořadí bonusů vyhodnotit podle stejných přijatých pravidel. Přehled ukáže rozpad, Hall of Fame se zobrazí i bez kvalifikace a uchová správné pořadí po restartu. | ? / N; pravidla [konec hry a skóre](gap-analysis.md#end-dates-and-scoring); — |
| UC-113 — Uložit a obnovit rozpracovanou partii<br>SUPPORT-001<br>**Hra** | Ručně uložit, odejít a pokračovat; zapnout/vypnout autosave a překročit tah i desetiletí. Opakovat během cesty, práce, učení, náboru, trasy a revoluce. | Obnoví se svět, aktuální hráč/fáze, zásoby, vztahy, události, jednorázové efekty a průběžný pokrok. Automatická obnova nabízí poslední tah a desetiletí, nikoli jen dvě libovolné generace. Počet ručních slotů, pořadí a rozvržení nabídky patří do prezentace [obnova a prezentace](gap-analysis.md#recovery-and-presentation) a neblokují ověření obnoveného stavu. Chyba čtení/zápisu nesmí potichu přepsat platnou pozici. | ? / N; dílčí R-0067 bezpečné odmítnutí načtení a R-0068 oddělené body obnovy, autosave nastavení a zachování hry při chybě zápisu: [průběžná evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14086). R-0072 navíc ověřuje pokračování obrácené plavby se zachováním nákladu: [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14247). Úplné scénáře učení, tras a revoluce zůstávají neověřené.  R-0298: [nabídka a uložené hry](save-load-navigation.md), TC191/F224 a [lokální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18479). R-0376 (kandidát, bez přejímky): body obnovy jen přes Načíst hru a filtr, bez samostatné položky menu; TC43/06. |
| UC-114 — Zjistit stav a dostupné příkazy<br>SUPPORT-002, SUPPORT-003, SUPPORT-004<br>**Hra** | Prohlédnout mapu, vybranou jednotku, vlastní kolonii včetně budov a jejich detailů, Evropu, poradce a nápovědu před/po změně stavu. | Datum, zlato, pohyb, vlastník, příkaz, terén, zásoby, výroba, stav budov a dostupné akce souhlasí s modelem. Prohlížení/přiblížení/přesun pohledu nemění svět. Nápověda odpovídá pravidlům. Cizí viditelná loď ukáže obsazené prostory bez odhalení přesného skrytého nákladu. Přehledy zpřístupní všechna pole níže a respektují znalost světa. Automatická okna po příjezdu, způsob hlášení, rozložení a přepínače jsou prezentace [obnova a prezentace](gap-analysis.md#recovery-and-presentation); funkční přístup k důležitým výsledkům a podkladům pro rozhodnutí je povinný. | ? / N; dílčí popis mapy po návratu z tlačítka ověřuje [TC21/08 a oprava R-0024](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12430), cílená regrese prošla. [R-0112 / TC21/09](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13201) cíleně ověřuje, že opožděná zpráva o tahu AI nezablokuje mapu aktuálního člověka; úplná lokální/CI regrese i deset opakování TC27/TC30 v každém prostředí prošly. Nejde o přijetí všech přehledů. [R-0267: společný stavový panel a typografie](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17711). [R-0268: hranice mřížky a společný font tlačítek](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17761). |

## Souvislé průchody běžnou hrou

Tyto UC prověřují propojení systémů a jsou součástí přejímky. Neopisují nová
pravidla: odkazují na již uvedená UC a relevantní průřezová pravidla.
Pro celý průchod určit výchozí seed, data mezikontrol a očekávané výsledky
před spuštěním. U dlouhé partie lze kombinovat uložené kontrolní body s jedním
nepřerušeným průchodem; pouhé přepnutí závěrečného příznaku není dohrání.

| UC a pravidla | Příprava a kroky | Očekávání a povinné varianty | Evidence I / V; TC |
| --- | --- | --- | --- |
| UC-115 — Expedice se uživí a začne obchodovat<br>SETUP-001, SETUP-002, SETUP-003, TURN-002, SUPPORT-001<br>**Hra** | Nový profil → Nová hra s určeným referenčním profilem → průzkum → vylodění → kolonie → práce/jídlo → výrobek → přeprava → prodej → nábor → návrat. | Kroky UC-003–058 jsou propojené v běžné hře bez kampaně a ručního doplňování surovin. Kontrolovat bilance, vlastnictví, čas a zprávy, uložit a pokračovat. Jedna úplná cesta pro každý národ; kromě vstupu přes Novou hru lze ostatní profily načíst z připravených počátečních pozic. Herní profily 4 × 5 a jejich účinky ověří UC-004 a související pravidla. Vstup přes všechny ovládací volby a mapové generátory se přejímá samostatně v UC-001/002. | ? / N; pravidla [obtížnost a národní výhody](gap-analysis.md#difficulty-and-national-effects), [kalendář a počáteční výpravy](gap-analysis.md#calendar-and-starting-expeditions), [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); plánované TC101 (napsáno 19. října 2026, dosud nespuštěno; [R-0217](requirements/done/R-0217.md)); plánované TC181 pro 20 dvojic ([R-0208](requirements/done/R-0208.md), napsáno 23. října 2026, dosud nespuštěno; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9582)) |
| UC-116 — Dvě kolonie vytvoří výrobní síť<br>ROUTE-003, PROD-002, BUILD-002, EDU-001, SUPPORT-001<br>**Hra** | Z prvního města zásobovat druhé vozem/lodí, vzdělat pracovníka, vylepšit výrobu a automatizovat obchod. Vyvolat nedostatek a obnovit dodávku. | UC-029–055 fungují společně: zdroje nevznikají zdarma, sklad/práce/budovy/škola se neobejdou; nedostatek pozdrží závislý děj a další dodávka jej obnoví. Ledger R-0218 (úplná lokální regrese včetně kontrolního bodu mezi úplnými cykly prošla, 2026-10-24): [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8223); hráčská cesta TC185. Dva okruhy před/po načtení dají dohledatelnou bilanci. | ? / N; pravidla [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); — |
| UC-117 — Diplomacie má důsledky v ekonomice a válce<br>NAT-008, DIP-003, DIP-006, COMBAT-013, SUPPORT-001<br>**Hra** | Navázat kontakt, koupit půdu, učit se a obchodovat; vyvolat konflikt, dobýt kolonii, vyjednat mír a obnovit povolený obchod. | UC-060–077 propojují vztahy s AI, zásobami a vlastnictvím. Ztracená kolonie nezůstane v původní trase/výběru jako vlastní; mír skutečně ovlivní chování. Načtení nezruší smlouvu ani nepřepíše vlastníky. | ? / N; pravidla [boj a námořní následky](gap-analysis.md#combat-and-naval-outcomes), [domorodé a evropské vztahy](gap-analysis.md#native-and-european-relations), [průzkum, práce a přeprava](gap-analysis.md#exploration-work-and-transport); R-0219 ledger, celá cesta `TC186` (kontakt, půda, učení, obchod, podněcování, válka, dobytí, mír a obnovený obchod; všechny čtyři scénáře i úplná lokální regrese prošly 24. října 2026): [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8087) |
| UC-118 — Získat nezávislost a konečné skóre<br>GOV-008, GOV-019, SCORE-009, SUPPORT-001<br>**Hra** | Běžnou partií dosáhnout podpory, vyhlásit nezávislost, přijmout intervenci, porazit REF a otevřít výsledky; pokračovat z uloženého mezibodu. | UC-078–114 tvoří dosažitelný řetězec bez úprav modelu testem za běhu. Evropa se uzavře, náhradní obchod funguje, intervence i vítězství nastanou jednou, konečný výsledek odpovídá odehrané historii. Krátké řízené scénáře zvlášť pokryjí všechny prohry a časové konce. | H / F; Lokálně ověřeno 24. října 2026: `TC187` — výroba podpory, deklarace, zavřená Evropa, celní dům, intervence, plná REF, obsazení a znovudobytí, nezávislý výpočet skóre a Hall of Fame. Referenční a obnovená větev téhož uloženého bodu mají shodný konečný stav; [R-0220](requirements/done/R-0220.md), [přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17621). |
| UC-119 — Zachovat pravidla při změně vzhledu<br>TURN-002, SUPPORT-001<br>**Regrese** | Po každé změně ovládání/grafiky provést stejné dotčené TC na stejných fixtures; při sdíleném ovládání celou funkční sadu. Zahrnout změny jazyka/nastavení během správy. | Stejné kroky mají stejné herní výsledky, zásoby a tahy. Bez zvuku jsou výsledky srozumitelné. Změna nastavení neporuší běžící hru ani načtení; selektory se opravují v page objects, aserce se neoslabují. Výtvarnou kvalitu hodnotit samostatně. | R / N; [Z01 regrese na c2e24ba4](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11507): 44/44 UI včetně TC08/TC09. Změny jazyka a všechny varianty Nastavení tím nejsou převzaty. [R-0246: dřevěná tlačítka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10942), 19. října 2026: úplných 375 UI/podpůrných kontrol a 2 349 modelových/integračních, bez selhání; TC83 navíc ověřuje nové stavy a původní vlastní styly. [R-0248: rámečky a pravítko](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10793): 19. října 2026 úplná regrese 2 348 modelových a 377 UI/podpůrných kontrol, bez chyb a přeskočení; CI i publikace dev-184-3894bdc354df ověřeny. |

Pro souvislé cesty slouží jako výchozí scénáře
[TC101 pro výpravu čtyř národů](../akropia-test/src/test/java/org/akropia/test/TC_101_F92_four_nation_expedition_loop_test.java)
(UC-115), [TC185 pro výrobní síť](../akropia-test/src/test/java/org/akropia/test/TC_185_F218_connected_production_network_test.java)
(UC-116), [TC186 pro diplomacii](../akropia-test/src/test/java/org/akropia/test/TC_186_F219_connected_diplomacy_journey_test.java)
(UC-117) a [TC187 pro nezávislost](../akropia-test/src/test/java/org/akropia/test/TC_187_F220_independence_journey_test.java)
(UC-118). Rozsah přejímky určují všechny výše uvedené varianty.

## Povinné matice a obsah přehledů

Jedno zaškrtnuté UC se vztahuje na všechny jeho varianty. Následující přehled
brání tomu, aby například jedna otestovaná loď zastoupila celý vozový park.
Číselná očekávání čerpat z uvedených referenčních matic a zaznamenaných
rozhodnutí, nikoli z hodnot načtených z testované aplikace.

| Matice | Požadovaný rozsah / vazba |
| --- | --- |
| Herní profily | 4 národy × 5 obtížností v referenčních pozicích: příslušnost, výprava, parametry a save/load, UC-003/004/115. Každý popsaný účinek obtížnosti také u příslušného pravidla, zejména UC-078/112. |
| Nastavení nové partie | Samostatná přejímka UC-001/002: 4 × 5 startů přes výběrové ovládání, náhodná, americká a upravená mapa. Není podmínkou přijetí Hry; základní spuštění běžné partie ověřuje UC-115. |
| Terén | Každý řádek a lesní/holá varianta, všechny produkční buňky, pohyb i obrana karty PDF 135; zvlášť řeky, zdroje a úpravy, UC-007–009/012/021/073. |
| Jednotky | Všechny bojové role, šest lodí, příslušné pohyby/prostory/síly/oprávnění z PDF 132; poškozené dělo a role během revoluce, UC-022/024/072–077/082–083. Ledger R-0211 (napsáno, neověřeno, 2026-10-23): [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9299); hráčská cesta zvěd→dragoun TC183; [audit 2026-11-02](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9513) přidává boj s civilistou v poli TC35/13–14 (napsáno, neověřeno). |
| Profese | Všech 22 dovedností z PDF 133: účinek, práce mimo specializaci, stupeň školy, domorodá výuka, dostupnost v Evropě; UC-038/050–055 a role průzkumníka/pionýra/misionáře/vojáka v jejich UC. |
| Budovy | Každý řádek PDF 134: kladiva, nástroje, populace, předchůdce, zakladatel, skutečný účinek; UC-031/042–050. Populace novin je 4 podle přijaté karty; [ekonomika, produkce a výuka](gap-analysis.md#economy-production-and-education) zachovává rozhodnutí R-0025. |
| Zakladatelé | Všech 25 účinků UC-086–110; před/po získání, vlastní/cizí hráč, uložení, jednorázovost a kombinace. |
| Výroba a obchod | Sedm řetězců, 0–3 výrobní pracovníci, nedostatek/přesná zásoba/přebytek; porod 199/200/201, hlad kolem nuly, kapacity 100/200/300; bid/ask, daň, částečné množství a zrušení. |
| Ukončení | Každá samostatná výhra/prohra, 1600/1780/1800/1850 a obě strany hranic; všechny složky skóre, pořadí a obtížnost podle rozhodnutí; UC-085/111–112. |

UC-114 navíc kontroluje tyto údaje, jejich soulad s modelem a oprávnění k zobrazení:

| Přehled | Povinné informace |
| --- | --- |
| Práce | Počty všech typů kolonistů a po výběru jejich umístění. |
| Náboženství | Produkce a nasbírané pochodně, postup k dalšímu přistěhovalci. |
| Kolonie | Populace, produkce/spotřeba a zásoby, rozpracovaná stavba, očekávaný přírůstek či nedostatek. |
| Ekonomika | Nakoupená/prodaná množství a výdaje/příjmy podle komodity a národa; neslévat nákup s prodejem. |
| Domorodci | Známé národy, jejich vztahy a dostupné informace o osadách; neodhalovat neobjevené údaje. |
| Zahraniční vztahy | Válka/mír a příslušné vztahy; s de Wittem navíc srovnání populace, kolonií a vojenské, námořní a obchodní síly. |
| Námořnictvo | Vlastní lodě, náklad, poloha a cíl cesty; u cizí lodě pouze dovolená informace o obsazenosti. |
| Kongres | Národní podpora, přítomní otcové, postup dalšího získání a skutečná REF včetně rezerv. |
| Zprávy a konec | Hlad/narození, chybějící vstupy a nástroje, dokončení projektu, připlutí, diplomacie a revoluční události; konečný výsledek a skóre. Přesné přepínače automatických oken řeší [obnova a prezentace](gap-analysis.md#recovery-and-presentation). |

Kongres (R-0203, zapsáno 23. října 2026, nespuštěno; mapuje UC-079 a UC-114): řádek „Kongres“ čte `model.CongressReport` pro přihlášeného hráče a ukazuje národní podporu zaokrouhlenou dolů, přítomné otce, postup ke zvolenému otci, sovy a skutečnou REF po rodinách. Ověření je vedené v [R-0203](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10004); zápis neprokazuje dokončení UC-079 ani UC-114.

Zprávy a konec (R-0204, zapsáno 23. října 2026, nespuštěno; mapuje řádek „Zprávy a konec“ v UC-114): rutinní přehled tahu je v nastavení ve výchozím stavu zapnutý; vypnutý přehled neotevře běžné zprávy, ale hlad a zánik či ztrátu kolonie ano. Zprávy o přistání v Evropě nabízejí „Otevřít Evropu“. Zavření ani Otevřít nic nestojí. Pokrytí rodin zpráv a chybějící producenti jsou v [evidenci R-0204](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9764). Druhý pokus přidává výchozí vypnuté automatické otevření Evropy po přistání (přehled se otevře první, Evropa až po zavření), oznámení o dokončeném projektu a scénáře TC_177–TC_179. Třetí pokus (zapsáno 23. října 2026, nespuštěno) přidává TC_180 (dokončený projekt a plný sklad: přesný text s kolonií, zbožím a množstvím, Otevřít kolonii bez změny, opakované otevření a Continue bez duplicity, odmítnutá ztracená kolonie), zprávu o narození v TC_08, TC_178 TC_04 (vypnutý přehled a automatická Evropa) a opravu anglických textů zahozeného zboží a narození. Mapování rodin zpráv na skutečné aserce je v evidenci. Částečné běhy `20261023T183941Z-8d99bf8d7fb0` a `20261023T185505Z-7183b0fc9896` nepokrývají úpravy třetího pokusu; zápis neprokazuje dokončení UC-114.

Kolonie (R-0200, zapsáno 23. října 2026, nespuštěno): mapování řádku „Kolonie“
pokrývají `ColonyAdvisorReportTest` (dvě nerovnocenné kolonie, plná a krátká
vstupní zásoba, hranice jídla 199/200 a hladomor, projekt čekající na kladiva
a nástroje a jeho dokončení, čistota čtení, shoda s `startTurn`, vlastník
a cizí národ; hladomor poslední osadníka a dokončení celnice se skutečným
tahem) a `TC_168_F200` (přehled, přiřazení práce, Uložit/Pokračovat,
otevření kolonie, další tah, hladomor s otazníky a přesnou zásobou a česká
verze). Úplné ověření je nutné před přijetím.

Domorodci (R-0201, zapsáno 23. října 2026, nespuštěno): mapování řádku „Domorodci“
pokrývají `NativeAdvisorReportTest` (neznámý národ a sídlo, kontakt bez sídla,
stav před a po výsledku informace náčelníka, cizí evropský hráč, změna postoje,
opakované čtení bez změny a načtení uložené hry) a `TC_169_F106` (EN průběh před
a po návštěvě náčelníka, tlačítko mapy s ověřeným vybraným políčkem, Uložit/Pokračovat
a zrušení; CS přehled se vejde do 900×750). Úplné ověření je nutné před přijetím.

Vnitřní prohlídka (R-0205, zapsáno 23. října 2026, nespuštěno): řádek „Námořnictvo“
pro cizí loď zůstává u dovolené informace o počtu obsazených prostorů; pokrývají ho
`ForeignOccupiedHoldsTest` (prázdné, částečné a plné prostory, zboží a passažér
jako jeden prostor, skrytý a jen prozkoumaný pole, změna vlastníka, cizí či zastaralá
identita a čistota čtení) a `TC_170_F205` (myš, Tab, zvýraznění dosahu v režimu
tahu proti modelu a jeho zrušení klávesou Escape, odstraněná vybraná jednotka,
česká verze). Cena vstupu, částečný a nulový pohyb a odmítnutí zůstávají v TC_87
a TC_38. Pokus 1 skončil chybou modelové sady, pokus 2 chybou dvou UI scénářů
(řádky o dosahu v panelu nešlo hráčem zobrazit a byly odstraněny); běh pokusu 3
ještě nebyl proveden.

Loďstvo (R-0202, zapsáno 23. října 2026, nespuštěno): řádek „Námořnictvo“ pro vlastní
lodě pokrývá `FleetReportTest` (šest rodin lodí, prázdné, částečné, plné, pasažéři
podle typu, rezervované prostory, mapa, přístav, Evropa, plavba, obrácená plavba,
čekání, oprava, viditelná cizí loď jen s počtem obsazených prostorů, skrytá loď,
změna vlastníka, čistota čtení a načtení, cizí model a null) a `FleetNavigatorTest`
(výměna hry se stejnými ID, zastavená hra, ztráta vlastníka, cizí loď mimo dohled,
opravy a moře bez cíle). UI pokrývají `TC_171_F202` (EN a CS, 900×750, nástup, Show
na políčko a do Evropy, klávesnice, Uložit/Pokračovat), `TC_172_F202` (odjezd),
`TC_173_F202` (obrácení a pokračování), `TC_174_F202` (oprava) a `TC_175_F202`
(cizí loď v dohledu). UI scénáře nebyly spuštěny. První pokus skončil chybou
kompilace, druhý modelovou sadou (2 selhání a 9 chyb ve `FleetReportTest` a
`FleetNavigatorTest`, chybný fixture, ne pravidlo); úplné ověření je nutné před
přijetím.
Úplné ověření je nutné před přijetím.

## Vazba na současné testy

Při založení katalogu nebyly přepsány ani přečíslovány testy. Existující
[TC18](../akropia-test/src/test/java/org/akropia/test/TC_18_F01_plow_field_test.java)
a [TC15](../akropia-test/src/test/java/org/akropia/test/TC_15_F05_plow_field_test.java)
jsou **část UC-019**: ověřují zahájení orby a pohyb/zobrazení, nikoli spotřebu
nástrojů, konec práce a všechny zákazy. Při implementaci manuálu je nutné
upravit i fixture a doplnit očekávání; ponechaný zelený test se starým pravidlem
nemůže potvrdit nové UC.

Podobně [CargoSlotTest](../akropia-game/src/test/java/org/akropia/model/CargoSlotTest.java)
pomáhá UC-023/024, ale sám neprovede přepravu přes obrazovky celé hry.
U ostatních UC se konkrétní TC doplní po přečtení jejich skutečných asercí.
Prázdná vazba není důkaz neexistence implementace, nýbrž dosud nepřiřazeného
úplného přejímacího důkazu.

Doplnění z 13. října 2026: [audit existujících cest volné hry](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11836)
přiřazuje TC21 k navigaci UC-114/115 a ukládání UC-113; TC22 k UC-018,
UC-024/025, UC-055, UC-023/036 a UC-042; TC23 k UC-027 a uložení plavby.
Jde o omezené fungující cesty a explicitní pozorování mezer. Nedostupná výbava,
odborník, vůz nebo stavební fronta neznamenají úspěšnou přejímku těchto UC;
stavy celých UC se tímto auditem neuzavírají. Původní cílová očekávání v tabulkách
zůstávají zachována, jednotlivé opravy vlastní R-0018 a R-0020–R-0025.

Navazující [implementace R-0012–R-0018](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11906)
rozšiřuje důkazy: TC24 pokrývá dvě konkrétní mapy, jméno hráče, francouzské
vlastnictví a návraty v UC-001/002/004/115; TC25 pokrývá kolonijní vybavení,
vrácení zásob a odezvu příkazů v UC-114/119. TC19/TC_13/TC_18 ověřují novou
volbu po změně množství. TC21/TC23 nyní vyžadují poslední uloženou pozici,
nikoli původně pozorovanou ztrátu pohybu. Úplná regrese této implementace prošla;
tyto omezené cesty neuzavírají celé UC ani matici národů a obtížností.

Ověřené cílené pokrytí [R-0206](requirements/done/R-0206.md) (19. října 2026): nápověda
[TC_100_F91](../akropia-test/src/test/java/org/akropia/test/TC_100_F91_colonizopedia_test.java)
má TC_01–TC_05 pro tlačítko a H, všechna témata v EN/CZ, hledání a prázdný výsledek,
rolování textu skóre, klávesový výběr, OK/Escape a stejný tah, zlato a pozice jednotek.
Zápis neuzavírá UC-114 a nenahrazuje hlavní regresi.
[R-0284](requirements/done/R-0284.md) doplňuje v TC_100 scénáře TC_08–TC_09 pro
přehled všech typů jednotek, obrázky, vlastnosti, hledání v EN/CZ, rolování
a návrat beze změny partie. Stav lokální přejímky vede
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18328).

TC01 ověřuje počet lodí při přepravě jednotek (UC-024/025) a TC06 při
nákupu a obchodování (UC-055/056). Kontroly zůstávají v
[pojmenovaných metodách page objektů](functional-tests.md#overovaci-metody).
U TC08 a TC09 ověřte i souběžné čtení a zápis nastavení. Samotné
načtení jediné pozice neprověří všechny varianty změn jazyka a nastavení.

<a id="kontrola-samotneho-katalogu-11-rijna-2026"></a>
### Kontrola samotného katalogu

[Kontrola katalogu](../scripts/docs/test_use_cases.py) ověřuje jedinečnost ID,
vazbu na pravidla, kategorie a počet UC potřebných k přijetí hry. Herní
scénáře spouští samostatná [funkční přejímka](functional-tests.md).

## Kdy můžeme pravidla považovat za dokončená

Přejímka vyžaduje současně následující podmínky:

1. **Všech 116 UC kategorie Hra má I=H a V=P** včetně všech herních variant
   a matic, s dohledatelnými testy a aktuálními výsledky. UC-001/002 mají
   samostatnou přejímku Nastavení; jejich otevřený stav se nezamlčí ani
   nebrání přijetí Hry. Nově nalezené pravidlo přidá UC nebo variantu;
   stabilní ID zůstávají a počet není neměnným cílem.
2. Každý herní požadavek katalogu je ověřen, včetně účinků národů a obtížností
   a uložených parametrů. Je určen referenční profil a žádná otevřená
   pravidlová Q nebrání posouzení výsledku. Všechny schválené interpretace
   a odchylky jsou výslovně zaznamenané. Nerozhodnutý vzhled či pořadí oken
   v [obnova a prezentace](gap-analysis.md#recovery-and-presentation) tuto podmínku neblokuje. Přesná shoda s nedokumentovanou vnitřní
   implementací původní hry se netvrdí.
3. Modelové kontroly ověří výpočty a meze, TC skutečné hráčské akce. Souvislé
   průchody UC-115–118 proběhnou v běžné nové hře, včetně uložení a obnovení.
4. Celá povinná funkční sada i relevantní modelové testy projdou bez skipů
   a bez známé otevřené regrese; UC-119 dokládá kontrolu této revize.
   Výsledky ověřte v automatickém reportu pro danou revizi. Dřívější úspěch
   nestačí k přijetí změněného chování.
5. Ověřená distribuce je skutečně publikovaná a lze na ní zopakovat přijaté
   hráčské cesty. Zelené sestavení dokumentace samo nestačí.

Potom můžeme označit **pravidla podle manuálu a přijatých rozhodnutí za
funkčně přijatá** a věnovat hlavní práci grafice a UX. Není to potvrzení
dokončení všech konfiguračních voleb originálu ani záruka absence budoucích
chyb. Stejné scénáře zůstanou regresní ochranou při výměně obrázků,
rozmístění či ovládání; výsledky testů Hry se kvůli vzhledu neupravují.

Mimo tuto přejímku jsou původní DOS instalace/hardware, shoda jednotlivých
kláves, ilustrací, rozložení oken a textu epitafu, historická příloha
PDF 101–131 a dokončení volitelné kampaně. Dostupnost herních informací,
příkazů a srozumitelného výsledku do přejímky naopak patří.

Doplnění R-0020 z 13. října 2026: TC27 ověřuje nákupy/prodeje výbavy v
UC-018, přesné citované ceny v návaznosti na UC-057 a identitu/nástroje při
návratové plavbě s uložením v UC-027/113. TC22/TC_01 už očekává nabídku
výbavy po obou druzích kliknutí, při zrušení stále původní stav. Jde o
[rozpracovanou implementaci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12007);
vyložení v kolonii a nové odbornosti se tímto dílčím během nepovažují za
ověřené. Úplná regrese tohoto řezu následně prošla lokálně i v publikované
CI commitu `b989413b` (737 herních a 90 funkčních/strukturálních testů).

Publikované R-0021 pokrývá UC-027 a UC-113: TC23 nyní vyžaduje samostatný
krok ven z pruhu a přesný návrat, nové TC28/F20 ověřuje západní plavbu,
rušení, čekání na obsazený cíl, Continue a odmítnutí mapy bez návratového
pole. Tyto cílené cesty prošly v Dockeru; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12076)
zachycuje i opravu zkráceného viditelného textu. Úplná lokální regrese
prošla: 767 herních a 92 funkčních/strukturálních testů bez chyb a vynechání.
Stejné počty prošly v CI a build `dev-49-88573a85ac03` byl publikován.

Lokálně ověřené R-0022 doplňuje UC-024/UC-025: TC01 zachovává nalodění a vylodění
obou osob pomocí dvou samostatných voleb. Šest cílených TC29/F21 prošlo:
výběr i jediného pasažéra, zrušení, Continue, nulový pohyb v místním přístavu,
plná/cizí loď a změněný cíl. Model znovu kontroluje oprávnění před změnou
místa. TC27/TC_07 navíc prošel skutečnou plavbou z východního okraje do
kolonie, vyložením vybaveného člověka mimo pracovníky a dalším Continue.
Cestu specialisty doplňuje níže ověřené R-0023. Úplná regrese R-0022 prošla 781 modelovými
a 98 funkčními/podpůrnými testy bez selhání, chyb a vynechání lokálně i v CI;
publikovaný build je `dev-51-b3ba0efcf67e`.

[R-0379](requirements/done/R-0379.md) (lokálně přijato 31. října 2026) mění výběr
vylodění na mapě v UC-025: jediný způsobilý pasažér vystoupí přímo, více
způsobilých vybírá hráč checkboxy. [R-0423](requirements/done/R-0423.md)
podle zadání z 2026-11-06 předvybírá všechny nabízené pasažéry.
Scénáře TC29/F21 jsou uvedeny
v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6023).
Aktuální stav a neuzavřené kontroly jsou v
[záznamu ověření přepravy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12135).

Publikované R-0023 doplňuje omezenou odbornickou část UC-055: TC30/F22
ověřuje cenu 2 200 zlata, zrušení, dvojí potvrzení téže nabídky, další samostatný
nákup, nedostatek peněz a Continue na molu. Tři scénáře prošly v cíleném
výběru 36 modelových a 13 funkčních/podpůrných testů; viz
[evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12295).
Následný TC30/TC_04 prošel skutečnou plavbou, vyloděním mimo pracovníky,
zařazením do kovárny a výrobou šesti nástrojů ze tří rud. Continue na molu,
na lodi, před zaměstnáním a v zaměstnání zachovává odbornost a identitu.
Rozšířených šest TC30 včetně ztráty oprávnění a českého klávesového nákupu
prošlo ve výběru 13 modelových a 14 funkčních/podpůrných testů. Viditelné
pojmenování pracovníka u kovárny včetně jeho odchodu prošlo v dalším
stejném výběru; samostatně prošlo i odmítnutí staré nabídky po nahrazení
hry. Úplná regrese lokálně i v CI prošla se 794 modelovými a 105
funkčními/kontrolními případy; build `dev-52-2a464170c54d` je publikovaný.
Výše uvedený poměr rudy a nástrojů je současná implementace; jeho opravu
vlastní samostatné [R-0009](requirements/canceled/R-0009.md). Tím není
přijat celý UC-055 s imigračním poolem a dalšími profesemi.

Rozpracované R-0074 rozšiřuje odbornickou část UC-055 na 19 evropských
profesí. Modelový běh 1464 testů prošel; TC30/11–12 přidávají kontrolu celého
seznamu v češtině i angličtině a klávesový nákup poslední položky.
Všech 12 TC30 scénářů prošlo v Dockeru; tři kontroly page objectů také prošly.
Podrobné ověření a nehotové neprodukční schopnosti sleduje
[evidence R-0074](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14393);
celý UC-055 zůstává nepřijatý. Integrační uzávěrka z 23. října 2026
přidává napsaný, dosud nespuštěný scénář TC165, který jezuitu koupeného v
Evropě přepraví a vyloží a jehož misi u aztéckého hlavního města potvrdí;
viz [evidence uzávěrky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14423).

R-0071 rozšiřuje UC-027/113 o jednorázově vylosované počasí a uloženou původní
délku plavby. Modelová sada (1386) a vybrané UI scénáře TC23/27/28/30
s kontraktem (26) prošly 2026-10-16; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14214)
odlišuje ověřené cesty od čekajícího úplného CI a účinku Magellana.

Rozpracované R-0075 doplňuje UC-054/055 o přesně tři uložené kandidáty a
samostatnou cenu placené cesty. TC46/F37 ověřuje zrušení, jedinou výměnu,
Continue, nedostatek peněz, zastaralou cenu, český klávesový nábor s přepravou
a nezávislost nákupu odborníka. Skutečné výsledky a otevřené návaznosti
vede [evidence R-0075](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14575).

### UC-054: národní přistěhovalectví R-0076

R-0076 doplňuje národní postup a příchody z uložených kandidátů. Pochodně
z právě dokončené výroby se projeví při následující evropské fázi národního
tahu; obrazovka Evropy ukazuje čekání a blokuje placenou cestu do vyřízení
příchodu. `TC_47_F38_immigration_test` ověřuje skutečnou výrobu, příchozího
na molu a Pokračovat před i po příchodu; stav provedení je vedený v
[R-0076](requirements/done/R-0076.md), nikoli potvrzen touto mapou scénáře.

### UC-055: opakované nákupy R-0077

`TC_48_F39_ship_purchase_prices_test` mapuje zrušení nabídky, dvě potvrzené
karavely za 1000 a 1100, nedostupnou třetí za 1200, Pokračovat a odmítnutí
změněné nabídky nebo nedostatku peněz po otevření. Růst cen skutečného
dělostřelectva zůstává integrační závislostí R-0095. Provedení a přejímku
vede [R-0077](requirements/done/R-0077.md); samotná mapa není důkazem průchodu.

### UC-041: chov koní R-0078

`TC_49_F40_horse_breeding_test` mapuje skutečné postavení stájí, obyčejný
a zdvojený přírůstek, zobrazený náhled skladu, kapacitní limit a přednost
narození kolonisty při efektivních 201 jednotkách jídla. Po uložení se
zásoby ani stavba neopakují. Modelové a hráčské výsledky jsou vedené v
[R-0078](requirements/done/R-0078.md); tato mapa sama nepotvrzuje průchod.

Mapování R-0213 (2026-10-24, zapsáno, neověřeno): UC-031 a UC-042–050 mají
řádkový ledger v [R-0213](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L8880).
Každý z 38 řádků PDF 134 má literální hammers/tools/populaci a předchůdce, bránu
populace a předchůdce, zakladatelskou bránu u šesti továren a celnice, jednorázové
účtování a hranice hammers/tools/populace (BCCM) a skutečný účinek u vlastníka.
Skladová kapacita nástrojů je existující pravidlo `ColonyWarehouse`, bez otevřené
otázky. Otevřené zůstávají účinky koleje a univerzity pouze v modelu a plný výsledek;
běh ještě nebyl proveden.

### UC-045: průmyslová výroba R-0079

`TC_50_F41_industrial_production_test` propojuje skutečné dokončení pily
se zdvojnásobením produkce stejného tesaře, společné zaokrouhlení nedostatku
pro dva pracovníky továrny a přidělení pracovníků železárně a zbrojnici.
Kontroluje zobrazené změny zásob, skutečný další tah a Pokračovat.
Modelová tabulka pokrývá všech 20 průmyslových stupňů. Přijetí továren
podle otce zůstává v R-0084; tyto scénáře neuzavírají celé UC-045.
Výsledky vede [evidence R-0079](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14744).

### UC-046: doky, rybolov a loděnice R-0080

`TC_51_F42_coastal_facilities_test` provádí skutečné dokončení doku,
suchého doku a loděnice, odmítá rybolov bez zařízení a zachovává rybáře
přes obě vylepšení. Galeonu a fregatu dokončuje až s loděnicí; zrušení
nabídky a Pokračovat chrání pracovníky, frontu a skutečné lodě.
Testy modelu doplňují vnitrozemské a uložené neplatné stavy.
Výsledky zaznamenává [R-0080](requirements/done/R-0080.md); tato mapa sama
nepotvrzuje průchod scénářů ani úplné přijetí UC.

### UC-047: tiskové bonusy R-0081

`TC_52_F43_printing_production_test` objedná a dokončí tiskárnu a noviny,
se stejnými dvěma státníky ověří náhled 7 → 10 → 14 sov a skutečné
přírůstky skladu. Druhý scénář přesune státníky do jiných profesí a ověří
základ bez obsluhy 1 → 1 → 2. Oba projdou Continue bez opakování produkce;
první kontroluje i zrušení objednávky a popisek příspěvku pracovníka.
Výsledky vede [evidence R-0081](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14876).
Obranná část UC-047 zůstává samostatným rozsahem.

### UC-047: minimum obyvatel opevněné kolonie R-0082

`TC_53_F44_fortified_population_test` táhne třetího obyvatele ven a
kontroluje odmítnutí, vysvětlení a nezměněný svět. Přidělení jiné vnitřní práce
zůstává povolené; čtvrtý obyvatel může odejít a nastoupit na loď. Druhý
scénář projde skutečným hladověním na dva obyvatele a zachováním palisády.
Oba ověřují Continue. Výsledky vede [R-0082](requirements/done/R-0082.md).

### UC-043: zachování kladiv R-0109

`TC_54_F45_shared_hammers_test` mění A→B→A, odstraní oba projekty,
zkontroluje zrušení výběru a poté dokončí pilu, sklad a vůz přes skutečné
tahy. Kontroluje přebytky, jen jedno dokončení za tah, prázdnou frontu
a Continue. TC32 zachovává kontrolu chybějících nástrojů a předchůdce
s kladivy ve společném skladu. Výsledky vede [R-0109](requirements/done/R-0109.md).

### UC-043: hlášení chybějících nástrojů R-0086

TC32/TC02 prochází hlášením do kolonie klávesnicí, uloží čekající projekt,
po Continue ověří další tah s novým hlášením aktuálního nedostatku a dodá
poslední nástroj. Samotné Continue ani opětovné zobrazení hlášení nic nepřidává.
TC08 kontroluje češtinu a myš; TC09/TC10 odmítnutí odkazu po ztrátě kolonie
či výměně hry. Model doplňuje opakování v dalších tazích, hranice dokončení a neplatná
uložená data. Přesné běhy a rozsah přejímky vede
[evidence R-0086](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16028).

### UC-044: zaplacení dokončení R-0083

`TC_55_F46_rush_construction_test` otevře cenu aktuální kovárny, zruší
nákup beze změny, poté zaplatí 76 zlatých a ověří hotovou stavbu,
zbytek fronty a Continue bez další platby. Druhý scénář ověří nedostatek
zlata, odmítnutí zastaralé nabídky po změně materiálů a novou cenu.
Model doplňuje nulovou cenu, přebytky, jednotky a neplatné předpoklady.
Výsledky vede [R-0083](requirements/done/R-0083.md).

### UC-076/UC-046: průběh oprav lodí R-0098

`TC_63_F54_ship_repair_test` začíná uloženou poškozenou lodí. Přes Evropu
čte stav opravy, zavře přehled bez změny, pokračuje po načtení a postupuje
skutečnými tahy vlastníka. Ověřuje jednu aktualizaci přepravy a dvě další
v Evropě nebo tři v suchém doku, zachovaný náklad a znovu dostupné vyložení
pasažéra po opravě. EN/CZ obraz se kontroluje samostatně. Námořní bojový
spouštěč a kořist zůstávají v R-0097; samotný test uložené opravy je
nenahrazuje. Výsledky: [evidence R-0098](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15424).

### UC-076: námořní boj R-0097

TC64 doplňuje skutečné potvrzení lodního útoku, zrušení, kořist při potopení,
poškození s přehledem oprav a pokračování uloženého výsledku. Ověřuje také
odmítnutí nákladu změněného během potvrzení. Stav běhu a jeho výsledky vede
[evidence R-0097](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15476).
Samostatná blokáda ani soukromnická diplomacie tím nejsou přijaty.

### UC-069/UC-072: korzárská výjimka R-0099

TC65 pokrývá povinnou informaci o zachování vztahů, zrušení a potvrzení útoku
korzára i útoku proti korzárovi, Continue a odmítnutí změněného vztahu.
TC35/TC64 nadále ověřují běžné vyhlášení války a námořní následky.
Výsledky běhů se evidují [samostatně](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15526).

### UC-074: vojenské povýšení R-0111

TC66 pokrývá zrušení a potvrzení útoku, běžné povýšení i jeho neúspěšný los,
Washingtonovo zaručené povýšení se zachovanou odborností, viditelný stav,
Continue a další bojové potvrzení s novou silou. Modelové hranice doplňují
postup trestance/sluhy, obranné vítězství a zachování hodnosti po odzbrojení.
Výsledky se vedou v [evidenci R-0111](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15570).

### UC-040 — R-0110 (2026-10-17)

Model sdílí náhradní základ 1/2/3, výstup běžného/odborného kazatele a Pennův
bonus mezi náhledem a skutečným tahem. Modelová přejímka a hráčské cesty TC_67_F58 prošly; úplné CI zatím čeká. Podrobné výsledky vede
[evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15657).

### Dávka Claude — cílené ověření 17. října 2026

1. UC-017: R-0118 doplňuje mez 20 nástrojů. Modelové mezní případy a TC25
   (včetně nových TC06–08: 19/20 nástrojů, zrušení, změněný sklad a Continue)
   prošly cíleným během. Úplná regrese čeká na hranici deseti požadavků;
   nejde zatím o úplné ověření celé dávky. Viz [počty a výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16102).
2. UC-024: R-0133 uzavírá zákaz lodí a vozů jako cestujících i při načítání.
   Modelové kontroly a TC29/TC31 prošly; TC31_07 nově ověřuje odmítnutí vozu
   v lodním prostoru a zachování stavu po Continue. Poklad a další části UC-024
   tím nejsou označeny za hotové. Úplná regrese dávky zůstává před námi.
3. UC-023/UC-036: R-0132 doplňuje modelový limit 100 kusů i pro prázdný
   prostor při nákupu a odmítá již neplatné potvrzení. TC05/TC06 ověřují
   přesuny, zrušení, změněný prostor, přesné zlato a Continue; cílené kontroly
   prošly po opravě dvou nových UI scénářů. Celá dávka ještě není ověřena.
4. UC-087: R-0179 ověřuje Drakeův bonus korzárů v útoku i obraně, bez
   přenosu mezi vlastníky nebo násobení po načtení. TC64_04 ukazuje rozklad
   síly a šanci, zrušení i Continue; společná cílená regrese boje prošla.
5. UC-108: R-0184 používá nový TC72/F64 pro La Salleho: zrušení výběru,
   získání při dvou obyvatelích a pozdější třetí obyvatel, již způsobilá kolonie,
   viditelná palisáda zdarma, blokovaný odchod při třech a Continue. Modelová
   sada pokrývá také změnu vlastníka a vyšší opevnění. Cíleně ověřeno po opravě
   indexu taženého pracovního místa; úplná regrese dávky čeká.
6. UC-052: R-0147 přidává TC68_05–08 pro zrušení odbornosti: potvrzení,
   zrušení/Escape, zachování práce, vybavení a vojenské hodnosti, odmítnutí
   neplatného učitele i změněného stavu a Continue. Cílené modelové i UI kontroly
   prošly; další učení používá stávající školu a praxi. Úplná regrese dávky čeká.
7. UC-019/UC-016: R-0119 má cíleně ověřené orání za 20 nástrojů,
   čtyři/dvě pozdější aktualizace, zrušení bez vrácení pohybu, důvody odmítnutí
   a Continue. TC15_06 ověřuje dva pionýry a jednu spotřebu; TC18_02–07
   neplatné vybavení, dokončení a uložení. Vyšší výnos začíná až následující
   aktualizací kolonie. Úplná regrese dávky čeká.
   Doplnění 1. listopadu 2026 (UC-019/UC-016/UC-113/UC-116): R-0391 přidává
   řádek zbývajících tahů orání v panelu vlastní jednotky a R-0393 jednu
   rutinní zprávu přehledu tahu o dokončeném poli. TC18_01/03/04/05 a nové
   TC18_08/09 spolu s `PlowFieldTest` jsou napsány, dosud nespuštěny; viz
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19632).
   Doplnění 13. listopadu 2026: TC18/01/02/06/07/09/10/11 pokrývají
   počet nástrojů (včetně nuly, češtiny a skrytí cizí výbavy), zakázání
   nedostupného orání, vysvětlení při najetí a skrytí příkazu u lodě.
   TC90/01 ověřuje stejnou cestu na řece; TC15 a TC114/01 zachovávají
   platné zahájení a související herní účinky. Výsledky jsou ve
   [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4794).

8. UC-020/UC-016: R-0120 má cíleně ověřené kácení: potvrzení 20 dřeva,
   zrušení/Escape, změněný stav, čtyři/dvě aktualizace, zrušení práce, spotřebu
   20 nástrojů a trvalý konec výnosu dřeva/hlíny. TC73/F65 ověřuje také
   přebytek skladu, jednu zprávu o ztrátě, Continue a neopakování v dalším tahu.
   Model pokrývá aktuálního příjemce, kapacitu a neplatná uložená data.
   Úplná regrese dávky zůstává před námi.
9. UC-025: R-0136 má cíleně ověřené automatické vystoupení při skutečném
   příjezdu do vlastní pobřežní kolonie. TC38 zachovává ruční vylodění na pobřeží
   a zrušení, doplňuje nulový pohyb, uvolněné prostory, zachovanou rudu a Continue.
   TC29 potvrzuje stávající ruční přesuny. Pouhé načtení loď nevykládá; model
   odmítá změněný cíl před přesunem. Úplná regrese dávky ještě čeká.
10. UC-068: R-0090 má cíleně ověřenou správu vlastní kolonie: dostupní
    civilní pracovníci zajistí nejprve jídlo, další legální práci se dřevem.
    TC34_08/09 ověřují deset tahů po založení, skutečné zásoby a Continue.
    Model chrání cizí obsazení a ukončení tahu při nedostatku; AI zásoby nevytváří.
    Nejde o úplnou ekonomickou ani vojenskou strategii. Regrese dávky ještě čeká.

### UC-006: současný dohled — 2026-10-17

1. R-0070 zachovává prozkoumaný terén, skrývá cizí jednotky mimo současný
   dohled a ukládá poslední pozorování kolonie. TC26_04–07 ověřují odchod,
   návrat, zastaralé údaje, Continue, dohled vlastní kolonie a skryté animace.
   [Cílená evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16261)
   uvádí 142 úspěšných kontrol; úplná regrese druhé dávky teprve následuje.

### UC-069: evropské spojenectví R-0089

1. Cíleně ověřeno 18. října 2026: nabídka a potvrzení, odmítnutí/odložení,
   Continue, ukončení a čekání, průchod bez přístupu k cizí kolonii, zákaz útoku
   spojence, vzájemná obrana a královská válka. Společné pozice zůstávají platné
   při ukončení a následném načtení. TC74 má 14 scénářů; související TC33/59/60
   prošly. Viz [evidence R-0089](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16279).
2. Plná regrese a publikace druhé dávky zatím čekají; evropské spojenectví
   neuzavírá domorodé ani další dosud nepokryté části UC-069.

### UC-078: místní a národní podpora R-0100

1. TC75 cíleně ověřuje přehled podpory, limit po odchodu obyvatele, skutečné
   připsání sov a přesun obyvatele mezi koloniemi s přesným národním součtem,
   včetně Continue. Model ověřuje i Bolivara a příslušnost po dobytí/okupaci.
   Viz [evidence R-0100](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16304).
2. Produkční bonusy a Tory postih vlastní R-0101. Celý UC-078 ani druhá dávka
   zatím nejsou uzavřené; česká hráčská cesta TC75 není ověřena.

### UC-078: politické výrobní bonusy R-0101

1. [Cílená evidence R-0101](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16370)
   doplňuje R-0100: TC77_01 ověřuje bonus, přírůstek obyvatel, omezené vstupy
   a Continue; TC77_02 Tory postih a jeho zánik pod prahem. Modelové kontroly
   pokrývají přesné prahy, snímek před hladomorem a pořadí procentních účinků.
2. Plná regrese a publikace druhé dávky zůstávají samostatně čekající.

### UC-006: explored-only grid — 2026-10-24

The rendering follow-up [R-0261](requirements/done/R-0261.md) adds
`TC_26_F18_fog_of_war_test.TC_09_explored_grid_stops_at_unknown_boundary`:
real grid toggle, explored land/water dashes, solid unknown squares, discovery,
continued exploration, resize and render scale 1×/2×. This changes presentation,
not sight rules. Actual targeted results and precommit status are recorded in
[the execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17628);
this entry does not claim remote regression or physical HiDPI verification.

Rozšíření UC-114/119 [R-0269](requirements/done/R-0269.md) přidává do Colonizopedie obrazové tabulky terénů a bonusů. TC_100/TC_06–TC_07 ověřují obsah, obrázky, EN/CZ hledání a zachování stavu hry; výsledky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17826).

### Sdílené kontextové nabídky — R-0271

Vzhled nabídek pro UC-017/018 (vybavení), UC-015/025 (hlídka a nalodění),
UC-038 (práce) a UC-066 (vysvěcení) používá společný styl. Zachované herní
scénáře a samostatná kontrola klávesových akcelerátorů jsou uvedené ve
[funkční evidenci R-0271](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17840).
Tato vizuální změna nemění stav úplné přejímky pravidel uvedených UC.

### UC-011/114/119: unit commands and global controls — 2026-10-25

1. [R-0270](requirements/done/R-0270.md) moves existing unit orders into the selected
   own unit's menu and keeps game-wide navigation in the toolbar. This changes
   discovery and input paths, not the rules or the status of whole UC categories.
2. TC11 retains Wait/Skip, preview cancellation, turn preparation and Save/Continue
   assertions; TC11_05 adds context-menu input/selection/inventory and TC11_06
   Czech text, supported window sizes and empty selection. TC02 exercises colony
   founding through the menu while the other naming tests retain keyboard B.
   Existing order scenarios keep their model assertions and use updated page
   objects. Actual counts, failures and acceptance belong to
   [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17896).

### UC-011/114/119: unit context on the map — 2026-10-25

Agreed follow-up on 2026-11-02: [R-0401](requirements/done/R-0401.md) requests selecting
a specific own unit by clicking its right-panel card, with subsequent commands
targeting that unit. This supersedes the read-only-card expectation below once
implemented; capture only, with no new implementation or verification claimed.

1. [R-0272](requirements/done/R-0272.md) supersedes the card-based input path from
   R-0270: right-click a unit in the map, including one inside a colony; left
   click still enters the colony. The side panel is informational only.
2. TC11_07 covers a ship in port, read-only cards, stacked-unit selection and
   left-click colony entry; TC11_08 covers preview cancellation, right dragging
   and empty squares; TC11_09 covers a ship at sea. Existing command assertions
   remain in their scenarios, with page objects using the map menu. Actual
   execution and acceptance belong to the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18009).
3. [R-0275](requirements/done/R-0275.md) adds Control-primary input to the same
   map context: `TC_11_F11_skip_to_next_unit_test` methods
   `TC_10_control_click_in_port_opens_orders_instead_of_the_colony` and
   `TC_11_control_click_cancels_preview_and_survives_modifier_release` cover
   the port/left-click distinction, sea preview cancellation, early Control
   release and empty-square rejection. State and movement assertions remain
   explicit. Results belong to the [Control-click evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18115).

### UC-114/115/119: toolbar 07B — 2026-10-25

[R-0273](requirements/done/R-0273.md) zachovává globální herní akce a navigaci kolonií. TC188 ověřuje trvalé EN/CZ názvy a ikony, nápovědu při najetí a klávesnicovém fokusu, zalomení v úzkém okně, prázdnou nabídku, zrušení i klávesnicové otevření kolonie a změnu sezónního akcentu přes skutečný konec tahu a Continue. TC38 ověřuje původní návrat Escape, TC81 deklaraci nezávislosti a TC164 rozdíl mezi odchodem a ukončením. Skutečné výsledky jsou v [evidenci R-0273](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18183); zápis sám neuzavírá celé UC.

[R-0278](requirements/done/R-0278.md) navazuje vodorovným uspořádáním názvů napravo od ikon a zřetelně ručními rámečky. TC188 navíc kontroluje skutečnou polohu ikony a textu a kompaktní výšku tlačítek; zachovává všechny původní herní kontroly. TC38/01, TC81/04 a TC164/01 ověřují dotčené cesty. Aktuální výsledky a snímky vede [evidence R-0278](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18252).

### Řidší kresba terénu — R-0277

UC-006 a UC-114/119 přebírají [R-0277](requirements/done/R-0277.md): barvy a řídké kresby krajiny, postupně se měnící voda a zachování herních atributů. `TC_80_F72/TC_04` ověřuje skutečné vykreslení, posun a Continue; `TC_100_F91/TC_06–TC_07` náhledy a hledání, `TC_91_F82` bonusy, produkci a mlhu. Výsledky uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18240).

### UC-114/115/119: titulek okna macOS — 2026-10-25

[R-0281](requirements/done/R-0281.md), zrušený uživatelem 2. listopadu 2026, navrhoval sjednotit barvu nativního titulku s herním pozadím. TC188/F221 ověřuje konfiguraci okna při přechodu mezi úvodním menu, nastavením, hrou a Continue. Vzhled a systémové ovládání vyžadují samostatnou kontrolu na macOS; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18305) zatím nepotvrzuje přejímku.

### UC-006/119: stationary unknown-map marks — 2026-10-25

[R-0282](requirements/done/R-0282.md) extends TC26 with `TC_10_unknown_question_marks_remain_fixed_until_explored`: fixed unknown-map decoration through panning, resize and Continue, removed by exploration and absent after leaving sight. Existing fog disclosure and grid scenarios remain mandatory; results are recorded in the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18356).
### UC-114/115/119: menu vždy v jednom řádku — 2026-10-25

[R-0283](requirements/done/R-0283.md) nahrazuje zalamování herního menu automatickým skrytím všech názvů při úzkém okně. TC188 zachovává původní herní kontroly a přidává změny šířky, EN/CZ, přístupné názvy a ovládání bez viditelných textů; TC81/04 pokrývá podmíněnou nezávislost. Aktuální stav přejímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18313).

### UC-006/031/047/077: kompaktní značky kolonií — 2026-10-25

1. [R-0280](requirements/done/R-0280.md) zobrazuje počet domků podle vnitřní populace (1–3 / 4–7 / 8+) a opevnění podle dokončené stavby. Mapová značka, národní vlajka, název bez rámečku a boční náhled používají stejný pozorovaný stav. Skryté změny se projeví až po obnovení dohledu.
2. TC189/F222 ověřuje 12 kombinací, vlajky, boční náhled, otevření kolonie, Escape a Continue. TC26 zachovává pozorování a mlhu války; `CurrentSightTest` doplňuje uloženou populaci a obranu. [Výběr a skutečné výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18345) pokrývají tuto vizuální část; neuzavírají zbývající herní pravidla celých UC.

### Sdílené obrázky jednotek — R-0285

[Vybraná sada 09](graphics.md#vybrane-jednotky-25-rijna-2026) mění společný vzhled typů a stavů, nikoli pravidla. TC_190/F223 kontroluje mapové obrázky, pohyb a Continue; TC_100/08–09 nápovědu, TC_25/TC_27 výbavu, TC_01 přepravu a TC_62 dělostřelectvo. [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18386) uvádí skutečné výsledky vybraných cest; nejde o nové přijetí celých UC.

### UC-114/115/119: ruční oddělovací linky — 2026-10-25

1. [R-0286](requirements/done/R-0286.md) sjednocuje tah oddělovačů hlavní obrazovky s obrysy tlačítek. TC21/F15, metoda `TC_10_main_screen_panels_remain_readable_when_resized`, ověřuje společný obrázek a měřítko, jedinou viditelnou hranu, EN/CZ rozměry, stavový text, kalendář a zlato. TC188/F221 zachovává ověření navigace, klávesnice, zrušení nabídky a Continue. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18397) neznamenají nové přijetí všech variant těchto UC.

### R-0287 — Original World landscape and connected lake

1. UC-001/002 (Nastavení) and UC-007/008 (Hra): [R-0287](requirements/done/R-0287.md) extends `TC_24_F15_free_play_setup_test.TC_12_original_world_river_landing_and_colony_survive_continue` with nearby forest/bonus checks, a normal ship voyage from ocean to freshwater lake and Save/Continue there. The existing hidden-mouth, river rendering, landing and founding assertions remain.
2. `OriginalWorldTest` checks regional coverage, legal features, connected river outlets, lake identity and saved landscape. `TC_80_F72_terrain_identity_test` retains the movement, fishing and terrain presentation boundaries. Actual results belong to the [functional record](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18407); this bounded change does not close whole use cases.

### UC-114/115/119: mapa přímo u linek — 2026-10-25

1. [R-0288](requirements/done/R-0288.md) doplňuje TC21/F15 `TC_10_main_screen_panels_remain_readable_when_resized` o kontrolu vykreslených hran mapy po změně velikosti a Continue v EN/CZ. Dosavadní očekávání kalendáře, zlata, čitelnosti a měřítka tahu zůstávají; TC188/F221 pokrývá související ovládání. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18418) rozlišuje skutečné výsledky od návrhu.

### UC-114/119: map outline weight — 2026-10-26

[R-0291](requirements/done/R-0291.md) applies the selected second proposal to thin forest, coast, colony and resource outlines. TC80/01 preserves terrain names, forest identity and Continue, and records a map screenshot for optical review. TC80/04, TC100/06–07, TC188/01 and TC190/01 cover shared previews, map navigation and existing unit identity. [Local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18428) passed; this does not close all of UC-114.

### UC-006/119: selected hand-drawn question mark — 2026-10-26

[R-0296](requirements/done/R-0296.md) replaces the font glyph with user-selected drawing A. TC26/10 retains its stable ID and complete exploration/Continue journey while checking the selected rendered curve. TC26 fog/privacy/grid and TC91 hidden-resource checks remain required; see [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18439).

## Opening menu controls — 2026-10-26

1. UC-119 (Regrese), with the existing UC-115 start-game journey: [R-0297](requirements/done/R-0297.md) applies the selected single-column opening menu. Existing TC83/01 checks the shared frame, height, icons, Czech/English labels, compact names and keyboard/mouse Settings navigation; TC188 covers the shared map toolbar and TC12 the new-game action. The historical TC83 method ID is retained. Acceptance is recorded in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18450).

## Shared screen frame — R-0307

1. UC-114/115/119: [R-0307](requirements/done/R-0307.md) covers the fixed toolbar,
   scrollable body and live status across in-game screens, Congress and help.
   TC192 verifies geometry and unchanged navigation state; existing colony,
   trade, Congress and help scenarios retain the behavioral checks. See
   [dated acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18581);
   this change does not claim completion of the whole use cases.

## UC-006/114/119: developer mode — 2026-10-27

1. [R-0311](requirements/done/R-0311.md) adds a persisted developer display preference,
   F3 and a DEV indicator. `TC_84_F75_framed_settings_test` TC_03–TC_06 cover
   Settings/shortcut synchronization, EN/CZ labels, held keys, stationary
   hover, unchanged game state and pending orders, unknown map corners,
   scrolling, leaving the map, modal text input, application restart and load.
   Existing TC_01–TC_02 retain Settings layout and control checks.
2. `DeveloperModeTest` covers the default, copy/equality, persistence and failed
   writes; `StatusBarMessageServiceTest` covers coordinate formatting and
   hidden information. [Acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18738)
   records actual results; written tests alone do not close these UCs.

### UC-006/114/119: global developer shortcut — 2026-10-27

1. [R-0312](requirements/done/R-0312.md) extends R-0311 to every game screen and
   application dialog, including focused text input, and removes both DEV
   status-bar indications. TC84/03–06 retain Settings, map, held-key, modal
   input and persistence checks; TC84/07 adds welcome, setup, saved-game
   browser, Europe, colony and repeated entry. Indicator checks now require
   absence while ordinary game information remains covered. Actual results
   belong to the [dated evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18853);
   this does not close these whole UCs.

### UC-114/119: tři kruhy na jezeře — 27. října 2026

1. [R-0314](requirements/done/R-0314.md) nasazuje vybranou K3 do existujícího
   vykreslování mapy a statických terénních náhledů. TC80/04 kontroluje pohyb,
   doznění, překrytí břehem, prioritu ryb a Continue; TC80/01–03 zachovávají
   názvy terénů, plavbu a rybolov. TC91/02 chrání neprozkoumanou mapu,
   TC100/06–07 českou a anglickou obrazovou nápovědu.
2. Stav místního přijetí a skutečné výsledky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19191).
   Tato dílčí vizuální změna neuzavírá celé UC-114 ani UC-119.

## Atlas statistik — R-0323, 2026-10-27

1. UC-114/119: [R-0323](requirements/done/R-0323.md) mění rozložení statistik,
   zachovává dvanáct reportů a jejich skutečná data. TC192/03–04 doplňují
   historii, výběr, klávesnici, EN/CZ, malé okno a návrat; TC192/01 zachovává
   osm negrafových reportů. Výsledek a přesný výběr uvádí
   [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7074); místní přejímka prošla.
   Tento krok neuzavírá celé UC-114/119.

## Nápověda v celé herní ploše — R-0324, 2026-10-27

1. UC-114/119: [R-0324](requirements/done/R-0324.md) převádí Help na hlavní obrazovku.
   TC100/01 ověřuje stejné okno, plnou plochu a změnu rozměrů; TC100/04 ověřuje
   opakované H, vyprázdnění hledání, fokus a nezměněnou partii. Celý TC100 zachovává
   EN/CZ, hledání, posouvání a obrázkové tabulky; TC192/02 kontroluje český herní rám.
2. Výsledky přejímky vede [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7001).
   Tato úprava sama neuzavírá celé UC-114/119.

## Odlehčení nápovědy — R-0325, 2026-10-27

1. UC-114/119: [R-0325](requirements/done/R-0325.md) upravuje umístění názvu, hledání,
   rámečků a svislého posuvníku. TC100/01, TC100/08 a TC192/02 doplňují kontroly
   rozložení a tažení; stávající scénáře zachovávají obsah a chování hry.
2. [Evidence přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6895)
   rozlišuje tento krok od původních návrhů a neuzavírá celé UC-114/119.

## Hlasitost hudby a efektů — R-0227, 2026-11-01

1. UC-119: [R-0227](requirements/done/R-0227.md) dělí hlasitost na hudbu a efekty.
   Nový TC84/09 ověřuje popisky a tichý konec v EN/CZ, nezávislé změny
   klávesnicí, Escape a znovuotevření, restart aplikace a nastavení ve hře.
   TC84/01–02, TC84/08 a TC192/02, 06–07 zachovávají vzhled, pořadí, posouvání a
   původní ovládání posuvníků; TC157/TC158 zachovávají zvuk vítězství.
2. Samotné napsání testů neověřuje změnu ani neuzavírá celé UC-119.

### UC-079/082/114: Congress shortcut — 2026-10-29

1. [R-0339](requirements/done/R-0339.md) adds K to the map navigation and both
   localized context descriptions. TC56/F47/01 covers English help, keyboard
   opening, Escape and unchanged world state; TC176/F203/03 covers Czech
   help, keyboard opening and the return button. Existing founder/support
   assertions remain. All eight targeted checks passed without failures, errors
   or skips; the model and smoke gates also passed. Results are in the
   [dated evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6509).

### UC-119: Europe action labels — 2026-10-29

1. [R-0347](requirements/done/R-0347.md) doplňuje název nákupu jednotek. TC192/05 a TC192/06 kontrolují celé EN/CZ názvy v širokém okně i při šířce 1000 px a po opětovném otevření. TC48/01 zachovává zrušení a skutečný nákup; výsledky jsou ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19489).

## Produkční symboly Z3, K3 a M3 — 2026-10-30

1. [R-0365](requirements/done/R-0365.md) mění pouze kresbu zvonů, křížů a kladiv. `TC_54_F45_shared_hammers_test` ověřuje všechny tři ikony ve skutečném plátně kolonie a zachovává původní průchod frontou a Continue; `TC_67_F58_religious_production_test` a `TC_77_F69_political_production_test` chrání dosavadní výrobu a její číselné zobrazení. Stav přejímky a výjimku pro smoke uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19526).

Průběžné ověření 2026-11-01 (UC-113/SUPPORT-001, navigace UC-114/115): R-0387/R-0388 ověřují ochranu skutečně neuloženého stavu, ruční dialog při odchodu, zrušení/selhání ukládání a pět automatických pozic na partii. TC191/06–08, TC42/03–05 a TC43/07 doplňují dosavadní scénáře; [výběr a výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19647). Finální společná přejímka dávky zbývá.


### R-0396 / R-0398 local acceptance (2026-11-02)

1. UC-013/016 and UC-113: persistent ship destinations and saved arrival notices map to `GoToOrderTest` and `TC_103_F94_persistent_go_to_test`; O/I/G navigation also uses TC188/191/192. This extends existing coverage without closing unrelated order cases.
2. UC-005/015/038: pre-turn idle-colonist review maps to the model warning tests in `GoToOrderTest` and `TC_199_F52_end_turn_warnings_test`. Model, targeted UI and final smoke passed; exact selections and limits are in the [shared evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19673).

## R-0414 — výběr města a zachování práce

1. UC-011–029, UC-032 a UC-114/119: [R-0414](requirements/done/R-0414.md) mění otevření vlastního města na dvojklik a zachovává zaměstnání při výběru i pokusu o ruční pohyb. Rybář se při výslovném zrušení práce vrací za pohybový bod.
2. Cílené scénáře: `TC_204_F236_map_selection_work_test` TC01–03, `TC_202_F234_local_fishing_test` TC01–03; související pracovní/rozkazové scénáře si zachovávají identifikátory. Stav přejímky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20134).


## R-0415 — přiřazení trasy u dopravce

1. UC-029/030 a UC-016: [R-0415](requirements/done/R-0415.md) přidává přístup z panelu dopravce a kontextu, společný dialog výběru trasy, automatickou nejbližší dosažitelnou vstupní zastávku a zákaz změny během přechodu Atlantiku. `TC_205_F237_carrier_route_change_test` pokrývá vůz/loď, panel/kontext, přerušené přiřazení, Escape, stejnou trasu, EN/CS, klávesnici a Continue. Dosavadní TC117/118/119/185 nadále ověřují náklad, pokračování a změny plánů.
2. Implementace má dokončenou lokální přejímku; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20153) rozlišuje modelovou přejímku, cílené UI, smoke a vizuální kontrolu. Tento záznam sám nepotvrzuje celou UC ani zveřejnění nové distribuce.

## Hlavička správy obchodní trasy — R-0422

1. UC-029/030: [R-0422](requirements/done/R-0422.md) sjednocuje hlavičku správy trasy. TC119/01 ověřuje anglické rozložení a nabídku, TC119/05 české ovládání a výběr klávesnicí, TC119/08 dlouhý název v menším okně, přepínání tras a návrat. Stávající TC117/118/119 zachovávají herní aserce. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5752) určují skutečně ověřený rozsah.

## Editor přepravní cesty R-0421 — 6. listopadu 2026

1. UC-029/030: tři záložky nahrazují souběžné sloupce; platí [dohodnutý kontrakt](gap-analysis.md#route-editor-2026-11-06) bez limitů čtyř stanic a šesti druhů. Pořadí ikon určuje vykládání i nakládání, jeden režim čekání platí pro celou trasu. Domovský přístav používá stejnou matici pro nákup a prodej.
2. TC116–119 a TC205 ověřují vytvoření, editaci, přiřazení, změny za jízdy a pokračování po uložení. TC206 přidává pět různých stanic a pořadí matice; TC207 nákup/prodej a čekání na peníze; TC208 plný sklad, uvolnění místa běžným ovládáním a následný odjezd. Modelové TradeRoute testy ověřují kapacitu, čekání, pořadí, validaci a neopakování převodů.
3. UC-116: TC185 zachovává ověření propojené výrobní sítě s novým ovládáním. Skutečné počty, výběry, snímky a stav místní přejímky jsou v [jediné funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20171).

## Jedna cesta obchodního spojení — R-0425

1. UC-029/030: [R-0425](requirements/done/R-0425.md) kreslí cestu tam a zpět mezi koloniemi jako jedno spojení za druh dopravy a dopravce jede po stejných polích. TC118/04 doplňuje ověření jediné pozemní čáry přes stejně levnou rovnou cestu bez dopravce, s přiřazeným vozem, po novém otevření plánovače a po Continue. Nový `TC_209_F240_trade_route_two_ports_test` ověřuje mezi dvěma přístavy jednu pozemní a jednu námořní čáru bez dopravce, opakované otevření, jedinou námořní čáru s galeonou a Continue. `TradeRoutePlanningTest` ověřuje shodu cesty tam a zpět pro vůz i loď, shodné cesty kolem ostrůvku včetně nového hledání po cestě, skutečnou jízdu vozu, stálost po Continue a samostatné spojení při levnější zpáteční cestě po jiných polích; `TradeRoutePlanningPainterTest` kreslené čáry. Skutečné výsledky přejímky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky); tento záznam sám nic neověřuje.

### R-0424 home-port arrival route (2026-11-06)

1. UC-013/016: TC_103 TC_09 covers sending a new expedition home through G after spending all movement, waiting until the next turn, departure and arrival. `StartingArrivalRouteTest` and `GoToOrderTest` cover remembered terrain, current-sight limits, all free-play map families and unchanged save loading. TC_101 and TC_122 preserve the surrounding new-game journeys. Detailed results and the current acceptance boundary are in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20205); this does not close unrelated UC variants.

### UC-029/030: Planner route double-click — 2026-11-08

1. [R-0426](requirements/done/R-0426.md) adds direct opening of the clicked route from the planner list. `TC_119_F110_trade_route_edit_test.TC_09_planner_double_click_opens_the_clicked_route_details` checks another/current row, displayed stops, Escape and Back. Existing TC119/07 retains the edit button and stop-repair journey. [Functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20223) records actual acceptance; no broader UC completion is implied.

### UC-029/030: Map route double-click correction — 2026-11-08

1. [R-0427](requirements/done/R-0427.md) supersedes the R-0426 list gesture. TC119/09 now covers double-clicking a map route, keeping the first click's choice at overlapping lines, single-click selection, empty map space, list-only selection and Escape/Back. Current acceptance is in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20233); R-0426 results remain historical.

## Nastavitelná rychlost WASD — 2026-11-08

1. [R-0431](requirements/done/R-0431.md) rozšiřuje ovládání UC-114 (Hra) a regresi UC-119: TC_84/02 ověřuje výchozí rychlost, meze, ovládání klávesnicí a myší, zachování po návratu a použití ve WASD. TC_84/01 a TC_192/07 zachovávají pořadí a čitelnost nastavení v obou jazycích a velikostech. Výsledky přejímky jsou v [reportech](functional-tests.md#kde-hledat-vysledky).

## UC-114/119: souhlas vrstev při scrollování — 2026-11-09

1. [R-0434](requirements/done/R-0434.md) opravuje společnou polohu terénu a mlhy během posunu. TC196/06 porovnává pohybující a stojící obraz při téže poloze kamery, ve čtyřech směrech WASD a rychlostech 2 a 9; zachovává herní stav. Výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20474).


## R-0438 — společná osa nastavení

1. UC-119 (Regrese), SUPPORT-001: [R-0438](requirements/done/R-0438.md) sjednocuje zarovnání popisků a ovládání v obou hostitelích Nastavení. `TC_84_F75_framed_settings_test` zachovává volby, ukládání, jazyky a klávesnici; TC84/08 ověřuje malé menu a TC84/15 malé herní okno, kliknutí na popisek a zalomení bez překryvů. Výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5683).


### UC-001 — import uložené hry do editoru (R-0440)

1. [R-0440](requirements/done/R-0440.md) rozšiřuje vývojářský editor o otevření současného archivu uložené hry jako samostatného scénáře; platí [kontrakt importu](save-load-navigation.md#import-ulozene-hry-do-editoru-map-r-0440).
2. `TC_210_F241_map_editor_lifecycle_test` /06 pokrývá obě vstupní cesty, svět 120 × 80, zachování celého stavu při exportu, úpravu a opětovné otevření scénáře, nezměněné zdrojové bajty a odmítnutí poškozeného archivu. Výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky).

## UC-031/033/114/119: pohyb pracovníka v kolonii — 2026-11-10

1. [R-0451](requirements/done/R-0451.md) doplňuje důvod odmítnutého přesunu bez dostatku pohybu: předběžný stavový text a po puštění modální okno OK/Esc. Práce a stav pracovníka se při odmítnutí nemění. TC39/10 ověřuje celou cestu; [výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5617) neuzavírají celé UC.


## UC-114/119: jedna zkratka a samostatné klávesy — 2026-11-10

1. `TC_84_F75_framed_settings_test` TC10–14 zachovávají kontrolu kolizí, ukládání, rušení, restartu a chyby zápisu. TC10 navíc ověřuje blikající zachytávání a nahrazení jediné kombinace; TC11 smazání, prázdné pole a opětovné přiřazení; TC12 pravé zarovnání názvů, oddělené klávesy s plusy, shodný font nadpisů a český/anglický malý layout. Jde o mapování scénářů; skutečnou přejímku vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20610).

### UC-029/030: mlha plánovače — 2026-11-10

1. Přepnutí mezi mapou a plánovačem zachovává otazníky na stejných souřadnicích; plánovač sjednocuje neobjevenou plochu a její okraje s tmavým pozadím. [Vzhled](graphics.md#mlha-v-planovaci-tras-10-listopadu-2026) a [přejímka TC116/05](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20626) rozlišují implementaci od ověřeného výsledku.

## Jednodušší ukládání — 10. listopadu 2026

1. UC-113/SUPPORT-001: `TC_191_F224_session_menu_test` zachovává validaci,
   ochranu neuložené hry a načítání; TC05 navíc ověřuje jednoduché ovládání,
   vybraný soubor a název, dvojklik, potvrzení nad stránkou a koš v řádku.
   `SavedGamesTest` ověřuje nepoužitý výchozí název a kolize včetně Unicode.
   Výsledky jsou ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20640).


## Přehledy kolonie — 12. listopadu 2026

1. UC-031/033/042 a nákladové UC-023/024/026 používají rozložení se dvěma řadami budov, jedním řádkem zboží a pěti přehledy. Vybraný detail se otevírá pod nimi; mění se prezentace, nikoli podmínky herních operací. [Pracovní postup](ux.md#pet-prehledu-kolonie-12-listopadu-2026) popisuje výběr, přesuny sekcí a školu.
2. Rozšíření TC195/06 a inline cesta TC68 doplňují existující kontroly. Přesné výsledky a zatím neověřená omezení vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20880); tato položka sama neoznačuje celé UC za přijaté.

## Podmíněné akce kolonie — 2026-11-13

1. Pro UC-026 již v detailu kolonie nejsou rychlá tlačítka Load/Unload. Ruční
   přesuny přetažením zůstávají; modelová pravidla rychlého výběru se nemění.
   TC_106/01–02 nyní ověřují odstranění tlačítek, ruční přesun, zachování
   cestujícího, zlata a uložení zásob; TC_106/03 zachovává test nepřenosných
   místních produktů. Starší doklady rychlého dialogu jsou historické.
2. TC_195/02–04 ověřují podmíněnou celnici, přechod mezi koloniemi, odstraněné
   akce a české/anglické popisky. TC_149/02 ověřuje zobrazení Pokladu před
   vyzvednutím a skrytí po něm (UC-024/065/086). Správa tras je nadále
   dostupná ve své konfiguraci i zkratkou C; TC_118 ověřuje přiřazení dopravce.
3. Pravidla ovládání vlastní [UX](ux.md#spodni-karty-kolonie-13-listopadu-2026);
   skutečné výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky).

### Navigation shortcuts — 2026-11-13

1. UC-013/016 destination selection adds double-click confirmation in TC103;
   TC195/06 checks Escape from both colony sections. TC203 and TC180 cover
   home-port and colony report navigation. Existing gameplay assertions remain.
   [Acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20984)
   distinguishes implementation from completed checks.

2. TC116/08 checks the map/planner toggle against the common header/footer
   content edge after resizing to wide and narrow windows. This verifies the
   requested maximum-width alignment in both modes.

## Vyšší rozsah rychlosti WASD — 2026-11-15

1. UC-114 (Hra) a UC-119: posuvník nyní pokrývá 10–36 pixelů za krok; podrobnosti vlastní [UX pravidlo](ux.md#rychlost-posunu-mapy-wasd-2026-11-08). TC_84/02 kontroluje nastavení, uložení a skutečný posun pro polohy 1, 2 a 9. TC_196/06 ověřuje shodu terénu a mlhy při posunu všemi čtyřmi směry na minimu, výchozí poloze a maximu. Výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21180).

## Průběžná správa obchodních tras — 16. listopadu 2026

1. UC-029/030/116: TC117 ověřuje okamžité změny nákladu a režimu, EN/CS, ikony, klávesnici a zachování při návratu/Continue; jednorázové odbavení nahrazuje běžná automatická obsluha. TC119 chrání změny zastávek, rozkazy již jedoucích dopravců, přepínání tras a návrat. TC206 pokrývá pořadí a opakované úpravy více stanic.
2. TC118, TC185, TC207 a TC208 nadále kontrolují přiřazení, propojenou produkci, domovský přístav a plný sklad bez dodatečného Save. [UX kontrakt](ux.md#trade-route-direct-editing) a [výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21269) rozlišují zadání od přejímky.

## Tabulka přepravců a přímé přidání zastávky — 17. listopadu 2026

1. UC-029/030: TC117 ověřuje tabulku, standardní obrázek, zboží a pasažéra v kontejnerech i úzké okno; TC119 otevření detailu cílové kolonie a potvrzené smazání trasy; TC206 okamžité přidání cíle na konec a další práci s pořadím. [UX kontrakt](ux.md#trade-route-direct-editing), [výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3269).

### Carrier destination and delete confirmation — 2026-11-17

1. UC-029/030: `TC_119_F110_trade_route_edit_test` covers ordered destination choices, individual redirection while travelling, removal of the selected final stop, Save/Continue, automatic cargo handling at the new destination, and EN/CS deletion confirmation including cancellation. Model boundaries are covered by `TradeRouteDestinationTest`; [acceptance results](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21284) distinguish local checks from full regression.

## UC-029/030 — výběr trasy dopravce, 17. listopadu 2026

1. TC205/01–05 ověřují společná tlačítka tras, náhled názvů kolonií,
   potvrzení a zrušení bez změny modelu; TC205/05 navíc přeplněný seznam,
   svislé posouvání a Escape přímo z volby. [Chování](ux.md#prirazeni-obchodni-trasy-dopravci-17-listopadu-2026)
   a [aktuální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3128).

## UC-079, UC-086–110 a UC-114: Poznání — 2026-11-17

Aktuální [pravidla poznání](knowledge.md) nahrazují hráčské pojmy Kongres a otcové
zakladatelé, zachovávají 25 účinků a stabilní UC/TC ID. TC56 pokrývá cenu,
nedostatek sov, zrušení volby, okamžitý nákup, přebytek, novou nabídku a Continue.
TC100 ověřuje řádkovou nápovědu s obrázky vlevo, popisem vpravo, hledáním památek
a odkazy. Dosavadní scénáře bonusů kontrolují zachované účinky při okamžitém
získání. Výsledky jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21300).

## UC-114/119: Citlivost scrollování — 2026-11-18

1. Nastavení nabízí společnou citlivost touchpadu/kolečka 25–200 %, výchozích 100 %, s okamžitým uložením a použitím pro obě osy mapy. [UX pravidlo](ux.md#citlivost-posunu-mapy-touchpadem-koleckem-2026-11-18).
2. `TC_84/16` ověřuje výchozí hodnotu, krajní polohy, návrat do nastavení a oba směry včetně setrvačných událostí; `TC_84/01,02,15` ověřují okolní nastavení a rozložení. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21395).


### UC-001 — ovládání editoru, 18. listopadu 2026

1. Posun mapy používá stejné nastavení jako hra; pravý panel umožňuje použití
   nástroje přímo na vybrané pole. [Pravidla ovládání](free-play-maps.md#ovladani-editoru-18-listopadu-2026)
   a [výsledky ověření TC210/TC211](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21405).

## UC-114: Název uložení a Enter — 2026-11-18

1. Výchozí název používá jméno hráče a lokalizované označení roku; Enter
   v poli názvu spouští běžné uložení s validací a potvrzením přepsání.
   Autoritativní chování popisuje [ukládání](save-load-navigation.md).
2. `TC_191_F224_session_menu_test` TC05 kontroluje návrh v přehledu,
   TC18 kolizi názvu, Enter, neplatný vstup a přepsání včetně zrušení;
   TC19 český návrh a uložení Enterem. Výsledky vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21462).

## UC-114: stručné stupnice nastavení — 2026-11-18

1. `TC_84/09` ověřuje Music/Effects s krajními popisky Silent/Loud a Ticho/Nahlas bez samostatné hodnoty, ovládání a uchování nastavení. `TC_84/16` ověřuje pouze Slow/Fast a Nízká/Vysoká u touchpadu/kolečka bez čísel a procent, rozsah, uložení a účinek v obou osách. [UX pravidla](ux.md#citlivost-posunu-mapy-touchpadem-koleckem-2026-11-18).

## Map unit end-turn review — 2026-11-19

1. UC-005/015/038: the shared [end-turn warning rule](ux.md#upozorneni-pred-koncem-tahu) now includes idle own map units outside colonies and ships. Colony navigation remains available; a unit row selects and centers that unit without ending the turn or changing orders.
2. `GoToOrderTest` covers forest placement, ships, colony deduplication, ownership/location filtering, movement boundaries, sentry, paused/blocked/active Go to, Europe voyage and read-only reload behavior. `TradeRouteAssignmentTest` covers assigned-carrier exclusion. `TC_199_F52_end_turn_warnings_test.TC_07` covers the forest unit, Back/Escape and map selection; `TC_08` covers ship/colonist rows, Continue and reload. TC_01–TC_06 retain the colony, worker/passenger and movement-limit journeys with other map units explicitly exhausted in their fixtures. [Acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21648).


## UC-032/114/119: přímé přetažení pracovníka — 2026-11-21

1. `TC_39_F31_shared_colony_fields_test` zachovává scénáře přímého přesunu mezi poli a odmítnutí bez pohybu; TC_11 přidává odmítnutí nad budovou i Outside colony, OK/Esc a úplné zachování světa. TC_12 ověřuje přímý přesun z pole do budovy bez rušení práce, jediné zaplacení pohybu a zachování města i zásob.
2. Modelové hranice a skutečné výsledky vlastní [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669). Nejde o novou hráčskou studii. TC53 pokrývá odchod pod tři, dočasné vyprázdnění, návrat, Save/Continue, rozpuštění posledního pracovníka a potvrzení zániku; modelové testy navíc odmítají zastaralý souhlas a chrání cizí města.
3. UC-047 a stavba: `TC_32_F24_construction_eligibility_test.TC_13` ověřuje pozastavené čelo fronty, odmítnutí placeného dokončení, pokračující přírůstek společných kladiv a automatické obnovení po návratu pracovníka. TC72 ověřuje odchod po získání bezplatné palisády; TC09 ponechání prázdného města po hladomoru až do potvrzení konce tahu.

## UC-068/080/081/082: regresní oprava — 2026-11-30

1. Při expanzi AI zůstává vyhledávání kolonií pro mapu bezpečné i během změny
   seznamu kolonií. TC147 zachovává cestu přes čtyřicet tahů; TC02/09/76
   pokrývají založení, odstranění a dobytí nad stejným modelovým úložištěm.
2. TC03/81/150/152/154 ověřují jediné oznámení nezávislosti a zachovávají
   následné kontroly herních důsledků. Skutečnou přejímku zaznamenává
   [regresní evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21903).


## Obchodní zastávky a výběr čáry — 2. prosince 2026

1. UC-029/030: `TC_116_F107_trade_route_creation_test` ověřuje obě města po vytvoření a Continue; `TC_119_F110_trade_route_edit_test.TC_09_planner_map_double_click_opens_the_clicked_route_details` ověřuje výběr přímo na čáře, odmítnutí kliknutí vedle čáry a otevření editoru dvojklikem. Modelové testy pokrývají běžné úpravy původní zastávky a shodu uloženého cyklu s mapovým náhledem; `TradeRoutePlanningPainterTest` hranice zásahu křivek. [Výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22025) jsou oddělené od popisu pokrytí.
<a id="colony-field-panel-2026-12-04"></a>

## UC-031/033/114/119: okolní pole a přítomné jednotky — 4. prosince 2026

1. Hráč v trvale otevřeném okolí vybere pole, prohlédne jeho aktuální výnos
   a rozliší pracovníka od ostatních přítomných jednotek. Výběr jednotky
   nemění pracovní zařazení. Hráč mění produkci jen u pracovníka prostřednictvím
   stávajících modelových operací; střed zachovává automatickou produkci.
2. `TC_195_F227_colony_layout_test` pokrývá rozložení, oba jazyky, klávesnici,
   odmítnutí zastaralé nabídky a výběr více přítomných jednotek. Sdílené pole
   nadále chrání TC39 a TC201/01, shodu výrobních nabídek TC40 a rybáře TC202.
   Přesný výběr a výsledky vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1154);
   chování vlastní [UX pravidla](ux.md#colony-field-panel-2026-12-04).

### Generated inland lakes — 2026-12-05

1. UC-001/002 and UC-007: `TC_122_F113_generated_world_test` checks that the
   generated world contains lakes with no ocean neighbours; existing seed,
   river and Save/Continue checks remain. `GeneratedWorldTest` checks water
   connectivity across fixed seeds, including diagonal connections, and
   `TerrainCoastColourTest` checks the lake colour against river water.
2. Results are recorded in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22091).

## UC-029/030/031/119: klávesové přepínání detailů — 5. prosince 2026

1. `TC_119_F110_trade_route_edit_test.TC_10_brackets_cycle_colony_and_route_details_without_losing_edits`
   pokrývá pořadí vlastních kolonií a obchodních cest, oba cyklické přechody,
   psaní závorek v dialogu přejmenování a zachování dokončených úprav trasy.
2. `TC_119_F110_trade_route_edit_test.TC_11_remapped_detail_keys_apply_to_both_screens`
   mění obě akce přes nastavení a ověřuje nové i původní klávesy na obou
   obrazovkách. `DetailNavigationTest` chrání prázdný a jednopoložkový seznam,
   zaniklý výběr, platformní výchozí hodnoty a kontexty konfliktů.
3. [Kontrakt ovládání](keyboard-shortcuts.md#detail-navigation),
   [skutečné výsledky přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L912).


## UC-114/115: dostupnost uložených her v menu — 6. prosince 2026

1. Prázdný profil skrývá Otevřít hru i Pokračovat; po uložení se dostupné
   akce vracejí, po odstranění souborů mizí bez mezer a neaktivují je zkratky.
   [Pravidla](save-load-navigation.md#menu-save-availability) platí pro úvodní stránku.
2. `TC_191_F224_session_menu_test` TC09/10/21 ověřují dostupnost, klávesnici
   a změnu katalogu; TC83/01 a TC21/13/14/17 kontrolují rozložení a navigaci.
   Skutečné výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22246).


## Založení obchodní trasy — 6. prosince 2026

1. UC-029: `TC_116_F107_trade_route_creation_test.TC_09_transport_change_clears_all_stations_but_keeps_the_name`
   ověřuje pořadí radio buttons → název → zastávky, filtrování prvního přístavu,
   vymazání celé trasy v obou směrech změny dopravy, zachování názvu a vytvoření
   dvouzastávkové trasy kolonie–Home port s dosažitelným mapovým náhledem.
2. Stávající TC116 zachovává validaci názvu, zrušení, uložení/Continue,
   češtinu a více než čtyři zastávky. TC117–119 a TC185/207–209 používají
   explicitní pořadí nového formuláře a zachovávají kontrolu nákladu,
   přiřazení a průjezdu. `TradeRoutePlanningTest` pokrývá neprozkoumaný výchozí
   příjezdový bod mimo dostupnou trasu. [Výsledky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L629)
   nerozšiřují tvrzení o plné regresi.

## UC-025/031/032/033/042/114/119 — rozložení kolonie, 14. prosince 2026

1. Detail kolonie používá [schválené osmisloupcové rozložení](ux.md#colony-eight-columns-2026-12-14).
   Přesuny pracovníků a nákladu, výuka, automatický prodej i stavební plán
   zachovávají pravidla a dosavadní vstupní cesty.
2. TC195 ověřuje prostorové uspořádání, obě jazykové verze, menší okno,
   školní a stavební dialogy a dostupnost vývozu u zásob.
   Výběr navazujících scénářů a skutečné výsledky vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L309).

## UC-031/032/114 — výběr jednotky vedle činnosti, 15. prosince 2026

1. [Okolí města](ux.md#colony-field-columns) zarovnává pole, vlastní jednotky
   a činnost se třemi sloupci správy města. Hráč pozná pracovníka v seznamu
   a vedle něj vidí rovnou volby produkce nebo vysvětlení nedostupnosti.
   Prohlížení jednotek, produkční pravidla, přetahování a klávesové ovládání
   zachovávají své dosavadní účinky.
2. TC195 ověřuje široké a úzké okno, delší jméno, posuv seznamu a produkce,
   výběr pracovníka i nepracující jednotky a obě jazykové verze.
   [Evidence přejímky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1).

## UC-025/031/032/033/042/114/119 — společné osy kolonie, 15. prosince 2026

1. Hráč si vedle názvu přečte stav kolonie. [Šest nadpisů](ux.md#colony-axes)
   odděluje budovy, zásoby, okolí, školu, překladiště a výstavbu.
   Dvě řady zboží, tři sloupce okolí a společná řada správy města
   se posouvají společně. Pravidla práce, přepravy a plánování se nemění.
2. TC195/10 ověřuje záhlaví, linky, sousední šířky okna, dvě řady zboží,
   posun k pravému okraji a odstranění přesahu po rozšíření. TC195/02 a
   TC195/09 zachovávají češtinu, dlouhá jména a ovládání jednotek.
   [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12).

## UC-014/016/018/026/028/032/033/114/119 — nabídky jednotek, 15. prosince 2026

1. Po otevření [nabídky jednotky](ux.md#unit-order-menus) hráč vidí jméno
   a profesi či typ nad jedinou linkou. Běžné příkazy a podnabídky mají
   společné zvýraznění bez rámečku. Zkratky si ponechávají obrys klávesy.
2. TC11/F11/05–06 a TC107/F98/01 pokrývají nabídku lodi, přepínání
   jednotek, neaktivní záhlaví, zkratky a zvýraznění příkazu. TC201/F233/04
   porovnává příkazy stejného pracovníka na mapě a poli kolonie.
   TC40/F32/04 ověřuje řádky produkce včetně označení současné práce.
3. TC22/F15/01 ověřuje stejné příkazy po levém i pravém kliknutí na molu.
   TC27/F19/01, 06 a 09 kontrolují záhlaví, první dvě volby klávesnicí
   a čitelnost v angličtině i češtině. TC194/F226/01 kontroluje záhlaví
   a příkazy lodi v obou směrech plavby při otevření klávesnicí i myší.
   TC44/F35/01 zachovává potvrzení obratu a zavření dialogu klávesou Escape.

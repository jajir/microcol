# Kolonie v měřítku herní mapy

**Návrhy a implementace z 25. října 2026; [R-0280](requirements/done/R-0280.md).** Uživatel vybral sestavu B — Do hloubky s mírným přesahem přes políčko. Návrhové kompozice nad původním screenshotem zůstávají níže; závěrečná část ukazuje samostatně označený snímek skutečné hry.

## Rozměr a společná pravidla

1. [Herní políčko](../akropia-game/src/main/java/org/akropia/gui/Tile.java) má **45 × 45 logických px**. Na dodaném screenshotu má 90 × 90 obrazových px. První desetice se celá vešla do tohoto rozměru. V navazujících zkouškách A–C zůstává políčko stejným bodem ukotvení, ale podle dalšího přání uživatele mohou domky a opevnění mírně přesáhnout. Aktuální návrh zkouší až 4 px do stran; tento číselný limit není zatím závazné herní pravidlo. Náhledy jsou exportované v měřítku 1×.
2. Návrhy používají jeden, dva nebo tři domky a čtyři nezávislé stavy obrany. Při prvních návrzích nebyly populační hranice dohodnuté; nynější dohodu uvádí [zadání pro hru](graphics.md#vybrana-podoba-kolonie-2026-10-25). Domky nemají okna, tašky, jednotlivé kameny ani dekorativní okolí. Základní tah původních i navazujících rodin má 1,35 px; kresba se rozšiřuje změnou rozložení a geometrie, nikoli zvětšením celé ikony včetně čáry.
3. Jméno zůstává bez rámečku. Nizozemská vlajka slouží jako společný příklad; Quebec má francouzskou. Národní vlajky nejsou samostatné varianty velikosti či obrany. Při implementaci je nutné sladit konkrétní národní motivy se společným značením hráčů.
4. Všechny návrhové kompozice používají původní screenshot jako nezměněný podklad. Překryté jsou původní značky a jejich výběrový obrys; místní podklad/řeka je pod novou značkou doplněn. **Haarlem je přidaný ukázkový bod**, aby bylo možné současně porovnat všechny obrany. Pravý informační panel zůstává původní.
5. První generované ilustrace byly po uživatelově připomínce vyřazeny: nabízely příliš mnoho detailů pro skutečné políčko. Následující podklady jsou jednoduché editovatelné SVG kresby. Nejde o zmenšení předchozích ilustračních listů.

## Další zkouška — jeden, dva a tři domky

1. Po schválení kompaktního směru vznikly tři sestavy: **A — Kompaktní shluk**, **B — Do hloubky** a **C — Vedle sebe**. Každý sloupec porovnává tentýž počet domků ve stejném místě mapy bez opevnění. Domky jsou o něco větší než v první sadě; tři siluety se mohou mírně rozprostřít do sousedních políček. Nejde o přidání populace do skutečné rozehrané hry.

![Tři sestavy kolonie s jedním, dvěma a třemi domky při skutečné velikosti políčka](graphics-assets/colony-2026-10-25/growth-comparison.png)

2. Sestava B ukazuje také všechny obrany při každém počtu domků. Zadní domek zůstává rozeznatelný střechou nad předními dvěma; opevnění nepřidává další obydlí. Název, vlajka a tloušťka čáry zůstávají čitelné a stejné.

![Sestava B: jeden až tři domky bez opevnění, s palisádou, fortem a fortress](graphics-assets/colony-2026-10-25/growth-fortifications.png)

| Sestava | Celý screenshot | Všechny velikosti a obrany |
| --- | --- | --- |
| A — Kompaktní shluk | [PNG](graphics-assets/colony-2026-10-25/growth-a-map.png) | [SVG](graphics-assets/colony-2026-10-25/growth-a-icons.svg) |
| B — Do hloubky | [PNG](graphics-assets/colony-2026-10-25/growth-b-map.png) | [SVG](graphics-assets/colony-2026-10-25/growth-b-icons.svg) |
| C — Vedle sebe | [PNG](graphics-assets/colony-2026-10-25/growth-c-map.png) | [SVG](graphics-assets/colony-2026-10-25/growth-c-icons.svg) |

3. Listy SVG mají rezervu kolem 45px ukotvení: buňky po 64 px slouží pouze pro dokumentační srovnání, nejde o změnu rozměru herního políčka ani hotový runtime atlas. Sloupce jsou bez opevnění / palisáda / fort / fortress, řádky jeden / dva / tři domky. Výtvarně doporučuji k dalšímu posouzení **B**, protože růst je vidět do šířky i do výšky a tři střechy netvoří dlouhou řadu.
4. Rozhodnutí dovoluje drobný přesah, ale nemění jméno bez rámečku, národní vlajku ani rozlišení všech obran. Při případné implementaci ověřit, že sousední jednotky, důležité značky a popisky nejsou zakryté. [Dokumentační evidence](publishing.md#colony-house-count-follow-up-2026-10-25) zachycuje skutečné kontroly těchto podkladů.

## Jaká opevnění hra má

1. Model definuje řetězec **palisáda → fort → fortress**. Zvlášť existuje stav bez opevnění. Ceny a minimální počet vnitřních obyvatel pro stavbu vlastní [ConstructionType](../akropia-game/src/main/java/org/akropia/model/ConstructionType.java); obranné účinky vlastní [CombatStrengths](../akropia-game/src/main/java/org/akropia/model/CombatStrengths.java). Následující hodnoty byly přečteny ze zdrojů 25. října 2026; nejde o nový běh herních testů.

| Stav | Kladiva / nástroje / obyvatelé pro stavbu | Obranný bonus opevnění | Značka v návrhu |
| --- | --- | --- | --- |
| Bez opevnění | — | 0 % | Pouze domky |
| Palisáda (`STOCKADE`) | 64 / 0 / 3 | +100 % | Krátká hnědá hrana a pět kůlů |
| Fort (`FORT`) | 120 / 100 / 4 | +150 % | Nízká šedá zeď se dvěma rovnými konci |
| Fortress (`FORTRESS`) | 320 / 200 / 8 | +200 % | Kompaktní obranný obrys s vystupujícími rohy |

2. Bonusy jsou složkou bojového výpočtu, nikoli zárukou výsledku každého boje. Pobřežní fort a fortress mohou za příslušných podmínek střílet na nepřátelské lodě na sousedním moři; palisáda nikoli. Pravidla včetně vlivu dělostřelectva vlastní [pobřežní palba](requirements/done/R-0177.md).
3. Opevnění může zůstat i po nuceném úbytku obyvatel. Velikost obrázku proto není synonymem obrany; viz [pravidlo obyvatel opevněné kolonie](requirements/done/R-0082.md).

## Přímo v původním screenshotu

1. Quebec: malá kolonie bez opevnění. Delft: střední kolonie s palisádou. Haarlem: střední kolonie s fortem. New Amsterdam: velká kolonie s fortress. Toto rozdělení pouze ukazuje značky a nedokládá skutečnou populaci nebo stavby v uživatelově hře.

![Varianta 01 vložená do původního screenshotu v herním měřítku](graphics-assets/colony-2026-10-25/01-map.png)

## Deset variant

1. Srovnání níže používá výřezy stejného screenshotu, ve stejném měřítku jako celá obrazovka výše. Zobrazení v úzkém prohlížeči může obrázek dále zmenšit; pro přesné 1× měřítko otevřít PNG v jeho přirozené velikosti.

![Deset kompaktních variant kolonie v původní herní mapě](graphics-assets/colony-2026-10-25/comparison.png)

| Varianta | Celá obrazovka | Editovatelných 12 značek |
| --- | --- | --- |
| 01 — Dvě šikmé střechy | [PNG](graphics-assets/colony-2026-10-25/01-map.png) | [SVG](graphics-assets/colony-2026-10-25/01-icons.svg) |
| 02 — Těsný shluk | [PNG](graphics-assets/colony-2026-10-25/02-map.png) | [SVG](graphics-assets/colony-2026-10-25/02-icons.svg) |
| 03 — Vyšší štít | [PNG](graphics-assets/colony-2026-10-25/03-map.png) | [SVG](graphics-assets/colony-2026-10-25/03-icons.svg) |
| 04 — Nízké domky | [PNG](graphics-assets/colony-2026-10-25/04-map.png) | [SVG](graphics-assets/colony-2026-10-25/04-icons.svg) |
| 05 — Dům v popředí | [PNG](graphics-assets/colony-2026-10-25/05-map.png) | [SVG](graphics-assets/colony-2026-10-25/05-icons.svg) |
| 06 — Střechy v řadě | [PNG](graphics-assets/colony-2026-10-25/06-map.png) | [SVG](graphics-assets/colony-2026-10-25/06-icons.svg) |
| 07 — Malý dvorek | [PNG](graphics-assets/colony-2026-10-25/07-map.png) | [SVG](graphics-assets/colony-2026-10-25/07-icons.svg) |
| 08 — Posunuté štíty | [PNG](graphics-assets/colony-2026-10-25/08-map.png) | [SVG](graphics-assets/colony-2026-10-25/08-icons.svg) |
| 09 — Pouhá silueta | [PNG](graphics-assets/colony-2026-10-25/09-map.png) | [SVG](graphics-assets/colony-2026-10-25/09-icons.svg) |
| 10 — Volná ruční kresba | [PNG](graphics-assets/colony-2026-10-25/10-map.png) | [SVG](graphics-assets/colony-2026-10-25/10-icons.svg) |

2. V každém listu značek mají sloupce pořadí bez opevnění / palisáda / fort / fortress; řádky malá / střední / velká. Rozměr listu je 180 × 135 px, tedy dvanáct buněk po 45 × 45 px. Názvy se při implementaci vykreslují zvlášť skutečným herním písmem, nejsou součástí atlasu.
3. Výtvarné doporučení k dalšímu posouzení: **01** pro přehlednost dvou oddělených střech, **04** pro nízkou siluetu nebo **06** pro čitelné rozšíření do řady. Varianty jsou záměrně drobné změny geometrie v omezeném prostoru, nikoli deset nových stylů mapy.

## Podklady a ověření

1. [Původní screenshot](graphics-assets/colony-2026-10-25/reference-game.png) je společný podklad; `NN-map.svg` a `comparison.svg` jej odkazují relativně. SVG kompozice jsou dokumentační podklady. Export lze zopakovat například `python3 scripts/graphics/with-fonts.py rsvg-convert -o docs/graphics-assets/colony-2026-10-25/01-map.png docs/graphics-assets/colony-2026-10-25/01-map.svg`.
2. Dokončená dokumentační kontrola se zaznamenává do [publikační evidence](publishing.md#colony-marker-proposals-2026-10-25). Tyto náhledy neověřují herní interakce ani publikaci nové distribuce. Skutečné vykreslení, vlajky, viditelnost a hráčské scénáře sleduje samostatná [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18345).

## Výběr pro hru — 2026-10-25

Pro implementaci byla vybrána **B — Do hloubky**, tedy motiv na tabulce `growth-fortifications.png`. Hranice počtu domků i chování opevnění jsou nyní dohodnuté v [autoritativním zadání](graphics.md#vybrana-podoba-kolonie-2026-10-25); dřívější porovnání výše zůstávají historií návrhů.

## Implementace v herní mapě — 2026-10-25

Následující snímek pochází ze spuštěné hry v Docker/Xvfb, scénář TC189/F222. Sloupce mají 1, 4 a 8 obyvatel; řádky A–D ukazují žádné opevnění, palisádu, fort a fortress. Krátká jména patří jen testovací mapě. Národní vlajky, počet domků, výběr a otevírání kolonií používají skutečný herní stav. [Výsledky kontrol](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18345).

![Varianta B ve skutečné herní mapě](graphics-assets/colony-2026-10-25/implemented-game.png)

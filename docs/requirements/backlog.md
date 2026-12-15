# Current requirement backlog

## Úvod do hry a postupná nápověda — 2026-11-24

1. Uživatel požaduje realizovat první tři výsledky níže; jako první vybral
   k přípravě **bod 2, R-0454**. První scéna byla schválena, implementována
   a lokálně přijata 25. listopadu 2026. Další obsah čeká na upřesnění. Čísla požadavků neurčují pořadí práce.
2. Bod 1: [R-0453 — stabilní rám úvodních obrazovek](R-0453.md), A01,
   status `new`: orientace v menu a návazných stránkách, hierarchie akcí
   a návaznost na společné herní lišty.
3. Bod 2: [R-0454 — ukázky skutečného hraní v menu](R-0454.md), A01,
   status `waiting for refinement`: první animovaná scéna průzkumu, založení
   kolonie a orání je hotová; zbývá upřesnit výrobní a obchodní scény.
4. Bod 3: [R-0455 — postupně rostoucí nápověda](R-0455.md), A03,
   status `new`: pomoc navazující na existující témata a herní kontext;
   upřesnit postupné představování a zapamatování témat.
5. Bod 4: [R-0456 — posouzení vedené výuky pomocí úkolů](R-0456.md), A03,
   status `new`: zvážit úpravu existující první mise a vhodnost vedené výuky.
   Její realizace není rozhodnutá a neblokuje první tři požadavky.

## Complete Settings contours — 2026-11-10

1. [R-0447](done/R-0447.md), status `done`, A03: preserve complete header/footer contours around Settings and Keyboard shortcuts while scrolling and resizing. Locally accepted: 5,117 model/JUnit, 18 targeted UI/contract and 21 smoke/support checks, all passing; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5632).

## Shared Java baseline — 2026-11-10

1. [R-0446](done/R-0446.md), status `done`, A03: use JDK 25 for local launch, compilation, Docker/CI and packaged runtimes; JavaFX stays at 17.0.20. Local acceptance passed: 5,117 model/JUnit, 3 targeted UI and 21 smoke/support checks plus macOS packaging; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5643).

## Samostatná obrazovka klávesových zkratek — 2026-11-10

1. [R-0439](done/R-0439.md), status `done`, A03 s vazbou A01: editor přes celou plochu hlavního okna, pevné horní akce Obnovit výchozí / Zrušit / Uložit a zpět a Escape podle rozpracovaného zadávání. Implementováno a lokálně ověřeno 2026-11-10; výsledky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20516).

## Společná osa nastavení — 2026-11-09

1. [R-0438](done/R-0438.md), status `done`, A03 s vazbami A01/A04: schválená varianta A, popisky vpravo zarovnané ke společné ose, ovládání za ní a dlouhé texty zalomené. Implementováno a lokálně ověřeno: 5 116 modelových, 18 cílených UI/kontraktových a 21 smoke testů bez chyb a přeskočení.



## Konfigurovatelné klávesové zkratky — 2026-11-08

1. [R-0433](done/R-0433.md), status `done`, A03 s vazbami A01/A04/A05: 67 akcí, tři platformní properties profily, uložené uživatelské odchylky a editor v Nastavení. Lokálně ověřeno: 5 091 modelových, 65 cílených UI a 21 smoke testů bez chyb a přeskočení.

## R-0422 — Horní lišta správy obchodní trasy

1. Uživatel 2026-11-06 vybral [R-0422](done/R-0422.md) k implementaci přes Claude Code: nadpis vlevo, vpravo společný výběr trasy a standardní Zpět. Implementováno a lokálně ověřeno 2026-11-06; ostatní části obrazovky nejsou součástí prvního kroku.

## Záložky přepravní cesty — 2026-11-06

1. [R-0421](done/R-0421.md), status `done`, A06 s vazbami A03/A05/A07/A04: editor se záložkami Stanice, Přeprava a Zboží; řazení měst, dopravci s ID/cílem/nákladem, matice `+`/`−` a společný režim čekání. Potvrzeny pevné pořadí nakládání i vykládání, doplňování částečných boxů, zachování ignorovaného nákladu, odjezd po čistém vyložení, domovský přístav s nákupem/prodejem a čekáním na peníze, zrušení obou početních limitů i absence jednorázového odjezdu. Otevřené otázky jsou uzavřené; uživatel vybral implementaci pomocí Claude Code. Implementace a místní přejímka dokončeny: 5 046 modelových, 37 cílených UI a 21 smoke testů bez chyb a přeskočení; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20171).

## Příjemce práce v pravém panelu — 2026-11-06

1. [R-0420](done/R-0420.md), status `done`, A03 s vazbami A07/A05: informace „Pracuje pro…“ přesunuta z mapy do popisu pracovníka v pravém panelu; aktualizace výběru a zrušení práce ověřené v EN/CS. Lokální přejímka dokončena.


## Minimapa bez rámečku zaměření — 2026-11-05

1. [R-0419](done/R-0419.md), status `done`, A03 s vazbou A05: odstraněný rušivý vnější rámeček při zaměření; navigace a značka výřezu zachované. Lokální přejímka dokončena.


## Jediná volba produktu na políčku — 2026-11-05

1. [R-0416](done/R-0416.md), status `done`, A07 s vazbou A03: odstranit duplicitní nabídky stejného produktu v detailu políčka, když se současné a nejlepší pole shodují. Zachovat výnosy, práci na vybraném místě a samostatnou nabídku nejlepšího pole. Implementováno a lokálně ověřeno 2026-11-05.

## Kompaktní hodnoty zboží v detailu kolonie — 2026-11-05

1. [R-0418](done/R-0418.md), status `done`, A03 s vazbami A07/A06: pod názvem společný řádek zásoby a změny; přírůstky zeleně se znaménkem `+`, úbytky červeně se znaménkem `-`, bez závorek a `/turn`. Nulová změna se skryje; pochodně a sovy ukazují pouze nenulovou změnu. Implementováno a lokálně ověřeno 2026-11-05.

## Minimapa nahoře a hláška ve stavovém řádku — 2026-11-05

1. [R-0417](done/R-0417.md), status `done`, A03 s vazbou A05: odstranit nadpis, posunout minimapu nahoru a po najetí zobrazit schválenou hlášku o starém Řecku a vynálezu monitoru. Implementováno a lokálně ověřeno 2026-11-05, se společným závěrečným smoke během.

## Přiřazení obchodní trasy u dopravce — 2026-11-05

1. [R-0415](done/R-0415.md), status `done`, A06 s vazbami A03/A05/A04: návrh zobrazení přiřazené trasy v panelu vozu/lodi a společného dialogu změny z panelu i kontextu. Rozhodnuto: automaticky nejbližší dosažitelná zastávka bez ruční volby; během přechodu Atlantiku změna zakázaná. Implementace a lokální přejímka dokončeny; výsledky vlastní funkční evidence.

## Dvojklik a zrušení práce — 2026-11-04

1. [R-0414](done/R-0414.md), status `done`, A03 s vazbami A05/A07/A06: dvojklik otevírá město, výběr zachovává práci a zrušení práce rybáře provádí placený návrat. Vybraná část [R-0410](R-0410.md); lokální model/UI/smoke přejímka dokončena 2026-11-04, viz [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20134).

## Odstranění rámečku světa — 2026-11-04

1. [R-0413](done/R-0413.md), status `done`, A03: odstraněn obrys skutečného světa v hlavní mapě a plánování tras. Na výslovnou žádost uživatele bez testů; [záznam změny](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20128).

## Přesah kamery hlavní mapy — 2026-11-04

1. [R-0412](done/R-0412.md), status `done`, A03 s vazbami A05/A06: poloviční přesah hlavního pohledu ve vzhledu neobjeveného území s vyznačenou hranicí světa. Minimapa zachovává rozsah světa a určuje střed kamery i při tažení mimo svůj panel. Rohy, resize, nehratelný okraj a lokální model/UI/smoke přejímka ověřeny 2026-11-04; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20117).

## Ikona herního Menu — 2026-11-04

1. [R-0411](done/R-0411.md), status `done`, A03 s návazností na A01: Menu používá schválený černý hamburger při zachování názvu, umístění a funkce tlačítka. SVG, opakovatelný export, runtime snímek a lokální model/UI/smoke přejímka ověřeny 2026-11-04; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20117).


## Ovládání hlavní mapy — 2026-11-04

1. [R-0410](R-0410.md), status `new`, A03 s konkrétními návaznostmi A05/A06/A07/A09: město a jednotky na stejném poli zůstávají dosažitelné, alternativní vstupy stejné akce mají stejné následky. [Inventura akcí, vstupů a srovnatelných her](../map-controls.md) je dokončený analytický podklad; konkrétní mapování gest a implementace čekají na společný výběr.


## Dokončeno R-0406–R-0409 — 2026-11-04

1. [R-0406](done/R-0406.md), [R-0407](done/R-0407.md), [R-0408](done/R-0408.md) a [R-0409](done/R-0409.md) mají status `done`: zprávy o doplutí, celostránková správa tras, přesné pohybové údaje a vysvětlení založení bez pohybu jsou implementované.
2. [Lokální přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19915): 5 011 model/JUnit, 46 cílených UI a 21 smoke/support testů; bez selhání, chyb či přeskočení. Nejde o potvrzení nové distribuce ani úplné regrese.

## Dokončeno R-0402, R-0403 a R-0405 — 2026-11-03

1. [R-0402](done/R-0402.md), [R-0403](done/R-0403.md) a [R-0405](done/R-0405.md) mají status `done`: řecké identity, vektorové vlajky a bannery, pracovníci na skutečných polích a místní rybolov jsou implementované. Popisek příjemce je po schválené vizuální úpravě jen u vybraného pracovníka; `w` zůstává u všech.
2. [Lokální přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19701) prošla: 4 998 model/JUnit, 126 cílených Docker UI a 21 smoke/support testů, vše bez selhání, chyb a přeskočení. Smoke trval 226 sekund. Záznamy přípravy níže jsou historické; publikace sestavení nebyla ověřována.


## Pracovníci kolonie na mapě světa — 2026-11-03

1. [R-0405](done/R-0405.md), status `waiting for refinement`, A07 s návaznostmi A03/A05/A04/A09/A08: viditelní venkovní pracovníci, běžné náklady pohybu bez zvláštního zákazu po návratu, explicitní přijímající město, výnos při Next turn a jídlo jen za práci. Odpovědi o vnitřní posádce, obraně a dobytí jsou zapracované do společných pravidel. Rybolov vyžaduje molo přijímající kolonie, má místní dosah a ovládá se přes kolonii otevřenou kliknutím na rybáře. Přesun rybáře stojí jeden bod; napadají jej jen lodě, poražený je zajat do nákladu nebo se bez kapacity utopí. Ztráta kolonie vyvolá nouzový přesun na nejbližší volnou pevninu mimo město s nulou bodů, jinak utopení; obě utopení oznámí zpráva. Mapový popisek „Pracuje pro Utrecht“ je schválený. Vlastní bojeschopná loď na stejném poli brání rybáře jako první. Pole využívané jinou kolonií je v náhledu města celé zakryté šedě, bez obsahu a možnosti dalšího přiřazení. Kapitola 4 již nemá otevřené otázky; status zůstává `waiting for refinement`, dokud nebude dokončena konkrétní implementační a přejímací příprava. Tato dokumentační aktualizace nespouští implementaci.

## Nenápadná zkratka Continue — 2026-11-03

1. [R-0404](done/R-0404.md), status `done`, A01 s návazností na A03/A04: samotné `c` na úvodní obrazovce provede dostupné Continue stejně jako kliknutí, bez zobrazení zkratky či nového oznámení. Implementováno a lokálně přijato 3. listopadu 2026.


## Vlajky 03 a bannery činností — 2026-11-03

1. [R-0403](done/R-0403.md), status `new`, A03 s návazností na A02 a R-0402: nahrazení velkých i malých vlajek čtyř mocností variantou 03; nad každou jednotkou vpravo nahoře svislý banner, bez instrukce prázdný, jinak s písmenem skutečné činnosti. Zachycení nezahajuje implementaci.


2. Schváleno 2026-11-03: výchozí rozměry 120 × 80 / 30 × 20 / 16 × 20 px k vizuálnímu ověření, doplnění `g/t/w` a zachování písmene při čekání, pozastavení a blokování úkolu podle [společného pravidla](../graphics.md#vybrane-vlajky-03). Otevřené otázky R-0403 uzavřeny; stav zůstává `new`, implementace nezahájena.

## Řecké městské státy a místní národy — 2026-11-02

1. [R-0402](done/R-0402.md), status `new`, oblast A03 s návaznostmi A02/A08/A06/A10: schváleny Athény, Korint, Milét a Fókaia, jejich příběhy a výchozí motivy vlajek i osm místních národů. Pro čtyři mocnosti je nyní vybraná varianta 03; nahrazení vlajek a bannery vlastní R-0403. Motivy a barevné směry místních národů, mapování identit a příběhové názvosloví jsou schválené; přesná paleta čeká na vizuální ověření. Zachycení nemění pravidla a nezahajuje implementaci.
2. Upřesnění 2026-11-03: vybrán směr B1, velká a malá kresba, stejně světlá celá zvířata a tmavší okrový Milét. [Pět návrhových sad](../graphics.md#vlajky-b1-a-ukazky-jednotek-3-listopadu-2026) přidává loď, sluhu a jezdce se svislou stavovou vlaječkou vpravo nahoře. Černé ručně nepravidelné pero přibližně 2 px a jednobarevné výplně jsou trvalým pravidlem v grafickém zadání a `AGENTS.md`. Implementace nezahájena.

3. Schváleno 2026-11-03: všechny odpovědi v R-0402 2.13–17 včetně převzetí dosavadních bonusů a tříd sídel. Výjimka: kalendář se nijak nemění, ani jeho zobrazení; antická atmosféra jej nepřepisuje. Kapitola 4 obsahuje None; status zůstává `new`, implementace nezahájena.

## Výběr jednotky z pravého panelu mapy — 2026-11-02
1. [R-0401](done/R-0401.md), status `done`, oblast A03 se závislostí A05: kliknutí na kartu vlastní jednotky ji vybere a následné příkazy ovládají právě ji. Nahrazuje omezení informačního panelu z R-0272; implementováno a lokálně přijato 3. listopadu 2026.

## Zásoby a změna za kolo v liště města — 2026-11-02
1. [R-0400](done/R-0400.md), status `done`, oblast A03: místní zásoba a samostatná změna za kolo, zelený přírůstek a červený úbytek. Pouze pochodně a sovy zobrazují jen místní příspěvek za kolo; kladiva ukazují i nahromaděný stav. Implementováno a lokálně přijato 3. listopadu 2026.


Canceled on 2026-11-02: [R-0281 — cream macOS title bar](done/R-0281.md). The user explicitly requested cancellation and placement in `done/`; this one-off location exception does not claim implementation or successful visual acceptance. Historical failures remain unchanged.


## R-0396 / R-0398 — current implementation checkpoint (2026-11-02)

1. Both requirements are selected for development directly in Codex. Their authoritative analyses are [R-0396](done/R-0396.md) and [R-0398](done/R-0398.md), both `done`. Local acceptance is complete; earlier capture entries below are historical.
2. R-0398 includes paused and genuinely blocked orders by the user's decision. Ordinary waiting for movement points is not idle work. The answer is incorporated into the requirement and [UX rule](../ux.md#upozorneni-pred-koncem-tahu); there is no unanswered decision on that point.
3. Final-source checks passed 4,967 model tests, 14 focused UI/support tests and 21 smoke/support tests. Integration and the checked source are tracked in the [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19673).


## Completed development batch — 2026-11-02

1. All **19 selected requirements** are implemented and locally accepted: [R-0378](done/R-0378.md), [R-0377](done/R-0377.md), [R-0376](done/R-0376.md), [R-0228](done/R-0228.md), [R-0227](done/R-0227.md), [R-0225](done/R-0225.md), [R-0221](done/R-0221.md), [R-0216](done/R-0216.md), [R-0211](done/R-0211.md), [R-0382](done/R-0382.md), [R-0383](done/R-0383.md), [R-0387](done/R-0387.md), [R-0388](done/R-0388.md), [R-0389](done/R-0389.md), [R-0391](done/R-0391.md), [R-0392](done/R-0392.md), [R-0393](done/R-0393.md), [R-0394](done/R-0394.md), [R-0395](done/R-0395.md). Their status is `done`.
2. The combined source based on `bbce5985` passed **4,959 model/JUnit tests**, both final integration UI selections (30 and 24 executions), and **21 smoke/support tests** within 420 seconds. Earlier targeted selections and repaired failures are recorded in the [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5912). The FRIGATE baseline exception is no longer needed on the combined source; historical failed runs remain failed. No new published distribution is claimed.
3. R-0396 and R-0398 remain outside this batch; R-0397 was completed separately. The dated entries below preserve the earlier capture, ordering and provisional states; they do not override this closure.


Implemented on 2026-11-02: [R-0397 — ships B5 and caravel K5](done/R-0397.md), A03. Selected vector artwork is integrated; the unchanged ink threshold, 4,955 model tests and six targeted UI/support checks passed. Smoke alone is waived by the user for this delivery.


## Mediterranean goods terminology — 2026-11-01

1. [R-0394](done/R-0394.md), status `ready for development`, unifies goods, related producers, identifiers, assets and texts across the project. Wool uses the sheep icon; torches and owls preserve the existing cross/bell effects. All production ratios, prices, yields and other rules remain unchanged. Preparation only, no implementation authorized.

## Plowing completion in turn report — 2026-11-01

1. [R-0393](done/R-0393.md), status `new`, captures one owner-visible event when plowing creates a field, identifying the unit and location and explaining that the unit can receive further orders. No open questions; implementation not authorized.


## Automatic trade-route events in the turn report — 2026-11-01

1. [R-0392](done/R-0392.md) captures per-event reporting of actual automatic route transactions and transfers. Status: `new`; scope clarified by the user to goods and money only, with no open questions. No implementation authorized.

## Plowing countdown in the unit panel — 2026-11-01

1. [R-0391](done/R-0391.md), status `ready for development`, prepares the user-selected text countdown for UX-20 under A03, using existing A05 work state and A04 turn/save continuity. Implementation is not started or authorized by this preparation request.

## Greek sanctuary harbor — 2026-11-01

1. [R-0390](done/R-0390.md), status `done`, implements the user's selected variant 7: temple, olive grove and low coastal houses. Primary area A06; A03 illustration and A05 preserved ship meanings. The refined scope preserves the palette, line weight, quay, arrows, labels and gameplay. Local acceptance passed under the explicit FRIGATE-only exception: 19 targeted UI checks and 21 smoke checks passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5959).

## Complete Akropia rename — 2026-11-01

1. [R-0389](done/R-0389.md), status `ready for development`, records the prepared source inventory and acceptance plan for the confirmed **Akropia / akropia** spelling and the complete rename of product text, Maven modules, Java identities, file paths, tooling, tests and documentation. Primary area A03; A01 startup/navigation and A04 storage/settings are cross-area dependencies.
2. Acceptance requires a case-insensitive audit of every tracked file's contents and path. Only necessary references to the unchanged GitHub repository and its existing services may retain the former name. The user will rename that repository separately. This capture does not start implementation or alter the existing development queue.

## Expanded development batch — 2026-11-01

The user added **R-0395** to implementation on 2026-11-01, prioritizing speed. It follows R-0392 in the trade-route block so their shared route/model/UI context can be reused, before the terminology and project renames. Its accepted behavior remains intact; technical refinement and named acceptance scenarios precede implementation. This supersedes the original capture-only authorization for R-0395. The existing consolidated final-check amendment covers this addition too.


1. The user explicitly added R-0387, R-0388, R-0389, R-0391, R-0392, R-0393 and R-0394 to implementation and authorized reordering for efficiency. This supersedes earlier statements that those captures did not authorize implementation. Claude remains the selected implementation executor; R-0221 is already running.
2. Remaining execution order: **R-0221 → (R-0391, R-0393) → (R-0382, R-0383, R-0387, R-0388) → (R-0392, R-0395) → R-0394 → R-0389 → R-0216 → R-0211**. Refine one selected requirement at a time, implement related requirements as cohesive blocks, preserve their separate acceptance criteria and stable IDs. Complete the broad project rename after other feature work to avoid repeated path/package conflicts. Final verification matrices follow the feature and terminology changes.
3. Explicit batch acceptance amendment: the user permits smoke and other tests to be deferred to the end. Use focused checks while implementing or repairing a block; consolidate complete model/JUnit, affected Docker/Xvfb UI selections and the single fixed smoke/support run on the final combined source. This defers verification, not coverage. Unverified intermediate integrations must be identified as provisional; do not mark requirements done or claim final acceptance before consolidated checks and review. Preserve failures and repair new regressions. The existing FRIGATE-only exception remains narrow; native macOS checks remain explicit manual-only. Documentation checks remain applicable when documentation changes.
4. Seventeen of the expanded **19 requirements** are implemented and provisionally integrated, pending final batch acceptance: R-0378, R-0377, R-0376, R-0228, R-0227, R-0225, R-0221, R-0391, R-0393, R-0382, R-0383, R-0387, R-0388, R-0392, R-0395, R-0394 and R-0389. **Two remain: R-0216 → R-0211.** Earlier completed R-0381 and R-0379 are outside this expanded batch. Older order/status entries below are dated history.

## Ordered development resumed — 2026-11-01

R-0378 implementation and requirement-specific verification are complete: 4,814 model/JUnit, 38 targeted Docker and 3 native macOS tests passed with zero failures/errors/skips. Status stays `ready for development` pending the explicitly deferred final batch smoke. R-0377 implementation and targeted verification are complete under the explicit baseline artwork exception; status remains `ready for development` pending final batch smoke. R-0376 implementation and targeted verification are also complete under the same exception; final batch smoke remains pending. R-0228 victory cue is implemented and its preview approved; targeted checks pass under the same exception, with final smoke deferred. R-0227 independent audio controls are implemented with passing targeted checks; final smoke is deferred. R-0225 export tooling is implemented and checked; final batch smoke remains pending. R-0221 is next. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5969).

1. The user resumed R-0378, then R-0377, R-0376, R-0228, R-0227, R-0225, R-0221, R-0216, R-0211, R-0382 and R-0383 in that order, using Claude for implementation and repairs.
2. Explicit task-specific acceptance amendment: run the fixed smoke/support selection once at the end of this batch, not after every requirement. Model/JUnit, targeted UI, required platform checks, review and documentation validation remain applicable. The final combined smoke result must be recorded separately; it is not yet a pass. The pause recorded below is historical.


## Ordered development paused — 2026-10-31

1. User stopped further work after host disk exhaustion and Docker failure. No automatic continuation is authorized until a new user instruction.
2. [R-0381](done/R-0381.md) and [R-0379](done/R-0379.md) are `done`, accepted locally and pushed in commits `7f8d27e7` and `57be46c1` respectively.
3. [R-0378](done/R-0378.md) remains `ready for development`: refinement and an implementation candidate exist, but acceptance and integration are incomplete. Changes are preserved in the isolated `claude-ordered-requirements/akropia` worktree. See [paused execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5998).
4. R-0377, R-0376, R-0228, R-0227, R-0225, R-0221, R-0216 and R-0211 were not started in this ordered development session; their existing requirement statuses remain unchanged. Earlier dated capture notes below are historical.


Status decisions on 2026-10-31: [R-0304](done/R-0304.md), [R-0313](done/R-0313.md), [R-0321](done/R-0321.md) are `done`;
[R-0209](canceled/R-0209.md), [R-0222](canceled/R-0222.md), [R-0223](canceled/R-0223.md), [R-0224](canceled/R-0224.md), [R-0226](canceled/R-0226.md), [R-0229](canceled/R-0229.md), [R-0230](canceled/R-0230.md), [R-0233](canceled/R-0233.md) are `canceled`, at the user’s explicit request.
These administrative closures do not add implementation or acceptance evidence.
Other requirement statuses are unchanged; older dated selections below remain history.
[Record and verification limits](../publishing.md#requirement-status-decisions-2026-10-31).


Implemented on 2026-10-31: [R-0380 — discoverable departure from Europe](done/R-0380.md), A03 with existing A06 voyage rules. Shared toolbar-style departure button, plain shared-size travel headings, hand-drawn routes and muted SVG harbor sources are complete under the user's explicit no-tests exception. Java/test compilation succeeded; no tests were executed and no gameplay, local acceptance or distribution result is claimed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6046).

Captured on 2026-10-31: [R-0378 — explain and confirm European goods purchases](done/R-0378.md),
primary area A03 with existing A06 trade limits. Status: `new`. Ordinary dragging
opens a purchase with the available maximum, its limiting reason, total price and
remaining gold; Command on macOS / Ctrl elsewhere buys the maximum immediately.
This request records the requirement only. Tests and validation build are explicitly
omitted for this documentation-only push; [evidence](../publishing.md#r-0378-europe-purchase-requirement-2026-10-31).

Completed on 2026-10-30: [R-0361 — implement light-overhead building artwork](done/R-0361.md), A03 with A07 identity dependencies. The user selected proposal 8 for all 41 forms and explicitly requested push without smoke tests for this task. All 41 SVG/PNG pairs are implemented; 4,795 model/JUnit and 18 targeted UI checks passed. Smoke was explicitly omitted for this task; no smoke/full-regression or publication success is claimed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6208).

Completed locally on 2026-10-30: [R-0360 — colony action labels and bottom-bar help](done/R-0360.md), A03 with existing A06/A07 actions. Both languages, wide/compact labels, bottom-bar explanations and cargo actions passed: 4,795 model/JUnit and 9 targeted UI/support tests, zero failures/errors/skips. Tooltips remain prohibited. Smoke was omitted under the user's explicit instruction for this task. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6220).

Completed locally on 2026-10-30: [R-0356 — minimap heading and coastline refinement](done/R-0356.md), A03 with A05 knowledge boundaries. The selected middle variant adds gently rounded corners and the shared-font heading, removes the dashed frame and visible footer, and preserves navigation and concealed terrain. Status: done; 4,795 model/JUnit, all 15 targeted UI/support checks and 21 fixed smoke/support tests passed with zero failures/errors/skips. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6230).

Completed locally on 2026-10-30: [R-0359 — visible colony stock changes and tobacco consumption](done/R-0359.md), A07 with A03/A04. Rendered signed values and colors, immediate worker-assignment refresh, scarce input and actual turn settlement passed: 4,791 model/JUnit and 11 targeted UI/support tests, zero failures/errors/skips. Smoke was omitted under the explicit user instruction for this task. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6254).

Completed on 2026-10-30: [R-0357 — five simpler building proposals matching the main map](done/R-0357.md), A03 with A07 identity dependencies. Five further complete sets, numbered 6–10, simplify outlines and color areas in response to feedback on R-0353. Design-only scope; runtime selection and SVG implementation remain separate. [Gallery](../graphics.md#budovy-pet-jednodussich-navrhu-podle-hlavni-mapy-30-rijna-2026).

Completed on 2026-10-30: [R-0353 — five complete building-tier proposals](done/R-0353.md), A03 with A07 identities. Five sets each cover all 41 existing forms (205 illustrations on ten sheets), preserving actual upgrade counts. Concept sheets, exact prompts, model mapping and the gallery were reviewed; documentation checks passed. This is design-only delivery, with no selected direction or runtime change. [Evidence](../publishing.md#r-0353-building-tier-proposals-2026-10-30).

Accepted locally on 2026-10-30: [R-0352 — vector building sources](done/R-0352.md), A03 with A07 identity dependency. All 41 building levels have genuine SVG sources and derived PNGs, with explicit source instructions and repeatable export. Model/JUnit **4,791**, targeted UI/support **16**, fixed smoke/support **21**, export tooling **3**; zero failures/errors/skips in final runs. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6309); remote publication remains unverified.

Accepted locally on 2026-10-30: [R-0351 — illustrated buildings help](done/R-0351.md), A03 with existing A07/A09 data. All 41 building levels have artwork, benefits, costs and prerequisites in English/Czech. Model/JUnit **4,790**, targeted help/support **14**, fixed smoke/support **21**, and documentation checks passed with zero failures/errors/skips. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6322); remote publication remains unverified.


Accepted locally on 2026-10-29: [R-0346 — centered European goods prices](done/R-0346.md), A03 with A06. Prices are centered under goods icons; the goods strip shares both game bars’ side insets and maximum content width. Model/JUnit **4,784**, combined targeted UI/support **14** and fixed smoke/support **21** passed with zero failures/errors/skips. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6404); remote publication remains unverified.


Accepted locally on 2026-10-29: [R-0345 — remove hover tooltips throughout the game](done/R-0345.md), A03. Model/JUnit **4,784**, targeted UI/support **61** and fixed smoke/support **21** passed with zero failures/errors/skips. The existing status line and accessible explanations remain. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6418); remote publication is unverified.


Accepted locally on 2026-10-29: [R-0344 — visible return-to-game labels](done/R-0344.md), A03, status `done`. English/Czech labels remain visible in compact headers; 4,783 model/JUnit, 22 targeted UI/support and 21 fixed smoke/support checks passed, zero failures/errors/skips. Remote publication is unverified. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6427).

Accepted locally on 2026-10-29: [R-0341 — shared game headings and Mappa Mundi](done/R-0341.md),
primary area A03. Shared 28-pixel headings, right-aligned original controls and localized map help are implemented,
including the authorized R-0342 width integration. Status: `done`. Model/JUnit **4,783**, targeted UI/support **52**
and fixed smoke/support **21** passed with zero failures, errors or skips.
[Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6449). Remote publication is not verified.

Accepted locally on 2026-10-29: [R-0337 — fixed top toolbar and shared bar styling](done/R-0337.md),
primary area A03. The 72-pixel header, independent footer and shared 16-pixel minimum side padding are covered
by the combined R-0341 acceptance above. Status: `done`. The earlier user-requested publication without tests
remains recorded in [historical evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6497).

Accepted locally on 2026-10-28: [R-0334 — isolated Codex UX playtesting](done/R-0334.md), A03. The independent experienced player completed 40 verified turns with screenshots and notes; tooling, model/JUnit, live desktop and fixed smoke gates passed. See [results and limits](../ux-playtesting.md).

Accepted locally on 2026-10-27: [R-0320 — ink river banks and narrow mouth](done/R-0320.md),
A03 with A05/A07 dependencies. The user-selected variant 1 replaces the island
from R-0315. All 4,776 model/JUnit tests, 13 targeted UI/support checks and
21 fixed smoke/support checks passed with zero failures/errors/skips;
[evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19252) retains
the repaired verification failures. Remote publication remains unverified.


Accepted locally on 2026-10-27: [R-0319 — river tile previews](done/R-0319.md),
A03 with A05 terrain/exploration and A07 overlay dependencies. The preview shares
river courses, coastal mouths and bridges with the map. Its earlier island
appearance is replaced by R-0320. Model/JUnit, targeted UI and fixed smoke passed;
[local evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7277)
retains failed attempts and screenshots. Remote publication remains unverified.


Accepted locally on 2026-10-27: [R-0318 — unexplored tile preview](done/R-0318.md),
A03 with A05 exploration and A10 founder-check dependencies. Map and panel share
fog drawing; a supporting Congress layout repair keeps candidates selectable.
Status: `done`; [local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7368) passed.

Superseded on 2026-10-27 by R-0320: [R-0315 — two-arm river mouth](canceled/R-0315.md).
The selected appearance applies to existing known coastal river endpoints,
including loaded games. Compilation and a static renderer preview are checked;
tests remain unrun at the user's request, so normal local acceptance is not claimed.

Completed locally on 2026-10-27: [R-0314 — K3 lake ripples](done/R-0314.md),
A03 with A05/A04 dependencies. The selected three expanding rings replace the
miniature-lake decoration. Model/JUnit, targeted Docker/Xvfb and fixed smoke
acceptance passed; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19191)
records results and preserved failed attempts. Publication remains unverified.

Implemented on 2026-10-27: [R-0313 — Original World river at (25, 13)](done/R-0313.md).
The user explicitly requested a push without test runs. Data and existing test
expectations are updated; normal local acceptance remains unverified. Closed as
`done` by the user’s decision on 2026-10-31.

Accepted locally on 2026-10-27: [R-0312 — global developer shortcut](done/R-0312.md).
F3 applies to every game screen and application dialog; the DEV status indicator
is removed. Model/JUnit, targeted UI and fixed smoke passed; see the
[local evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18853).

Accepted locally on 2026-10-27: [R-0311 — runtime developer mode
and map coordinates](done/R-0311.md), A03 with A01/A05 dependencies. Settings and F3
share one persisted preference; coordinates preserve map visibility rules.
Model/JUnit, targeted UI and fixed smoke passed; see the
[implementation evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18738).

Accepted locally on 2026-10-27: [R-0310 — initially focused free-play
galleon](done/R-0310.md), A04 with A01/A02 entry flow. Initial keyboard and mouse
movement now pass without reselection. The repair and integrated regression
tests passed all model, targeted UI and smoke checks; see the
[repair evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7478).

Closed by user acceptance on 2026-10-27: [R-0309 — Settings design alternatives](done/R-0309.md).
The three proposals are delivered. A later runtime change still needs a selected
design; this closure does not claim implementation of any alternative.

Completed locally on 2026-10-27:
[R-0308 — opening-menu buttons fit their contents](done/R-0308.md).
Content widths, EN/CZ labels and compact fallback passed local acceptance; see the
[evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7703).

Accepted locally on 2026-10-27: [R-0306 — stronger black question marks](done/R-0306.md).
Fresh model, targeted UI and smoke checks passed; see the
[closure evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7584).

Accepted locally on 2026-10-27: [R-0305 — black wave contours](done/R-0305.md).
Fresh model, targeted UI and smoke checks passed; see the
[closure evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7584).

Completed locally on 2026-10-26: [R-0299 — resolve current Dependabot library alerts](done/R-0299.md), A01 with A03/A04 consumers; patched Log4j and Gson, JDK 17 packaging checks and all 4,775 mandatory model/JUnit plus fixed smoke checks passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18468) distinguishes local acceptance from remote alert closure and publication.

Completed locally on 2026-10-26: [R-0295 — six-minute local acceptance gate](done/R-0295.md), A01; 45 tooling tests and 4,775 mandatory model/JUnit plus fixed smoke checks passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7872) records the configured limit and actual duration independently of publication.

Selected for implementation on 2026-10-26: [R-0294 — shared hand-drawn terrain boundaries](done/R-0294.md), A03 with A04/A05 dependencies; acceptance pending.

Completed locally on 2026-10-26: [R-0293 — breaking waves dissolve into a wide wash](done/R-0293.md), approved proposal 5; 32 targeted checks and 4,771 model/JUnit plus fixed smoke checks passed.


Completed locally on 2026-10-26: [R-0292 — serialize local Docker test runs](done/R-0292.md), shared OS lock and crash recovery.

Completed locally on 2026-10-26: [R-0291 — map outlines matching the toolbar](done/R-0291.md), second visual proposal.


## Verification cadence — 2026-10-24

1. [R-0258](done/R-0258.md) and the [current local acceptance policy](../publishing.md#local-acceptance-policy)
   supersede the full-local-regression completion instructions in earlier batch
   plans below: before every commit, all model/JUnit tests plus the fixed smoke
   gate must pass. Full regression runs asynchronously on every main push.
2. Only an explicit user request starts remote-regression investigation or
   repair; ordinary work neither waits for CI nor checks it at the next task.
   Preserve the historical batch results and any unmet behavior-specific
   acceptance criteria; a local smoke pass is not full-regression evidence.


Follow-up closure: [R-0256](done/R-0256.md) records the final three accepted answers; no recorded open questions remain through R-0219.

Decision reconciliation: [R-0255](done/R-0255.md); [remaining questions](open-points.md).

Completed 2026-10-20: [R-0252 — Additional Playpen Sans weights](done/R-0252.md).

Completed acceptance 2026-10-19: [R-0251 — Button spacing and type sizes](done/R-0251.md).

Completed typography work: [R-0250 — Playpen Sans throughout the game](done/R-0250.md).

Captured on **2026-10-14**, from the [R-0001–R-0040 migration](migration-2026-10-14.md).
**61 gameplay/setup requirements, R-0051–R-0111**, were captured as `new`;
[R-0050](done/R-0050.md) records the migration itself. R-0041–R-0049 are deliberately
unused to separate the new series. Allocate future requirements after the highest
existing ID; the table is a catalogue, not an implementation sequence.

Added on **2026-10-15**: [R-0112](done/R-0112.md) captures TC27/TC30 test stability
as a new technical request, separate from the 61 migrated gameplay/setup items.
[R-0113](done/R-0113.md) captures skipping full game CI for changes only in `docs/`;
[R-0114](done/R-0114.md) records the status-directory organization.
[R-0115](done/R-0115.md) records the accepted provisional game rules;
[R-0116](done/R-0116.md) incorporates answers into current rules and removes resolved
questions from active requirements. Their current statuses and subsequent
selection are recorded in the individual requirements and authorization below.

Active requirement files are at the top level. Inactive records remain accessible
in [done](done/README.md), [deferred](deferred/README.md) and
[canceled](canceled/README.md); see the [location rules](README.md#file-locations).
The catalogue retains origin and process links even when their records move.

Each requirement owns its current `Status`, scope, acceptance and open questions.

Remaining-scope capture completed on **2026-10-17**: [coverage and ownership](coverage.md)
for R-0123–R-0241 and [53 open refinement topics](open-points.md).
Capture does not change readiness or authorize gameplay implementation.
This index does not duplicate status values. Use the [workflow](README.md) to
select one requirement, refine it, then authorize its development. The [shared game rules](../gap-analysis.md#accepted-game-rules)
now provide provisional formulas; dependencies and individual readiness still
need checking. Rule adoption alone does not authorize implementation; the later
selection below authorizes this run.

## Authorized implementation run — 2026-10-15

The user selected all remaining requirements R-0051–R-0113 for implementation.
Refinement proceeds one requirement at a time; implementation follows dependency
order with one local assignment active. Caller preparation can overlap that
assignment. Completed R-0112
retains its evidence. Use reasonable documented decisions for missing choices,
incorporate answers into current rules/requirements, and keep genuinely missing
information in chapter 4. R-0113 is selected first to establish efficient delivery;
then establish shared turn/profile capabilities before their gameplay consumers.
Individual status changes still require refinement and actual acceptance.

Do not start another requirement after the end of October 17: **2026-10-18
00:00 Europe/Prague** (2026-10-17 22:00 UTC). At that cutoff finish the requirement already
in progress, including verification and publication, then stop this run. The
remaining scope is not silently canceled or marked done.

## Selected cloud trial — 2026-10-16

The user selected exactly R-0057–R-0061 for this trial, using Astra high as main
agent and economical cloud Sol workers instead of local inference. Each was
refined before implementation. [Execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13823)
and [worker measurements](../ai/local-qwen.md#cloud-sol-low-batch-2026-10-16)
record acceptance and limitations; this batch does not start R-0062 or later work.

## Continuing cloud implementation — 2026-10-16

The user subsequently authorized implementation of **all remaining requirements**,
currently R-0062–R-0111, with hourly progress reports. This renewed authorization
supersedes the earlier run's cutoff and the five-item trial limit; it does not
reopen completed or canceled work. Refine one requirement at a time and follow
dependencies. Use Astra medium for caller analysis/review and bounded Sol low
assignments for suitable implementation; escalate only for diagnosed difficulties.
This run uses cloud workers instead of the local model. Preserve all mandatory
acceptance and publication checks. Record actual model settings and usage, not
assumed quota savings. The hourly thread heartbeat is configured; completion
requires verified delivery of the remaining scope, not merely a progress report.

## Full documented-scope preparation — 2026-10-17

The user authorized continuing the same small-requirement capture process until
all currently documented scope has an owner, with a final list of open points.
The [coverage map](coverage.md) records the source boundaries and reconciliation.
New captures remain `new`; this request does not authorize their gameplay
implementation or extend the earlier migrated-set implementation run. Preserve
existing decisions and completed slices. Main owns scope and review; bounded
preparation uses Sol medium, without local inference.

## How to read the set

- **Remainder**: an unfinished outcome already owned by an old requirement.
- **Acceptance**: working behavior exists, but its full claimed outcome still
  needs verification; fix only defects the checks actually establish.
- **Follow-up**: an explicitly excluded or adjacent outcome from the old task,
  completed into a coherent need using the existing manual/rule/UC specification.
  It is not a retroactive failure of the delivered slice.

The migration capture contains **12 remainders, 3 acceptance gaps and 46 follow-ups**.
**New request** identifies subsequently requested work outside that migration.

## Process record

| Requirement | Outcome | Origin |
| --- | --- | --- |
| [R-0050](done/R-0050.md) | Migrate the existing backlog with traceable ownership. | [R-0040](done/R-0040.md) |
| [R-0114](done/R-0114.md) | Keep inactive requirements in status directories. | User request, 2026-10-15 |
| [R-0115](done/R-0115.md) | Adopt provisional shared rules and remove Q decision blockers. | User request, 2026-10-15 |

## A01

[Application menu, entry and delivery](areas.md#a01).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0232](R-0232.md) | Provide a first-release player quickstart and help path | New capture | P32 player documentation; in-game help R-0206/0207 separate |
| [R-0233](canceled/R-0233.md) | Freeze and verify the first-release runtime baseline | Canceled 2026-10-31 | P32 runtime/dependency acceptance; development builds credited |
| [R-0234](R-0234.md) | Distribute a signed and notarized macOS release | New capture | P32 public Mac release; development ARM/Intel artifacts credited |
| [R-0235](R-0235.md) | Verify the supported Linux release runtime matrix | New capture | P32 native dependency/platform acceptance |
| [R-0236](R-0236.md) | Promote a verified development build to stable release | New capture | P32 stable publication; Dev channel credited |
| [R-0237](R-0237.md) | Prepare the Steam product and rights checklist | New capture | P32 publisher/store/rights scope |
| [R-0239](R-0239.md) | Upload runnable Steam depots and launch options | New capture | P32 SteamPipe technical scope |
| [R-0240](R-0240.md) | Verify Steam install, offline play and update recovery | New capture | P32 Steam-installed customer paths |
| [R-0241](R-0241.md) | Review, launch and support the Steam release | New capture | P32 publisher operations and initial support |
| [R-0376](done/R-0376.md) | Remove duplicate Recovery points main-menu entry; retain Load recovery filter | Ready for development; implemented, final batch smoke pending | Targeted checks passed; baseline artwork exception, 2026-11-01 |

## A02

[New-game setup](areas.md#a02).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0063](done/R-0063.md) | Start and continue a game as the selected nation | Follow-up | [R-0014](done/R-0014.md), [R-0015](done/R-0015.md) |
| [R-0064](done/R-0064.md) | Keep the selected difficulty in the game profile | Follow-up | [R-0014](done/R-0014.md) |
| [R-0065](done/R-0065.md) | Create a playable new-world map from setup choices | Follow-up | [R-0014](done/R-0014.md) |
| [R-0066](done/R-0066.md) | Provide valid starting expeditions for every European participant | Follow-up | [R-0014](done/R-0014.md), [R-0015](done/R-0015.md), [R-0027](done/R-0027.md) |
| [R-0208](done/R-0208.md) | Verify four nations across five game profiles | Verification | UC-119 reference Hra matrix; setup effects retain feature owners |
| [R-0209](canceled/R-0209.md) | Verify the separate New Game UI and map-choice matrix | Canceled 2026-10-31 | UC-119 Nastavení matrix; generator R-0065 |
| [R-0217](done/R-0217.md) | Verify an expedition reaches a self-sustaining trade loop | Verification | UC-115 integrated Hra journey |
| [R-0221](done/R-0221.md) | Start a playable geographic America world | Ready for development; provisionally integrated, final batch checks pending | 31 focused checks passed; authored North America 100 × 80 |
| [R-0263](done/R-0263.md) | Make Original World a varied fixed map with every natural terrain feature | New capture | User request and fixed-map/polar decisions, 2026-10-24; northern tundra, southern ice and discoverable rivers |

| [R-0287](done/R-0287.md) | Enrich Original World and preserve connected freshwater lakes | Selected implementation | User request, 2026-10-25; follows R-0263 |

## A03

[Shared UI interaction and feedback](areas.md#a03).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0377](done/R-0377.md) | Embed Settings and Load game in menu/game pages with scrolling content, origin-aware returns and platform shortcuts | Ready for development; implemented, final batch smoke pending | Targeted checks passed; explicit baseline artwork exception, 2026-11-01 |
| [R-0379](done/R-0379.md) | Land one eligible passenger directly; select several with initially unchecked checkboxes | Done 2026-10-31 | User agreement, 2026-10-31; [R-0022](done/R-0022.md) passenger rules |
| [R-0381](done/R-0381.md) | Lower both Europe voyage groups slightly and use the compact heading-to-ship spacing of selected variant C | Done 2026-10-31 | User-selected visual reference, 2026-10-31; [R-0380](done/R-0380.md) layout |
| [R-0112](done/R-0112.md) | Stabilize TC27 and TC30 map interactions with evidence-backed diagnosis | New request | User request, 2026-10-15 |
| [R-0113](done/R-0113.md) | Skip full game CI when only `docs/` changes | New request | User request, 2026-10-15 |
| [R-0168](done/R-0168.md) | Show known foreign power comparisons under de Witt | New capture | [DIP-007](../gap-analysis.md#european-diplomacy-and-rivalry)/[FATHER-015](../gap-analysis.md#founding-father-effects) report effect, UC-071/100/114 |
| [R-0198](done/R-0198.md) | Show labor and available-colonist information | New capture | UC-114 labor report |
| [R-0199](done/R-0199.md) | Show religious progress and immigrant choices | New capture | UC-114 religion report |
| [R-0200](done/R-0200.md) | Show own-colony overview and production status | New capture | UC-114 colony report |
| [R-0201](done/R-0201.md) | Show known native nations and relations | New capture | UC-114 native report |
| [R-0202](done/R-0202.md) | Show own navy and transport state | New capture | UC-114 navy report |
| [R-0203](done/R-0203.md) | Show Congress, support and known REF state | New capture | UC-114 Congress/REF report; SUPPORT-002 |
| [R-0204](done/R-0204.md) | Show turn notices and final result entry | New capture | UC-114 notifications/end; existing R-0086 notice credited |
| [R-0205](done/R-0205.md) | Inspect owned and lawfully known world objects | New capture | SUPPORT-004 model disclosure query and object details |
| [R-0206](done/R-0206.md) | Navigate the game-rule encyclopedia | Done; targeted checks passed | SUPPORT-004; existing help shell credited |
| [R-0259](done/R-0259.md) | Recognize terrain and features in illustrated help | Closed on user acceptance of the terrain/forest/resource reference delivered by [R-0269](done/R-0269.md) and [R-0274](done/R-0274.md) | User confirmation, 2026-10-27; broader illustration capture retained as history |
| [R-0260](done/R-0260.md) | Record the shared ballpoint, Playpen Sans 14 and flat-color contract | Done; documentation agreement only | User decisions and palette reference, 2026-10-24 |
| [R-0261](done/R-0261.md) | Show a subtle dashed grid only on explored map squares | New capture | User request and Tabletop Map reference, 2026-10-24; solid gray unknown territory has no grid |
| [R-0262](done/R-0262.md) | Make the main game screen hand-drawn with clear controls and a taller bottom panel | New capture | User request, 2026-10-24; integrated main-map screen, not the separate main menu |
| [R-0264](done/R-0264.md) | Exempt documentation-only commits from local game tests | Done; workflow agreement only | User instruction, 2026-10-24; documentation checks and strict MkDocs remain required |
| [R-0270](done/R-0270.md) | Separate game-wide top-bar controls from unit commands | Done; local acceptance | User selected implementation, 2026-10-25; global controls retained; original card access superseded by [R-0272](done/R-0272.md) |
| [R-0272](done/R-0272.md) | Open unit commands directly on the map; keep the side panel informational | Done; local acceptance | User correction and implementation request, 2026-10-25; right-click unit/port versus left-click colony |
| [R-0275](done/R-0275.md) | Open map unit commands with Control-click | Done; local acceptance | User requested macOS Control-primary support and regression coverage, 2026-10-25 |
| [R-0271](done/R-0271.md) | Draw consistent context menus with distinct shortcut keys | Done; local acceptance | User request, 2026-10-25; separate action labels and actual shortcuts, preserving current actions |
| [R-0207](deferred/R-0207.md) | Keep the opening tutorial accurate for free play | Deferred by user, 2026-10-19 | SUPPORT-004; existing guided instructions credited |
| [R-0222](canceled/R-0222.md) | Audit shared game controls for access and recovery | Canceled 2026-10-31 | P28 shared UX residual; feature owners retained |
| [R-0223](canceled/R-0223.md) | Observe real players completing core game tasks | Canceled 2026-10-31 | P28/P31 real-player evidence, not automation |
| [R-0224](canceled/R-0224.md) | Complete and inspect runtime graphics coverage | Canceled 2026-10-31 | P29 visual coverage and readability |
| [R-0225](done/R-0225.md) | Reproduce the source-to-runtime graphics export | Ready for development; implemented, final batch smoke pending | 62 matching exports; 13 tooling tests passed; legacy exclusions documented |
| [R-0226](canceled/R-0226.md) | Play event effects without disrupting music or gameplay | Canceled 2026-10-31 | P30 event audio service; existing music credited |
| [R-0227](done/R-0227.md) | Independent persisted music and effects volume | Ready for development; implemented, final batch smoke pending | 26 targeted checks passed; baseline artwork exception |
| [R-0228](done/R-0228.md) | Mission-victory cue with visual equivalent | Ready for development; implemented, final batch smoke pending | Preview approved; 19 targeted checks passed; baseline artwork exception |
| [R-0238](R-0238.md) | Produce honest Steam store media from the release game | New capture | P32 store artwork/screens/trailer; P29 in-game art separate |
| [R-0297](done/R-0297.md) | Apply the selected compact opening-menu composition | Done; local acceptance passed | User-selected single-column proposal, 2026-10-26 |
| [R-0383](done/R-0383.md) | Select saved games in a left list and inspect the map preview and summary on the right | New capture; approved design | User request, 2026-10-31; R-0377 frame and R-0382 saved data |

## A04

[Turns and saved-game continuity](areas.md#a04).

Completed: [R-0298 — saved-game navigation](done/R-0298.md). The
[shared navigation contract](../save-load-navigation.md) maps the dropdown menu,
manual/quick saves, recovery and protected exits. Local acceptance is recorded in the requirement’s linked evidence.

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0051](done/R-0051.md) | Use one agreed calendar for the reference game | Remainder | [R-0002](canceled/R-0002.md), [R-0014](done/R-0014.md), [R-0015](done/R-0015.md) |
| [R-0052](done/R-0052.md) | Process each national turn once in the agreed order | Remainder | [R-0002](canceled/R-0002.md) |
| [R-0067](done/R-0067.md) | Keep the current game safe when loading fails | Follow-up | [R-0013](done/R-0013.md), [R-0018](done/R-0018.md) |
| [R-0068](done/R-0068.md) | Offer separate turn and decade recovery points | Follow-up | [R-0018](done/R-0018.md) |
| [R-0229](canceled/R-0229.md) | Verify long-game stability and responsiveness | Canceled 2026-10-31 | P31 measured whole-game acceptance |
| [R-0231](done/R-0231.md) | Preserve local diagnostics for recoverable failures | Done | P32 diagnostics beyond delivered save/turn recovery |
| [R-0382](done/R-0382.md) | Save games with a map preview and summary while preserving data-model/JSON serialization | New capture; approved design | User request, 2026-10-31; R-0298 save management; load-screen content is owned by R-0383 |
| [R-0387](done/R-0387.md) | Prompt only for unsaved gameplay and clarify save destinations and timing | New proposal | User request, 2026-11-01; R-0298 protected exits |
| [R-0388](done/R-0388.md) | Keep a rolling history of turn autosaves per playthrough | New capture; five-save retention/failure/replay rules approved 2026-11-01 | User request, 2026-11-01; R-0068 checkpoints and R-0387 save policy |

## A05

[World, units and orders](areas.md#a05).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0053](done/R-0053.md) | Wait for another unit or skip this turn explicitly | Remainder | [R-0003](canceled/R-0003.md) |
| [R-0054](done/R-0054.md) | Verify coastal port movement through the complete player path | Acceptance | [R-0004](canceled/R-0004.md), [R-0022](done/R-0022.md) |
| [R-0069](done/R-0069.md) | Give each unit an explicit sight range | Follow-up | [R-0019](done/R-0019.md) |
| [R-0070](done/R-0070.md) | Distinguish explored terrain from current knowledge of foreign units | Follow-up | [R-0019](done/R-0019.md) |
| [R-0106](done/R-0106.md) | Make fortification take effect on the following turn | Follow-up | [R-0003](canceled/R-0003.md), [R-0029](canceled/R-0029.md) |
| [R-0118](done/R-0118.md) | Equip a colony pioneer only with at least 20 tools | Done | [PION-001](../gap-analysis.md#equipment-and-pioneers), UC-017 |
| [R-0119](done/R-0119.md) | Complete valid plowing with one tool charge | Done | [PION-002](../gap-analysis.md#equipment-and-pioneers), UC-019 |
| [R-0120](done/R-0120.md) | Clear a forest without repeating its reward | Done | [PION-003](../gap-analysis.md#equipment-and-pioneers), UC-020 |
| [R-0121](done/R-0121.md) | Build a persistent road with a travel benefit | Done | [PION-004](../gap-analysis.md#equipment-and-pioneers), UC-021/012 |
| [R-0122](done/R-0122.md) | Apply road bonuses to the right resources | New capture | [PION-005](../gap-analysis.md#equipment-and-pioneers), UC-021 |
| [R-0123](done/R-0123.md) | Represent every terrain and legal forest variant | Targeted checks pass; batch acceptance pending | [MAP-001/002](../gap-analysis.md#terrain-reference-data-audit), UC-007/073 |
| [R-0124](done/R-0124.md) | Match the baseline terrain production matrix | Done | [MAP-003](../gap-analysis.md#terrain-reference-data-audit), UC-007 |
| [R-0125](done/R-0125.md) | Charge exact terrain movement in action, path and range | Done | [MAP-002/MOVE-003](../gap-analysis.md#terrain-reference-data-audit), UC-012 |
| [R-0126](done/R-0126.md) | Persist rivers and apply their travel and production effects | Done | [MAP-004](../gap-analysis.md#map-terrain-and-exploration), UC-008/012 |
| [R-0290](done/R-0290.md) | Readable rivers with fishing and finite silver or ore | Done | User approval, 2026-10-26; 15% silver, 5% ore and shared river rules |
| [R-0127](done/R-0127.md) | Show and apply special-resource overlays | Done | [MAP-005](../gap-analysis.md#map-terrain-and-exploration), UC-008 |
| [R-0128](done/R-0128.md) | Deplete finite mineral deposits through mining | New capture | [MAP-006](../gap-analysis.md#map-terrain-and-exploration), UC-009 |
| [R-0129](done/R-0129.md) | Resolve a lost-city rumor once | New capture | [MAP-009](../gap-analysis.md#map-terrain-and-exploration), UC-010 |
| [R-0130](done/R-0130.md) | Continue and cancel a long-range go-to order | New capture | [MOVE-004/008](../gap-analysis.md#movement-and-persistent-orders), UC-013/016 |
| [R-0131](done/R-0131.md) | Disband a selected empty unit safely | New capture | [MOVE-009](../gap-analysis.md#movement-and-persistent-orders), UC-016 |
| [R-0210](done/R-0210.md) | Verify every terrain and overlay reference row | Verification | UC-119 terrain matrix; individual A05 rules remain owners |
| [R-0211](done/R-0211.md) | Verify unit roles and six ship classes | Verification | UC-119 role/ship matrix; individual A05/A09 rules remain owners |

The five A05/P07 analyses above were captured on **2026-10-17** as preparation
only. Earlier authorization to implement the migrated R-0051–R-0113 set does
not select or authorize these new requirements. Their source is the
[pioneer rule catalogue](../gap-analysis.md#equipment-and-pioneers) and
[UC-017/019/020/021](../use-cases.md#vybaveni-a-upravy-krajiny): PION-001/002
currently differ from the intended behavior, while PION-003/004/005 are
missing. [R-0020](done/R-0020.md) already owns European pier equipment;
[R-0052](done/R-0052.md) owns turn order, not pioneer completion rules; and
[R-0074](done/R-0074.md) owns the purchasable specialist roster. PION-006 remains
cross-operation acceptance under R-0119–R-0121 using the already accepted
cultivator durations: the existing plow action has its two-update countdown,
while clearing and road work still need the accepted two- and one-update cases.
This note allocates no sixth requirement or gameplay implementation.

The additional A05/P04–P06 analyses R-0123–R-0127 were captured on
**2026-10-17** as preparation only. They do not select or authorize gameplay
implementation. They divide the terrain identity, baseline yield, common
movement cost, river and resource-overlay outcomes; MAP-006 depletion and
remaining map/order gaps retain separate scope. Existing delivered visibility,
coastal movement and combat slices are preserved at their original IDs.

The next A05 capture on **2026-10-17** adds R-0128–R-0131 as preparation only:
finite mineral reserves, lost-city rumors, persistent go-to and the player
Disband command. MOVE-008 has no separate R: sentry activation is delivered by
R-0073, fortify activation by R-0106, pioneer-work cancellation belongs to
R-0119–R-0121, go-to cancellation to R-0130 and route cancellation to the
future route owner. This classification does not assert that whole UC-016 is
verified or authorize implementation.

## A06

[Transport, Europe and trade](areas.md#a06).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0071](done/R-0071.md) | Vary Atlantic crossing time by the agreed voyage factors | Follow-up | [R-0021](done/R-0021.md) |
| [R-0072](done/R-0072.md) | Reverse a ship during an Atlantic crossing | Follow-up | [R-0021](done/R-0021.md) |
| [R-0073](done/R-0073.md) | Board waiting passengers automatically under a sentry order | Follow-up | [R-0022](done/R-0022.md), [R-0003](canceled/R-0003.md) |
| [R-0074](done/R-0074.md) | Purchase the remaining eligible European specialists | Follow-up | [R-0023](done/R-0023.md), [R-0006](canceled/R-0006.md) |
| [R-0075](done/R-0075.md) | Recruit from three persistent European candidates | Follow-up | [R-0023](done/R-0023.md) |
| [R-0076](done/R-0076.md) | Earn immigrants from crosses produced by all colonies | Follow-up | [R-0010](canceled/R-0010.md), [R-0023](done/R-0023.md) |
| [R-0077](done/R-0077.md) | Increase ship and artillery purchase prices after purchases | Follow-up | [R-0023](done/R-0023.md) |
| [R-0108](done/R-0108.md) | Complete the six-ship roster and its movement/cargo rules | Follow-up | [R-0023](done/R-0023.md), [R-0028](done/R-0028.md), [R-0025](done/R-0025.md) |
| [R-0132](done/R-0132.md) | Enforce the 100-goods hold cap on every transfer | Done | [CARGO-001](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-023 |
| [R-0133](done/R-0133.md) | Reject ships and wagons as ordinary passengers | Done | [CARGO-003](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-024 |
| [R-0134](done/R-0134.md) | Reserve the correct ship holds for artillery and treasure | New capture | [CARGO-004](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-024 |
| [R-0135](done/R-0135.md) | Let immigrants opt out and prioritize dock boarding | New capture | [CARGO-006](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-025 |
| [R-0136](done/R-0136.md) | Unload passengers on arrival in an owned coastal colony | Done | [CARGO-007](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-025 |
| [R-0137](done/R-0137.md) | Quick-load ranked goods and unload holds in order | New capture | [CARGO-010](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-026 |
| [R-0138](done/R-0138.md) | Jettison a selected quantity of ship goods | New capture | [CARGO-016](../gap-analysis.md#transport-ships-and-atlantic-travel), UC-026 |
| [R-0139](done/R-0139.md) | Create a named route with reachable stops | New capture | [ROUTE-001](../gap-analysis.md#automated-trade-routes), UC-029 |
| [R-0140](done/R-0140.md) | Unload then load configured goods at a route stop | New capture | [ROUTE-002](../gap-analysis.md#automated-trade-routes), UC-029 |
| [R-0141](done/R-0141.md) | Assign a carrier and repeat its trade route | New capture | [ROUTE-003](../gap-analysis.md#automated-trade-routes), UC-029/116 |
| [R-0142](done/R-0142.md) | Edit or cancel a route without stranding carriers | New capture | [ROUTE-004](../gap-analysis.md#automated-trade-routes), UC-030/016 |
| [R-0143](done/R-0143.md) | Apply national and cross-port market pressure | Done | [TRADE-006/007](../gap-analysis.md#trade-and-the-european-market), UC-058 |
| [R-0144](done/R-0144.md) | Make Dutch market prices respond half as much | Done | [SETUP-007](../gap-analysis.md#setup-and-turn-sequence), UC-003/058 |
| [R-0145](done/R-0145.md) | Account for European trade by nation and commodity | New capture | [TRADE-008](../gap-analysis.md#trade-and-the-european-market), [SUPPORT-003](../gap-analysis.md#supporting-persistence-and-information) economy, UC-058/114 |

The seven A06/P08 analyses R-0132–R-0138 were captured on **2026-10-17** as
preparation only; they do not select or authorize gameplay implementation.
They preserve R-0024 wagon passenger/UI behavior, R-0073 sentry selection,
R-0095 artillery's one-hold behavior and the existing goods-removal operation.
Treasure creation and queue precedence remain explicit dependencies/questions,
not hidden implementations in these cargo slices.

The route/market analyses R-0139–R-0145 were captured on **2026-10-17** as
preparation only; no gameplay implementation is selected. R-0139 supplies one
shared route structure, R-0140–R-0142 own stop processing, recurring assignment
and edits/cancel respectively. R-0143 owns the common national-market response,
R-0144 its Dutch factor and R-0145 the transaction accounts **and** economic
advisor report. TRADE-004/005 were corrected in the catalogue using current
R-0020 quote/affordability evidence; no duplicate implementation R was allocated.
Full UC-057 verification remains part of the trade acceptance matrix.

## A07

[Colonies and their economy](areas.md#a07).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0055](done/R-0055.md) | Assign only one worker to a shared world square | Remainder | [R-0005](canceled/R-0005.md), [R-0027](done/R-0027.md) |
| [R-0056](done/R-0056.md) | Choose a colony job with understandable yield information | Remainder | [R-0006](canceled/R-0006.md) |
| [R-0057](done/R-0057.md) | Verify food consumption and the single-birth boundary | Acceptance | [R-0007](canceled/R-0007.md) |
| [R-0058](done/R-0058.md) | Handle food imports and large growth surpluses consistently | Remainder | [R-0007](canceled/R-0007.md), [R-0024](done/R-0024.md) |
| [R-0059](done/R-0059.md) | Resolve famine without inconsistent surviving production | Remainder | [R-0008](canceled/R-0008.md) |
| [R-0060](done/R-0060.md) | Verify colony removal after its last resident is lost | Acceptance | [R-0008](canceled/R-0008.md), [R-0027](done/R-0027.md) |
| [R-0061](done/R-0061.md) | Consume ore in proportion to expert tool output | Remainder | [R-0009](canceled/R-0009.md), [R-0023](done/R-0023.md) |
| [R-0062](done/R-0062.md) | Produce one automatic base cross per colony | Remainder | [R-0010](canceled/R-0010.md) |
| [R-0078](done/R-0078.md) | Breed horses in colonies and improve breeding with stables | Follow-up | [R-0025](done/R-0025.md) |
| [R-0079](done/R-0079.md) | Apply industrial upgrades to real inputs and outputs | Follow-up | [R-0009](canceled/R-0009.md), [R-0025](done/R-0025.md) |
| [R-0080](done/R-0080.md) | Make docks and shipyards unlock their actual coastal functions | Follow-up | [R-0025](done/R-0025.md) |
| [R-0081](done/R-0081.md) | Apply printing improvements to existing bell production | Follow-up | [R-0025](done/R-0025.md), [R-0031](canceled/R-0031.md) |
| [R-0082](done/R-0082.md) | Prevent voluntary abandonment below a fortified colony’s minimum | Follow-up | [R-0025](done/R-0025.md), [R-0005](canceled/R-0005.md), [R-0008](canceled/R-0008.md) |
| [R-0083](done/R-0083.md) | Buy completion of the current construction project | Follow-up | [R-0025](done/R-0025.md) |
| [R-0084](done/R-0084.md) | Gate factories and custom houses on the required founder | Follow-up | [R-0025](done/R-0025.md), [R-0031](canceled/R-0031.md) |
| [R-0085](done/R-0085.md) | Export selected goods automatically through a custom house | Follow-up | [R-0025](done/R-0025.md), [R-0031](canceled/R-0031.md) |
| [R-0086](done/R-0086.md) | Report a construction project waiting for tools | Follow-up | [R-0025](done/R-0025.md) |
| [R-0107](done/R-0107.md) | Teach colonists through functioning school buildings | Follow-up | [R-0025](done/R-0025.md), [R-0023](done/R-0023.md) |
| [R-0109](done/R-0109.md) | Retain accumulated hammers when changing construction | Follow-up | [R-0025](done/R-0025.md) |
| [R-0110](done/R-0110.md) | Increase religious production through church and cathedral upgrades | Follow-up | [R-0010](canceled/R-0010.md), [R-0025](done/R-0025.md) |
| [R-0146](done/R-0146.md) | Produce food and a local commodity from the town commons | New capture | [COL-001](../gap-analysis.md#colony-workforce-food-and-storage), UC-031 |
| [R-0147](done/R-0147.md) | Clear a colonist's civilian specialty | Done | [EDU-004](../gap-analysis.md#education-and-skill-acquisition), UC-052 |
| [R-0148](done/R-0148.md) | Learn an offered skill at a native settlement | New capture | [EDU-006](../gap-analysis.md#education-and-skill-acquisition)/[NAT-015](../gap-analysis.md#native-nations-settlements-and-relations), UC-053/063 |
| [R-0149](done/R-0149.md) | Acquire and retain a native convert as a colony worker | New capture | [PROD-007](../gap-analysis.md#production-and-professions)/[NAT-021](../gap-analysis.md#native-nations-settlements-and-relations)/[FATHER-020](../gap-analysis.md#founding-father-effects), UC-039/066/105 |
| [R-0212](done/R-0212.md) | Verify all 22 professions and their output roles | Verification | UC-119 profession matrix |
| [R-0213](done/R-0213.md) | Verify all building rows and upgrades | Verification | UC-119 building matrix |
| [R-0215](done/R-0215.md) | Verify production, storage and trade reference rows | Verification | UC-119 production/trade matrix |
| [R-0218](done/R-0218.md) | Verify two colonies sustain a production network | Verification | UC-116 integrated Hra journey |

The four A07 analyses R-0146–R-0149 were captured on **2026-10-17** as
preparation only; they do not select or authorize gameplay implementation.
R-0107 already delivers school/work education and R-0074 already delivers the
production-expert roster. Native settlement, relations and mission state are
specific pending A08 prerequisites for R-0148/R-0149.

## A08

[Diplomacy and rival AI](areas.md#a08).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0087](done/R-0087.md) | Negotiate peace through a real diplomatic choice | Follow-up | [R-0026](done/R-0026.md) |
| [R-0088](done/R-0088.md) | Ask a European rival for tribute during contact | Follow-up | [R-0026](done/R-0026.md) |
| [R-0089](done/R-0089.md) | Form and end a European alliance explicitly | Follow-up | [R-0026](done/R-0026.md) |
| [R-0090](done/R-0090.md) | Keep the rival’s first colony fed and productive | Follow-up | [R-0027](done/R-0027.md) |
| [R-0091](done/R-0091.md) | Let the rival transport supplies and sell its production | Follow-up | [R-0027](done/R-0027.md), [R-0024](done/R-0024.md) |
| [R-0092](done/R-0092.md) | Let a rival expand from its first colony to a second | Follow-up | [R-0027](done/R-0027.md) |
| [R-0150](done/R-0150.md) | Represent eight native nations and their settlement classes | New capture | [NAT-001/002](../gap-analysis.md#native-nations-settlements-and-relations), UC-060 |
| [R-0151](done/R-0151.md) | Give native braves a home and a national turn | New capture | [NAT-001](../gap-analysis.md#native-nations-settlements-and-relations), TURN-001/002, UC-005/060 |
| [R-0152](done/R-0152.md) | Claim and buy native homeland tiles | New capture | [NAT-003](../gap-analysis.md#native-nations-settlements-and-relations)/[FATHER-013](../gap-analysis.md#founding-father-effects), UC-060/098 |
| [R-0153](done/R-0153.md) | Maintain tribal anger and local alarm separately | New capture | [NAT-004/005](../gap-analysis.md#native-nations-settlements-and-relations)/[SETUP-005](../gap-analysis.md#setup-and-turn-sequence)/[FATHER-010](../gap-analysis.md#founding-father-effects), UC-003/061/095 |
| [R-0154](done/R-0154.md) | Apply native provocation and reconciliation events | New capture | [NAT-007/008](../gap-analysis.md#native-nations-settlements-and-relations) event effects, UC-061/065 |
| [R-0155](done/R-0155.md) | Explain native settlement alarm without color alone | New capture | [NAT-006](../gap-analysis.md#native-nations-settlements-and-relations), UC-061 |
| [R-0156](done/R-0156.md) | Let hostile native braves raid and calmer braves stand down | New capture | [NAT-008](../gap-analysis.md#native-nations-settlements-and-relations) AI / DIP-001 native portion, UC-061/068 |
| [R-0157](done/R-0157.md) | Choose a legal action on entering a native settlement | New capture | [NAT-009](../gap-analysis.md#native-nations-settlements-and-relations), UC-062–067 |
| [R-0158](done/R-0158.md) | Resolve one chief encounter for a scout | New capture | [NAT-010](../gap-analysis.md#native-nations-settlements-and-relations), UC-062 |
| [R-0159](done/R-0159.md) | Maintain native settlement stock and admit legal traders | New capture | [NAT-011/014](../gap-analysis.md#native-nations-settlements-and-relations), UC-064 |
| [R-0160](done/R-0160.md) | Sell or gift cargo to a native settlement | New capture | [NAT-012](../gap-analysis.md#native-nations-settlements-and-relations), UC-064 |
| [R-0161](done/R-0161.md) | Buy one of three offered native goods | New capture | [NAT-013](../gap-analysis.md#native-nations-settlements-and-relations), UC-064 |
| [R-0162](done/R-0162.md) | Demand native tribute without duplicating gold or anger | New capture | [NAT-016](../gap-analysis.md#native-nations-settlements-and-relations) tribute, UC-065 |
| [R-0163](done/R-0163.md) | Ordain missionaries and apply Brebeuf's expert effect | Done | [NAT-017](../gap-analysis.md#native-nations-settlements-and-relations)/[FATHER-016](../gap-analysis.md#founding-father-effects), UC-066/101 |
| [R-0164](done/R-0164.md) | Establish a mission and change local alarm each update | New capture | [NAT-018](../gap-analysis.md#native-nations-settlements-and-relations), UC-066 |
| [R-0165](done/R-0165.md) | Resolve a rival-mission denunciation | New capture | [NAT-019](../gap-analysis.md#native-nations-settlements-and-relations), UC-067 |
| [R-0166](done/R-0166.md) | Incite a native attack on a selected European power | New capture | [NAT-020](../gap-analysis.md#native-nations-settlements-and-relations), UC-067 |
| [R-0167](done/R-0167.md) | Trade real goods with a peaceful rival colony under de Witt | New capture | [DIP-006](../gap-analysis.md#european-diplomacy-and-rivalry)/[FATHER-015](../gap-analysis.md#founding-father-effects) trade effect, UC-071/081/100/117 |
| [R-0169](done/R-0169.md) | Offer and deliver a paid veteran mercenary group | New capture | [DIP-005](../gap-analysis.md#european-diplomacy-and-rivalry)/[GOV-018](../gap-analysis.md#government-taxation-and-independence), UC-070 |
| [R-0170](done/R-0170.md) | Make European rival land attacks purposeful and legal | New capture | [DIP-001](../gap-analysis.md#european-diplomacy-and-rivalry) land strategy, UC-068 |
| [R-0171](done/R-0171.md) | Make European rival naval attacks contest commerce | New capture | [DIP-001](../gap-analysis.md#european-diplomacy-and-rivalry) naval strategy, UC-068 |
| [R-0172](done/R-0172.md) | Schedule rival colony objectives without starving existing colonies | New capture | [DIP-001](../gap-analysis.md#european-diplomacy-and-rivalry) multi-colony scheduler, UC-068 |
| [R-0219](done/R-0219.md) | Verify diplomacy changes trade, AI and ownership | Verification | UC-117 integrated Hra journey |

The A08 foundation analyses R-0150–R-0156 were captured on **2026-10-17**
as preparation only; no native gameplay implementation is selected. R-0052
already delivers the common turn boundary. European AI slices R-0027/R-0090–0092
are preserved; R-0156 owns only native raid/patrol behavior. Native trade,
mission and interaction are captured below; conquest remains a separate outcome.

The A08 interaction analyses R-0157–R-0166 were captured on **2026-10-17**
as preparation only. R-0157 supplies one visitor choice and R-0159 one native
market state for R-0160/R-0161. R-0163 owns Brebeuf's effective expertise for
old and new missionaries, consumed by mission, contest, incitement and
conversion; R-0104's delivered founder membership is retained. Native
conquest/treasure and European AI remain outside this batch.

The European diplomacy/AI analyses R-0167–R-0172 were captured on
**2026-10-17** as preparation only. R-0167 owns de Witt's real foreign trade,
while A03 [R-0168](done/R-0168.md) owns his comparative report; R-0104 already
owns founder membership. R-0169 owns both peacetime and agreed rebel mercenary
offers. R-0170/R-0171 split land/naval strategy and R-0172 coordinates
established colonies without changing R-0090–R-0092's pending policies or
statuses. Native raid AI remains R-0156; royal deployment remains A10.

## A09

[Combat and its consequences](areas.md#a09).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0093](done/R-0093.md) | Explain ordinary land combat strength from shared rules | Remainder | [R-0029](canceled/R-0029.md), [R-0028](done/R-0028.md) |
| [R-0094](done/R-0094.md) | Resolve ordinary land battles from their calculated strengths | Follow-up | [R-0029](canceled/R-0029.md), [R-0028](done/R-0028.md) |
| [R-0095](done/R-0095.md) | Build artillery and resolve its damaged state | Follow-up | [R-0028](done/R-0028.md), [R-0029](canceled/R-0029.md), [R-0025](done/R-0025.md) |
| [R-0096](done/R-0096.md) | Defend and capture a colony including civilian workers | Follow-up | [R-0026](done/R-0026.md), [R-0028](done/R-0028.md) |
| [R-0097](done/R-0097.md) | Resolve naval battles with damage, sinking and captured cargo | Follow-up | [R-0028](done/R-0028.md), [R-0029](canceled/R-0029.md) |
| [R-0098](done/R-0098.md) | Send a damaged ship to a valid repair destination | Follow-up | [R-0028](done/R-0028.md), [R-0025](done/R-0025.md) |
| [R-0099](done/R-0099.md) | Apply the sea raider exception to European hostilities | Follow-up | [R-0026](done/R-0026.md), [R-0028](done/R-0028.md) |
| [R-0111](done/R-0111.md) | Promote eligible soldiers to veterans | Follow-up | [R-0023](done/R-0023.md), [R-0028](done/R-0028.md), [R-0029](canceled/R-0029.md) |
| [R-0173](done/R-0173.md) | Resolve native roles and terrain ambush in land combat | Remainder | COMBAT-003/004/006/007/011; R-0093/0094/0095 delivered/active slices |
| [R-0174](done/R-0174.md) | Attack and conquer a defended native settlement | Remainder | NAT-016/SETUP-006; tribute R-0162 separate |
| [R-0175](done/R-0175.md) | Create and redeem native-conquest treasure with Cortes | Remainder | NAT-016/FATHER-001; six-hold transport R-0134 separate |
| [R-0176](done/R-0176.md) | Intercept a ship passing a hostile armed patrol | Remainder | COMBAT-015; deliberate battle R-0097 complete |
| [R-0177](done/R-0177.md) | Fire a coastal fort at passing hostile ships | Remainder | COMBAT-016; repair R-0098 complete |
| [R-0178](done/R-0178.md) | Apply royal bombardment and rebel countryside ambush | Remainder | COMBAT-007/009, GOV-015/017; A10 roster/deployment pending |
| [R-0179](done/R-0179.md) | Increase sea raider combat strength with Francis Drake | Remainder | FATHER-002; naval outcome R-0097 and diplomacy R-0099 complete |

## A10

[Politics and independence](areas.md#a10).

| Requirement | Outcome | Kind | Origin |
| --- | --- | --- | --- |
| [R-0100](done/R-0100.md) | Track local and population-weighted national rebel support | Remainder | [R-0031](canceled/R-0031.md) |
| [R-0101](done/R-0101.md) | Apply rebel production bonuses and Tory penalties | Follow-up | [R-0031](canceled/R-0031.md) |
| [R-0102](done/R-0102.md) | Resolve a Crown tax demand and enforce its boycott | Remainder | [R-0030](canceled/R-0030.md), [R-0020](done/R-0020.md) |
| [R-0103](done/R-0103.md) | Pay back taxes to lift a commodity boycott | Follow-up | [R-0030](canceled/R-0030.md) |
| [R-0104](done/R-0104.md) | Recruit a founder and retain Congress membership | Follow-up | [R-0031](canceled/R-0031.md), [R-0025](done/R-0025.md) |
| [R-0105](done/R-0105.md) | Declare independence using national support and mobilize eligible colonies | Follow-up | [R-0031](canceled/R-0031.md) |
| [R-0180](done/R-0180.md) | Apply Jefferson, Paine and Hudson production effects | Remainder | FATHER-008/009/022; R-0104 membership, R-0110 Penn delivered |
| [R-0181](done/R-0181.md) | Clear existing boycotts and arrears when Fugger joins | Remainder | FATHER-012; R-0102/0103 ordinary boycott/payment separate |
| [R-0182](done/R-0182.md) | Free existing native converts when Las Casas joins | Remainder | FATHER-018; R-0149 future converts separate |
| [R-0183](done/R-0183.md) | Reveal current colonies when Coronado joins | Remainder | FATHER-021; R-0069/0070 fog owners |
| [R-0184](done/R-0184.md) | Grant La Salle stockades to eligible colonies | Remainder | FATHER-023; R-0025/0082 building boundaries |
| [R-0185](done/R-0185.md) | Grow and disclose the prewar royal expedition roster | Remainder | GOV-014 roster; R-0178 role, deployment R-0186 separate |
| [R-0186](done/R-0186.md) | Deploy and land actual REF forces | Remainder | GOV-014 deployment; R-0185 roster separate |
| [R-0187](done/R-0187.md) | Close home Europe and secure its assets on declaration | Remainder | GOV-011; current trade guards and R-0072 reversal credited |
| [R-0188](done/R-0188.md) | Apply cause support to revolutionary colony attacks | Remainder | GOV-010; R-0100 affiliation/occupied bell direction credited |
| [R-0189](done/R-0189.md) | Announce and earn the foreign-intervention bell target | Remainder | GOV-016 target; unit delivery R-0190 separate |
| [R-0190](done/R-0190.md) | Deliver earned intervention forces once | Remainder | GOV-017; target R-0189 separate |
| [R-0191](done/R-0191.md) | Recognize a complete revolution victory | Remainder | GOV-019; loss R-0192 evaluated first |
| [R-0192](done/R-0192.md) | Apply every revolution loss condition before victory | Remainder | GOV-020/021/022; victory R-0191 separate |
| [R-0193](done/R-0193.md) | Apply the 1600, 1800 and 1850 game boundaries | Remainder | END-001/002/003; calendar R-0051 credited |
| [R-0194](done/R-0194.md) | Distinguish Exit, Retire and unscored Continue | Remainder | END-004; safe Exit R-0013 credited |
| [R-0195](done/R-0195.md) | Calculate base population, Congress, gold and support score | Remainder | SCORE-001/002/003/004 |
| [R-0196](done/R-0196.md) | Apply war, independence and difficulty score components | Remainder | SCORE-005/006/007/008; R-0195 base separate |
| [R-0197](done/R-0197.md) | Keep and display the top ten Hall-of-Fame results | Remainder | SCORE-009; score arithmetic R-0195/0196 separate |
| [R-0214](done/R-0214.md) | Verify all 25 founder effects | Verification | UC-119 founder matrix; existing per-effect owners credited |
| [R-0216](done/R-0216.md) | Verify every ending and scoring branch | Verification | UC-119 ending matrix; R-0191–0197 remain feature owners |
| [R-0220](done/R-0220.md) | Verify independence reaches a real final score | Verification | UC-118 integrated Hra journey |
| [R-0230](canceled/R-0230.md) | Evaluate balance and pace across full campaigns | Canceled 2026-10-31 | P31 observed whole-game balancing |

## Completion callbacks — 2026-10-18

[R-0243](done/R-0243.md) implements worker, Docker and CI completion callbacks.
It preserves existing test/review gates and does not select additional gameplay work.

## Headroom adoption — 2026-10-18

[R-0244](done/R-0244.md) configures local context compression for supported Codex
and Claude Code sessions. The [operating page](../ai/headroom.md) records the
first A/B pair, actual rollout checks, bypass and scope limits. Existing model,
test and review choices remain in force; no gameplay work is selected.

## Execution choice — 2026-10-18

[R-0245](done/R-0245.md) makes Codex the default for new requests. Claude Code and
the local model remain available when explicitly selected in the request, under
the [shared policy](../ai/local-qwen.md#execution-choice-2026-10-18). Existing
acceptance gates, model preferences and local repair budgets remain intact.

## Full functional regression budget — 2026-10-19

[R-0247](done/R-0247.md) repairs the publication blocker exposed by two 45-minute
full-suite timeouts after R-0245. It preserves all tests and publication gates,
with the [budget and diagnosis](../development-builds.md#full-functional-regression-budget)
recorded in the operating documentation. It selects no gameplay work.

## Choosing further work

The selected R-0057–R-0061 cloud trial is complete and published; its
acceptance and publication evidence is linked above. [R-0055](done/R-0055.md) established the
shared assignment boundary. [R-0062](done/R-0062.md) remains a separate candidate
for the missing automatic cross; this five-requirement trial does not begin it.

Calendar, probability, political formulas and the proposed live-visibility policy
now use the [2026-10-15 decisions](../gap-analysis.md#accepted-game-rules).
Phase integration and concrete technical dependencies still need refinement;
none of these links is an instruction to implement every earlier ID.

This set starts with the gaps in the first forty requirements. It does **not**
claim to allocate all 230 manual rules or close all 119 UCs. Remaining wider
work—such as native societies, full trade routes, all 25 founder effects,
REF/intervention, endgame and scoring—stays visible in the authoritative
[use cases](../use-cases.md) and [work packages](../implementation-plan.md).

## Selected button appearance

[R-0246](done/R-0246.md) implements the selected wooden buttons while preserving existing custom controls. It does not start the wider graphics or accessibility audits.

[R-0248](done/R-0248.md) applies the selected frames and ruler controls to Settings,
preserving native input, values and persistence. Other screens remain outside this change.

## Continuous Claude batches — 2026-10-19

1. The user authorized the remaining backlog until explicitly stopped,
   including native requirements. On 2026-10-19 the user replaced numeric order
   with: R-0194, R-0209, R-0231, R-0222, R-0227, R-0197, R-0206, R-0207,
   R-0065, R-0221, R-0232, R-0216, R-0208, R-0217, R-0218, R-0229,
   R-0204, R-0223. Skip items with unresolved decisions or missing dependencies,
   ask in the originating chat and return when resolved. This does not redo
   accepted work or waive acceptance checks.
2. Implement through Claude Code with Headroom in an isolated worktree on
   `codex/backlog-batch-01` and successor batch branches. Main remains available
   for parallel user work. Commit each accepted requirement on the batch branch.
   After ten, integrate current main, verify the batch, merge to main and check
   CI plus publication before starting the next ten. Never overwrite unrelated
   work. A smaller final batch is allowed when all remaining work is blocked
   or the backlog is exhausted.
3. Use Haiku medium for narrow bounded assignments, Sonnet medium for normal
   cross-component work and higher effort after diagnosed complexity/failure.
   This task-specific Claude selection does not change the project default.
   Targeted tests run per task; broader regression and CI run at batch boundaries.
4. At a Claude quota interruption retain job, session and worktree, record the
   announced reset instant and schedule a thread wake-up shortly afterward.
   Do not poll during the hours of waiting; waiting is not active worker time.
   Required checks and original repair budgets remain intact. Ask and refine
   decisions during waits; no guessed answer or quota reset counts as approval.

## Regression runtime follow-up

[R-0249](done/R-0249.md) raises the full regression deadline to 90 minutes by explicit user request, without reducing checks.


## Four-container regression experiment — 2026-10-20

1. [R-0253](canceled/R-0253.md) was canceled by the user on 2026-10-27. The unsuccessful four-container experiment remains recorded; no speedup or production adoption is accepted.


## Local acceptance without CI waiting — 2026-10-20

1. [R-0254](done/R-0254.md) applies the user-selected local completion policy; CI remains configured but remote verification is requested separately.


## Authorized completion through R-0219 — 2026-10-20

1. The user selected all remaining active requirements through R-0219 inclusive, with [R-0207](deferred/R-0207.md) explicitly excluded. The starting inventory is 85 active requirements, 112 done, 12 canceled and that one deferred requirement through this ID. Preserve completed behavior and archived history; this does not reopen canceled assignments or authorize unrelated higher IDs.
2. Order work by actual dependencies, refining one requirement at a time before implementation. The first proposed batch is R-0122, R-0128, R-0130, R-0131, R-0135, R-0137, R-0138, R-0145, R-0146 and R-0181; dependency review may reorder it. R-0129 waits for its native prerequisites R-0150/R-0153/R-0154 and remains in the authorized scope. Count requirements, not worker subtasks, toward each ten-item acceptance boundary. R-0074 waits for its remaining native/skill consumers despite its accepted roster prerequisites.
3. Use Claude Code through [Headroom](../ai/headroom.md) for bounded implementation, tests and suitable supporting edits. For the same task use Haiku medium, one targeted Haiku repair, Sonnet, then Opus; Codex may take over after four unsuccessful authoring attempts. Diagnose setup failures separately. A subscription-limit interruption waits for reset and is not an implementation failure or permission to switch executors. Preserve the task, evidence, work and cumulative execution budget.
4. After each coherent implementation change or repair, run the complete unit/model JUnit selection and approximately five relevant UI scenarios in Docker/Xvfb. Include affected scenarios and stable player-path smoke coverage; five is not a cap when risk requires more. Record actual selections and counts. Required formatting, source-contract checks and documentation checks remain in force.
5. After each ten implemented requirements and the final incomplete batch, run all required local suites on the final source state. Diagnose and repair failures; a complete rerun with zero failures, errors or skips is required for acceptance. Keep requirements pending until that acceptance, then mark done, commit and push `main`. This is the batch application of the [local acceptance policy](../publishing.md#local-acceptance-policy), not permission to treat targeted checks as final acceptance.
6. Do not wait for, diagnose or repair remote CI or verify publication in this task. Existing workflows remain configured. This instruction supersedes earlier batch-specific CI-waiting language. Use the [completion runner](../ai/completion-callbacks.md) for long jobs and waits without repeated model polling; inspect actual evidence after the callback.

5. First batch accepted locally on 2026-10-20: R-0122, R-0128, R-0130, R-0131, R-0135, R-0137, R-0138, R-0145, R-0146, R-0181. All ten are now `done`; [full test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16990) records 2,742 model/unit and 440 UI/support checks with zero failures/errors/skips. Remaining authorized requirements continue in dependency order; R-0207 remains excluded.

2026-10-21: The second ten requirements (R-0183, R-0150, R-0153, R-0152, R-0151, R-0139, R-0140, R-0141, R-0142 and R-0091) are complete after [full local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17070): 2,968 model/unit and 465 UI/support tests, zero failures/errors/skips. R-0207 remains excluded.

2026-10-23: The sixth ten requirements (R-0185, R-0178, R-0186, R-0188, R-0187, R-0189, R-0190, R-0192, R-0191 and R-0169) are complete after [full local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17397): 3,793 model/unit and 610 UI/support tests, zero failures, errors or skips. This brings the authorized scope to 60 of 85 complete; R-0207 remains excluded.


## Authorized remaining dependencies — 2026-10-24

1. The user extended the active implementation scope to R-0220 and R-0221 so R-0216 and R-0209 can be completed. R-0207 remains excluded.
2. The user confirmed destruction of an unarmed colonist and wagon defeated by a European outside a colony; R-0211's question is resolved in the authoritative combat rules.
3. R-0220 is selected first. The geographic extent of R-0221 is being clarified while independent work continues. All existing per-change tests, two-worker complete local acceptance, formatting, review, documentation checks and authorized commit/push requirements remain in force.

4. Update 2026-10-24: R-0220 is locally accepted with its paired checkpoint journey and current precommit smoke gate. The user's subsequent instruction selects R-0261, R-0262 and R-0263 next under the amended testing/development policy. Unfinished earlier requirements remain tracked; R-0207 remains excluded.


## Top-toolbar visual exploration — 2026-10-25

1. [R-0273](done/R-0273.md) captures ten hand-drawn icon/label families and a styled colony dropdown under [A03](areas.md#a03). Status is `done`: selected 07B — Přirozený rukopis is implemented and locally accepted, with localized labels, hover/focus explanations, native colony navigation and seasonal artwork. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18183) records targeted UI checks, visual review and the required precommit gate; remote publication is not claimed. Seasonal accent selection depends on A04; existing political action rules remain with A10.

## Selected terrain artwork — 2026-10-25

1. [R-0274](done/R-0274.md) is complete locally: A03 owns the user-selected 14 terrain and 12 resource symbols, shared by the map and reference. A05 supplies existing identities and rules. Acceptance is recorded in the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18170).

## Single-stroke menus — 2026-10-25

1. [R-0276](done/R-0276.md) implements user-selected visual proposal 1 for context menus and the same selected-row frame in the main-screen colony dropdown. It follows R-0271/R-0272/R-0273 under A03 and is complete locally; the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18209) records acceptance and screenshots.

## Sparse terrain and living water — 2026-10-25

1. [R-0277](done/R-0277.md) completed the selected A03 terrain colour/decorative-density proposal locally using A05 identities and the existing animation clock. The refined frequencies and attribute priority are agreed; acceptance is recorded in the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18240).

## Horizontal toolbar refinement - 2026-10-25

1. [R-0278](done/R-0278.md) implements the user-selected icon/name horizontal variant and visibly freehand frames under A03. Existing R-0273 actions and R-0276 dropdown behavior remain authoritative. The refined heavier strokes and compact spacing are complete locally after nine targeted checks, screenshot review and the 4,748-check mandatory gate; see the [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18252).

## Compact unit context menu — 2026-10-25

1. [R-0279](done/R-0279.md) follows R-0276 under A03: the selected compact preview has a plain nonselectable unit heading, one divider immediately below it, and tighter command spacing. Local implementation and acceptance are complete; results and screenshots are in the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18285).

## Colony markers at actual map scale — 2026-10-25

1. [R-0280](done/R-0280.md) captures ten compact colony-marker families under A03, with A05 visibility and A07/A09 population/fortification dependencies. The [comparison](../graphics-colony-proposals.md) uses the supplied screenshot and 45 px tiles. The user selected B — Do hloubky for implementation, with 1–3 / 4–7 / 8+ residents and defense independent of population. Implementation and local acceptance are complete; [verification evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18345) records the tested selection and results.

## macOS title bar — 2026-10-25

1. [R-0281](done/R-0281.md) aligns the native window title bar with the cream game background under A03, retaining native controls. The user rejected the native title-bar color on 2026-10-27. The JavaFX configuration checks passed, but the visible outcome was incorrect. The user canceled this requirement on 2026-11-02; see the [current evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7584).

[R-0282](done/R-0282.md) — stationary question marks on unexplored map; implemented and locally accepted on 2026-10-25. See the [verification evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18356).

## One-row game toolbar — 2026-10-25

1. [R-0283](done/R-0283.md) keeps the map toolbar in one row under A03: all names disappear together when the localized actions no longer fit, and return when space becomes available. The icon row sets the minimum usable window width. Local acceptance passed 14 targeted checks, screenshot review and the 4,748-check mandatory gate; see the [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18313).


## Unit help reference — 2026-10-25

1. [R-0284](done/R-0284.md) adds Units / Jednotky to the existing illustrated help under A03. All 35 current unit types share localized names, existing artwork, model-derived movement, transport, purchase and expertise properties, plus equipment and role explanations. Local acceptance is complete; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18328) records targeted, visual and mandatory checks. Publication is unverified.


## Unit map artwork proposals — 2026-10-25

1. [R-0285](done/R-0285.md) completed A03 unit artwork with A05 identity/visibility, A07 profession and A09 equipment/damage dependencies. The user selected **09 — Lehký pohyb** from the [ten-family gallery](../graphics-unit-proposals.md). All 35 types and five equipment/damage variants now use its strong outlines; implementation and required [local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18386) are complete. Status: `done`. Remote regression and publication remain independently unverified.


## Main-screen panel separators — 2026-10-25

1. [R-0286](done/R-0286.md) applies the user-selected thin freehand separators under A03, reusing the toolbar frame at the same stroke scale. Implementation and local acceptance are complete: seven targeted checks, visual review and the 4,757-check mandatory gate passed. Status: `done`. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18397) records results separately from publication.


## Map meets panel separators — 2026-10-25

1. [R-0288](done/R-0288.md) removes the light strip between the map and its three surrounding freehand separators under A03. Implementation and local acceptance are complete: seven targeted checks, actual EN/CZ screenshot review and the 4,759-check mandatory gate passed. Status: `done`. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18418) records acceptance independently from publication.

## Low rolling waves — 2026-10-26

1. [R-0289](done/R-0289.md) applies selected proposal 04 as four thin rolling-wave frames and keeps eligible High Seas marked at 100%, including static views. A03 owns appearance; A05 identity/visibility and A04 timing/Continue are reused. Status: `done`. All 31 targeted checks and the 4,761-check mandatory model/JUnit and smoke gate passed; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7918) records local acceptance separately from remote publication.

## Hand-drawn question marks — 2026-10-26

1. [R-0296](done/R-0296.md) implements selected variant A under A03, requested on 2026-10-26. Status is `done`; variant A passed local acceptance, including 20 targeted checks and the 4,775-check mandatory gate. Existing R-0282 placement and exploration behavior remain unchanged.

## Compact opening menu — 2026-10-26

1. [R-0297](done/R-0297.md) implements the selected single-column proposal under A03. Status: `done`. The menu reuses the actual toolbar frame and control dimensions, adds two title waves and preserves existing actions. Ten targeted checks and all 4,775 required model/JUnit/smoke checks passed; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18450) remains separate from publication.

## Curved river proposals — 2026-10-26

1. [R-0300](done/R-0300.md) captures five river appearance proposals and the required placement of bonus icons above rivers. Primary area A03; A05 river/resource identity and visibility, A07 unchanged yields. The user selected variant 2, **Ručně kreslené koryto**, for implementation. Status: `done`; targeted and mandatory local acceptance passed, with [actual evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7812).
2. [R-0304](done/R-0304.md) captures the follow-up for longer bends closer to that reference and natural coastal mouths, with four visual examples. Status: `done` by the user’s decision on 2026-10-31; A03 owns appearance, with A05 terminal-placement/visibility and unchanged A07 outcomes. The existing dry coastal buffer remains a refinement dependency.

## Generated river placement (2026-10-26)

1. [R-0301](done/R-0301.md) corrects generated-world rivers under A05, with A02 setup and A03 visible-map dependencies. The selected rule excludes hills, mountains and every square touching water, including diagonally; sources and ends obey the same rule. Implementation and local acceptance are complete; see the [verification evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18556).

## Bundled free-play geography (2026-10-26)

1. [R-0302](done/R-0302.md) applies inland-river placement and enclosed-lake geography to all fixed new-game templates under A05, with A02/A03/A07 dependencies, preserving expedition/colony locations and resource stock. The [map catalogue](../free-play-maps.md) exposes the four templates. Local acceptance is complete; see the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18567).

## Shared in-game screen frame (2026-10-27)

[R-0307](done/R-0307.md) applies the user's toolbar/content/status layout to the
in-game screens, Congress and help. The existing game actions and navigation
remain owned by their current requirements; acceptance is recorded in the
[functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18581).

## Shared action buttons (2026-10-27)

1. [R-0316](done/R-0316.md), primary area A03, applies the existing main-menu paper
   style and meaningful icons to every application-owned action button from
   one shared implementation. Status: `done`; local acceptance passed on
   2026-10-27. Cross-area dependencies preserve screen actions,
   quantities, persistence and navigation. See the
   [verification evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19004).

## Local timeout evidence (2026-10-27)

1. [R-0317](done/R-0317.md), primary area A01, adds bounded diagnostic evidence
   around Docker preparation/cleanup timeouts and identifies the failed phase
   in completion notices. Status: `done`; local acceptance passed.
   No gameplay behavior or acceptance limit changes. See the
   [operating contract and evidence](../ai/completion-callbacks.md#timeout-evidence-2026-10-27).

## Screen design alternatives (2026-10-27)

1. [R-0321](done/R-0321.md), primary area A03, captures three proposed layouts for each
   of ten in-game screen families: statistics, goals, Congress, Europe, colony,
   trade, turn reports, relations, help and settings. Status: `done` by the user’s decision on 2026-10-31. The user selected Atlas on 2026-10-27.
   [R-0323](done/R-0323.md) implements Statistics first; other screens remain separate
   refinement steps. A06/A07/A08/A10 retain their
   rules and data, and A01 retains settings/navigation responsibilities.

## Hand-drawn modal outlines (2026-10-27)

1. [R-0322](done/R-0322.md), primary area A03, implements the selected single hand-drawn
   contour and opaque interior with transparent surroundings across application
   modals. Status: `done`. Existing buttons and interactions
   remain unchanged. See [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7138).

## Statistics Atlas (2026-10-27)

1. [R-0323](done/R-0323.md), primary area A03, implements the selected Atlas layout
   for Statistics with all twelve existing views, real chart history, keyboard
   access and refreshed reopening. Status: `done`. Local acceptance passed; see
   [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7074).
   Other screen families from R-0321 are outside this step.

## Full-window Help (2026-10-27)

1. [R-0324](done/R-0324.md), primary area A03 with A01 navigation, moves the existing
   Help content into the main game window like Goals. Status: `done`.
   Local acceptance passed for search, keyboard access, reference tables,
   resizing and unchanged game state. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7001).

## Help refinement (2026-10-27)

1. [R-0325](done/R-0325.md), primary area A03 with A01 frame/navigation, implements the
   selected **Přímá úprava**: title in the toolbar, no shared outer frame,
   search above the left index and a taller article, with hand-drawn native
   controls. Status: `done`; local acceptance is recorded in the
   [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6895).

## Clean status line (2026-10-27)

1. [R-0327](done/R-0327.md), primary area A03, implements the selected Čistá linka:
   hover context, a smaller gold icon with consistent ink weight, the treasury
   amount and AD/year. A04 and A06 retain date and treasury rules.
   Status: `done`. Implementation and required local acceptance are complete;
   [test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6963) records
   the results. Remote regression and publication remain independently verified.

## Coast join analysis (2026-10-28)

1. [R-0330](done/R-0330.md), primary area A03 with A05/A04 dependencies,
   removes short dark coast seams. Status: `done`; implementation and required
   local acceptance completed on 2026-10-28.

   [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6667) records the

   checks and actual screenshots; remote publication remains independently
   verified. [Comparison and implemented scope](../graphics.md#pobrezni-spoje-2026-10-28).

## Help background (2026-10-28)

1. [R-0328](done/R-0328.md), primary area A03 with A01 frame ownership, matches
   Help's middle background to the ivory header/footer using Help-local CSS.
   Status: `done`. The user explicitly requested implementation and push without
   tests; runtime appearance is unverified. The [evidence](../publishing.md#r-0328-help-background-implementation-2026-10-28)
   records that task-specific waiver, separate from the earlier proposal checks.

## Help frames without stripes (2026-10-28)

1. [R-0329](done/R-0329.md), primary area A03 with A01 frame/control ownership,
   implements the user's selected hand-drawn inner frames and plain topic rows.
   Sand selection, underline, table headings and rules remain. Status: `done`.
   Local acceptance passed 4,782 model/JUnit, 17 targeted and 21 smoke/support checks;
   [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19369).
   The original [prototype evidence](../publishing.md#r-0329-help-border-proposals-2026-10-28)
   is separate from runtime acceptance.

## Congress founder cards (2026-10-28)

1. [R-0331](done/R-0331.md), primary area A03 with A10 Congress rules and A01
   navigation, implements the selected card proposal using the game's shared
   hand-drawn controls and line artwork.
2. Status: done. Local acceptance passed 4,782 model/JUnit tests, 15 targeted
   UI/source-contract checks and 21 fixed smoke/support checks, without
   failures, errors or skips. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6752).
3. Remote regression and publication remain independently verified workflows.

## Congress in the main window — 2026-10-28

1. [R-0332](done/R-0332.md), primary area A03 with A01 navigation and A10 Congress
   rules, keeps the approved cards in a standalone screen like Help. The user
   selected variant 1 and authorized implementation and push.
2. Status: done. Local acceptance passed 4,782 model/JUnit tests, 16 targeted
   UI/source-contract checks and 21 fixed smoke/support checks, with no failures,
   errors or skips. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6601).

## Explicitly requested parallel Docker tests — 2026-10-28

1. [R-0333](done/R-0333.md), primary area A01, records the user's standing instruction:
   a brief explicit parallel-run request authorizes preparing an isolated test
   environment without repeating approval or setup questions. Default runs remain serial.
2. Status: done. Documentation-only scope; the procedure preserves other jobs, completion
   callbacks and all existing acceptance gates. [Evidence](../publishing.md#r-0333-parallel-test-instructions-2026-10-28).

## Evropský přístav — 2026-10-28

1. [R-0335](done/R-0335.md), primary area A06, implements the selected Námořní skicář, long stone quay, four independent scrollbars and goods set 09 — Olivové pobřeží.
2. Status: done. The agreed harbor and shared goods icons are implemented; model, targeted UI and fixed smoke acceptance passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6581).


## Ploché bedny a průhledné lodě — 2026-10-28

1. [R-0336](done/R-0336.md), primary area A06, captures the accepted flat ochre crate fronts, transparent ship selectors, blue sky, cream market and voyage context menus after R-0335.
2. Status: done. The selected variant is implemented and locally accepted: model/JUnit, targeted UI, fixed smoke and documentation checks passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6566).


## Společné kreslené posuvníky — 2026-10-29

1. [R-0338](done/R-0338.md), primary area A03, makes the Help scrollbar the common default for both orientations and shows the four Europe bars only when their lists overflow.
2. Status: done. The shared styling and native overflow controls passed model/JUnit, targeted UI and fixed smoke acceptance. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6549).

## Congress keyboard shortcut — 2026-10-29

1. [R-0339](done/R-0339.md), primary area A01 with A03 context-help text, adds K
   to open Congress and advertises it in English and Czech like Europe (E).
2. Status: done. Local acceptance passed 4,783 model/JUnit, 8 targeted UI/source-contract
   and 21 fixed smoke/support checks without failures, errors or skips;
   [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6509).

## Harbor palette proposals — 2026-10-29

1. [R-0340](done/R-0340.md), primary area A03, provides seven illustration-only palette alternatives matching the main map while preserving shared UI and goods colours. Status: done for proposal delivery; it does not authorize runtime implementation.

## Selected warm harbor palette — 2026-10-29

1. [R-0343](done/R-0343.md), primary area A03 with A06, implements the user's subsequent selection of palette 7 and removes the immigration label's cream background. Status: done; local acceptance is recorded in [the functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6439).

## Centered game-view bar contents — 2026-10-29

1. [R-0342](done/R-0342.md), primary area A03, applies the user-selected maximum width of 1440 logical pixels to both bars, with full-width backgrounds and map.
2. Status: done. Implementation and local acceptance are complete; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6472).

## Europe action labels — 2026-10-29

1. [R-0347](done/R-0347.md), primary area A03, fills the missing Buy units / Koupit jednotky label and verifies wide/narrow EN/CZ toolbars. Status: done. Local acceptance is recorded in the [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19489).

## Společné okraje evropského přístavu — 2026-10-29

1. [R-0348](done/R-0348.md), primary area A03, implements the approved alignment preview: left harbor headings and cargo share the bars' content edge; evenly spaced goods reach both edges.
2. Status: done. The approved alignment and local acceptance are complete; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19498).

## World minimap — 2026-10-30

1. [R-0350](done/R-0350.md), primary area A03, captures a world minimap at the top of the right sidebar: click navigation, a viewport rectangle, terrain colors and concealed unexplored areas. Status: done. The selected strongly inked overview is implemented and locally accepted; [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6392). The galleries remain design history.

## Colony workspace — 2026-10-30

1. [R-0349](done/R-0349.md), primary area A03 with A07/A06/A10 dependencies, implements the selected Clean Line colony workspace. Status: done; implementation and required local game acceptance are complete. The selected design preserves model rules and existing cargo/job operations; [results and test-environment limits](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6333).

## Minimap drag navigation — 2026-10-30

1. [R-0355](done/R-0355.md), primary area A03 with A05, adds continuous primary-button drag navigation to the existing world minimap. Status: done. Native dragging, click/keyboard navigation, readable EN/CZ hints and unchanged gameplay are locally accepted; [results](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6274).

## Colony tile selection — 2026-10-30

1. [R-0354](done/R-0354.md), primary area A03, unifies the colony tile-selection frame with the main map. Status: done; implementation and local acceptance are complete. See [test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6299).

## Native colony map scale — 2026-10-30

1. [R-0358](done/R-0358.md), primary area A03 with A07 job-assignment dependencies, fixes the surrounding map at the main map’s 45 px tile scale. Status: done; implementation and local acceptance are complete. See [test evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6263).

## Production icon proposals — 2026-10-30

1. [R-0363](done/R-0363.md), primary area A03 with A07 meanings, supplies three vector alternatives each for bells, crosses and hammers. Status: done. This scope delivers proposals only; later selection and runtime integration remain separate. [Gallery](../graphics.md#zvony-krize-a-kladiva-tri-navrhy-30-rijna-2026).

## Selected production icons — 2026-10-30

1. [R-0365](done/R-0365.md), primary area A03 with unchanged A07 production meanings, integrates Z3, K3 and M3 from the proposal gallery. Status: done. The user explicitly waived smoke tests for this delivery; model/JUnit, targeted UI and documentation acceptance passed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19526).

## Compact colony building proposals — 2026-10-30

1. [R-0366](done/R-0366.md), primary area A03 with unchanged A07 production meanings, delivers three compact layout alternatives, including production beside the building. Status: done; visual and documentation acceptance passed. [Gallery](../graphics.md#kompaktni-budovy-tri-navrhy-30-rijna-2026). Selection and game implementation remain separate.

## Building alignment proposals — 2026-10-30

1. [R-0367](done/R-0367.md), primary area A03 with unchanged A07 production meanings, adds centered and right-aligned building groups with production at the right edge. Status: done; visual and documentation acceptance passed. [Gallery](../graphics.md#zarovnani-budov-dva-navazujici-navrhy-30-rijna-2026). Game implementation remains separate.

## Left-aligned building proposal — 2026-10-30

1. [R-0368](done/R-0368.md), primary area A03 with unchanged A07 meanings, adds left-aligned building/name/worker content and a separate right-aligned production column. Status: done; visual and documentation acceptance passed. [Gallery](../graphics.md#obsah-vlevo-produkce-vpravo).

## Production beside the building — 2026-10-30

1. [R-0369](done/R-0369.md), primary area A03 with unchanged A07 meanings, moves production directly beside the illustration in the left-aligned proposal. Status: done; visual and documentation acceptance passed. [Gallery](../graphics.md#zbozi-hned-vedle-budovy).

## Building spacing comparison — 2026-10-30

1. [R-0370](done/R-0370.md), primary area A03 with unchanged A07 meanings, compares the latest proposal with two tighter vertical spacings simultaneously. Status: done; visual and documentation acceptance passed. [Gallery](../graphics.md#tri-velikosti-svislych-mezer-vedle-sebe). Game layout selection remains separate.

## Selected compact colony buildings — 2026-10-30

1. [R-0371](done/R-0371.md), primary area A03 with unchanged A07 rules, implements the selected **Trochu těsnější** variant. Status: done; model, targeted functional, visual and documentation acceptance passed. Smoke was explicitly omitted for this request. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6186).

## Colony production in the goods row — 2026-10-31

1. [R-0372](done/R-0372.md), primary area A03 with existing A07 rules, adds hammers, crosses and bells to the bottom goods row as non-transportable production and removes the upper summary and town-commons sentence. Status: done under the explicit UI/smoke exception; model, source-contract and documentation checks passed. UI execution and visual acceptance are not claimed. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6176).

## Colony cargo depot — 2026-10-31

[R-0373](done/R-0373.md) names and orders the shared ships/wagons depot above people outside town. Existing cargo crates and transfers are reused. Committed under the user's explicit no-tests exception after compilation and source/documentation review; runtime and visual behavior remain unverified. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6169).

## Colony UI verification and repair — 2026-10-31

[R-0374](done/R-0374.md), status done, verifies the colony player journeys after R-0372/R-0373. Local acceptance passed: 4,801 model/JUnit checks, 362 selected UI checks and 21 smoke/support checks; repairs preserve agreed rules. Known repeated-start memory and compact-label limitations are recorded in the evidence. [Execution evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6086).

## Mapové plánování obchodních tras — 2026-11-01

1. [R-0395](done/R-0395.md), primární oblast A06, související A03/A01/A05/A04. Status: new. Zachycuje mapový režim tras, detail v pravém panelu, zakládací tlačítko z detailu kolonie v hlavní herní liště režimu tras a automatickou nejrychlejší cestu podle pohybové ceny (vůz po pevnině, lodě po moři). Všechny vypočtené cesty zobrazí ručně působící křivky přibližně středy dlaždic. Doplněn šedý náhled dostupné pozemní i námořní varianty bez dopravce, stabilní výběr jedné optimální cesty a Evropa jako zastávka v high seas. Otevřené otázky jsou zodpovězené; implementace není zahájena a technická příprava zbývá.

## Jednorázová plavba Go to — 2026-11-02

1. [R-0396](done/R-0396.md), primární oblast A05, závislosti A03/A01/A04/A06. Status: new. Objectives (O) uvolní G pro výběr Evropy nebo vlastního přístavu, trvalou plavbu a jednorázové zprávy Turn reportu o příjezdu či přerušení. Nabídka kolonií přejde na I bez Shiftu; P zůstává orání. Otevřené otázky jsou zodpovězené; implementace nezahájena a technická příprava zbývá.

## Upozornění před koncem tahu — 2026-11-02

1. [R-0398](done/R-0398.md), primární oblast A04, závislosti A03/A07/A05. Status: new. Společný dialog při každém Next turn shrne aktuální upozornění, umožní návrat či otevření kolonie a vědomé pokračování. První kontrola pokrývá nečinné kolonisty bez práce a zaměstnávajícího rozkazu; vyčerpaný pohyb je nevylučuje, cestující na lodi se nezahrnují. Posouzení pozastavených a zablokovaných rozkazů zbývá otevřené. Implementace není zahájena.


## R-0425 — Jediné spojení obchodní trasy

1. [R-0425](done/R-0425.md), primární oblast A06, související A03/A05/A04. Status: done. Rovnocenné cesty tam a zpět sdílejí jedinou kreslenou čáru za druh dopravy; skutečně rozdílné optimální cesty zůstávají pravdivě zobrazené. Lokální přejímku a rozsah vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20214).

## Rychlost posunu mapy WASD — 2026-11-08

1. [R-0431](done/R-0431.md), A03 se závislostmi A02/A01, přidává uložený posuvník rychlosti WASD; devět poloh, výchozí 2 zachovává dosavadní rychlost. Stav a přejímku vlastní požadavek a funkční evidence.

## Souhlas vrstev při scrollování mapy — 2026-11-09

1. [R-0434](done/R-0434.md), A03 se závislostí A05, opravuje posun kamery mezi vykreslením terénu a mlhy. Status: done; model/JUnit, cílené Docker UI a smoke prošly. [Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20474).

## Developer map editor — 2026-11-09

1. [R-0435](done/R-0435.md), primary A02, related A01/A03/A04/A05/A08. Status: done. Developer-only editor creates ocean worlds, edits terrain and native settlements, configures the national expedition and saves/reopens/plays authored scenarios. Local acceptance passed 5,111 model, 56 targeted UI and 21 smoke/support checks; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20443).


## Přehled uložených her podle souborů — 2026-11-09

1. [R-0436](done/R-0436.md), status `done`, A04 s vazbou A03: katalog čte pouze přímé soubory `saves`, přehled nemá filtr a vlevo ukazuje celé názvy souborů. Podrobnosti vybrané hry jsou vpravo. Lokální modelové, cílené UI a smoke ověření prošlo; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20451).

## Průvodce generovaným světem — 2026-11-09

1. [R-0437](done/R-0437.md), status `done`, A02 s vazbami A01/A03/A04: schválený dvoukrokový průvodce, čtyři velikosti, tři rozložení pevniny a textový seed. Implementováno a lokálně ověřeno 2026-11-09; výsledky vlastní funkční evidence.


## Samostatné zelené značky potvrzení a zrušení — 2026-11-10

1. [R-0445](done/R-0445.md), status `done`, A03 s vazbou A05/A06: implementovány a lokálně ověřeny právě dvě značky z varianty „1 — Soft corners“, bez papírového podkladu a bez textů vložených do náhledu; zachovat existující popisky a akce tlačítek.

## Společné radiobuttony — 2026-11-10

1. [R-0450](done/R-0450.md), status `done`, A03 s vazbou A02: výchozí vzhled všech radiobuttonů odpovídá Nastavení, včetně nabídky Goto otevřené klávesou G. Implementováno a lokálně ověřeno; výsledky vlastní funkční evidence.

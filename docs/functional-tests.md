# Funkční testy

Před změnou najděte [hráčskou cestu a její očekávání](use-cases.md#jak-seznam-pouzivat).
Podle nich vyberte scénáře, které změnu ověří. [Pravidla místní přejímky](publishing.md#local-acceptance-policy)
určují, co musí projít před commitem. [Výsledky úplné regrese](test-results.md)
se vztahují vždy ke konkrétní revizi.

## Co vyžaduje každá změna


| Druh změny | Povinné pokrytí |
| --- | --- |
| Nová funkce nebo změna pravidla | Doplnit nebo upravit pojmenovaný scénář `TC_...`, který provede akci přes UI a ověří herní výsledek. Výpočty a hraniční případy doplnit do modelových testů v `akropia-game`. |
| Oprava chyby | Přidat reprodukční kroky a očekávaný správný výsledek; ověřit, že test zachytí původní chybu a po opravě projde. |
| Obrázky, CSS, rozměry, rozmístění nebo popisky | Zachovat očekávané herní výsledky a provést dotčené funkční scénáře. Ověřit také skutečný obraz, klikatelnost, výběr a klávesové ovládání podle [UX pravidel](ux.md). |
| Sdílené tlačítko, dialog, ovládání mapy nebo page object | Najít všechna použití a pokrýt související scénáře; před commitem projít [smoke bránou](#pre-commit-smoke), úplnou regresi provede GitHub Actions. |

Před úpravou uvést dotčená pravidla a konkrétní ID scénářů. Pokud stávající
scénář už přesně ověřuje zachovávané chování, stačí doložit jeho úspěšný běh;
není třeba mechanicky měnit testový soubor. Nové nebo změněné chování musí
mít nové či změněné očekávání ve stejném commitu jako implementace.

U změny pravidel popsat starý a nový očekávaný výsledek a důvod změny.
U pouhé změny vzhledu se očekávané zásoby, tahy, pohyb, příkazy a stav světa
nemění. Selhání se řeší opravou aplikace nebo skutečně zastaralého způsobu
vyhledání ovládacího prvku, nikdy odstraněním aserce, `@Disabled`, potlačením
výjimky, přidáním retry nebo výběrem tagu, který scénář vynechá.

## Stálá a čitelná struktura scénářů

| Místo | Odpovědnost |
| --- | --- |
| [`org.akropia.test`](../akropia-test/src/test/java/org/akropia/test/) | Čitelný příběh hráče: příprava, kroky a explicitní volání `verify…` s očekávanými výsledky. |
| [`org.akropia.page`](../akropia-test/src/test/java/org/akropia/page/) | Vyhledání prvků, akce a čekání; oddělené pojmenované metody `verify…` pro ověření výsledků. |
| [`src/test/scenarios`](../akropia-test/src/test/scenarios/) | Reprodukovatelné uložené hry a testové nastavení. |
| [`AbstractAkropiaTest`](../akropia-test/src/test/java/org/akropia/test/AbstractAkropiaTest.java) | Společné spuštění aplikace a přístup k testovému kontextu a modelu. |

Každý scénář dodržuje stejné pořadí:

1. Krátký JavaDoc vysvětlí ověřované chování.
2. Pojmenované konstanty popíší důležitá místa a soubor výchozí hry.
3. `@Start` zavolá společné `initialize(...)` s tímto souborem.
4. Metoda `@Test` s používaným tagem načte hru přes `WelcomePage`.
5. Následují přímočaré kroky hráče a bezprostřední kontroly výsledků, oddělené
   krátkými anglickými komentáři. Závěr ověří skutečný herní důsledek.

Zachovat ID třídy `TC_nn`, vazbu `Fnn` na scénář a ID metody `TC_nn`.
Nové třídy pojmenovat `TC_nn_Fnn_popis_test`; popis metody má odpovídat tomu,
co test skutečně kontroluje. Stávající scénáře nepřečíslovávat a nepřepisovat
plošně do parametrizované tabulky, DSL, hluboké dědičnosti nebo obecných
callbacků. Kód, komentáře i názvy pomocných metod zůstávají anglicky.

Používat existující page objects, například `pressP()` a
`nextTurnAndCloseDialogs()`. Detaily vzhledu, CSS selektory a převod souřadnic
patří tam, nikoli do příběhu každého testu. Například výběr množství zboží
používá Ctrl na macOS a Ctrl+Shift na Linuxu; rozdíl řeší společný page object.
Zachovávat stabilní ID ovládacích
prvků i při výměně ikony. Nové čekání má sledovat skutečnou podmínku s časovým
limitem; náhodně prodlužované `sleep` neschovává chybu synchronizace.
U akcí více jednotek čekat na celý očekávaný výsledek: například TC01 čeká
na obě vyloděné jednotky. Tlačítko dalšího tahu se může krátce odblokovat
mezi jejich animacemi, a samo tedy dokončení celé akce nepotvrzuje.

Model lze číst pro ověření výsledku. Herní akci ale test provádí přes UI:
`unit.setActionType(...)` by v testu klávesy P obešlo právě chování, které
potřebujeme chránit. Před i po akci ověřovat tutéž jednotku. Očekávané hodnoty
odvozovat z pravidel a výchozího scénáře, nikoli z runtime konstanty testované
implementace. Fixture má měnit jen úkol, který potřebuje jiný výchozí stav;
u sdílené fixture zkontrolovat všechny její spotřebitele.

### Ověřovací metody

Aserce v balíčku `page` patří výhradně do metod `verify…` pojmenovaných podle
ověřované věci. Očekávané hodnoty dostávají jako parametry. Třídy `TC_...`
volají tyto metody přímo. Neschovávejte aserce do pomocných metod scénáře,
obecných obálek typu `verifyEquals`, akcí, getterů ani konstruktorů.

Například TC19 zavolá `colony.selectUnitFromPort(0)` a potom
`colony.verifyUnitInPortSelected(0, true)`. Ověření nekliká ani nemění stav.
Akce kontroluje technické předpoklady a čeká na dokončení gesta. Chybějící prvek
nebo nedokončené gesto musí způsobit chybu. Navigace může volat pojmenovanou
kontrolu cílové obrazovky. `FxAssert.assertContext()` slouží k vyhledávání.

[PageVerificationContractTest](../akropia-test/src/test/java/org/akropia/test/PageVerificationContractTest.java)
kontroluje zdroje pomocí JDK compiler API včetně lambd, kvalifikovaných volání
a Java `assert`. Při změnách page objects ověřte i skutečnou cestu hráče.

### Příklad ochrany orby

TC18 používá skutečný výběr kolonisty, přesun na sousední pole, konec tahu
a klávesu P. Před příkazem kontroluje dostupnou akci, jeden bod pohybu a stav
`noAction`. Po příkazu kontroluje `plowField`, nula bodů pohybu, zachovanou
polohu téže jednotky a skrytí již probíhající akce.

Samotné zmizení ikony by nestačilo: chyba by mohla ikonu skrýt, aniž by
jednotka začala pracovat. [TC15](../akropia-test/src/test/java/org/akropia/test/TC_15_F05_plow_field_test.java)
navíc ověřuje zobrazení nulového pohybu v pravém panelu. Tyto scénáře samy
neověřují délku orby, spotřebu nástrojů ani konečné výnosy pole; změna těchto
pravidel musí doplnit příslušné kroky a modelové testy.

## Spouštění a ochrana publikace

U změny pouze v dokumentaci nebo textových pokynech stačí
[kontroly dokumentace a striktní sestavení MkDocs](publishing.md#local-acceptance-policy).
Rozhoduje celý obsah commitu. U kódu, testů, grafiky, herních dat a konfigurace
sestavení, běhu nebo CI dodržujte toto pořadí z kořene repozitáře.

1. `bash scripts/ui-tests/verify.sh --model` spustí všechny modelové a JUnit
   testy v `akropia-game` včetně `ConnectorTest`. Nejdříve je odlaďte.
2. V [Dockeru s Xvfb](#docker-ui-tests) ověřte dotčené hráčské scénáře a jejich
   funkční okolí. U změny nástrojů spusťte i jejich testy. Čistě nástrojová
   změna nevyžaduje nesouvisející hráčský scénář.
3. `bash scripts/ui-tests/verify.sh --smoke` spustí [pevný výběr](#pre-commit-smoke).
4. Projděte [kontrolní seznam](#kontrolni-seznam) a zkontrolujte skutečný diff.

Agent používá pro dlouhé běhy [completion runner](ai/completion-callbacks.md#pre-commit-gate)
s UUID původního úkolu a výslovným časovým limitem. Po oznámení zkontroluje
reporty. Příklady přímých příkazů níže slouží k ručnímu spuštění.
[Zámek Dockeru](ai/completion-callbacks.md#local-docker-test-lock) chrání
ostatní běhy. Čas čekání se počítá samostatně.

### Docker UI tests

Běžné testy používají [Compose](../compose.ui-tests.yml) a
[testovací obraz](../scripts/ui-tests/Dockerfile) s JDK 25 na Linuxu amd64.
Agent předá výběr [spouštěči dlouhých běhů](ai/completion-callbacks.md#docker-tests).
Při ručním spuštění z terminálu lze vybrat například tyto dvě třídy.

```sh
python3 scripts/ui-tests/local_slot.py -- \
  docker compose -f compose.ui-tests.yml run --build --rm ui-tests \
  -Dtest=TC_06_F06_buy_and_sell_goods_test,TC_23_F16_atlantic_voyage_audit_test \
  -Dsurefire.failIfNoSpecifiedTests=false
```

Ověřte název třídy ve zdrojích. Příznak `failIfNoSpecifiedTests=false` dovoluje
závislý modul bez vybraného scénáře. V `akropia-test` musí očekávané metody
skutečně proběhnout. Profily `local` a `ci` zahrnují tagy `ci, local`.
Zachovejte i TC12 bez přípony `_test`. Nastavení jednotlivých testů se
kopírují do `akropia-test/target/test-homes/`.

[Spouštěč](../scripts/ui-tests/run.sh) kopíruje zdroje z připojeného checkoutu
jen pro čtení do čistého `/workspace` bez `.git` a `target`. Nepoužívá osobní
uložené hry ani displej hostitele. Závislosti Maven mají vlastní Docker volume.
Při problémech zkontrolujte `docker info`, případně spusťte instalovaný Docker
Desktop nebo použijte linuxovou cestu CI. Nativní macOS kontroly jsou jen pro
výslovně vyžádané ruční ověření. Platformní volbu zkratek pokrývají modelové
testy, přenositelné scénáře běží v Linuxu.

Při úpravě spouštěče ověřte příslušné nástroje pomocí
`python3 -m unittest discover -s scripts/ui-tests -p 'test_*.py'` a
`bash scripts/ui-tests/test-runner.sh`. Druhý příkaz testuje Xvfb, správu oken,
návratové kódy, oddělení zdrojů a export reportů včetně přerušení kontejneru.

### Pre-commit smoke

Smoke zahrnuje podpůrné testy mimo `TC_...` v `akropia-test` a deset konkrétních
metod z [výběru smoke.json](../scripts/ui-tests/smoke.json). Modelové testy se
neopakují. Počet podpůrných testů závisí na zdrojích. Chybějící nebo duplicitní
metoda znamená neúspěch.

| Scénář a metoda | Ověřená hráčská cesta |
| --- | --- |
| TC12 / `TC_01_start_free_game` | Start nové volné hry |
| TC83 / `TC_03_modal_buttons_keep_widths_states_and_keyboard_behavior` | Modální tlačítka, stavy a klávesnice |
| TC84 / `TC_02_rulers_keep_dragging_keyboard_endpoints_and_preferences` | Nastavení myší a klávesnicí, krajní hodnoty a uložení voleb |
| TC02 / `TC_02_embark_disembark` | Založení pojmenované kolonie a její počáteční stav |
| TC21 / `TC_01_europe_click_and_keyboard_return` | Otevření Evropy a návrat klávesnicí |
| TC21 / `TC_04_colony_click_and_escape_return` | Otevření kolonie a návrat Escape |
| TC21 / `TC_05_menu_saves_latest_position_for_fresh_profile` | Uložení aktuální pozice přes menu a Continue |
| TC07 / `TC_07_producing_goods` | Konec tahu a skutečná produkce kolonie |
| TC06 / `TC_06_moving_goods` | Nákup a prodej zboží v Evropě |
| TC23 / `TC_01_atlantic_round_trip_preserves_cargo` | Plavba přes Atlantik tam a zpět se zachováním nákladu |

Limit **420 sekund** zahrnuje přípravu po získání zámku, snímek zdrojů,
sestavení, běh testů, vyhodnocení reportů a úklid. Překročení limitu ani
neúplný běh nelze přijmout. Úspěšnou fázi lze použít znovu jen pro stejné
ověřované zdroje a stejný výběr. Smoke sám o sobě nestačí k přijetí změny.

### Úplné ověření v izolovaných skupinách

Pouze na výslovný pokyn k úplné **lokální** regresi spusťte
`bash scripts/ui-tests/verify.sh` bez volby fáze. Agent použije
[odpovídající režim runneru](ai/completion-callbacks.md#complete-local-verification).
Požadavek na opravu neúspěšných scénářů sám o sobě neznamená úplnou regresi.

- Git, Python 3.9+, Docker Engine a Compose v2 připraví jeden snímek sledovaných
  a neignorovaných nových souborů včetně místních úprav. Změny během pořízení
  snímku nebo symlinky způsobí chybu. Pozdější úpravy už výsledek nepokrývá.
- [Ověřovací skript](../scripts/ui-tests/verify.py) sestaví obraz jednou.
  Po úspěchu modelové fáze rozdělí UI třídy do dvou izolovaných skupin.
  Každá má vlastní pracovní adresář, nastavení, Xvfb a Openbox. Volba
  `--workers 1` spustí jedinou skupinu.
- Inventář vychází ze zdrojů včetně zděděných metod. U parametrizovaných
  testů se porovnávají metody, počty volání určí čerstvé XML. Dynamické a
  vnořené testy vyžadují rozšíření inventáře. Přepínač `--timings CESTA`
  používá starší XML pouze k vyvážení skupin, nikdy k vynechání nového testu.
- Výchozí `--timeout 5400` platí pro jednotlivé fáze. Volitelný
  `--total-timeout` omezí celý běh včetně přípravy a úklidu.
  [Ruční regrese v CI](development-builds.md#run-full-tests-manually) má vlastní nastavení.

### Omezení prostředí

- Xvfb dodává displej 1600 × 1200. Openbox řídí zaměření modálních oken
  a `xcompmgr -n` skládá průhledná okna. Po OK, Zrušit i Escape čekejte
  na skutečné zavření dialogu. Kontrola fokusu JavaFX sama nestačí.
- Při změně JavaFX ověřte zachytávání myši v GTK po přetažení mimo okno
  a další modalitu. TC19/17 chrání zrušení přetažení a následující přesun.
  Nastavení `glass.disableGrab` musí být shodné pro hru i testy.
- Monocle nepodporuje režim `LINK` používaný při volbě množství v TC05 a TC06.
  Pro přejímku použijte Linux Glass s `testfx.headless=false`.
- U potíží s načítáním fontů ověřte cestu k prostředkům včetně mezer a
  kódování `%20`. Kontejner používá cestu bez mezer.

## Dokončení a záznam výsledku

### Kde hledat výsledky

| Rozsah | Výstup |
| --- | --- |
| Cílené UI | `target/docker-ui/run-*/` obsahuje `maven.log`, `exit-code.txt`, logy Xvfb, Openbox a kompozitoru, XML v `akropia-test/surefire-reports/` a snímky v `akropia-test/warehouse-qa/`. |
| Model, smoke nebo úplná regrese | `target/verification/run-*/` obsahuje `manifest.json`, snímek `source/`, skupiny s logy a reporty a závěrečný `summary.json`. Rozsah je `model`, `precommit` nebo `full`. |
| Úplná regrese na main | [Veřejný přehled](test-results.md) a artefakty `test-summary-<attempt>` a `tests-functional-<attempt>` pro konkrétní revizi. |

Při přerušení uchovejte dostupné logy a reporty. Dokončená XML se zapisují
přímo do připojeného adresáře. Právě zapisovaný soubor může být neúplný.
U ověřovacího skriptu chybějící závěrečný souhrn znamená nedokončený běh.

### Kontrolní seznam

- Odpovídá snímek ověřovaným zdrojům a zahrnuje každou dotčenou cestu?
  Zkontrolujte předpoklady, hranice, odmítnutí, zrušení a případné uložení a obnovu.
- Prošly očekávané třídy a metody podle čerstvých Surefire XML bez selhání,
  chyb, přeskočení a duplicit? Nulový výběr, chybějící report, selhání
  příkazu nebo překročení limitu blokují commit.
- Prošly potřebné kontroly formátování, dokumentace a nástrojů? U vzhledu
  zkontrolujte i vykreslení a zachování herních očekávání.
- V závěrečné zprávě uveďte revizi, výběr scénářů, prostředí, skutečné počty,
  trvání, umístění reportů a neověřené části. Jednotlivé běhy a opakování
  zůstávají v automatických reportech. Do dokumentace patří změny metodiky,
  trvalé poznatky a [pokrytí scénářů](use-cases.md#jak-seznam-pouzivat).

[Noční a ručně vyžádaná regrese](development-builds.md#ci-filtering) je
samostatná kontrola. Lokální přijetí ani publikace dokumentace nepotvrzují
vydání herní distribuce. Starší odkazy na jednotlivá ověření vedou na pevnou
revizi v Gitu. Původní text lze zobrazit také lokálně příkazem
`git show a9ef0afa6:docs/functional-tests.md`.

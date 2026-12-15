# Průzkumné hraní Codexem

Samostatný projekt [`akropia-ux-test`](../akropia-ux-test/pom.xml) spouští Codex
CLI vedle skutečné JavaFX hry v Dockeru s Xvfb/Openbox. Hráč vidí snímky a ovládá
myš a klávesnici přes MCP. Jde o podložená AI pozorování, nikoli lidskou studii,
důkaz dohratelnosti nebo náhradu [funkční přejímky](publishing.md#local-acceptance-policy).

## Profily hráčů — 20. listopadu 2026

Schválené rozšíření odděluje tři profily. Každý příkaz spustí právě jeden profil;
ostatní se automaticky nespouštějí. Hráči neznají staré nálezy ani zdrojové kódy.
Společné instrukce jsou v [`player.md`](../akropia-ux-test/player.md), odlišné cíle
v adresáři [`players`](../akropia-ux-test/players/strategist.md).

| `--player` | Výchozí herní okno | Zaměření |
| --- | --- | --- |
| `strategist` | 45 minut | Zkušený hráč strategií, nováček v Akropii. Free game, skutečný cíl hry, co největší smysluplný pokrok. |
| `ux-reviewer` | 45 minut | Cesty hráče, hledání informací, nejistota při hraní a samostatná vizuální kontrola UI; bez cílového počtu tahů. |
| `beginner` | 40 minut | Běžné počítačové dovednosti bez předpokládané znalosti žánru. Objevování cíle a prvních smysluplných akcí. |

Začátečník je omezený přístup AI, nikoli model zbavený znalostí nebo náhrada lidského
nováčka. UX průzkumník eviduje i nedostupné a nestihnuté oblasti; netvrdí úplné
pokrytí všech herních stavů. Připravené pozice pro pozdní obrazovky ani automatické
navazování rozehraných kampaní tato verze nezavádí.

## Oddělené prostředí

1. Prostředí přebírá Java, Xvfb, Openbox a kompozitor ze základního UI image.
   UX image přidává vlastní entrypoint, Codex CLI, Python MCP, scrot, xdotool a
   xclip. Hra se sestaví jako spustitelný JAR na Javě 17. Hráčská fáze neobsahuje
   herní zdroje ani vývojářské návody. Chrome není potřeba.
2. Snímky obsahují skutečnou plochu 1600 × 1200; souřadnice nejsou přepočítané.
   Doručení vstupu neprokazuje jeho zamýšlený účinek. Dostupných zůstává devět
   desktopových MCP nástrojů, bez shellu, webu a pluginů.
3. Každý běh má čistý soukromý profil. Neotevírá ani nepřepisuje osobní uložené
   hry uživatele. Při normálním ukončení exportuje herní profil do výsledků.
4. Přihlašovací údaje jsou připojené jen při běhu a nevstupují do image ani ZIPu.
   Vybraný prompt se připojí samostatně pouze pro čtení. Jeden kompatibilní image
   lze použít se všemi třemi profily bez nového sestavování kvůli výběru hráče.
5. Image nese protokol nástroje `4`. Starší image bez čekání po akci a opakovaného
   použití snímků u poznámek nový runner odmítne; je nutné jej znovu sestavit a ověřit.

## UX/UI reviewer — 22. listopadu 2026

Profil `ux-reviewer` má nadále výchozí okno 45 minut, bez cílového počtu tahů.
Hraní slouží k dosažení konkrétních situací. Před hledáním zaznamená hráčův cíl,
potřebnou informaci a očekávané místo; poté skutečné kroky, návraty, přečtenou
nápovědu a to, co umožnilo pokračovat nebo zůstalo nejasné. Nenalezená informace
znamená „nenašel jsem ji na těchto místech“, nikoli důkaz, že ve hře neexistuje.

Každá dosažená podstatně odlišná obrazovka dostane samostatnou vizuální kontrolu:
hierarchie a oddělení sekcí, zarovnání, mezery, čitelnost, zalamování, barvy,
konzistence ovládání a viditelnost odezvy. Srovnání obrazovek odkazuje na oba
snímky. Vizuální očekávání hráč odvozuje z viditelné hry, nikoli z nepřístupných
projektových dokumentů. Pokrytí rozlišuje ovládání, vizuální kontrolu a pouhou
návštěvu; záznam fungujícího tlačítka sám neprokazuje kontrolu designu.

Report má čtyři skupiny: **překážky při hraní**, **hledání informací**,
**vizuální problémy UI** a **povedené interakce**. Každý nález zachovává ID,
obrazovku, cíl, očekávání, postup hledání, výsledek, dopad a screenshoty.
Doporučení je označeno zvlášť od pozorování; opakovaný problém má jedno ID
s odkazy mezi skupinami. Není předepsaný minimální počet nálezů.

Změna upravuje pouze text profilu a zachovává společný protokol poznámek,
časové rezervy, ukládání i profily `strategist` a `beginner`. Listopadové piloty
níže ověřovaly předchozí zadání; nedokládají kvalitu výstupu této úpravy.

## Dvojklik a modifikátory — 6. prosince 2026

Ovladač nabízí deset MCP operací: `screenshot`, `click`, `double_click`, `move`,
`drag`, `scroll`, `key`, `type_text`, `wait` a `record_note`.
`double_click` provede dva nativní kliky se vzdáleností 100 ms v jednom volání;
spotřebuje jednu vstupní akci a snímek vrací až po celém gestu.
Dva samostatné příkazy `click` nejsou jeho náhradou.

`click`, `double_click` a `drag` přijímají volitelné `modifiers`, například
`["ctrl", "shift"]`. Povolená jména jsou `shift`, `ctrl`, `alt` a `meta`,
bez duplicit. Modifikátory se stisknou před gestem, drží až do uvolnění myši
na cíli a poté se uvolní i při chybě vstupu. Neplatné parametry nevstřikují vstup.
Původní volání bez modifikátorů zůstávají platná. Samostatný `key` klávesu
stiskne a uvolní; nedrží ji pro následující přetažení.

Testovací plocha je Linux/X11. `alt` posílá Alt (název Option na macOS),
`meta` posílá Linux Super. JavaFX na Linuxu Super nehlásí jako `isMetaDown`;
nejde o emulaci macOS Command. Hra používá linuxová pravidla: například rychlý
nákup vyžaduje Ctrl. Tato kontrola nepotvrzuje nativní macOS.
Živá JavaFX fixture ověřuje počet kliknutí, Shift/Ctrl/Alt při kliknutí i puštění
přetaženého objektu a jejich nepřítomnost v následujícím běžném kliku.
X11 fixture zvlášť ověřuje držený Super i kombinaci všech čtyř modifikátorů
při kliku, dvojkliku a tažení a uvolnění před následujícím běžným klikem.
Samostatné stisknutí/uvolnění kláves během rozpracovaného gesta není nové API.

Každá UX relace odvozuje vlastní `openbox.xml` z konfigurace kontejneru a odstraňuje
modifikované myší zkratky správce oken. Alt + tažení tak neposouvá celé okno
místo herního objektu. Běžné ovládání titulku okna a klávesové zkratky Openboxu
zůstávají zachované; konfigurace hostitelské plochy se nemění.

### Přejímka rozšíření ovladače — 7. prosince 2026

1. Přenosné testy ovladače: 25 testů bez selhání, chyb či přeskočení.
2. Živý Docker/X11/MCP běh `20261207T072507Z-6a129d259892` na základu
   `a436ff2b2d8a096cefb396d841b2eee4ec59ba9a` prošel všemi 14 kontrolami.
   Ověřil deset dostupných nástrojů, Unicode vstup, nativní drag-and-drop,
   dvojklik, držené modifikátory a jejich uvolnění i spuštění zabalené hry.
   Výsledek: `akropia-ux-test/runs/20261207T072936Z-31eb89bf/selfcheck.json`.
   Běh trval 156,362 s; čekání na sdílený testovací zámek 269,007 s je oddělené.
3. Na aktuálním základu `9f75726b113b69b255b0d52cc2d1305fd6b25f87`
   modelová přejímka `20261207T073244Z-981395444a1e` prošla 4 986 testy
   ve 400 XML reportech, bez selhání, chyb či přeskočení (174,841 s včetně
   úklidu). Výsledek: `target/verification/run-55a6v9wi/summary.json`.
   Navazující živý běh `20261207T073554Z-4caa15e67147` znovu prošel všemi
   14 kontrolami (162,555 s); výsledek:
   `akropia-ux-test/runs/20261207T073554Z-8b0fe521/selfcheck.json`.
4. Pevný smoke/support výběr `scripts/ui-tests/smoke.json`, běh
   `20261207T073853Z-6fb1b88545c4`, prošel 24 testy v 14 XML reportech,
   bez selhání, chyb či přeskočení. Celkem 294,607 s včetně úklidu, pod limitem
   420 s; výsledek: `target/verification/run-w82nermp/summary.json`.
   Všechny přejímky na aktuálním základu používají stejné zdroje ovladače.
5. Předchozí pokusy zůstávají neúspěšné: `20261206T122036Z-fe64609b3051`
   odhalil zachytávání Alt + tažení Openboxem;
   `20261206T122642Z-c5024b9d57fb` skončil bez závěrečného reportu po chybě
   `No space left on device` při vytváření `xvfb.log`;
   `20261207T071059Z-000c21eb09b8` odhalil chybné očekávání JavaFX Meta
   pro linuxový Super. Opravená kontrola dokládá Super zvlášť maskou X11.
6. Živý test sestavoval hru s `-Dmaven.javadoc.skip=true` v dočasné kopii
   Dockerfile kvůli dříve zjištěným chybám Javadoc. Neověřuje Javadoc ani
   nativní macOS. Žádný nový dlouhý běh UX hráče nebyl součástí této přejímky.

## Úspornější interakce a poznámky — 7. prosince 2026

1. Vstupní operace `click`, `double_click`, `drag`, `move`, `scroll`, `key`
   a `type_text` přijímají volitelné `wait_after` v sekundách od 0 do 5.
   Hodnota nahrazuje dosavadní výchozí pauzu 0,25 s před výsledným snímkem.
   Například `click(x=200, y=300, wait_after=1)` provede klik, uvolní vstup,
   počká jednu sekundu a vrátí jediný výsledný snímek v rámci jedné akce.
   Snímky před akcí i po čekání zůstávají v důkazech. Neplatné čekání se odmítne
   před vstupem a nespotřebuje akci. Samostatný `wait` zůstává dostupný.
2. Hráč využívá delší čekání při předvídatelném přechodu; běžné okamžité akce
   zbytečně nezpomaluje. Nástroj nerozpoznává ustálení obrazu ani úspěch herní
   operace. Pokud výsledný snímek stále ukazuje přechod, hráč znovu počká a
   ověří viditelný výsledek. Žádné automatické dávky dalších herních akcí se
   nezavádějí.
3. `record_note` s platnou citací použije již existující snímek bez nového
   snímání plochy. Při více citacích zůstávají všechny v důkazech; pole `frame`
   pro náhled obsahuje první citované ID v lexikografickém pořadí a
   `reused_frame=true`. Čas poznámky a zbývající rozpočty jsou aktuální,
   nikoli časem pořízení snímku. Poznámka není novým pozorováním obrazovky.
   Neznámá citace se nadále odmítá; starší volání bez ID snímku stále pořídí
   nový snímek. Export a kontrola existence citovaných důkazů se nemění.
4. Společný profil vyžaduje podrobnější průběžnou poznámku jen při milníku,
   změně pochopení či plánu, novém problému nebo opuštění postupu. Opakování
   již popsaného nálezu odkazuje na jeho ID; pokrytí se zapisuje při změně
   stavu cesty, nikoli při každé návštěvě. Automatický záznam akcí pokračuje.
5. Každý skutečně pozorovaný dokončený tah si ponechává stručný číslovaný
   záznam a citaci snímku. Klidné tahy neopakují ekonomiku a strategii;
   postačí cíl dalšího tahu, očekávání hratelného stavu a potvrzení dokončení.
   Validátor stále vyžaduje souvislou řadu od nuly, pokrytí a jediný závěrečný
   záznam. Přesnost počtu tahů se nesnižuje.
6. Checkpointy pro pokračování z rozvinuté partie, cíle umožňující dřívější
   ukončení a automatické rozpoznávání dokončení nejsou součástí této změny.
   Úspora času či tokenů není zatím změřena srovnávacími hráčskými běhy.

### Přejímka čekání a úspornějších poznámek — 7. prosince 2026

1. Základ: `a190476f028e647280441a45be8f07449faa940f` plus změny ovladače.
   Přenosné testy: 28 testů bez selhání, chyb či přeskočení, včetně hranic
   čekání, pořadí uvolnění vstupu / čekání / výsledného snímku a citované
   poznámky bez snímání plochy s aktuálními rozpočty.
2. Modelová přejímka `20261207T104732Z-12b5d3278432`: 4 986 testů ve 400 XML
   reportech, bez selhání, chyb či přeskočení; 157,626 s včetně úklidu.
   Výsledek: `target/verification/run-kicug_f8/summary.json`.
3. Živý Docker/X11/MCP běh `20261207T105023Z-4fbe069c8422`: všech 16 kontrol
   prošlo, 155,980 s včetně úklidu. Ověřeno zpřístupnění `wait_after` ve všech
   sedmi vstupních operacích, opožděná reakce UI v jednom volání a poznámka
   odkazující na existující snímek bez nového snímání. Dosavadní kontroly
   dvojkliku, modifikátorů, přetažení, Unicode a spuštění hry zůstávají platné.
   Výsledek: `akropia-ux-test/runs/20261207T105024Z-c088819b/selfcheck.json`.
4. Pevný smoke/support výběr `scripts/ui-tests/smoke.json`, běh
   `20261207T105313Z-29dfae59014a`: 24 testů ve 14 XML reportech, bez selhání,
   chyb či přeskočení. Celkem 285,186 s včetně úklidu, pod limitem 420 s.
   Výsledek: `target/verification/run-gy5h4zmj/summary.json`.
   Modelové, živé a smoke ověření pokrývají stejné spustitelné zdroje změny.
5. Živý test použil dočasnou kopii Dockerfile s `-Dmaven.javadoc.skip=true`
   kvůli dříve zjištěným chybám Javadoc. Neověřuje Javadoc, nativní macOS ani
   skutečnou úsporu dlouhých hráčských běhů. Zdrojový Dockerfile tento přepínač
   nepřidává.

## Spuštění

Potřebujeme Docker, hostitelský Python, přihlášený Codex CLI s dostupným
`auth.json` a přesné ID původního Codex chatu. Model a reasoning se zachovávají
podle volby uživatele; hráčské profily nevybírají jiný model.

Nejprve technická kontrola sestavení a skutečného ovládání:

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 1800 ux -- check
```

Po callbacku zkontrolovat `result.json`, `selfcheck.json`, `session.json` a
`manifest.json`. Použít neměnné `IMAGE_ID` z tohoto ověřeného sestavení. Následující
příkazy jsou samostatné alternativy, nikoli povinná série:

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 3300 ux --   play --image IMAGE_ID --player strategist --model SELECTED_MODEL --reasoning SELECTED_REASONING

python3 scripts/codex/run.py --thread TASK_UUID --timeout 3300 ux --   play --image IMAGE_ID --player ux-reviewer --model SELECTED_MODEL --reasoning SELECTED_REASONING

python3 scripts/codex/run.py --thread TASK_UUID --timeout 3000 ux --   play --image IMAGE_ID --player beginner --model SELECTED_MODEL --reasoning SELECTED_REASONING
```

`--player` je u `play` povinný. `--seconds` může změnit herní okno na 1–7200 sekund;
`--actions` nastaví nezávislou pojistku 1–1000 vstupů (výchozí 1000). Pro vlastní
okno přizpůsobit vnější watchdog: herní okno + 300 sekund na závěr + rezerva na
přípravu a úklid. Maximální okno lze spustit s timeoutem 7800 sekund.

Herní čas začíná před spuštěním hráče, po přípravě kontejneru a startu hry. Zahrnuje
odpovědi modelu, pozorování a poznámky, proto není srovnatelný s rychlostí lidského
hráče. Posledních 120 sekund nebo 25 akcí hráč rezervuje pro uložení. Následuje
samostatný limit 300 sekund na uložení, kontrolní načtení a report, bez dalších
herních tahů. Povolení vstupů v tomto závěru nelze automaticky omezit jen na ukládání;
dodržení ověřuje reviewer z evidence. Tvrdé vypršení watchdogu zůstává neúplným během.

Runner používá [completion callbacks](ai/completion-callbacks.md) a společný
lokální Docker zámek. Zaznamenat adresář a PID, nepollovat opakovaně a po callbacku
zkontrolovat doklady. UX běhy zůstávají oddělené od model/JUnit a smoke regrese.

## Evidence a hodnocení

1. `manifest.json` uvádí ID běhu, profil, model/reasoning, herní a reportovací
   rozpočet, revizi a hash image. `prompt.md` a jeho SHA-256 zachycují konkrétní
   společné a profilové zadání včetně prefixu uložených pozic. Při použití staršího
   kompatibilního image je autoritou herních zdrojů `image_revision`, ne HEAD runneru.
2. `record_note` zachovává cíl, očekávání, pozorování, zdroj a snímek. Kategorie
   `progress` s volitelným `turn` zaznamenává rozhodnutí a skutečné přechody od nuly;
   počet kol se neodvozuje z kalendáře. Žádný profil nemá povinné minimum 40 tahů.
3. Kategorie `finding` nese text, klasifikaci `bug`, `unclear`, `contradiction`,
   `hypothesis`, `tool_error` nebo `positive`, závažnost `high`, `medium`, `low`,
   `info` a automatické ID `UX-001` atd. ID je jednoznačné společně s ID běhu.
   `bug` je hráčovo hodnocení, ne potvrzení příčiny v kódu. Počet nálezů není kvóta.
4. `coverage` uvádí obrazovku/cestu a `tested`, `visited`, `unavailable` nebo
   `not_reached`. Historie se zachovává; samotné otevření obrazovky není otestování
   všech akcí. Váhání se dokládá hledáním, návraty, pokusy nebo výslovnou nejistotou,
   nikoli délkou odpovědi modelu. Protimluv musí mít oba konkrétní podklady.
5. Poslední poznámka `session` uvádí `time_window`, `victory`, `defeat`, `blocked`
   nebo `action_limit`. Validátor kontroluje evidenci, souvislost zaznamenaných kol,
   snímky, pokrytí a rozpočet u příslušného důvodu. Platný časový průzkum může mít
   nula dokončených kol. `completed` znamená dokončený protokol, nikoli vyhranou hru.
   `ending_verified: false` a `review_status: pending` vyžadují nezávislé posouzení.
6. Hráč ukládá ruční pozice přibližně po deseti kolech, před zásadním nevratným
   krokem a na konci. Report rozlišuje potvrzené uložení a skutečné kontrolní načtení.
   Předchozí pozice ani původní evidence se nepřepisují.
7. Každý běh automaticky vytvoří `review.html`, `review.json` a `ux-results.zip`
   s reporty, časovou osou, citovanými snímky a exportovanými pozicemi. ZIP rozbalit
   celý a otevřít `review.html`; soubory `.akropia` importovat ve hře. JSON obsahuje
   kontrolní součty kopií pozic. Archiv není nezávislá přejímka a kompatibilita s
   jinými revizemi není zaručena. Neobsahuje autentizaci ani interní konverzaci modelu.
8. `actions.jsonl`, všechny původní snímky, `report.md`, `codex-events.jsonl` a
   diagnostické logy zůstávají v ignorovaném `akropia-ux-test/runs/`, mimo Maven
   clean. Pád hostitele nebo silové ukončení může zabránit finálnímu exportu.
9. Srovnávat stejný profil, revizi/scénář, model, rozpočet a podle možnosti seed.
   Měřit milníky a úspěšné cesty vedle počtu kol. Staré nálezy se neimportují do
   nového reportu jako současné chyby; potvrzení opravy vyžaduje nové pozorování.

## Přenosné a živé kontroly

```sh
mvn -f akropia-ux-test/pom.xml test
```

Přenosné testy nevolají cloud ani Docker. Ověřují volbu profilů, rozpočty,
strukturovanou evidenci, odmítnutí neúplných dokladů, bezpečné exporty a zachování
pozic. Živý `check` navíc ověřuje skutečné X11/MCP vstupy, JavaFX drag-and-drop,
strukturované poznámky a start zabalené hry. Smysluplnost odlišných profilů se
ověřuje samostatnými hráčskými piloty; samotný technický check ji neprokazuje.

# Grafické podklady a jejich použití v Akropia

## Současné zadání vzhledu

**Akropia se odehrává v době starověké řecké kolonizace Středomoří.**
Architektura, krajina, vegetace a kulturní prvky musí odpovídat
době, místu a [zobrazovanému národu](game-rules.md#greek-player-identities).
Platí to pro veškerou herní grafiku včetně návrhů, ilustrací a dekorativních prvků.

1. **Trvalé zadání potvrzené 3. listopadu 2026:** veškerá herní grafika, včetně návrhů, ikon, jednotek, budov, vlajek a rámečků, má vypadat jako kresba **černým kuličkovým perem (`#000000`), přibližně 2 logické pixely ve výsledném UI**, s jednobarevně vyplněnými plochami. Toto konkrétní zadání zpřesňuje starší obecné formulace níže; není pouze návrhem palety.
2. Ruční nepravidelnost patří do mírně nerovných křivek a drobné asymetrie, nikoli do proměnlivé šířky štětce. Obrys i vnitřní kresba používají opticky stejné pero; velké a malé varianty nemění jeho sílu jen kvůli své velikosti. U malé varianty ubírat detaily a zachovat rozpoznatelnou siluetu.
3. Výplň každé plochy je jediná barva: bez gradientů, stínování, světelných odlesků, šrafování, zrna a simulace textury papíru či látky. Náhledový list nemá přidávat efekty, které do hry nepatří. Přirozené vyhlazení hran není stínování ploch.
4. Každé grafické zadání, prompt i předání práce musí popsat prostředí hry i styl kresby. Před předložením návrhu zkontrolovat obojí. Tato pravidla jsou i v `AGENTS.md` a uživatel je nemusí znovu připomínat. Starší odlišná kresba není výjimka. Přejímka produkčního zdroje nadále vyžaduje skutečné SVG, opakovatelný export a kontrolu ve výsledné velikosti.

Budovy mají jednoduché tvary, ručně kreslené obrysy a jednobarevné plochy. [Produkční SVG](#budovy-lehky-nadhled-produkce-30-rijna-2026) používají lehký nadhled.

Od 27. října 2026 platí pro všechna aplikační akční tlačítka
[jediný papírový základ s ikonami](#jednotna-papirova-tlacitka-2026-10-27),
podle hlavního herního menu. Toto pravidlo nahrazuje starší dřevěné vzhledy
včetně dosavadních výjimek pro jednotlivé obrazovky.

Každá změna vzhledu musí zachovat herní výsledky podle
[pravidel funkčních testů](functional-tests.md). Kontrola obrázku nenahrazuje
provedení dotčených hráčských scénářů.

**Dohoda z 24. října 2026,** stanoví
společný cíl pro všechny obrazovky: kresba kuličkovou propiskou na papíře,
Playpen Sans 14 bez úpravy tloušťky písma, opticky sjednocené čáry a jednolité
vybarvené plochy z [přiložené palety](#vychozi-paleta). Nahrazuje starší
výchozí velikosti a řezy písma, návrh různých tlouštěk čar a předběžnou paletu.
Odchylku od výchozí typografie je potřeba výslovně dohodnout; dosavadní
odlišný vzhled sám o sobě není výjimkou z nového cíle.

1. Zachovat vysoký kontrast a čitelnost i v malých výsledných rozměrech.
2. Ruční charakter vytváří tvar kresby a barevné plochy. Konkrétní estetické
   volby v tomto rámci nevyžadují další schválení.

## Zdrojový formát herní grafiky

1. Nová nebo měněná herní ilustrace musí mít editovatelný zdroj SVG tvořený skutečnými vektorovými tvary. PNG smí sloužit jako odvozený export pro hru. Vložení nebo odkazování rastrového obrázku uvnitř SVG tuto podmínku nesplňuje.
2. Rastrový výstup ImageGen je vizuální předloha. Schválení vzhledu návrhu neruší požadavek na SVG zdroj. Screenshoty, dokumentační náhledy a historické předlohy mohou být rastrové; výjimku pro produkční zdroj musí výslovně povolit uživatel.
3. Před použitím existující grafiky ověřit její zdroj. Chybějící odpovídající SVG výslovně uvést a vyřešit v rozsahu změny; tiché převzetí starého rastru nepředstavuje schválenou výjimku.
4. Před dokončením ověřit úplnost zdrojů, skutečnou vektorovou geometrii bez rastrových obalů, opakovatelný export a vizuální výsledek v místě použití. Samotný úspěch herních testů nebo screenshotu zdrojový formát neověřuje. Odevzdat SVG i odpovídající runtime export a popsat postup jeho obnovy.
5. SVG není automatickou zárukou hezčí kresby ani menšího souboru. Zachovat čitelnost v herní velikosti, průhlednost, proporce a rozpoznatelnost úrovní. Škálovatelný zdroj neodstraňuje rozlišení již exportovaného PNG; pro větší runtime rozlišení je nutný nový export.

## Minimalistický grafický manuál

**Každá obrazovka Akropia působí jako kresba stejnou kuličkovou propiskou
na papíře, vybarvená jednolitými barevnými plochami. Ovládání zůstává čitelné
a přesné.**

### Kresba a společné prvky

| Prvek | Dohodnuté pravidlo |
| --- | --- |
| Čáry | Přibližně jednotná optická tloušťka odvozená od výchozího písma, tmavý inkoust, mírně nepravidelná cesta a měkká zakončení. Ruční charakter nevzniká náhodnou změnou tloušťky mezi obrázky; viz [kalibrace tahu](#stejna-tloustka-car-na-obrazovce). |
| Výplně | Jednolité barevné plochy podle [reference palety](#vychozi-paleta); část kresby může zůstat nevybarvená. Bez přechodů, stínování, lesku, texturových efektů a simulované plastičnosti uvnitř ilustrací. |
| Tlačítka | Použít stávající ovládací prvky a [papírová tlačítka](#jednotna-papirova-tlacitka-2026-10-27); při převodu musí jejich písmo, linka a barvy odpovídat společnému cíli. Vlastní skin není automatickou výjimkou ze stylu. |
| Stavy | Rozlišit běžný stav, najetí, stisk, klávesnicový fokus, výběr a nedostupnost. Fokus a výběr označit také tvarem či další linkou; nedostupnost má dohledatelný důvod. |
| Typografie | [Playpen Sans Regular 14](#typografie-playpen-sans) pro všechny texty, bez dodatečné změny tloušťky. Jiné velikosti či řezy jen jako výslovně dohodnutá výjimka. |
| Oddělení obsahu | Přednostně volným místem; kde nestačí, jemnou kreslenou linkou. Silný rám jen pro hlavní skupiny. |
| Ikony a ilustrace | Jednoduchá silueta, společný charakter obrysu, málo vnitřních detailů. Kontrolovat skutečnou zobrazovanou velikost. |
| Rozložení | Pravidelné mezery a zarovnání. Kreslený okraj nesmí zasahovat do textu ani zmenšovat klikací plochu. |

Texty a ovládání zůstávají skutečnými prvky UI kvůli překladům, zvětšení
a klávesnici. SVG slouží ilustracím, ikonám, obrysům a dekoracím.
Pravidla interakce vlastní [UX dokumentace](ux.md#spolecna-pravidla-pro-dalsi-zmeny).

### Typografie Playpen Sans

1. **Aktuální dohoda 24. října 2026:** výchozí písmo je **Playpen Sans Regular
   (400), velikost 14 logických px**. Platí pro názvy, nadpisy, popisky, dialogy,
   tabulky, vstupy, tooltipy i texty kreslené na mapě. Jiná velikost nebo řez
   vyžadují výslovnou dohodu; starší hodnoty nejsou automaticky převzaté výjimky.
2. Písmo dále neztučňovat ani neztenčovat: žádné obtahování znaků, překrývání
   barvou pozadí nebo syntetický tučný řez. CSS rodina `Playpen Sans` označuje
   přibalený Regular; `normal` pouze zachová jeho přirozenou tloušťku.
3. Text i kresba se mohou společně zvětšovat s měřítkem UI či dostupnosti.
   Základ 14 není požadavek na pevný počet fyzických pixelů na každém monitoru.

```css
-fx-font-family: "Playpen Sans";
-fx-font-size: 14;
-fx-font-weight: normal;
```

Výchozí rodinu určuje `Typography.css`. U textu kresleného na Canvas a v SVG
zkontrolujte font zvlášť. Dostupnost v JavaFX ověřuje TC85/02.

### Přibalený font v SVG a exportu

1. Podle doplnění z 19. října 2026 obsahuje všech pět SVG s textem
   (`background.svg`, `logo.svg`, `icon.svg` a referenční `screen-flow.svg`,
   `units.svg` v ponechaném `akropia-site`) Playpen Sans Light 300.
   Každý soubor má vložený WOFF subset potřebných znaků v `@font-face`;
   prohlížeč nepotřebuje systémovou instalaci ani stahování fontu.
   Copyright a OFL zůstávají také uvnitř subsetu.
2. Autoritativní plný TTF a licence jsou ve
   [fonts/PlaypenSans](../akropia-game/src/main/resources/fonts/PlaypenSans/).
   Po změně SVG textu obnovit subsety pomocí
   [svg-font.py](../scripts/graphics/svg-font.py); `--check` zjistí zastaralý
   subset a chybějící znaky jsou chyba, nikoli tichý fallback. Skript používá
   fontTools 4.60.2 pouze při tvorbě podkladů. Hra ani otevření SVG ho nepotřebují.
3. Některé grafické editory nepodporují vložený webfont. Pro nástroje používající
   Fontconfig slouží [with-fonts.py](../scripts/graphics/with-fonts.py): dočasná
   konfigurace obsahuje pouze soukromou kopii projektového Light TTF (adresář
   fontů obsahuje i další řezy), ověří přes `fc-list`, že jde o jediný dostupný
   soubor, a přes `fc-match` jeho výběr; po exportu se odstraní. Na macOS vynucuje `PANGOCAIRO_BACKEND=fc`, protože výchozí CoreText
   v librsvg izolovaný Fontconfig ignoruje. Neinstaluje nic do systému.
   Nativní Inkscape nebyl na tomto stroji ověřen; ověřen je librsvg 2.61.4.
4. `logo.svg` má výslovnou oblast a rozměr 200 × 200; nápis se vejde bez
   deformace znaků. Jeho nový export je skutečný `splash-screen.png` balený
   do hry. `icon.svg` používá standardní SVG text místo nepřenositelného
   `flowRoot`; není zdrojem distribuční ikony s kostelem. Skryté popisky atlasu
   nemění bitmapu atlasu. U historických diagramů zůstává původní rozsah stránky.
5. Od R-0389 (2. listopadu 2026) přijímá `svg-font.py` cesty konkrétních SVG
   relativně ke kořeni repozitáře; bez nich zpracuje všechny verzované SVG.
   SVG s textem bez prvku `defs` dostane `@font-face` jako první potomek
   kořenového `svg`; dříve skript takový soubor odmítl. Bez cest by běh vložil
   font i do datovaných dokumentačních návrhů, které ho dosud nemají; po změně
   konkrétního zdroje proto obnovit a zkontrolovat jen tento soubor.

```sh
python3 -m venv target/graphics-venv
target/graphics-venv/bin/python -m pip install fonttools==4.60.2
target/graphics-venv/bin/python scripts/graphics/svg-font.py akropia-game/src/graphics/logo.svg \
  akropia-game/src/graphics/icon.svg
target/graphics-venv/bin/python scripts/graphics/svg-font.py --check akropia-game/src/graphics/logo.svg \
  akropia-game/src/graphics/icon.svg
target/graphics-venv/bin/python -m unittest discover -s scripts/graphics -p 'test_*.py'
python3 scripts/graphics/with-fonts.py rsvg-convert --width 200 --height 200 \
  -o akropia-game/src/main/resources/images/splash-screen.png \
  akropia-game/src/graphics/logo.svg
```

Poslední příkaz vyžaduje `fc-match` a `rsvg-convert`. Nový testovací/exportní
postup doplňuje starší `images.groovy`; nespouští jeho nesouvisející exporty.
Před publikací zkontrolovat obraz i [funkční přejímku](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10721).

### Výchozí paleta

**Dohoda 24. října 2026:** barevnou referencí je uživatelem přiložený obrázek
`18-objevitelsky-rukopis-1 (dragged).tiff`, zde uložený jako věrný PNG převod
pro zobrazení v dokumentaci.

![Reference palety: krémový papír, písková zem, tlumené tyrkysové moře a zelené porosty](graphics-assets/explorer-manuscript-reference.png)

| Role | Barva podle reference |
| --- | --- |
| Papír a podklad textu | Světlá teplá krémová |
| Inkoust a obrysy | Velmi tmavá, téměř černá s teplým tónem |
| Zem a písek | Světlá písková až okrová |
| Voda | Tlumená tyrkysová se zeleným tónem |
| Vegetace | Tlumené zelené a olivové tóny |
| Drobné teplé akcenty | Cihlová červená, medová žlutá a okrová |
| Neutrální plochy | Tlumená šedohnědá |

1. Každá vybarvená oblast má jednu plnou barvu. Nepřebírat z reference její
   texturu, barevné přechody, stíny ani světelné efekty; uživatel je pro vlastní
   ilustrace výslovně vyloučil. Rozdílné části objektu mohou mít různé plné výplně.
2. Obrázek určuje paletu a barevné vztahy; neukládá převzít jeho rozložení
   obrazovky, texty ani velikosti ovládacích prvků. Typografii a tah určuje
   společný kontrakt výše.
3. Přesné hodnoty barev při převodu do konkrétního assetu zvolit z této reference
   a ověřit kontrast ve výsledné velikosti. Tabulka není nově změřený seznam HEX.
   Starší návrh vycházející z `colors.properties` už není cílovou paletou;
   dosavadní konfiguraci dokumentuje [technická paleta](#barvy-a-prebarvovani).
4. Význam ovládání nesmí záviset pouze na barvě. Jednolitá výplň je závazné
   výtvarné pravidlo; aktuální PNG a CSS tímto zápisem nebyly přebarveny.

### Mřížka a neprozkoumaná část mapy

**Upřesnění 25. října 2026:** zákaz přesahů
mřížky platí i pro šedou část zaobleného okraje uvnitř již objeveného políčka.
Finální překrytí mapy používá stávající kresbu hranice až po mřížce a animacích;
nevytváří nový tvar hranice ani neodhaluje terén. Dva chybné svislé tahy na
spoji dílů hranice jsou odstraněné ze zdrojového `background.svg`; export
podle [stávajícího postupu](#presne-nasledne-vyrezy-png) mění pouze
příslušné díly mlhy a nevyužité mezery atlasu. Samostatné náhledy políček
zachovávají totéž překrytí. Výsledek se kontroluje v měřítku 1×/2× a po změně
velikosti okna; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17761)
rozlišuje reprodukci chyby a dokončené ověření.

**Dohoda 24. října 2026:** hlavní herní
mapa má mít méně výraznou přerušovanou čtvercovou síť pouze na prozkoumaných
políčkách. Implementace používá tlumenou přerušovanou čáru a plnou šedou mlhu.
Cílené testy a kontrola snímků v Linux/Xvfb prošly 24. října 2026;
[průběh ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17628) rozlišuje
renderování 2× od dosud neprovedené kontroly na fyzickém HiDPI displeji.

![Reference jemné přerušované mřížky na mapě; síť v šedé oblasti se podle zadání nepřebírá](graphics-assets/tabletop-map-grid-reference.png)

1. Uživatel dodal `20-rucne-kreslena-deskovka-1 (dragged).tiff`; PNG zde
   zachovává referenci pro podobu mřížky. Společnou barevnou paletou zůstává
   [Explorer Manuscript](#vychozi-paleta), nikoli nové barevné nastavení celého
   přiloženého návrhu.
2. Mřížka je tlumená, přerušovaná a lehce ručně kreslená. Sedí na skutečných
   hranicích políček na souši i na vodě. Méně výrazného vzhledu dosáhnout barvou
   a přerušováním při zachování [společného charakteru tahu](#stejna-tloustka-car-na-obrazovce).
3. Neprozkoumané území tvoří souvislá plná teplá šedá **`#9B9486`**, zvolená
   podle dohodnuté palety. **Uvnitř neprozkoumané oblasti se mřížka nekreslí**,
   ani při posunu mapy nebo u rozhraní s prozkoumaným územím. Síť, kterou
   reference zobrazuje přes šedou oblast, se výslovně nepřebírá. Bez přechodů,
   stínování a texturových efektů.
4. „Prozkoumané“ znamená dříve odkryté území, nikoli pouze současný dohled.
   Po odchodu jednotek zůstává jeho síť viditelná; pravidla skrytých cizích
   jednotek a zapamatovaných kolonií se nemění. Použít stávající
   [rozlišení průzkumu a dohledu](architecture.md#prozkoumany-teren-a-soucasny-dohled).
5. Zachovat možnost vypnout mřížku v existujícím nastavení. Při odkrytí nového
   území, posunu, změně velikosti okna a načtení hry síť sedí na stejných
   políčkách, nezdvojuje společné hrany a nepřeblikává. Výběr, cesty a objekty
   zůstávají čitelné; změna vzhledu neodhaluje skryté informace.

### Hlavní herní obrazovka a spodní panel

**Upřesnění 25. října 2026:** spodní panel
má stejný vzhled na mapě, v kolonii i v Evropě. Sdílený styl v `Akropia.css`
určuje krémové pozadí, minimální výšku 72 px, odsazení 12/16 px a Playpen Sans
Regular 14. Rok nemá vlastní rámeček; od zlata jej odděluje jediná svislá
čára. Oddělovač popisu zůstává. Pravidlo Regular 14 platí také pro názvy
kolonií a značky činností vykreslované přímo do mapy. Sdílený výchozí font
pláten je Regular; velikost produkčních údajů v kolonii se touto změnou nemění.
Přechody mezi obrazovkami, jejich zavření a herní hodnoty zůstávají stejné.

**Dohoda 24. října 2026:** hlavní obrazovka
s mapou má působit jako skutečně jednotná ručně kreslená a vybarvená obrazovka
podle obou dodaných návrhů. Implementace hlavní obrazovky nyní sjednocuje
papírové pozadí, oddělení panelů a Regular 14 na jejích tlačítkách; původní
mapové a příkazové ilustrace zůstávají.

1. Horní ovládání, mapa, pravý informační panel a spodní stavový panel tvoří
   jeden celek. Použít Playpen Sans Regular 14, společný tah propisky a plné
   barvy z [dohodnuté palety](#vychozi-paleta). Samotný podklad s kresbou nestačí,
   pokud ovládání a panely působí jiným stylem.
2. Aktivní části jsou rozpoznatelné už v klidovém stavu: z rámu, tvaru, ikony
   nebo popisku je patrné, kde lze provést akci. Viditelný ovládací prvek
   odpovídá klikací ploše. Najetí, stisk, fokus, výběr a nedostupnost mají
   čitelné stavy; běžný informační text nemusí vypadat jako tlačítko.
3. **Spodní panel zvětšit na výšku** oproti dosavadní obrazovce při stejné
   velikosti okna. Získat prostor a svislé odsazení pro kontextový popis,
   zlato a datum s jasným členěním. Základní písmo zůstává 14 bez změny řezu.
   Delší české či anglické popisy se nesmějí překrývat s ostatními údaji.
4. Vyšší panel zapojit do rozložení; nesmí zakrývat mapu nebo její klikací
   oblasti. Ověřit menší podporované okno, změnu velikosti a měřítko UI.
   Použít minimálně 72 logických px, svislé odsazení 12 px a vodorovné
   16 px. Dlouhý popis může panel přirozeně zvýšit; zlato a datum mají
   vyhrazenou preferovanou šířku.
5. Zachovat existující herní akce, klávesnici, návraty a pravidla zobrazení
   informací. Podobu mřížky a šedého neprozkoumaného území vlastní
   [R-0261](#mrizka-a-neprozkoumana-cast-mapy). Obrázky jsou vzorem vzhledu;
   nezavádějí nové herní funkce jen tím, že mají v návrhu další ikonu.

### Rámečky a pravítko v Nastavení

Následuje záznam dosavadní implementace. Při převodu na dohodu z 24. října
2026 mají přednost aktuální [typografie](#typografie-playpen-sans),
[paleta](#vychozi-paleta) a [tloušťka tahu](#stejna-tloustka-car-na-obrazovce).

1. **Dohoda 19. října 2026:** checkboxy,
   radio buttons a oba slidery v Nastavení používají vybraný třetí návrh.
   Čtvercový nebo kruhový dřevěný rámeček obklopuje světlý střed; výběr
   označuje černá fajfka nebo tečka. Pravítko má jemné rysky a jezdec
   se špičkou a černou středovou ryskou.
2. Platí paleta dřevěných tlačítek, černá linka 2 logické px, detaily 1 px
   a Playpen Sans Light 18 podle [aktuální typografie](#typografie-playpen-sans). Tloušťka se nemění s délkou posuvníku. Najetí a stisk mění
   výplň; přerušovaný černý obrys označuje fokus. Nedostupnost tlumí vzhled.
3. Implementace přidává kresbu k nativním skinům a jejich skutečným oblastem;
   původní vstup, rozsahy, ukládání hodnot a překlady zůstávají. CSS se
   vztahuje pouze na `.settings-controls`; jiné obrazovky nejsou převzaté
   touto dohodou. Výsledky ověření patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky).

### Materiály a jejich význam

| Materiál | Použití a způsob kresby |
| --- | --- |
| Papír | Dialogy, seznamy, zprávy. Klidná světlá plocha pod textem, kreslený okraj. |
| Dřevo | Fyzické tabule, stavby a bedny. Několik tahů naznačí strukturu; bez husté textury pod popisky. |
| Látka | Vlajky a příslušnost. Jednoduchý obrys a naznačený záhyb. |
| Vosková pečeť | Potvrzení nebo splnění cíle. Rozpoznatelný symbol doprovázený textovým významem. |

Příklady charakteru kresby už poskytují moře a horizont hlavního menu,
bedny a pečeť v [katalogu podkladů](#katalog-vsech-svg-zdroju).
Dosavadní šedá plastická tlačítka nejsou cílovým vzorem této dohody.
Budoucí vizuální vzorník má ukázat paletu, písma, všechny stavy tlačítek,
jeden dialog, oddělovací čáry, ikony a materiály. Ověřit jej na hlavním menu
i informačně hustém dialogu; tento zápis samotný vzorník ani jeho přejímku nenahrazuje.

### Stejná tloušťka čar na obrazovce

1. **Dohoda 24. října 2026:** obrysy, rámečky, oddělovací čáry a ikony mají
   působit jako kresba stejnou propiskou, s přibližně jednotnou tloušťkou
   opticky odvozenou od Playpen Sans Regular 14. Tvar může být ruční, ale
   jiná obrazovka nebo velikost obrázku nemá sama měnit sílu linky.
2. Tah posuzovat v **logických pixelech výsledného UI** při stejném měřítku.
   HiDPI/Retina a uživatelské zvětšení škálují celé UI. Nejde o stejný počet
   fyzických pixelů ani milimetrů na všech monitorech.
3. Konkrétní běžný tah opticky kalibrovat vedle referenčního textu při prvním
   převodu a použít ho konzistentně. Starší pracovní stupnice detail 1,5 / obrys
   2 / zvýraznění 3 px už není výchozím zadáním. Malé ikoně raději ubrat detail
   než ji bezdůvodně kreslit jiným perem. Následující číselné příklady vysvětlují
   technické škálování; od 3. listopadu 2026 je výchozím zadáním černý tah přibližně 2 logické px podle [současného zadání](#soucasne-zadani-vzhledu).
4. Běžný tah se škáluje spolu s obrázkem: zmenšení 100 → 50 při tahu 2
   vytvoří tah 1. Další zmenšení může čáru zesvětlit, rozmazat nebo potlačit;
   naopak ponechaný silný tah může ve velmi malé ikoně slít sousední detaily.
5. SVG nabízí `vector-effect="non-scaling-stroke"`, který u podporujícího
   rendereru zachová šířku tahu při transformacích uvnitř SVG v souřadnicích
   jeho viewportu. Atribut dát na jednotlivé kreslené prvky; nedědí se.
   Nechrání následné zvětšení hotového rastru ani obecně transformaci jeho
   vnějšího kontejneru. Viz [specifikace W3C](https://www.w3.org/TR/SVG2/coords.html#VectorEffects).

```xml
<svg xmlns="http://www.w3.org/2000/svg"
     width="48" height="48" viewBox="0 0 96 96">
  <path d="M12 48 Q36 45 48 48 T84 48"
        fill="none" stroke="#292824" stroke-width="2"
        stroke-linecap="round" stroke-linejoin="round"
        vector-effect="non-scaling-stroke"/>
</svg>
```

Při viewportu 48 × 48 má tento příklad nominálně tah 2 viewportové px;
bez `vector-effect` by měl 1 px. Jde o příklad standardu, ne o důkaz podpory
v aktuálním exportéru hry. Tah musí zůstat tahem (`stroke`): po převodu
na vyplněný obrys jde o geometrii, kterou `non-scaling-stroke` neochrání.

### Export a kontrola výsledné velikosti

1. Akropia dnes používá cestu **SVG → PNG → UI**. Po exportu už PNG nezná
   tahy ani `vector-effect`; jeho zmenšení zeslabí i čáry. Samotný atribut
   v SVG proto stejnou tloušťku ve hře nezaručuje.
2. Pro každý dotčený asset zapsat zdroj, exportní velikost, cílovou logickou
   velikost v UI a roli tahu. Exportovat z SVG pro cílovou velikost; nevyrábět
   malé ikony opakovaným zmenšováním velkého PNG. Potřebuje-li drobná varianta
   méně detailů, upravit její kresbu.
3. U rastrového podkladu platí přibližně: **tloušťka v UI = tloušťka v PNG ×
   (zobrazená logická šířka / pixelová šířka PNG)** při rovnoměrném škálování.
   Například PNG široké 96 px s tahem 4 px, zobrazené na 48 logických px,
   dává tah 2 logické px. Export s `non-scaling-stroke` může ponechat pouze
   2 px i ve větším PNG; pouhé zdvojení rozlišení tak není zárukou správného
   HiDPI podkladu. Ověřit tah a nastavení konkrétního rendereru.
4. Přejímka musí porovnat SVG, exportovaný PNG a skutečné UI vedle referenční
   čáry stejné role. Zkontrolovat nejmenší používanou velikost, velkou variantu,
   základní i HiDPI měřítko, relevantní velikosti okna, světlé/tmavé pozadí,
   fokus a nedostupnost. Posoudit souvislost čáry, čitelnost a neslévání detailů;
   samotná kontrola atributu v XML nestačí.
5. Opakovatelnost exportu a evidence rozměrů patří do R-0225,
   kontrola viditelného výsledku do R-0224 a kontrola
   ovládání do R-0222. Tato dohoda je nezahajuje.
   V nynějším zápisu nebyly přegenerovány herní obrázky ani ověřen runtime.

## Jak obrázek projde od kresby do hry

### Načítání a paměťová cache

[ImageCache](../akropia-game/src/main/java/org/akropia/gui/image/ImageCache.java) při `getImage(name)` nejprve hledá již připravený obrázek v paměti. Pokud ho nemá, otevře resource `images/<name>` a vytvoří JavaFX `Image`. Opakované volání vrací stejnou instanci. Registrace aliasu také sdílí tutéž instanci; registrace stejného jména podruhé je chyba. Chybějící resource ohlásí [StreamReader](../akropia-game/src/main/java/org/akropia/gui/util/StreamReader.java).

[ImageLoaderImpl](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderImpl.java) připravuje grafiku v tomto pořadí: hlavní atlas → zelené pobřeží → ledové pobřeží → okraje neodhalené mapy → zboží → budovy → tlačítka → několik samostatných pozadí → jednotky. Pořadí je významné: například jednotky a zboží přejmenovávají výřezy vytvořené prvním loaderem.

[ImageProvider](../akropia-game/src/main/java/org/akropia/gui/image/ImageProvider.java) nabízí `getImage(name)`, `getTerrainImage(terrain)`, `getUnitImage(unit/type)` a `getGoodsTypeImage(goods/type)`. `getConstructionImage(type)` vrací `Optional<Image>`, protože pro některé typy staveb obrázek registrovaný není. Statická metoda `getRawImage` načítá resource přímo, bez této instance cache.

Samostatné obrázky mohou být načteny až při prvním použití. To, že nejsou uvedeny ve startup loaderu, proto neznamená, že je hra nepoužívá. Další cestou je JavaFX CSS; ta nepotřebuje aliasy v `ImageCache`. Uživatelské rozhraní sestavují Java třídy, v prohlédnutém repozitáři nejsou FXML soubory.

Cache nemá automatické sledování změn souborů. Přepsání PNG na disku nezmění již načtenou instanci `Image`; pro běžné ověření nového exportu je potřeba aktualizovat resources používaného buildu a hru znovu spustit.

## Katalog všech SVG zdrojů

Odkazy v této části otevírají editovatelné zdroje. **Skriptovaná vazba** znamená, že převod výslovně obsahuje `images.groovy`. **Exportní metadata** jsou uložené atributy `inkscape:export-filename` na dokumentu nebo jeho objektech. Dokládají zamýšlený výstup, ale samy nezaručují, že aktuální PNG lze přesně znovu vyrobit jedním exportem současného stavu SVG.

### Příběh výpravy a Filón

Ve skupině `guide` jsou [rodinný dům](../akropia-game/src/graphics/guide/home.svg),
[královský palác](../akropia-game/src/graphics/guide/king.svg),
[odplutí](../akropia-game/src/graphics/guide/voyage.svg) a
[portrét kapitána](../akropia-game/src/graphics/guide/philon.svg).
Lva z rodové lodi a spony najde hráč i na Aristónově pečetním prstenu.
`ScreenPrologue` přizpůsobí scénu 1200 × 520 místu v okně se zachováním
poměru stran. `DialogGuide` zobrazuje průhledný portrét 200 × 240.
[Texty a ovládání](ux.md#contextual-advice) doplňuje JavaFX podle jazyka hry.

Manifest exportuje PNG do `images/guide` s dvojnásobným rozlišením.
Z kořene projektu porovnáte výstup s herními obrázky příkazem
`python3 scripts/graphics/export-graphics.py --check guide`.

### Atlasy

| SVG | Obsah a vrstvy | Výstup a způsob použití |
| --- | --- | --- |
| [background.svg](../akropia-game/src/graphics/background.svg) | Terén, pobřeží, stromy, pole, město, jednotky a zboží. Viditelná vrstva `main`, skrytá pomocná `description`. | Skriptovaná vazba na `background.png` **648 × 432**. Loader vytvoří 96 výřezů **45 × 45** a další odvozené varianty. Podrobná mapa je níže. Metadata obsahují i staré překlepy `backgroud.png` a `backgroud2.png`; aktuální runtime jméno je `background.png`. |
| [buildings.svg](../akropia-game/src/graphics/buildings.svg) | Kresby staveb v mřížce, jedna vrstva `Layer 1`. Barevné krajní čtverce jsou součástí podkladu, nikoli registrované typy staveb. | Metadata míří na `buildings.png` **560 × 490**. `images.groovy` pro něj nemá funkci. Runtime řeže 56 buněk **70 × 70**, z nichž 30 má alias podle typu stavby. DPI na kořeni SVG a na jednotlivých objektech se liší; rozhodující je cílový rozměr a mřížka PNG. |
| [buttons.svg](../akropia-game/src/graphics/buttons.svg) | Ikony ve vrstvách `background` a `main`. | Metadata míří na `buttons.png` **200 × 200**, skriptovaný export chybí. Runtime řeže 16 buněk **50 × 50**. Obrázky jsou symboly tlačítek; rozložení, události a okolní vzhled tlačítek řeší UI a CSS. |

### Velká pozadí

| SVG | Obsah a vrstvy | Výstup a způsob použití |
| --- | --- | --- |
| [sunset2.svg](../akropia-game/src/graphics/sunset2.svg) | Scéna moře, slunce a pobřeží; vrstvy `fill` a `contours`. | Zdroj funkce `sunset()`: `sunset.png` **781 × 651**, z něj `sunset-top-line.png` **65 × 90** a `sunset-bottom-line.png` **48 × 75**. Historické menu skládalo středovou scénu a opakované kraje; současný zdroj vlastní [nové rozložení](#compact-menu-2026-11-30). |
| [sunset.svg](../akropia-game/src/graphics/sunset.svg) | Jednodušší varianta scény, jedna vrstva. Staré exportní metadata ukazují na Windows cestu k `sunset.png`. | Současná funkce `sunset()` tento soubor **nebere**; používá `sunset2.svg`. Jde o alternativní podklad bez aktuální skriptované vazby. Stejné jméno PNG v metadatech neznamená, že se používají obě SVG. |
| [europe1.svg](../akropia-game/src/graphics/europe1.svg) | Evropský přístav; `background`, skrytá `house1`, viditelná `house2`. | Zdroj funkce `europe()`: `europe.png` **780 × 624** a kraje `europe-left.png` **83 × 624**, `europe-right.png` **22 × 624**. Lodě, lidé a zboží jsou nad scénou samostatné prvky UI. |
| [europe.svg](../akropia-game/src/graphics/europe.svg) | Jiná kompozice přístavu; vrstvy `background` a `port`. | Také má metadata pro `europe.png`, ale současný skript vybírá `europe1.svg`. Tento zdroj proto nelze automaticky považovat za aktuální předlohu runtime pozadí. |
| [market.svg](../akropia-game/src/graphics/market.svg) | Tržištní tabule v krajině; vrstvy `background`, `ptak`, `lines`. | Funkce `market()` vytvoří `market.png` **700 × 598**, `market-top.png` **10 × 598** a `market-bottom.png` **65 × 598**. Poslední dva názvy jsou zavádějící: ve hře jde o levý a pravý kraj. |
| [colony-background.svg](../akropia-game/src/graphics/colony-background.svg) | Krajina s molem za obrazovkou kolonie, jedna vrstva. | Funkce `colony()` vytvoří `colony.png` **780 × 758** a tři kraje: `colony-top1.png` **65 × 203**, `colony-top2.png` **85 × 190**, `colony-bottom.png` **71 × 62**. Výrobní budovy, rámce, pracovníci a pole se doplňují zvlášť. Některá stará metadata na objektech zmiňují i `sunset.png`; zdrojovou vazbu zde určuje skript. |
| [wood.svg](../akropia-game/src/graphics/wood.svg) | Dřevěná textura; skryté pracovní vrstvy `work`, `parts`, viditelná `main`. | Metadata objektů míří na `background-wood2.png` **600 × 922**. Statistiky a přehled tahu jej opakují v obou osách. Kořenové metadata `/Users/jan/bitmap.png` jsou stará pracovní cesta, nikoli runtime resource. |

### Papír, rámečky a dialogy

| SVG | Obsah a vrstvy | Výstup a způsob použití |
| --- | --- | --- |
| [books.svg](../akropia-game/src/graphics/books.svg) | Otevřená kniha ve vrstvě `main`. | Metadata pro `book.png` **895 × 585**. Soubor je v resources, současný odkaz z Java/CSS/build kódu nebyl nalezen. Statistiky používají `book2.png`. |
| [books2.svg](../akropia-game/src/graphics/books2.svg) | Více samostatných návrhů: skryté `element`, `papers`, `wood`; viditelná `page`. | Metadata spojují `papers` s `book2.png` **900 × 888**, `page` s `page.png` **600 × 727** a `wood` s `background-wood.png` **200 × 506**. Exportuje se správná vrstva či výběr, nikoli všechny návrhy dohromady. Aktivní jsou kniha statistik a list přehledu tahu; pro tuto první dřevěnou variantu nebyl nalezen runtime odkaz. |
| [colony-frame.svg](../akropia-game/src/graphics/colony-frame.svg) | Více rámů. Skryté vrstvy `pok`, `colony-building-queue`, `colony-fields`, `colony-frame`, `colony-warehouse`; viditelná `colony-building-queue copy`. Název viditelné kopie sám neurčuje exportní soubor. | Metadata pro `colony-fields.png` **145 × 145**, `colony-building-queue.png` **264 × 135** a `colony-warehouse.png` **846 × 134**. DPI uložené v těchto PNG odpovídá po zaokrouhlení metadatům tohoto SVG. Pro `colony-frame.png` **100 × 134** obsahuje odpovídající rámovou vrstvu, ale výslovný exportní atribut pro tento název chybí. Rámy jsou CSS pozadí samostatných panelů. |
| [colony-frames.svg](../akropia-game/src/graphics/colony-frames.svg) | Další sada rámů; všechny tři vrstvy `structures`, `fields`, `building-queue` jsou v uloženém stavu skryté. | Metadata zmiňují stejné `colony-fields.png` a `colony-building-queue.png`, avšak při jiných DPI než současné PNG; dále `colony-structures.png` a na kořeni `colony-dock.png`, které v `resources/images` nejsou. Je to konkurenční/alternativní podklad; současné malé rámy nelze bez ověření regenerovat z tohoto souboru. |
| [dialog.svg](../akropia-game/src/graphics/dialog.svg) | Rámeček společně s postavou muže, jedna vrstva. | Metadata pro `dialog-petr.png` **501 × 378**. Hra používá celou kompozici jako CSS pozadí dialogu. Text, tlačítka a obsah dialogu nejsou součástí obrázku. |

### Drobné obrázky a pracovní předlohy

| SVG | Obsah a vrstvy | Výstup a způsob použití |
| --- | --- | --- |
| [crates.svg](../akropia-game/src/graphics/crates.svg) | Zavřená a otevřená bedna nad sebou, vrstva `main`. | Funkce `crates()` vytvoří `crates.png` **200 × 400** a dva řezy **200 × 200**: `crate-closed.png`, `crate-open.png`. Runtime načítá jednotlivé řezy a zmenšuje je do nákladového slotu **45 × 45**. |
| [cursors.svg](../akropia-game/src/graphics/cursors.svg) | Šipka, značka chůze a kotva nad sebou, vrstva `main`. | Funkce `cursors()` vytvoří `cursors.png` **30 × 90**, kurzor **30 × 30** a čtyři značky **25 × 25**. Bojové značky tímto skriptem nevznikají. |
| [bullet.svg](../akropia-game/src/graphics/bullet.svg) | Malý nepravidelný kroužek, vrstva `main`. | Funkce `bullet()` vytvoří `bullet.png` **15 × 15**. Slouží jako odrážka přehledu tahu, nikoli jako střela v bojové animaci. Je to jediná nyní aktivně zavolaná exportní funkce skriptu. |
| [clouds.svg](../akropia-game/src/graphics/clouds.svg) | Viditelné `example-background` a `cloud-1`, skrytá `cloud-2`. Ukázkové pozadí je vložený raster přímo uvnitř SVG. | Skupina `g929` má metadata pro `cloud-1.png` **799 × 479**, `g1215` pro `cloud-2.png` **1000 × 795**. Exportovat se má mrak bez referenčního pozadí. Mapa posouvá celý `cloud-1.png`; pro `cloud-2.png` nebyl nalezen runtime odkaz. |
| [kings-seal.svg](../akropia-game/src/graphics/kings-seal.svg) | Skrytá vrstva `main` a viditelná `shadow`. | Dva samostatné exporty `kings-seal.png` a `kings-seal-shadow.png`, oba **40 × 41**. V přehledu cílů se vybírá plná pečeť pro splněný cíl a světlá varianta pro nesplněný. Hra je nevrství přes sebe jako objekt a jeho stín. |
| [person.svg](../akropia-game/src/graphics/person.svg) | Tři kopie drobné postavy a větší otevřený rám, jedna vrstva s opacitou `0.94`. | Nemá skriptovaný výstup ani exportní metadata. Patnáct ze sedmnácti atributů cest `d` je doslova shodných s cestami v `background.svg`; dvě zbývající rámové cesty odpovídají `colony-frame.svg`. Dokládá sdílené kresby, ne automatické propojení. Herní kolonista se načítá z atlasu, nikoli z tohoto souboru. |
| [wagon.svg](../akropia-game/src/graphics/wagon.svg) | Viditelná vektorová vrstva `draw`, skrytá vrstva `image` s vloženou rastrovou předlohou. | Všech 12 cest `d` je doslova obsaženo také v `background.svg`. Samostatný export ve skriptu není. Loader registruje `wagon` z buňky `(1,6)` atlasu; R-0024 jej nyní používá v `UnitImageProvider` pro typ i instanci vozu. Změna zdejšího vozu sama atlas neaktualizuje. |
| [logo.svg](../akropia-game/src/graphics/logo.svg) | Kostel, pozadí a nápis Akropia. Skrytá `background`, viditelné `background-2` a `logo`. | Metadata pro `splash-screen.png` **200 × 200**. Build jej vkládá do manifestu jako spouštěcí obrázek JVM a používá jej také argument `-splash`. Text zůstává editovatelný s vloženým fontem. Od R-0250 má zdroj stránku 200 × 200 a export používá přibalený TTF; viz [postup](#pribaleny-font-v-svg-a-exportu). |
| [icon.svg](../akropia-game/src/graphics/icon.svg) | Černý standardní SVG text Akropia s vloženým Playpen Sans Light, nikoli ilustrace kostela. Rozměr dokumentu **1024 × 1024**. | Metadata ukazují na starou cestu `akropia-game/src/icon.png`, která v současném stromu není. Současná distribuční ikona s kostelem má odlišný obsah; tento SVG nelze označit za její doložený zdroj. R-0250 nahradil historický `flowRoot` přenositelným textem; obsah je viditelný i v běžném SVG rendereru. |

Pracovní SVG mají různě velké stránky, často A4, a kresby mohou sahat mimo stránku. Rozměr stránky není rozměr herního obrázku. Staré absolutní cesty, výběry objektů, skryté vrstvy a exportní DPI nejsou automatický exportní manifest. Zejména soubory s více návrhy vyžadují určení správné vrstvy a exportované oblasti.

U `colony-frame.svg` jsou výslovná metadata `colony-warehouse.png` právě ve viditelné vrstvě **`g1251`, nazvané `colony-building-queue copy`**, nikoli ve skryté vrstvě pojmenované `colony-warehouse`. Při obnově tohoto exportu je tedy potřeba řídit se konkrétními objekty a jejich obsahem, ne pouze názvem vrstvy.

## Export SVG do rastrových souborů

### Manifest exportu

1. Autoritativním seznamem udržovaných receptů je
   [export-manifest.json](../akropia-game/src/graphics/export-manifest.json);
   spouští jej [export-graphics.py](../scripts/graphics/export-graphics.py).
   Každá položka uvádí zdroj SVG, výstup v `resources/images`, nativní rozměr,
   způsob vykreslení, případný výřez nebo mřížku atlasu s vlastníkem aliasů,
   spotřebitele, výslednou logickou velikost a roli tahu podle
   [sdílené dohody](#stejna-tloustka-car-na-obrazovce). Skupiny podle rodin:
   `buildings`, `goods`, `units`, `terrain-fog`, `colonies`, `controls`,
   `menu`, `guide`, `harbor` a `legacy-raster`. Další sekce tohoto katalogu zůstávají
   historií a vysvětlením; při rozporu rozhoduje manifest.
2. Způsoby vykreslení přebírají dosavadní recepty beze změny kresby:
   `native` (`rsvg-convert` bez rozměru), `size` (`--width`/`--height`),
   `zoom` (`--zoom`, horní lišta R-0278), `viewbox` (dočasná kopie SVG
   s novým kořenovým `width`, `height`, `viewBox` a případně
   `preserveAspectRatio`, recepty R-0265 a R-0266), `crop` (stejná kopie
   s viewBoxem odpovídajícím pixelovému výřezu nadřazeného výstupu) a `atlas`
   (složení prvních skupin zdrojových SVG do mřížky, recept zboží R-0384).
   `fonts: true` spouští renderer přes [with-fonts.py](../scripts/graphics/with-fonts.py).
   `preserved` označuje rastr bez receptu: kontroluje se jen formát a rozměr,
   soubor se nikdy nepřekódovává.
3. Bezpečnost výstupu: bez přepínače se exportuje do nového dočasného adresáře,
   jehož cestu nástroj vypíše. `--output` přijme jen nový nebo prázdný adresář,
   který se nepřekrývá se `src/graphics` ani `resources/images`. Pomocná SVG
   vznikají v samostatném dočasném adresáři, nikdy ve výstupu. `--check`
   porovnává čerstvý export po bajtech s uloženými soubory, nic nezapisuje
   a vypíše všechny rozdíly; s `--output` čerstvé exporty ponechá k porovnání.
   Runtime soubory přepíše jen výslovné `--install`, a to až po úspěchu všech
   vybraných exportů. [export-buildings.py](../scripts/graphics/export-buildings.py)
   je zkratka pro skupinu `buildings` s dosavadními příkazy.
4. Kontroly: manifest musí mít bezpečné relativní cesty, jediného vlastníka
   každého výstupu, mřížku atlasu odpovídající rozměru, výřez uvnitř
   nadřazeného obrázku a vyplněné role. Zdroj musí být SVG bez elementu
   `image`; bitmapový obal se odmítne. Chybějící `rsvg-convert` nebo
   `fc-match` je chyba s návodem, nástroj nic neinstaluje. Výsledek musí mít
   skutečný obsah PNG (nebo GIF u `preserved`), přesný rozměr a u průhledných
   assetů alfa kanál. Průhlednost konkrétních pixelů a podobu buněk dál
   ověřují existující `BuildingArtworkTest`, `GoodsArtworkTest`,
   `UnitArtworkTest`, `SelectedTerrainArtworkTest` a
   `ButtonPresentationContractTest`.
5. Rozdíl při `--check` neznamená automatickou opravu. Při stejném rendereru
   a nezměněném zdroji jde o odchylku receptu nebo neověřitelný historický
   export; jiná verze librsvg/Cairo může změnit bajty sama. Referenční verze
   je librsvg 2.61.4 s Cairo 1.18.4. Každý rozdíl se posoudí vizuálně a nový
   export vstupuje do změny jen se zdůvodněním. Nejistý je zejména recept
   `sunset*`: viewBox z historické oblasti × 25,4/96 je v manifestu
   zaokrouhlen na šest desetinných míst, přesná čísla exportu z 25. října
   2026 nejsou zapsaná.

```sh
python3 scripts/graphics/export-graphics.py --list
python3 scripts/graphics/export-graphics.py goods units --output target/graphics-export
python3 scripts/graphics/export-graphics.py --check
python3 scripts/graphics/export-graphics.py --check --output target/graphics-check
python3 scripts/graphics/export-graphics.py goods --install
python3 -m unittest discover -s scripts/graphics -p 'test_*export.py'
```

6. Pokrytí podle ručního inventáře 1. listopadu 2026: 106 runtime souborů,
   z toho 62 udržovaných exportů (41 budov a 21 dalších) a 5 položek
   `preserved` (`bird.png` a `bird-1.png` jsou GIF, `crossed-swords.png`
   a dvě bojové značky trasy nemají zdroj). Mimo manifest zůstává 39 souborů;
   `--list` je vypíše. Manifest tedy **nepokrývá všechny obrázky**:

| Třída | Soubory | Důvod |
| --- | --- | --- |
| Historický recept `images.groovy` | `colony.png`, `colony-top1/top2/bottom.png`, `europe.png`, `europe-left/right.png`, `market*.png` (3), `crates.png`, `crate-*.png`, `cursors.png`, `cursor-goto.png`, `icon-steps(-anchor)(-turn)-25x25.png` (4), `bullet.png` | Inkscape s pevnými cestami, na tomto stroji neověřený; drobné pixelové odchylky výřezů jsou popsané [níže](#presne-nasledne-vyrezy-png). |
| Pouze exportní metadata | `background-wood.png`, `book2.png`, `page.png`, `book.png`, `background-wood2.png`, `buildings.png`, `buttons.png`, `cloud-1.png`, `cloud-2.png`, `colony-building-queue.png`, `colony-fields.png`, `colony-frame.png`, `colony-warehouse.png`, `dialog-petr.png`, `kings-seal.png`, `kings-seal-shadow.png` | Vrstva, výběr či oblast nejsou doložené; `clouds.svg` navíc obsahuje vložený rastr pozadí. |
| Zdroj bez spotřebitele | `artillery.png`, `artillery-damaged.png` | Hra používá buňku 39 atlasu `units.png`. |
| Bez zdroje | `icon-steps.png` | Odkaz ani původ nenalezen. |

7. Stav: nástroj, manifest a testy nástrojů jsou připravené. Skutečný export
   a jeho výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky); tento
   zápis je nedokládá.

### Co dnes provádí exportní skript

[images.groovy](../akropia-game/src/main/groovy/images.groovy) je samostatný přípravný nástroj. Maven build `akropia-game` jej nespouští; balí již připravené soubory z `src/main/resources`. Samotná úprava SVG tedy při běžném buildu PNG nepřegeneruje.

Skript má natvrdo uložené cesty k Inkscape a ke starému checkoutu `/Users/jan/Documents/repo/github/akropia/`. SVG kopíruje do `akropia-game/target/`, v kopii případně zamění barvy, zavolá Inkscape a některé PNG následně rozřeže přes Java `ImageIO`. Originální SVG přebarvováním nepřepisuje.

V horní části jsou volání `sunset`, `colony`, `europe`, `market`, `background` a `cursors` zakomentovaná. **Spouští se pouze `bullet(conf, colors)`.** Funkce `crates()` existuje, ale v seznamu volání vůbec není. Spustit současný soubor proto neznamená vyexportovat veškerou grafiku.

| Funkce | Vstupní SVG | `exportArea` předané Inkscape | Výstupní PNG | Požadovaný rozměr |
| --- | --- | --- | --- | --- |
| `background` | `background.svg` | `0:0:720:480` | `background.png` | 648 × 432 |
| `sunset` | `sunset2.svg` | `-446:-113:1422:1450` | `sunset.png` | 781 × 651 |
| `colony` | `colony-background.svg` | `-635:-292:1327:1611` | `colony.png` | 780 × 758 |
| `europe` | `europe1.svg` | `-885:-879:1180:772` | `europe.png` | 780 × 624 |
| `market` | `market.svg` | `-257:-114:1674:1536` | `market.png` | 700 × 598 |
| `crates` | `crates.svg` | `0:0:125:250` | `crates.png` | 200 × 400 |
| `cursors` | `cursors.svg` | `0:0:100:300` | `cursors.png` | 30 × 90 |
| `bullet` | `bullet.svg` | `0:0:50:50` | `bullet.png` | 15 × 15 |

`exportArea` je čtveřice hran oblasti předávaná exportéru, nikoli `(x,y,šířka,výška)` runtime výřezu. Tabulka zachycuje přesné argumenty současného skriptu. Jejich interpretaci a kompatibilitu je při obnovení exportního nástroje nutné ověřit s konkrétní verzí Inkscape; nelze je mechanicky zaměnit za čísla z `viewBox`.

Příkaz používá směs přepínačů `--without-gui`, `--export-type=png`, `--export-file`, `--export-area`, `--export-width`, `--export-height`. Skript nekontroluje návratový kód exportéru a řetězec příkazu nemá robustní ošetření cest s mezerami. Tento popis proto není potvrzením, že původní skript lze na dnešním prostředí spustit beze změn. Během tohoto rozboru spuštěn nebyl a žádné herní obrázky nebyly regenerovány.

### Přesné následné výřezy PNG

Pomocná funkce má signaturu `cut(source, target, width, height, positionX, positionY)`. Následující tabulka používá pro snadnější čtení pořadí **x, y, šířka, výška**. Souřadnice jsou v pixelech zdrojového PNG, od levého horního rohu. Vytvoří se nový průhledný rastrový obrázek dané velikosti; nejde o výběr SVG elementu ani o škálování.

| Zdroj PNG | Výstup | x | y | Šířka | Výška |
| --- | --- | ---: | ---: | ---: | ---: |
| `sunset.png` | `sunset-top-line.png` | 0 | 65 | 65 | 90 |
| `sunset.png` | `sunset-bottom-line.png` | 0 | 555 | 48 | 75 |
| `colony.png` | `colony-top1.png` | 20 | 74 | 65 | 203 |
| `colony.png` | `colony-top2.png` | 685 | 82 | 85 | 190 |
| `colony.png` | `colony-bottom.png` | 2 | 645 | 71 | 62 |
| `europe.png` | `europe-left.png` | 1 | 0 | 83 | 624 |
| `europe.png` | `europe-right.png` | 757 | 0 | 22 | 624 |
| `market.png` | `market-top.png` | 1 | 0 | 10 | 598 |
| `market.png` | `market-bottom.png` | 634 | 0 | 65 | 598 |
| `crates.png` | `crate-closed.png` | 0 | 0 | 200 | 200 |
| `crates.png` | `crate-open.png` | 0 | 200 | 200 | 200 |
| `cursors.png` | `cursor-goto.png` | 0 | 0 | 30 | 30 |
| `cursors.png` | `icon-steps-25x25.png` | 2 | 32 | 25 | 25 |
| `cursors.png` | `icon-steps-turn-25x25.png` | 2 | 32 | 25 | 25 |
| `cursors.png` | `icon-steps-anchor-25x25.png` | 2 | 62 | 25 | 25 |
| `cursors.png` | `icon-steps-anchor-turn-25x25.png` | 2 | 62 | 25 | 25 |

Při porovnání dekódovaných RGBA pixelů uložených souborů odpovídá **13 ze 16** výřezů přesně této tabulce. `colony-top2.png` se liší ve **2 pixelech**, `europe-left.png` v **5** a `europe-right.png` v **1**; alfa se neliší. Jsou to drobné odchylky, nikoli rozdílné kompozice. Důvod z aktuálního kódu nelze určit. Tabulka popisuje recept skriptu, ne tvrzení o přesné totožnosti všech uložených výstupů.

Varianty chůze a kotvy s `-turn` jsou podle skriptu stejný výřez jako základní varianta; také uložené dvojice jsou pixelově shodné. Samotná přítomnost dvou jmen tedy dnes nezajišťuje vizuální rozlišení aktuálního a následujícího tahu.

## Barvy a přebarvování

[colors.properties](../akropia-game/src/main/resources/colors.properties) má dvojí účel: exportní skript podle něj přebarvuje část SVG a [ColorScheme](../akropia-game/src/main/java/org/akropia/gui/ColorScheme.java) jej čte za běhu pro barevné výplně okolo pozadí.

| ID | Aktuální hodnota | Význam v souboru |
| --- | --- | --- |
| `sun-1` | `#d0d627` | Slunce |
| `grass-1` | `#489b4b` | Tráva |
| `green-2` | `#3a7238` | Stromy, kopce a další zelené prvky |
| `sky-1` | `#f3f3f5` | Obloha |
| `sea-1` | `#0084c9` | Moře |
| `dirt-1` | `#ad7141` | Hlína |

`colorReplacer` prochází přímé potomky `<defs>`, hledá shodu jejich `id` s klíčem barvy a v jediném podřízeném `<stop>` nahrazuje položku `stop-color` uvnitř `style`. Ostatní položky stylu zachovává. Při jiném počtu stylů stop vypíše upozornění a danou definici nepřebarví. Nejde o obecnou náhradu všech podobných barev v dokumentu a ani o obecné zpracování vícebodových přechodů.

| SVG | Nalezené definice odpovídající současným klíčům |
| --- | --- |
| `background.svg` | `green-2`, `grass-1`, `sea-1` |
| `colony-background.svg` | `dirt-1`, `sky-1`, `sea-1`, `grass-1` |
| `europe.svg` | `grass-1`, `dirt-1`, `sea-1`, `sky-1` |
| `europe1.svg` | `sun-1`, `grass-1`, `dirt-1`, `sea-1`, `sky-1` |
| `market.svg` | `grass-1`, `sea-1`, `sky-1` |
| `sunset2.svg` | `sun-1`, `grass-1`, `sea-1`, `sky-1` |

Ostatních 18 SVG tyto konkrétní definice nemá. Proto mohou původní SVG v editoru vypadat barevně jinak než hotová PNG. Po načtení upraveného `colors.properties` použije hra nové barvy pro výplně kreslené kódem, ale **pixely existujících PNG se tím nepřebarví**. Pro shodu se scénou je nutný i nový export příslušných PNG a krajů. `ColorScheme` načítá soubor jednou při svém vytvoření; změny souboru za chodu automaticky nesleduje.

Soubor [colors-backup.properties](../akropia-game/src/main/resources/colors-backup.properties) uchovává starší čtyřbarevnou variantu. Současný skript a `ColorScheme` vybírají `colors.properties`. Další barvy jsou zároveň přímo v SVG, Java kódu a CSS, takže těchto šest hodnot ještě není úplná paleta celé hry.

## Jak se řežou tři atlasy

[AbstractTiledImageLoader](../akropia-game/src/main/java/org/akropia/gui/image/AbstractTiledImageLoader.java) nejprve zkontroluje přesný rozměr souboru a potom přes `PixelReader` a `WritableImage` vytvoří všechny čtvercové výřezy. Nesprávný celkový rozměr vyvolá chybu při načítání.

Souřadnice `(x,y)` v dalších tabulkách znamenají **sloupec a řádek od nuly**, nikoli pixel. Sloupec roste doprava a řádek dolů. To je jiný prostor souřadnic než herní `Location`, která mapové pozice čísluje od jedničky.

| Atlas | Sloupce × řádky | Jeden výřez | Krok počátků | Povinný rozměr PNG | Klíč výřezu |
| --- | --- | --- | --- | --- | --- |
| `background.png` | 12 × 8 | 45 × 45 | 54 px | 648 × 432 | `type_x_y` |
| `buttons.png` | 4 × 4 | 50 × 50 | 50 px | 200 × 200 | `button_x_y` |

Obecný výřez je `(x × krok, y × krok, velikost, velikost)`. Například galeona v `type_4_5` vzniká z pixelů začínajících na **(216,270)**, v obdélníku **45 × 45**.

U hlavního atlasu po 45 pixelech obrázku následuje **9 pixelů mezery vpravo a dole**. Není to devítipixelový vnitřní okraj ze všech stran. Mezera se počítá i za posledním sloupcem a řádkem. Odděluje kresby při antialiasingu exportu. [TileImageParams](../akropia-game/src/main/java/org/akropia/gui/image/TileImageParams.java) z ní odvozuje krok a rozměry.

Všechny buňky dostanou souřadnicový klíč, i prázdné nebo pracovní. Dostupnost v cache sama nedokládá, že je hra někde zobrazuje.

## Hlavní atlas background

### Pobřežní spoje

1. Zachycuje analýzu krátkých tmavých čárek
   označených uživatelem na pobřeží a následně vybranou opravu atlasu.
2. Příčinou byly v `background.svg` obrysové křivky buněk `(8,1)`, `(9,1)`,
   `(8,2)` a `(9,2)`: před vlastní pobřežní křivkou měly svislý úsek délky
   `1.322919` SVG jednotek, přibližně **4,5 logického pixelu**, přesně na
   pravém okraji výřezu. Část tahu zasahuje dovnitř 45px dlaždice.
   `AbstractCoastImageLoader` dílky otáčí a zrcadlí, takže se čárka objevuje
   i vodorovně. `TerrainBoundaryImages` přebarvuje masku podle sousední
   pevniny, ale tah zachová. `PaintService` kreslí tuto masku na moře.
3. Mřížka v `GamePaintService.paintGrid` je samostatný přerušovaný tah šířky
   1 px. Není zdrojem čárky; společná poloha ji pouze zvýrazňuje.
   Stejný typ nadbytečných úseků již odstranil
   R-0268 v rodině hidden. R-0330 doplňuje grass/ice.
4. Oprava odstraňuje počáteční kolmý úsek ve čtyřech otevřených obrysech
   a používá nový export stejného atlasu. Výplně, vlastní pobřežní křivky,
   tloušťka kontury a mřížka zůstávají stejné. Sdílené náhledy přebírají
   opravené dílky. Nejde o změnu herních pravidel.
5. Srovnání níže používá skutečné 45px výřezy původního a upraveného
   atlasu, otočené o 180°, přebarvené jako travnaté pobřeží a zvětšené 4×.
   Mřížka přebírá barvu, tah, přerušení a drobné prohnutí z rendereru.
   Jde o sestavenou ukázku, **nikoli screenshot spuštěné hry** nebo retuš
   uživatelova obrázku. Spodní dvojice ukazuje příčinu bez mřížky.

![Původní pobřežní spoje vlevo a opravené bez kolmých tahů vpravo](graphics-assets/coast-joins-2026-10-28/comparison.png)

[Vektorový zdroj srovnání](graphics-assets/coast-joins-2026-10-28/comparison.svg).

Skutečné snímky z úspěšného scénáře TC80/06 zachycují opravenou mapu
[s mřížkou](graphics-assets/coast-joins-2026-10-28/r0330-coasts-with-grid.png)
a [bez mřížky](graphics-assets/coast-joins-2026-10-28/r0330-coasts-without-grid.png).

### Přehled výřezů

Náhled ukazuje **skutečné runtime výřezy**, nikoli celou SVG stránku. Každá buňka je pro čitelnost zvětšená 2×; šachovnice znázorňuje průhlednost a není součástí herního obrázku.

![Výřezy hlavního atlasu se souřadnicemi](graphics-assets/background-grid.png)

### Terén, les, pole a město

Mapování je v [ImageLoaderTerrain](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderTerrain.java).

| Buňka | Alias v paměti | Obsah |
| --- | --- | --- |
| `(0,0)` | `tile-high-sea.png` | Vysoké moře |
| `(1,0)` | `tile-grassland.png` | Travnatá základní plocha |
| `(3,0)`, `(4,0)` | `tile-tundra-1.png`, `tile-tundra-2.png` | Dvě varianty tundry |
| `(5,0)` | `tile-ocean-1.png` | Běžný oceán |
| `(6,0)` | `tile-ocean-2.png` | Oceán s vlnkou |
| `(7,0)` | `tile-ocean-3.png` | Oceán s velrybou |
| `(8,0)`, `(9,0)` | `tile-prairie-1.png`, `tile-prairie-2.png` | Dvě varianty prérie |
| `(10,3)` | `tile-hidden.png` | Celé neodhalené políčko |
| `(0,4)`, `(1,4)` | `tile-arctic-1.png`, `tile-arctic-2.png` | Dvě varianty arktidy |
| `(3,4)`, `(4,4)` | `tree-1.png`, `tree-2.png` | Dva lesní překryvy |
| `(5,4)`, `(6,4)` | `tile-mountain-1.png`, `tile-mountain-2.png` | Dvě varianty hor |
| `(0,5)` | `tile-town.png` | Kolonie na světové mapě |
| `(1,5)` | `field` | Překryv obdělávaného pole |
| `(6,5)`, `(7,5)` | `tile-hill-1.png`, `tile-hill-2.png` | Dvě varianty kopců |

[TerrainImageProvider](../akropia-game/src/main/java/org/akropia/gui/image/TerrainImageProvider.java) vybírá jednu výchozí variantu podle `TerrainType`. Hlavní mapa navíc používá [ImageRandomProvider](../akropia-game/src/main/java/org/akropia/gui/image/ImageRandomProvider.java) a [WorldMapRandoms](../akropia-game/src/main/java/org/akropia/gui/image/WorldMapRandoms.java). Variace závislé na seedu mapy jsou pro dané políčko stabilní: hory, kopce, prérie a arktida mají dvě varianty podle parity náhodného čísla, druhá tundra se vybírá při dělitelnosti sedmi, druhý les při dělitelnosti třemi a velryba při dělitelnosti 63.

Vlnka je časované přepnutí na jiný statický výřez, nikoli animace několika snímků. Počáteční výběr má šanci 1/51 a trvání 0–6 sekund; pozdější výběr se zkouší po tickách a trvá 10–21 sekund. Používá jiný generátor náhodných čísel než stabilní vzhled terénu. [TileAnimation](../akropia-game/src/main/java/org/akropia/gui/image/TileAnimation.java) převádí sekundy na tick podle `AnimationScheduler.FPS`, nyní 30.

### Pobřeží a okraje neodhalené mapy

Řádky **y=1, y=2, y=3**, vždy sloupce **x=0 až 9**, jsou zdrojové díly přechodů. Zelené pobřeží má prefix `grass-`, ledové `ice-` a neodhalený okraj `hidden-`.

Pomocná vrstva `description` v `background.svg` obsahuje čísla sloupců 0–11, řádků 0–7 a popisky `Grassland` a `Iceland` pro pobřežní řádky 1 a 2. Popisek pobřežního řádku `Grassland` není označením základní travnaté dlaždice `(1,0)`. Při exportu musí pomocná vrstva zůstat skrytá.

| Sloupec x | Základní jméno bez prefixu | Úloha |
| ---: | --- | --- |
| 0 | `well` | Volné políčko obklopené okolní hmotou |
| 1 | `u-shapeNorth-03` | U přechod, první zakončení |
| 2 | `u-shapeNorth-02` | U přechod, druhé zakončení |
| 3 | `u-shapeNorth-12` | U přechod, třetí zakončení |
| 4 | `l-shapeSouthEast-39` | Rohový L přechod |
| 5 | `l-shapeSouthEast-29` | Další zakončení L |
| 6 | `l-shapeSouthEast-2a` | Další zakončení L |
| 7 | `i-shapeNorth-03` | Jednostranný I přechod |
| 8 | `i-shapeNorth-04` | Další zakončení I |
| 9 | `i-shapeNorth-b4` | Další zakončení I |

[AbstractCoastImageLoader](../akropia-game/src/main/java/org/akropia/gui/image/AbstractCoastImageLoader.java) z deseti zdrojů každé rodiny vytvoří **81 runtime obrázků**: 1 well, 16 U, 16 L, 16 I a 32 II. Další orientace vznikají otočením po 90°, zrcadlením a transpozicí. II je složení dvou protilehlých I přechodů. Celkem tak vznikají tři rodiny po 81 obrázcích bez dalších SVG souborů.

Koncovky jako `03` nebo `2a` označují body napojení hran, nikoli čísla animačních snímků. Dvanáct konektorů `0..9,a,b` a jejich uspořádání popisují [AbstractCoastMapGenerator](../akropia-game/src/main/java/org/akropia/gui/image/AbstractCoastMapGenerator.java) a [Connector](../akropia-game/src/main/java/org/akropia/gui/image/Connector.java).

Konkrétní tvar určí osm okolních políček: přímí sousedé hlavní tvar a diagonály zakončení. Zelené pobřeží odděluje moře od pevniny kromě tundry/arktidy; ledové od tundry/arktidy. Kreslí se jako průhledný překryv na mořském políčku. Neodhalený okraj obdobně odděluje viditelnou a neviditelnou oblast. [MapManager](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/MapManager.java) dává při souběhu přednost zelenému pobřeží před ledovým; automaticky obě neskládá na jedno místo.

Technicky důležité je chování [ImageWrapper](../akropia-game/src/main/java/org/akropia/gui/image/ImageWrapper.java): při skládání vybírá v každém pixelu barvu s **větší neprůhledností**, při rovnosti první obrázek. Není to běžné prolnutí alfa kanálů. Operace jsou pevně velikosti 45 × 45. Průhlednost, napojení hran a otočitelnost kresby jsou tedy funkční vlastnosti. Spolu s pobřežím se otočí i případný nakreslený stín nebo směrová textura.

### Jednotky

Mapování je v [ImageLoaderUnit](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderUnit.java), výběr varianty v [UnitImageProvider](../akropia-game/src/main/java/org/akropia/gui/image/UnitImageProvider.java).

| Buňka | Alias | Výběr |
| --- | --- | --- |
| `(4,5)` | `galeon_east` | Galeona směrem vpravo |
| Zrcadlo `(4,5)` | `galeon_west` | Galeona směrem vlevo |
| `(5,5)` | `tile-ship-frigate.png` | Fregata |
| Zrcadlo `(5,5)` | `frigate_left` | Vytvořená varianta, současný resolver ji nevybírá |
| `(2,4)` | `free-colonist` | Základní kolonista |
| `(0,6)` | `free-colonist-mounted` | Kolonista na koni |
| `(2,6)` | `free-colonist-tools` | Pěší kolonista s nástroji |
| `(6,6)` | `free-colonist-weapons` | Pěší kolonista se zbraněmi |
| `(5,6)` | `free-colonist-mounted-weapons` | Ozbrojený kolonista na koni |
| `(1,6)` | `wagon` | R-0024: obraz typu i instance vozu, stejný výřez pro oba směry |

U kolonisty má nejprve význam kůň, potom zbraně a u pěšího nástroje. Orientace nemění jeho sprite. Galeona, karavela a obchodní loď používají západní nebo výchozí východní podobu transportní lodi; fregata, korzárská a řadová loď používají základní bojovou variantu. R-0108 znovu používá tyto dvě rodiny obrázků, nikoli šest samostatných ilustrací; typy rozlišují přeložené názvy. Stav ověření vede R-0108. Jednotka mimo mapovou lokaci používá při běžném dotazu výchozí orientaci east.

Tytéž obrázky se používají na mapě, v přístavu, v docích, v nákladových slotech a seznamech. [PaintService](../akropia-game/src/main/java/org/akropia/gui/util/PaintService.java) kreslí jednotku i mapovou kolonii s posunem **(2,4)** od levého horního rohu mapového políčka, bez zmenšení. Obrázek proto může přesáhnout hranici svého políčka. Vlajku, jméno kolonie a znak akce jednotky kreslí kód zvlášť.

[AnimationWalk](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/AnimationWalk.java) pohybuje stejným obrázkem po trase. V současném atlasu není sekvence fází chůze.

### Zboží a produkce

Názvy aliasů a obsah odpovídají středomořskému názvosloví R-0394; souřadnice buněk jsou původní pozice v dlaždicovém atlasu před R-0384. Všech 19 aliasů zavádí [ImageLoaderGoods](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderGoods.java); [GoodsImageProvider](../akropia-game/src/main/java/org/akropia/gui/image/GoodsImageProvider.java) je přiřazuje k `GoodsType`.

| Buňka | Alias | Obsah |
| --- | --- | --- |
| Samostatný PNG, dříve `(9,5)` | `good-owls.png` | Sovy (dříve zvony; kresba sovy z R-0384) |
| Samostatný PNG, dříve `(10,5)` | `good-torches.png` | Pochodně (dříve kříže; kresba pochodně z R-0384) |
| `(11,5)` | `good-goods.png` | Obchodní zboží |
| `(7,6)` | `good-horse.png` | Koně |
| `(8,6)` | `good-wine.png` | Víno |
| `(9,6)` | `good-olive-oil.png` | Olivový olej |
| `(10,6)` | `good-grapes.png` | Hrozny |
| `(11,6)` | `good-ore.png` | Ruda |
| Samostatný PNG, dříve `(0,7)` | `good-hammer.png` | Kladiva, stavební produkce, vybraná varianta M3 |
| `(1,7)` | `good-tools.png` | Nástroje |
| `(2,7)` | `good-lumber.png` | Dřevo |
| `(3,7)` | `good-amphorae.png` | Amfory |
| `(4,7)` | `good-clay.png` | Hlína |
| `(5,7)` | `good-wool.png` | Vlna, ikona ovce |
| `(6,7)` | `good-weapons.png` | Zbraně, kopí a štít |
| `(7,7)` | `good-cloth.png` | Látka |
| `(8,7)` | `good-silver.png` | Stříbro |
| `(9,7)` | `good-grain.png` | Obilí |
| `(10,7)` | `good-olives.png` | Olivy |

Množství zboží nemění obrázek; číslo a další informace doplňuje UI. Zdrojový výřez má 45 × 45, ale [PanelColonyFields](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelColonyFields.java) produkci polí kreslí **25 × 25**, [AbstractPanelConstructionWithSlots](../akropia-game/src/main/java/org/akropia/gui/screen/colony/AbstractPanelConstructionWithSlots.java) produkci stavby **22 × 22** a [UnitPanel](../akropia-game/src/main/java/org/akropia/gui/UnitPanel.java) malý náklad **15 × 15**. Při úpravách je nutné posuzovat i tyto skutečné zobrazované velikosti.

### Zbývající buňky a skládání mapy

Pro následující buňky nebyl v loaderech nalezen pojmenovaný alias ani použití jako zdroj pobřeží: `(2,0)`, `(10,0)`, `(11,0)`, `(10,1)`, `(11,1)`, `(10,2)`, `(11,2)`, `(11,3)`, `(7,4)` až `(11,4)`, `(2,5)`, `(3,5)`, `(8,5)`, `(3,6)`, `(4,6)`, `(11,7)`. Nadále existují jako `type_x_y`; některé obsahují kresbu či barevnou značku. Nejsou tím automaticky označeny za volné místo pro nové assety.

Pořadí uvnitř viditelného mapového políčka je: **základní terén → pobřeží → les → pole → barevné zvýraznění → okraj neodhalené oblasti**. Neviditelné políčko dostává celé `tile-hidden.png`. Nad mapou se dále vykreslují mřížka/výběr, kolonie, jednotky, plán cesty a animace; mrak je až nad nimi. Konkrétní pořadí určují [PaintService](../akropia-game/src/main/java/org/akropia/gui/util/PaintService.java), [GamePaintService](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePaintService.java) a [GamePanelPainter](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePanelPainter.java).

Les a pole tedy mají být samostatné překryvy. Pokud by nový les obsahoval neprůhlednou celou plochu podkladového terénu, zakryl by předchozí vrstvy. To je současný technický požadavek, nikoli rozhodnutí o budoucím stylu.

[EditorPaintingService](../akropia-game/src/main/java/org/akropia/gui/screen/editor/EditorPaintingService.java) používá jednodušší náhled: pevnou výchozí variantu terénu, vždy `tree-1.png` a překryv pole. Nevybírá náhodné varianty hlavní mapy ani generované pobřeží. Mapovou kolonii kreslí přímo do levého horního rohu políčka, bez herního posunu `(2,4)`. Náhled v editoru proto není úplnou kontrolou výsledného vzhledu ve hře.

Editor map R-0435 (9. listopadu 2026, přejímka nedokončená): řeky kreslí sdílený mapový renderer `PaintService.paintRivers` a osady sdílená značka `paintNativeSettlement`, oba s parametrem `PaintService.Ink`. Hlavní mapa dál používá stávající `MAP_INK` (`#292824`, řeky 1,6 a značky osad 1,5 logického px) beze změny vzhledu; editor používá `PEN`, černou `#000000` o šířce 2 logické px. Hlavní město má v editoru plochý zlatý pás mezi dvěma černými konturami místo žluté čáry; výběr pole je černý rámeček 2 px. Editor nepřidává žádnou novou ilustraci. Převzaté rastry mají vektorové zdroje: terén, les, pole a kolonie ve výřezech `background.svg`, jednotky v `units.svg`, vlajky v `national-flags-small.svg`, bonusy v `terrain-symbols.svg` a ikony nástrojů (výběr, terén, les, pole, řeka, bonus, osada, jednotka) i tlačítka menu v atlasech `action-icons.svg` a `game-toolbar.svg`. Panely editoru používají sdílený papír `#FFF9EC` s černým okrajem 2 px. Sjednocení inkoustu hlavní mapy s pravidlem z 3. listopadu není součástí R-0435.

[Obrázky budov](#vektorove-zdroje-budov) načítá [ImageLoaderBuilding](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderBuilding.java) po jednom ze souborů `colony-buildings/TYPE.png` pod klíčem `building_TYPE`.

## Atlas tlačítek

![Výřezy atlasu tlačítek se souřadnicemi](graphics-assets/buttons-grid.png)

Následuje skutečné přiřazení z [ImageLoaderButtons](../akropia-game/src/main/java/org/akropia/gui/image/ImageLoaderButtons.java), včetně existujícího nesouladu u kácení.

| Buňka | Alias | Význam |
| --- | --- | --- |
| `(0,0)` | `button_center` | Vycentrovat mapu |
| `(1,0)` | `button_help` | Nápověda |
| `(2,0)` | `button_statistics` | Statistiky |
| `(3,0)` | `button_exit` | Odchod, zpět či zavření podle obrazovky |
| `(0,1)` | `button_goals` | Cíle |
| `(1,1)` | `button_turn_report` | Přehled tahu |
| `(2,1)` | `button_next_turn` | Další tah |
| `(3,1)` | `button_europe` | Evropa |
| `(0,2)` | `button_move` | Pohyb |
| `(1,2)` | Bez pojmenovaného aliasu | V atlasu je kresba pařezu |
| `(2,2)` | `button_build_colony` | Založení kolonie |
| `(3,2)` | `button_cut_tree` a `button_build_road` | **Oba aliasy míří na stejnou buňku s cestou** |
| `(0,3)` | `button_plow_field` | Orba; současné UI stejnou ikonu používá také pro nezávislost |
| `(1,3)` | `button_buy` | Nákup |
| `(2,3)`, `(3,3)` | Bez pojmenovaných aliasů | Prázdná/pracovní buňka |

[ButtonImage](../akropia-game/src/main/java/org/akropia/gui/buttonpanel/ButtonImage.java) použije obrázek jako vycentrované neopakované pozadí tlačítka. [ButtonsPanel.css](../akropia-game/src/main/resources/gui/ButtonsPanel.css) stanovuje minimální velikost tlačítka 50 × 50. Samostatné výřezy pro hover a stisk se v této třídě nevybírají; chování a případné další zvýraznění řeší UI/CSS.

[ButtonsGamePanel](../akropia-game/src/main/java/org/akropia/gui/screen/game/components/ButtonsGamePanel.java) tlačítko nápovědy vytvoří, ale jeho přidání do panelu je zakomentované. Pro `BUTTON_CUT_TREE` a `BUTTON_BUILD_ROAD` nebyl nalezen spotřebitel mimo jejich definici a registraci. Sdílený chybný výřez proto dokumentujeme jako stav mapování, nikoli jako ověřenou viditelnou chybu na obrazovce. Tlačítka v ostatních screenech často sdílejí `button_exit`; nákup v Evropě používá `button_buy`.

## Jak se sestavují samostatné obrázky na obrazovkách

### Velké scény a opakované kraje

Pozadí menu, Evropy, tržiště a kolonie mají společný princip: barevné plochy přes celý canvas, opakované krajové obrázky a nakonec centrální PNG v původní velikosti. Kód jej umístí na `(velikost canvasu − velikost obrázku) / 2`. Změna velikosti okna tedy obrázek automaticky nenatahuje ani nezmenšuje; menší okno může kresbu oříznout.

[ImageStripePainter](../akropia-game/src/main/java/org/akropia/gui/background/ImageStripePainter.java) opakuje celé krajové PNG vodorovně. Volné místo uprostřed má šířku centrálního obrázku minus 10 px, takže střed překryje kraje přibližně o 5 px na každé straně. Následující posuny Y jsou měřené **od svislého středu canvasu**, nikoli od horního okraje hlavního PNG.

| Obrazovka a kód | Střed | Opakované kraje a posun Y | Barevné výplně |
| --- | --- | --- | --- |
| [GameMenuBackground](../akropia-game/src/main/java/org/akropia/gui/screen/menu/GameMenuBackground.java) | `menu-sun.png`, pevná velikost a pravý odstup 16 px | `menu-boundary.png`, opakování na hranách vody 100 px od horního a dolního okraje | Obloha, moře, tráva; [současné rozložení](#compact-menu-2026-11-30) |
| [EuropePanel](../akropia-game/src/main/java/org/akropia/gui/screen/europe/EuropePanel.java) | [Panorama přístavu](#recky-pristav-s-chramem) | `europe-colonies.png` vlevo a `europe-harbor.png` vpravo | Dvě trasy mezi břehy |
| [MarketBackground](../akropia-game/src/main/java/org/akropia/gui/screen/market/MarketBackground.java) | `market.png` | `market-top.png` vlevo, `market-bottom.png` vpravo, obě −299 | Obloha, moře, tráva |
| [ColonyBackground](https://github.com/jajir/microcol/blob/75a75a4e/microcol-game/src/main/java/org/microcol/gui/screen/colony/ColonyBackground.java) | `colony.png` | `colony-top1.png` vlevo −305; `colony-top2.png` vpravo −298; `colony-bottom.png` obě strany +265 | Obloha, tráva, tráva |

Návaznost horizontu, mola, země a krajových pásů závisí současně na ilustraci, výřezech i těchto číslech. Evropské lodě a postavy umisťuje zvlášť [Europe.css](../akropia-game/src/main/resources/gui/Europe.css). Posun mola v obrázku bez úpravy odpovídajícího UI proto může způsobit, že lodě nebo lidé budou stát mimo zamýšlené místo.

### Papír, dřevo a skutečné grafy

[StatisticsBackground](../akropia-game/src/main/java/org/akropia/gui/screen/statistics/StatisticsBackground.java) opakuje `background-wood2.png` a doprostřed položí `book2.png`. [TurnReportBackground](../akropia-game/src/main/java/org/akropia/gui/screen/turnreport/TurnReportBackground.java) postupuje stejně s `page.png`. Oba prostřední obrázky zachovávají původní rozměr. [RepeatingBackgroundPainter](../akropia-game/src/main/java/org/akropia/gui/background/RepeatingBackgroundPainter.java) začíná dláždění dřeva od středu canvasu směrem ven.

Čáry grafů nejsou nakreslené v SVG knihy. [StatisticsPanel](../akropia-game/src/main/java/org/akropia/gui/screen/statistics/StatisticsPanel.java) vytváří JavaFX `NumberAxis` a `LineChart<Number,Number>` nad skutečnými herními daty. Budoucí změna vzhledu grafů proto patří také do tohoto kódu a [Statistics.css](../akropia-game/src/main/resources/gui/Statistics.css), nejen do ilustrace pozadí.

### Rámy a dialogy přes CSS

Šest obrázků se načítá přímo z CSS: `dialog-petr.png`, `bullet.png`, `colony-fields.png`, `colony-frame.png`, `colony-building-queue.png` a `colony-warehouse.png`. Jejich použití je bez opakování. Rozměr obrázku není vždy totožný s rozměrem panelu:

| Obrázek | Rozměr souboru | Současná komponenta a obsah |
| --- | --- | --- |
| `dialog-petr.png` | 501 × 378 | [dialogs.css](../akropia-game/src/main/resources/gui/dialogs.css): panel 505 × 380, pravý textový padding 200 kvůli postavě; [DialogWithMan](../akropia-game/src/main/java/org/akropia/gui/dialog/DialogWithMan.java) připojuje styl. |
| `bullet.png` | 15 × 15 | [TurnReport.css](../akropia-game/src/main/resources/gui/TurnReport.css): prvek min. 20 × 20, posun Y 5. |
| `colony-fields.png` | 145 × 145 | [Colony.css](../akropia-game/src/main/resources/gui/Colony.css): panel max. 150 × 150 s paddingem 4 vlevo/nahoře. Vnitřní canvas kreslí 3 × 3 políčka, tedy 135 × 135. |
| `colony-frame.png` | 100 × 134 | Panel běžné stavby má preferované i maximální rozměry 100 × 135; uvnitř stavba, pracovníci a produkce. |
| `colony-building-queue.png` | 264 × 135 | Panel tesaře má preferované i maximální rozměry 264 × 137; canvas má posun X −82, popis X +37; kliknutí otevírá stavební frontu. |
| `colony-warehouse.png` | 846 × 134 | Panel skladu má minimální a preferovanou šířku 847, pevnou výšku 137 a posun X 220 a Y 293; vnitřní canvas posun `(10,−20)`. |

Pro `Colony.css` existuje také [Colony.scss](../akropia-game/src/main/sass/Colony.scss). Maven profil `sass` definuje generování CSS; běžný build tento profil automaticky nepoužívá. Při budoucích změnách rámů je nutné držet zdroj SCSS a používané CSS ve shodě.

### Náklad, kurzory, značky trasy a animace

[PanelCrateView](../akropia-game/src/main/java/org/akropia/gui/dock/PanelCrateView.java) zobrazuje `crate-open.png` nebo `crate-closed.png` přes `ImageView` s `fitWidth=45`, `fitHeight=45` a zachováním poměru stran. Na otevřenou bednu se přidává obrázek jednotky či zboží. Vlastní PNG bedny má 200 × 200.

[CursorServiceImpl](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/CursorServiceImpl.java) z `cursor-goto.png` vytváří JavaFX `ImageCursor` s aktivním bodem **(1,1)**. [MoveModeSupport](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/MoveModeSupport.java) vybírá běžnou, kotevní nebo bojovou značku plánované trasy. [GamePaintService](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePaintService.java) pro značky 25 × 25 používá posun **(10,10)** uvnitř políčka 45 × 45 a podle dostupných kroků vybírá i variantu pro další tah.

[AnimationClouds](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/AnimationClouds.java) posouvá celý `cloud-1.png`, nezmenšuje jej a po průchodu opakuje cyklus. [AnimationFight](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/AnimationFight.java) při boji kreslí statický `crossed-swords.png`; tentýž soubor používá [DialogFight](../akropia-game/src/main/java/org/akropia/gui/dialog/DialogFight.java). Jednotlivé fáze mraku a mečů se z atlasu nečtou.

Odlišný případ je `bird.png` v menu: přes svou příponu jde o **animovaný GIF89a, 480 × 270, 80 snímků**. Java načte celý resource jako `Image`; kód jej kreslí do **80 × 45** a zároveň posouvá horizontálně. `bird-1.png` je také 80snímkový GIF, ale současný odkaz na něj nebyl nalezen. Při budoucím zpracování těchto souborů se nelze řídit pouze příponou.

## Úplný inventář rastrových souborů

Všechny položky jsou v [resources/images](../akropia-game/src/main/resources/images). Zkratka „odkaz nenalezen“ znamená výsledek hledání v aktuálním Java/CSS/build kódu, nikoli doporučení soubor odstranit. Podrobnosti spotřebitelů jsou uvedeny výše. „Původ nedoložen“ znamená, že mezi 24 posuzovanými SVG ani ve skriptu není potvrzený export tohoto obrázku.

| Soubor | Rozměr | Zdroj nebo role |
| --- | --- | --- |
| `background-wood.png` | 200 × 506 | `books2.svg`, odkaz nenalezen |
| `background-wood2.png` | 600 × 922 | `wood.svg`, statistiky a přehled tahu |
| `background.png` | 648 × 432 | `background.svg`, hlavní atlas |
| `bird-1.png` | 480 × 270 | GIF, původ nedoložen, odkaz nenalezen |
| `bird.png` | 480 × 270 | GIF, původ nedoložen, animovaný pták menu |
| `book.png` | 895 × 585 | `books.svg`, odkaz nenalezen |
| `book2.png` | 900 × 888 | `books2.svg`, pozadí statistik |
| `buildings.png` | 560 × 490 | `buildings.svg`, atlas staveb |
| `bullet.png` | 15 × 15 | `bullet.svg`, CSS odrážka |
| `buttons.png` | 200 × 200 | `buttons.svg`, atlas tlačítek |
| `cloud-1.png` | 799 × 479 | `clouds.svg`, překryv mapy |
| `cloud-2.png` | 1000 × 795 | `clouds.svg`, odkaz nenalezen |
| `colony-bottom.png` | 71 × 62 | Výřez `colony.png`, spodní kraj |
| `colony-building-queue.png` | 264 × 135 | Metadata `colony-frame.svg` i `colony-frames.svg`; DPI podporuje první, CSS panel |
| `colony-fields.png` | 145 × 145 | Stejná dvojice zdrojů; DPI podporuje `colony-frame.svg`, CSS rám polí |
| `colony-frame.png` | 100 × 134 | Odpovídající vrstva `colony-frame.svg`, přesný exportní recept nedoložen |
| `colony-top1.png` | 65 × 203 | Výřez `colony.png`, levý kraj |
| `colony-top2.png` | 85 × 190 | Výřez `colony.png`, pravý kraj, drobná pixelová odchylka |
| `colony-warehouse.png` | 846 × 134 | `colony-frame.svg`, CSS sklad |
| `colony.png` | 780 × 758 | `colony-background.svg`, centrální krajina |
| `crate-closed.png` | 200 × 200 | Výřez `crates.png`, zavřený slot |
| `crate-open.png` | 200 × 200 | Výřez `crates.png`, otevřený slot |
| `crates.png` | 200 × 400 | `crates.svg`, exportní mezisoubor, runtime odkaz nenalezen |
| `crossed-swords.png` | 70 × 70 | Původ nedoložen, boj na mapě a dialog |
| `cursor-goto.png` | 30 × 30 | Výřez `cursors.png`, kurzor |
| `cursors.png` | 30 × 90 | `cursors.svg`, exportní mezisoubor, runtime odkaz nenalezen |
| `dialog-petr.png` | 501 × 378 | `dialog.svg`, CSS dialog |
| `europe-left.png` | 83 × 624 | Výřez `europe.png`, levý kraj, drobná pixelová odchylka |
| `europe-right.png` | 22 × 624 | Výřez `europe.png`, pravý kraj, drobná pixelová odchylka |
| `europe.png` | 780 × 624 | Skript vybírá `europe1.svg`, centrální přístav |
| `icon-steps-25x25.png` | 25 × 25 | Výřez `cursors.png`, chůze |
| `icon-steps-anchor-25x25.png` | 25 × 25 | Výřez `cursors.png`, kotva |
| `icon-steps-anchor-turn-25x25.png` | 25 × 25 | Stejný výřez kotvy, další tah |
| `icon-steps-fight-25x25.png` | 25 × 25 | Původ nedoložen, bojová značka trasy |
| `icon-steps-fight-turn-25x25.png` | 25 × 25 | Původ nedoložen, bojová značka dalšího tahu |
| `icon-steps-turn-25x25.png` | 25 × 25 | Stejný výřez chůze, další tah |
| `icon-steps.png` | 551 × 551 | Původ nedoložen, odkaz nenalezen |
| `kings-seal-shadow.png` | 40 × 41 | `kings-seal.svg`, nesplněný cíl |
| `kings-seal.png` | 40 × 41 | `kings-seal.svg`, splněný cíl |
| `market-bottom.png` | 65 × 598 | Výřez `market.png`, pravý kraj |
| `market-top.png` | 10 × 598 | Výřez `market.png`, levý kraj |
| `market.png` | 700 × 598 | `market.svg`, centrální tržiště |
| `page.png` | 600 × 727 | `books2.svg`, přehled tahu |
| `splash-screen.png` | 200 × 200 | Metadata `logo.svg`, spouštěcí obrázek JVM |
| `sunset-bottom-line.png` | 48 × 75 | Výřez `sunset.png`, spodní kraj menu |
| `sunset-top-line.png` | 65 × 90 | Výřez `sunset.png`, horní kraj menu |
| `sunset.png` | 781 × 651 | Skript vybírá `sunset2.svg`, centrální menu |

[Obrazový přehled všech 47 souborů](graphics-assets/raster-overview.jpg) ukazuje zmenšené náhledy. U GIFů zachycuje pouze první snímek. Pro přesné výřezy atlasů slouží samostatné mřížky výše; pro posouzení detailů původní soubory.

Distribuční ikony mimo tento adresář nejsou součástí uvedených 47 položek. `akropia-dist/src/icon.png` obsahuje kostel a odpovídá 1024px obrazu v tamním `icon.icns`, zatímco `akropia-module` uchovává i staré textové ikony. Současný [MainStageBuilder](../akropia-game/src/main/java/org/akropia/gui/MainStageBuilder.java) vlastní ikonu okna nenastavuje a konfigurace `src/icon.icns` v [akropia-dist/pom.xml](../akropia-dist/pom.xml) je v zakomentovaném appbundle pluginu. Vazbu současných distribučních výstupů na konkrétní SVG bude potřeba sjednotit zvlášť.

Od R-0389 (2. listopadu 2026) mají staré textové ikony `akropia-module/src/icon.icns`,
`icon.ico` a `icon_square_64x64.ico` opakovatelný export z
[icon.svg](../akropia-game/src/graphics/icon.svg). Žádné sestavení je nepoužívá;
distribuční ikona s kostelem se exportem nemění. Potřebné nástroje hostitele jsou
`python3`, `rsvg-convert` (librsvg; spouští se přes `with-fonts.py` s Fontconfig)
a pro ICNS macOS `iconutil`. ICO skládá
[export-legacy-icons.py](../scripts/graphics/export-legacy-icons.py) ze standardní
knihovny Pythonu z PNG obrazů 256, 128, 64, 48, 32 a 16 px; Pillow není potřeba.
ICNS obsahuje standardní sadu `iconutil` 16–512 px včetně variant @2x. Výsledek se
kontroluje vizuálně; samotný běh skriptu není důkaz vzhledu.

```sh
python3 scripts/graphics/export-legacy-icons.py
python3 -m unittest discover -s scripts/graphics -p 'test_legacy_icons.py'
```

## Co zachovat při budoucích grafických úpravách

Technická kompatibilita současné hry vyžaduje zachovat souřadnice, rozměry a význam výstupů, nebo zároveň upravit příslušný kód. Praktický postup pro jednu změnu je:

1. Najít zdroj SVG, skutečný výstupní soubor a všechny jeho spotřebitele. U nejasných ručních exportů nejprve potvrdit vrstvu a oblast na porovnání se současným PNG.
2. U atlasu určit buňku a její runtime alias. Zachovat počátek, velikost, průhlednost a případnou mezeru; pomocné vrstvy nevkládat do exportu.
3. U přebarvovaných SVG zachovat ID příslušných definic a ověřit přebarvený výstup, nejen náhled originálního SVG.
4. Exportovat do dočasného místa v přesných cílových rozměrech. U velkých scén připravit zároveň i jejich krajové výřezy; u beden a kurzorů jejich samostatné soubory.
5. Porovnat výstup s mřížkou a prověřit všechny používané varianty. Pobřeží posoudit také otočené a složené, zboží i při 15/25/30 px, bedny při 45 px.
6. Prohlédnout skutečné obrazovky v různých velikostech okna: návaznost krajů, umístění živých prvků, čitelnost, alfa překryvy a rámy kolem dynamického obsahu.
7. Zařadit společně upravené SVG, výsledná PNG a případné změny mapování/CSS. Aktualizovat tento katalog, pokud se změnil technický význam, rozměr nebo použití.

Výtvarné volby se řídí [minimalistickým manuálem](#minimalisticky-graficky-manual); případné další upřesnění historického období či proporcí na něj naváže. Technická omezení jako otáčení pobřeží, průhledné lesy nebo zmenšování produkčních ikon platí při každé úpravě.

## Nejasnosti a nesoulady k dalšímu řešení

| Zjištěný stav | Význam pro další práci |
| --- | --- |
| Export není součást buildu a skript nyní volá jen `bullet()` | Udržované rodiny pokrývá [manifest exportu](#manifest-exportu); jeho skutečná shoda se uloženými PNG se dokládá ve funkční evidenci. |
| Ruční exporty nemají jednotný manifest výběrů/vrstev | Platí pro 39 souborů mimo manifest; metadata jsou vodítko a přesný recept je nutné potvrdit. |
| `sunset`/`sunset2`, `europe`/`europe1`, dvě sady rámů | Je potřeba zachovat rozlišení aktuálně doloženého zdroje a alternativní kresby. |
| `button_cut_tree` a `button_build_road` sdílejí `(3,2)` | Mapování se liší od očekávání podle kresby pařezu v `(1,2)`; v tomto rozboru nebylo opraveno. |
| `frigate_left` je registrovaná bez odpovídajícího současného použití | Vůz má od R-0024 aktivní resolver; zrcadlo fregaty zůstává samostatnou odchylkou. |
| Pro 12 typů staveb nejsou aliasy | Při rozšíření použití těchto typů je potřeba doplnit grafické pokrytí nebo ošetřit chybějící obrázek. |
| Značky chůze/kotvy pro různé tahy jsou totožné | Rozdílné názvy dnes nenesou rozdílný vzhled. |
| Dvě `.png` jsou ve skutečnosti GIFy | Automatické nástroje musí ověřovat obsah formátu; převod jediného snímku by zahodil animaci. |
| Některé soubory nemají nalezený runtime odkaz či doložené SVG | Je nutné dohledat záměr/původ před úklidem; tento popis je neoznačuje k odstranění. |
| Barvy existují v properties, SVG, CSS i Java | Jednotná budoucí paleta bude vyžadovat sladění všech těchto míst. |

Starší [vývojová dokumentace](../akropia-site/src/site/apt/development.apt) popisuje ruční export `background.svg` a skrývání vrstvy `description`. Obsahuje ale překlep `scr/graphics` a odkaz na již nepřítomnou třídu `BackgroundImageLoader`. Aktuálním zdrojem rozměrů jsou výše uvedené loadery a `TileImageParams`.

## Mapa, kolonie a jednotky

Výchozí technický inventář zachycuje stav z října 2026. Při změnách se řiďte
aktuálním manifestem exportu, pravidly výše a skutečnou velikostí v rozhraní.

<a id="colony-axes"></a>
## Společné osy kolonie

1. [Detail kolonie](ux.md#colony-axes) zachovává 72px horní lištu, název
   Playpen Sans 28 a světlý stavový pruh bez modrého lemu. Název a údaje
   o obyvatelstvu, svobodě a podílu krále (14 px) mají společné účaří.
   Spodní okraj písmen názvu lícuje s kresbou pobřeží a rámečkem tlačítka
   Zpět do hry přibližně 9 px nad dělicí linkou. Popisky uvnitř tlačítek zůstávají
   vycentrované. Pobřeží má při zobrazení výšku 60 px. Motiv „Návrat do
   zátoky“ zobrazuje loď s příčnou plachtou a okem na přídi, slunce a osadu
   s cypřiši. Nadpisy sekcí používají velikost 24.
2. Vektorové zdroje `akropia-game/src/graphics/colony-coast.svg` a
   `colony-rule.svg` mají černé pero o výsledné šířce přibližně 2 px
   a ploché výplně. V kolonii se linka natahuje jen vodorovně přes celou
   šířku příslušné sekce. Nad nadpisem zabírá pruh vysoký 8 logických px.
   U budov stačí spodní okraj horní lišty.
   Export PNG v dvojnásobném rozlišení obnoví příkaz
   `python3 scripts/graphics/export-graphics.py colony-axes --install`.
   Shodu ověří stejný příkaz s `--check` místo `--install`.

## Menší historické ilustrace v nápovědě

1. `akropia-game/src/graphics/knowledge-small/` obsahuje 24 skutečných
   vektorových předloh pro 25 položek poznání. Vycházejí z velkých kreseb;
   husté nápisy a drobné architektonické linky jsou zjednodušené. Obrys
   je černý (#000000), 2 logické px při zobrazení 160 × 120, výplně ploché.
2. Skupina manifestu `knowledge-small` exportuje PNG 320 × 240 do
   `images/knowledge-small/`. `KnowledgeReference.createHelpView` je používá
   v nápovědě i v pravém detailu. Skupina `knowledge-tree` má v adresáři
   `akropia-game/src/graphics/knowledge-tree/` vlastní kresby pro 64 × 48 px
   (24 motivů a první město) a tři značky stavu pro 20 × 20 px.
3. Opakovatelný export a jeho ověření popisuje [stránka poznání](knowledge.md).

<a id="trade-route-paper-tabs-2026-12-05"></a>
## Kartotékové záložky obchodní trasy

1. Schválená první varianta používá otevřený spodní okraj aktivní záložky,
   bez žlutého zvýraznění. Všechny plochy stránky mají papír `#FFF9EC`;
   [ovládání a fokus](ux.md#trade-route-direct-editing) určuje UX dokumentace.
2. `akropia-game/src/graphics/trade-route-tab-frame.svg` je skutečná vektorová
   cesta bez bitmapy: jemně nepravidelné horní a boční kontury, černé pero
   `#000000` šířky 2 jednotky na plátně 96 × 48. Export 2× dává PNG
   192 × 96; CSS zobrazí 12px výřezy v 6 logických px. Spodní linku kreslí
   TabPane, aktivní záložka ji překryje krémovou plochou.
3. Opakovatelný export je součástí skupiny `controls` v manifestu:
   `python3 scripts/graphics/export-graphics.py controls --install`, kontrola
   stejným příkazem s `--check`. Uzavřený `trade-route-frame.svg` zůstává
   rámečkem rozbalovacích sekcí.

<a id="light-coast-2026-12-01"></a>

<a id="food-artwork-2026-11-24"></a>

## Jídlo a rybolov

1. Schválená ryba 03 je šikmá, s plochou modrozelenou výplní. Výnos vody
   a říčních polí používá rybu, zemědělský výnos obilí, společná zásoba košík
   s obilím a rybou. Význam zásoby určuje [pravidlo jídla](game-rules.md#food-presentation-2026-11-24).
2. Editovatelné zdroje v `akropia-game/src/graphics/production-goods/` jsou
   `production-fish.svg`, `production-fish-small.svg`, `production-grain.svg`,
   `production-grain-small.svg`, `good-food.svg` a `good-food-tiny.svg`.
   Obsahují skutečné vektorové cesty, ploché výplně a černou linku `#000000`
   přibližně 2 logické pixely. Menší varianty 24 a 15 px zjednodušují kresbu;
   nejsou zmenšeným velkým rastrem. Velké ikony mají 45 px.
3. Opakovatelný export a kontrola všech šesti PNG:
   `python3 scripts/graphics/export-graphics.py food --install` a
   `python3 scripts/graphics/export-graphics.py food --check`.
   Skupina používá stávající renderer a manifest bez nové závislosti.

## Lodě B5 a karavela K5

1. Uživatel vybral [B5](graphics-assets/ships-2026-11-02/selected-b5.png) pro všech šest lodí, s karavelou nahrazenou variantou [K5](graphics-assets/ships-2026-11-02/selected-caravel-k5.png). Výběr a přejímku vlastní R-0397. PNG návrhy jsou vizuální předlohy, nikoli produkční zdroje.
2. Produkční [units.svg](../akropia-game/src/graphics/units.svg) má samostatně editovatelné tvary ve skupinách U30–U35. Pět otevřených plachet je velkých, karavela má jednu trojúhelníkovou plachtu K5; válečná loď má svinutou plachtu na vysokém ráhně. Tmavé obrysy mají 1,5 logického px a omezenou vnitřní kresbu. Ostatní jednotky a jejich vybavení zůstávají beze změny.
3. Obnovit PNG příkazem `python3 scripts/graphics/export-graphics.py units --install`; shodu ověřit `python3 scripts/graphics/export-graphics.py units --check`. Atlas stále měří 360 × 225 px, jednotlivé obrázky 45 × 45 px s průhledným okrajem 2 px. Zrcadlení dopravních lodí zůstává v existujícím loaderu.
4. Přímý přepočet runtime exportu dal pro frigatu/galeonu/karavelu/obchodní loď/korzára/válečnou loď 261/280/222/219/268/332 tmavých neprůhledných pixelů podle prahu `UnitArtworkTest` (nejméně 100). To je kontrola assetu; skutečné modelové a UI výsledky uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5899).

![Runtime lodě: původní velikost a zvětšený výřez](graphics-assets/ships-2026-11-02/runtime-preview.png)

## Řecký přístav s chrámem

Od 16. prosince 2026 používá domovský přístav stejný papír, písmo a ručně
kreslené dělicí linky jako detail kolonie. Varianta **Povel pod nákladem**
nahrazuje starší celoplošnou scénu. Název a údaj o přistěhovalectví
mají společné účaří. Spodní okraj písmen názvu lícuje se spodním tahem
tlačítka pro návrat do hry.

1. Nové kolonie vlevo představuje [řecká osada nad zátokou](../akropia-game/src/graphics/europe-colonies.svg).
   Na skalnatém břehu stojí tři domky s terakotovými střechami a dva cypřiše.
   Plachetnice v zátoce je součástí ilustrace. Vpravo je
   [mateřské město s chrámem a jeřábem](../akropia-game/src/graphics/europe-harbor.svg).
   Horní [příjezd](../akropia-game/src/graphics/europe-arrival-route.svg) směřuje doprava,
   dolní [odplutí](../akropia-game/src/graphics/europe-departure-route.svg) doleva.
   Lodě a údaje o plavbě se vykreslují nad trasami z živého stavu hry.
2. Vybranou loď označuje světlá olivová plocha, ruční rámeček a
   [značka směrem k nákladu](../akropia-game/src/graphics/europe-pointer.svg).
   Šest beden má černý obrys, nedostupné pozice jsou přeškrtnuté.
   Obrázek lodi se opakuje u jejího jména vedle povelu k odplutí.
   [Rozmístění a ovládání](ux.md#zarovnani-evropskeho-pristavu) zahrnuje i prázdný přístav.
3. Všech pět SVG má editovatelné cesty s černým tahem přibližně 2 logické px
   a jednobarevné výplně. Rozměry dvojnásobných exportů určuje skupina
   `harbor` v [manifestu](../akropia-game/src/graphics/export-manifest.json).
   Z kořene repozitáře se exportuje a kontroluje takto.

    ```sh
    python3 scripts/graphics/export-graphics.py --install harbor
    python3 scripts/graphics/export-graphics.py --check harbor
    ```

## Atlas řeckých jednotek

1. Produkční [units.svg](../akropia-game/src/graphics/units.svg) obsahuje 40 pojmenovaných skupin U01–U35 a E01–E05, celkem 764 skutečných vektorových cest s plnými výplněmi; neobsahuje bitmapy, externí obrázky ani filtry. Kontury vznikly převodem vybrané předlohy a sjednocením barevných ploch; [záznam výřezů a palety](assets/greek-units-01-2026-11-01/tracing.json).
2. Atlas má nadále 360 × 225 px, osm sloupců a pět řádků po 45 px; ilustrace jsou vystředěné do prostoru nejvýše 40 × 40 px. Stávající poskytovatel zachovává přednost výbavy, poškozený katapult a tři zrcadlené varianty transportních lodí. Změna dosahuje do mapy, kolonie, Evropy, boje a nápovědy přes stejný resource, bez změny Java kódu.
3. Opakovatelný export z kořene repozitáře: `rsvg-convert -o akropia-game/src/main/resources/images/units.png akropia-game/src/graphics/units.svg`. Maven export nespouští. Opakovaný export byl bajtově shodný; kontrola XML potvrdila pouze vektorové elementy. [Vizuálně zkontrolovaný export ve zvětšení a 45 px](assets/greek-units-01-2026-11-01/vector-preview.png) ukazuje všech 40 buněk. Jde o náhled atlasu, nikoli snímek běžící hry.

## Kůň a kladiva — oprava siluety, 1. listopadu 2026

1. Opravuje uživatelem označený tvar koně ve vybrané sadě 15: jediný čenich směřuje doprava, krk pokračuje dolů a hříva leží za hlavou. Hlavy obou kladiv — v nástrojích i samostatné produkci — jsou o něco tenčí. Styl, barvy, násady a všechny herní hodnoty zůstávají zachované.
2. Upravené zdroje `good-horse.svg`, `good-tools.svg` a `good-hammer.svg` obsahují pouze ručně nakreslené vektorové cesty s plnými barvami. [Stávající export](#recke-zbozi-vyrazna-linka-1-listopadu-2026) obnovuje atlas a samostatné obrázky; druhý export dal stejné SHA-256 všech čtyř PNG. Změnily se pouze atlas a PNG kladiva. Přehled ukazuje zvětšení, 45 px a 22 px.

![Opravený kůň a užší kladiva](assets/greek-goods-refinement-2026-11-01/preview.png)

3. Ve hře jsou ikony vidět v [obchodě](assets/greek-goods-refinement-2026-11-01/europe.png) a při [výrobě a nakládání](assets/greek-goods-refinement-2026-11-01/colony.png).

## Středomořské názvosloví zboží

1. Přejmenovává zdroje i runtime obrázky podle závazného mapování: `production-goods/good-grain.svg`, `good-olives`, `good-grapes`, `good-wool` (ovce), `good-clay`, `good-olive-oil`, `good-wine`, `good-cloth`, `good-amphorae`, `good-weapons`, `good-torches` a `good-owls`; samostatné runtime soubory jsou `good-torches.png` a `good-owls.png`. Budovy mají soubory `SMALL_WINERY`/`WINERY`/`LARGE_WINERY`, `SMALL_OIL_PRESS`/`OIL_PRESS`/`LARGE_OIL_PRESS` a `SMALL_POTTERY`/`POTTERY`/`LARGE_POTTERY`. Přesunuté soubory mají bajtově shodný obsah; [manifest exportu](../akropia-game/src/graphics/export-manifest.json) zachovává 62 položek.
2. Výrobní symboly, které stále ukazovaly nahrazené zboží, nahradily beze změny cest schválené vektory R-0384: hrozny místo tabákového listu u tří vinařských dílen, amfora místo napnuté kůže u tří hrnčířských dílen, džbán olivového oleje místo destilačního kotle u malé lisovny a v `terrain-symbols.svg` hlína, ovce, hrozny a olivy místo kůže, bavlny, tabáku a cukrové třtiny. Sudy obou větších lisoven zůstávají. Přesunuté, ale nezměněné SVG si ponechávají původní text `title`/`desc`; změněné soubory mají nové názvy.
3. Při změnách ověřte také exporty sedmi dotčených budov a `terrain-symbols.png` a čitelnost ikon ve velikostech 45 a 22 px.

## Řecké zboží — výrazná linka, 1. listopadu 2026

Všechny ikony mají samostatný [vektorový zdroj](../akropia-game/src/graphics/production-goods/).
Vlna používá symbol ovce. Změny názvů, profesí a výrobních vazeb vysvětlují
[pravidla hry](game-rules.md#mediterranean-goods-naming).

[Manifest exportu](../akropia-game/src/graphics/export-manifest.json) ve skupině
`goods` skládá 16 druhů zboží do atlasu `goods-olive.png`. Zvlášť exportuje
sovy, pochodně a kladiva. Kontrola z kořene repozitáře porovná výsledky s PNG
používanými ve hře.

```sh
python3 scripts/graphics/export-graphics.py goods --check
```

### Zvolená varianta Trochu těsnější

1. Uživatel pro implementaci vybral prostřední variantu srovnání R-0370. R-0371 přenáší levé zarovnání obrázku, názvu a pracovníků do stávající čtyřsloupcové mřížky. Produkce je hned napravo od ilustrace, ikona nad hodnotami.
2. Řádek ilustrace má 46 px, název nejméně 22 px a pracovní pozice 32 px. Dlouhé názvy se zalamují; buňka se podle nich zvětší. Průhledný okraj původního exportu se vynechává pouze při zobrazení pomocí výřezu, SVG zdroje a odvozené PNG zůstávají beze změny.
3. Jde o uživatelem zvolený návrh, nikoli závěr uživatelské studie.

![Implementovaná varianta Trochu těsnější v anglické kolonii](assets/compact-buildings-implemented-2026-10-30/english.png)

<details>
<summary>České názvy a vylepšené budovy v menším okně</summary>

![Česká kolonie s vylepšenými budovami a kompaktním rozložením](assets/compact-buildings-implemented-2026-10-30/czech-small.png)

</details>

## Produkční ikony

Sovy, pochodně a kladiva mají vlastní zdroje
[good-owls.svg](../akropia-game/src/graphics/production-goods/good-owls.svg),
[good-torches.svg](../akropia-game/src/graphics/production-goods/good-torches.svg)
a [good-hammer.svg](../akropia-game/src/graphics/production-goods/good-hammer.svg).
Export s průhledným pozadím má 45 × 45 px. Kolonie zobrazuje ikonu vedle
skutečné produkce. Číslo vykresluje rozhraní jako text.

## Budovy — Lehký nadhled, produkce 30. října 2026

1. Všech 41 podob je překreslených do skutečných SVG: jednoduché tvary, úzká boční stěna, mírně nepravidelná tmavá linka a jednolité krémové, cihlové, olivové a tyrkysové plochy. Nejde o vložení rastrového návrhu do SVG ani o jeho automatické trasování.
2. Přístřešky, přízemní dílny a patrové manufaktury zachovávají profesní atributy i skutečné počty úrovní. Stáje začínají ohradou; sklady, škola, církev, opevnění a přístav používají odpovídající tvary vybrané předlohy. Zjednodušení a přesné proporce jsou přizpůsobené pevnému hernímu rámu.
3. Jediným produkčním zdrojem zůstává `akropia-game/src/graphics/colony-buildings/TYPE.svg`; názvy, rozměry 320 × 160 a [export](#vektorove-zdroje-budov) se nemění. Pojmenované skupiny oddělují stavbu, střechu a vybavení tam, kde se v kresbě používají. Z těchto zdrojů vznikají průhledné PNG sdílené kolonií a nápovědou. Všechny okraje plátna zůstávají průhledné.
4. Přehledy ukazují kresby vykreslené z produkčních SVG.

| A — řemesla, 22 podob | B — ostatní budovy, 19 podob |
| --- | --- |
| [![Produkční SVG budov, řemesla](assets/building-light-overhead-2026-10-30/levels-a.png)](assets/building-light-overhead-2026-10-30/levels-a.png) | [![Produkční SVG budov, ostatní rodiny](assets/building-light-overhead-2026-10-30/levels-b.png)](assets/building-light-overhead-2026-10-30/levels-b.png) |

5. Skutečné výstupy cílených Docker/Xvfb testů: [základní kolonie](assets/building-light-overhead-2026-10-30/r0361-colony-english.png), [vylepšená česká kolonie](assets/building-light-overhead-2026-10-30/r0361-colony-czech-upgrades.png), [kompaktní kolonie](assets/building-light-overhead-2026-10-30/r0361-colony-small.png), [anglická nápověda v menším okně](assets/building-light-overhead-2026-10-30/r0361-buildings-small-en.png) a [konec české nápovědy](assets/building-light-overhead-2026-10-30/r0361-buildings-end-cs.png).

## Vektorové zdroje budov

Každý ze 41 typů má samostatný zdroj `TYPE.svg` podle názvu v `ConstructionType`.
[Zdroje budov](../akropia-game/src/graphics/colony-buildings/README.md)
popisují geometrii a rozměry. Pro kontrolu používejte stejný postup jako při
exportu a zkontrolujte výsledek ve velikosti používané v kolonii.

```bash
   python3 scripts/graphics/export-buildings.py
   python3 scripts/graphics/export-buildings.py --check
   python3 -m unittest discover -s scripts/graphics -p 'test_building_export.py'
   ```

   Export vyžaduje `rsvg-convert`; převodní VTracer ani Pillow nejsou závislostí exportu či hry. Kontrola nic nepřepisuje a porovnává exporty po bajtech. Referenční export 30. října 2026 používá librsvg 2.61.4 a Cairo 1.18.4; jiné verze rendereru mohou změnit bajty PNG a vyžadují vědomou obnovu a kontrolu celé sady. Od R-0225 je skript zkratkou skupiny `buildings` v [manifestu exportu](#manifest-exportu). Export odmítne runtime PNG bez SVG zdroje (nový zdroj bez PNG kontrola ohlásí jako chybějící) a při chybě rendereru zachová všechny dosavadní exporty.
`BuildingArtworkTest` kontroluje přesně všech 41 modelových typů, SVG s povolenou vektorovou strukturou, průhledné rozměrově shodné a navzájem odlišné PNG. `TC_195_F227_colony_layout_test` kontroluje kolonii a vylepšené budovy; `TC_100_F91_colonizopedia_test` kontroluje všechny obrázky v anglické i české nápovědě. Výsledky a vizuální posouzení zaznamenává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6309); místní přejímka je dokončená, vzdálená publikace nebyla ověřována.

![Přehled všech 41 vektorových budov, náhledy odvozené ze SVG](assets/building-vectors-2026-10-30/all-buildings.png)

## Budovy v nápovědě

1. Používá stávající ilustrace všech 41 úrovní budov v přehledu **Budovy**. Obrázek a název stojí vlevo, stručný přínos, cena a předpoklady vpravo; jednotlivé řady vylepšení drží společné pořadí. Přehled přebírá papírový rám, sdílené písmo a posuvník nápovědy.
2. Skutečné screenshoty z Docker/Xvfb: [anglické široké okno](graphics-assets/buildings-help-2026-10-30/r0351-buildings-en.png), [české okno](graphics-assets/buildings-help-2026-10-30/r0351-buildings-cs.png) a [konec českého přehledu](graphics-assets/buildings-help-2026-10-30/r0351-buildings-end-cs.png).

![Český přehled budov s obrázky a přínosy](graphics-assets/buildings-help-2026-10-30/r0351-buildings-cs.png)

## Minimapa — vybraný vzhled, 30. října 2026

1. Uživatel vybral [přiloženou variantu](assets/minimap-scales-2026-10-30/selected-reference.png) a požádal o implementaci R-0350. Zachovat silné nepravidelné inkoustové tahy, tlumenou tyrkysovou vodu, zelené a okrové odstíny pevniny a neprůhledné šedohnědé neznámo.
2. Minimapa nad informacemi vpravo má kreslicí plochu 220 × 180 logických pixelů. Celý skutečný svět se do ní vejde se zachováním poměru stran; nevyužitá plocha zůstává papírová. Hranice prozkoumaného území neprozrazuje podklad neznámých polí. Jednotky a sídla se zde nekreslí.
3. Krémový obdélník s tmavým podtahem ukazuje skutečně viditelný výřez hlavní mapy. Jeho rozměry se odvozují z okna a světa, nikoli z ilustračního rámečku nebo násobku v návrhu. Změna podkladu a pohyb rámečku jsou nezávislé; tahy zůstávají při posouvání stabilní.
4. Skutečný běh v Dockeru/Xvfb po implementaci: [široké anglické okno](assets/minimap-implementation-2026-10-30/world-minimap.png), [menší okno](assets/minimap-implementation-2026-10-30/world-minimap-small.png) a [česká nápověda po průzkumu](assets/minimap-implementation-2026-10-30/world-minimap-czech.png). Snímky používají testovací pozice F221 a F228; rozsah odkrytí odpovídá těmto partiím.

![Implementovaná minimapa v hlavním herním okně](assets/minimap-implementation-2026-10-30/world-minimap.png)

5. Původní galerie níže jsou historie návrhů.

## Náhled neobjeveného pole

1. Sjednocuje pravý náhled s mapovou mlhou:
   stejné šedobéžové pozadí `#9B9486` a stejný případný otazník podle souřadnic.
   Náhled nepřebírá rámeček výběru ani dočasné mapové efekty a neodhaluje skrytý
   obsah. Při změně vybraného pole se odstraní i přesahy předchozí kresby.
2. Statické kresby známého terénu a pravidla dohledu zůstávají zachované.

![Skutečný náhled vybraného neobjeveného pole s otazníkem](graphics-assets/unknown-preview-2026-10-27/marked.png)

[Stejné ověření pole bez otazníku](graphics-assets/unknown-preview-2026-10-27/unmarked.png).

## Jezero se třemi kruhy K3

1. Uživatel vybral [K3 — Tři drobné kruhy](graphics-assets/lake-animations-2026-10-27/k3.gif)
   a požádal o nasazení na jezera. R-0314 nahrazuje
   vyplněnou siluetu jezírka třemi postupně se rozšiřujícími a mizejícími kruhy.
2. Černá linka má 1,6 logického px, cyklus šest sekund a 120 průhledných snímků
   o velikosti 45 × 45 px. Zachovaná je 5% účast a posun podle seedu/polohy;
   výběr jezerních polí se mění až na šestisekundové hranici cyklu, aby kruhy
   přirozeně dozněly. Ryby a jiné významové atributy mají nadále přednost.
3. Herní atlas nyní obsahuje 14 sloupců a 29 řádků (630 × 1305 px). Nových
   120 jezerních snímků navazuje za obě mořské sady. Jejich původních 240 snímků
   zůstává pixelově shodných. Statický terén a průhledná dekorace jezera používají
   snímek 50 se třemi viditelnými kruhy. Export používá stávající `rsvg-convert`
   a soubor `terrain-symbols.png`; za běhu se SVG nepočítá.
4. Břehy, barva jezera, lodní pohyb, rybolov a mořské animace se nemění.
   Stav místního přijetí vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19191);
   návrhový GIF sám neprokazuje běh hry ani publikaci.

## Černé kontury vln

1. Uživatel schválil [poslední náhled s černou čárou](graphics-assets/wave-contours-2026-10-27/selected-black.png):
   vlny mají být černé a stejně silné jako hranice odkryté a skryté mapy.
   Předchozí tři barevné a příliš silné návrhy nejsou zadáním.
2. Nastavuje hlavní vlnu i doznívající stopu
   na černou `#000000` a 1,6 logického px, podle stávajícího cíle obrysu mapy.
   Platí pro oceán, daleké moře i jejich statické náhledy. Nahrazuje starší
   barevné a šířkové nastavení vln z R-0293, nikoli jejich schválený pohyb.
3. Šestisekundový průběh, tvary a průhlednost jednotlivých snímků zůstávají
   zachované. Šipka dalekého moře, jezera, terénní barvy, četnost, priorita
   bonusů a skrytá mapa se nemění.
4. Přiložený obrázek ukazuje schválený návrh.

## Ručně kreslené řeky

1. Uživatel vybral variantu 2, **Ručně kreslené koryto**, z pěti návrhů
   R-0300: plynulé zatáčky s jemně proměnlivou šířkou,
   současná jednolitá barva vody a bez přidané kontury či textury.
2. Ikony bonusů musí zůstat **nad řekou i mostem**; voda nesmí překreslit stříbro
   ani rudu. Zobrazení zachovává identitu a polohu bonusu, rozlišení velikosti
   řeky a pravidla viditelnosti. Malé a velké úseky navazují plynule.
3. Tvar se při posunu mapy, překreslení ani Continue nemění. Most se orientuje
   podle koryta. Přijatý vzhled nemění říční spojení, pohyb ani produkci.
4. [Skutečný snímek hry](graphics-assets/rivers-2026-10-26/hand-drawn-map.png)
   z cíleného Docker/Xvfb běhu ukazuje zakřivené koryto a rudu nad mostem.
   [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7812) rozlišuje
   cílené testy, povinnou lokální přejímku a historické neúspěšné pokusy.

## Sjednocená síla kontur mapy

1. Uživatel vybral [druhou variantu](graphics-assets/map-outline-2026-10-26/selected-02.png); realizaci vlastní R-0291. Obrázek je orientační návrh vytvořený ImageGenem, nikoli snímek implementované hry. Zadání sjednocuje sílu mapových kontur s horními ikonami při zachování původních tvarů a barev.
2. Referenční ikony mají tah 2,4 v buňce 48 a zobrazují se ve 32 logických px: výsledný tah je 1,6 px. Lesy a vnitřní pobřežní/průzkumné křivky v `background.svg` přecházejí na 0,47 SVG jednotky, tedy přibližně 1,6 px při stávajícím exportu. Domky a vlajky v `colonies.svg` používají 1,6; bonusy v `terrain-symbols.svg` 12 při měřítku 0,135, tedy 1,62 px.
3. Stávající terénní kresby mají přibližně 1,69 px a vybrané rastrové jednotky již výrazné tmavé kontury. Jejich kresba zůstává zachována. Mřížka a běžné otazníky zůstávají podružné; šířky řek si zachovávají význam. Samostatná volba tvaru a animace vln není touto úpravou nahrazena.
4. Exporty zachovávají rozměry a průhlednost atlasů. Pro `background.png` platí [stávající výřez](#presne-nasledne-vyrezy-png); ostatní atlasové SVG se exportují přímo pomocí `rsvg-convert -o <výstup.png> <zdroj.svg>`. Změna sdílených atlasů se projeví také v existujících náhledech a nápovědě. [Snímek implementace](graphics-assets/map-outline-2026-10-26/implemented-map.png).

## Vybrané terény a bonusy

1. Uživatel vybral **T01–T14 ze sady 10**, **B01–B03 ze sady 09**
   a **B04–B12 ze sady 08**; implementaci vlastní R-0274.
   Zdrojové listy jsou zachované jako [sada 10](../akropia-game/src/graphics/terrain-selection-10.png),
   [sada 09](../akropia-game/src/graphics/terrain-selection-09.png)
   a [sada 08](../akropia-game/src/graphics/terrain-selection-08.png).
2. Editovatelný přepis vybraných siluet je [terrain-symbols.svg](../akropia-game/src/graphics/terrain-symbols.svg).
   Atlas po rozšíření R-0277 má 630 × 135 px: první řada obsahuje 14 náhledů terénů v pořadí
   `TerrainType.TERRAINS`, druhá 12 bonusů v pořadí neprázdných `ResourceOverlay`
   a dvě prázdné buňky. Třetí řada obsahuje průhledné kresby stejných 14 terénů. Každá buňka má 45 × 45 px bez mezery.
3. Původní integrace R-0274 zachovala barvy pobřežního atlasu; R-0277 je
   nahrazuje rozlišenými barvami a přebarvením pobřeží podle pravidel níže.
   Vybrané motivy zachovávají jednolité výplně. Tah terénu má 1,69 px,
   bonusu 1,49 px. Bonus je průhledná vrstva s přibližně 27px motivem vpravo nahoře,
   aby nechal místo ostatním prvkům. Výběrové rámečky ani označení T/B se neexportují.
4. `ImageLoaderTerrainSymbols`, `TerrainImageProvider` a `ImageProvider` vlastní
   společné obrázky pro mapu, náhledy a nápovědu. `PaintService` kreslí bonus
   stejnou cestou jako Colonizopedia. Náhodné staré terény a velryby již vybrané
   motivy nestřídají; existující variace lesa zůstává samostatnou vrstvou.
5. Reprodukce exportu: `rsvg-convert -o akropia-game/src/main/resources/images/terrain-symbols.png akropia-game/src/graphics/terrain-symbols.svg`.
   Zdroj neobsahuje text ani externí obrázky.

## Obrazová nápověda terénů a bonusů

Přidává do Colonizopedie tabulky terénů a zvláštních zdrojů. Používají existující herní dlaždice, les a stejné barevné značky jako mapa; názvy rozlišují terény se sdílenou grafikou. Text zachovává Playpen Sans Regular, zalamuje se v tabulce a obsah lze rolovat. Číselné vlastnosti a přípustné terény čte nápověda přímo z modelu.

## Kontextové nabídky

1. Společný vzhled v [ContextMenus.css](../akropia-game/src/main/resources/gui/ContextMenus.css)
   používá papírovou plochu a Playpen Sans Regular 14. Uživatelem vybraná varianta 1
   z 25. října 2026 v R-0276 požaduje viditelně ruční
   jediný tah pera: nepravidelný obrys, mírně prohnuté hrany a měkké spoje.
   Zaměřený řádek má teplou plochou výplň. Výběr kolonie zachovává vlastní
   kreslený obrys. V [nabídkách jednotek](ux.md#unit-order-menus) včetně
   příkazu Jettison goods a podnabídek se od 15. prosince 2026 obrys
   jednotlivých položek nekreslí ani při zaměření.
   Styl načítá hlavní scéna i dialogy.
2. Název akce je vlevo, skutečný JavaFX akcelerátor v samostatném sloupci vpravo
   s ručně kresleným rámečkem klávesy. Také vlastní příkazy jednotky oddělují
   existující lokalizovanou zkratku od viditelného názvu; klávesa zůstává vpravo.
   Zvýraznění nezvyšuje tloušťku písma. Položka bez zkratky nemá zástupnou
   klávesu; tato změna nezavádí nové zkratky ani jejich obsluhu.
3. JavaFX nadále vlastní rozvržení, polohu u okraje obrazovky, klávesovou navigaci,
   potvrzení a zavření. Původní rozsah vlastní R-0271,
   vybraný kreslený obrys R-0276.

4. Zpřesňuje nabídku jednotky podle
   [vybraného kompaktního náhledu](graphics-assets/context-menus-2026-10-25/compact-menu-proposal.png):
   název jednotky je prostý nevybíratelný text bez zvýraznění, jediná dělicí
   čára je hned pod ním. Mezi příkazy zůstávají malé svislé mezery,
   před rozpuštěním větší mezera. Klávesy si ponechávají svůj rámeček.
   Podnabídka výběru jednotky patří pod dělicí čáru mezi ovladatelné položky.
   Náhled je návrhová předloha; ověřené snímky patří do

## Titulkový pruh macOS

Připravuje sjednocení systémového titulku hlavního okna s papírovou barvou `#FFF9EC`. Zachovává systémový název, ovládací tlačítka a změnu velikosti okna. Jde o titulek okna, nikoli horní lištu nabídek celého macOS. Kontrola na odemčeném Macu dne 27. října 2026 neprošla: uživatel potvrdil jinou barvu titulku. Nastavení scény a stylu JavaFX samo o sobě požadovaný vzhled nedokazuje; R-0281 byl na pokyn uživatele 2. listopadu 2026 zrušen a přesunut do `done/`; nejde o potvrzení úspěšné vizuální přejímky.

## Vybraná podoba kolonie

Kolonie používají kompozici **Do hloubky**. Počet domků se řídí obyvateli pracujícími uvnitř kolonie: **1–3 → jeden, 4–7 → dva, 8 a více → tři**. Jednotky na mapě se nezapočítávají. Palisáda, fort a fortress se kreslí podle nejvyšší skutečně dokončené obranné stavby i po nuceném úbytku obyvatel. Bez stavby se hradba nekreslí. Zůstává malá národní vlajka, název bez rámečku a podle [R-0291](#sjednocena-sila-kontur-mapy) tah 1,6 logického pixelu; drobný přesah patří ke schválenému motivu. Kolonie mimo dohled používá poslední pozorovaný počet obyvatel, opevnění, jméno a vlastníka. Implementaci a ověření sleduje R-0280.

Zdroj runtime atlasu je [`colonies.svg`](../akropia-game/src/graphics/colonies.svg), exportovaný příkazem `rsvg-convert -o akropia-game/src/main/resources/images/colonies.png akropia-game/src/graphics/colonies.svg`. PNG má 512 × 512 px; každý výřez 128 × 128 px se kreslí jako 64 × 64 logických px s počátkem políčka posunutým o 10 px. První tři řádky nesou jeden/dva/tři domky, sloupce žádné opevnění/palisádu/fort/fortress. Poslední řádek obsahuje samostatné nizozemské, francouzské, anglické a španělské vlajky. Korunní kolonie používá národ příslušné Koruny. Boční náhled má šířku 53 px, aby drobný přesah zůstal viditelný.

## Oddělovací linky hlavní obrazovky

1. Uživatel schválil druhý návrh: tenké, mírně nepravidelné linky se stejným optickým tahem a barvou jako obrysy tlačítek. Silnější první návrh se nepoužije. Oddělují horní menu, pravý panel a spodní stavový řádek včetně jeho tří polí.
2. Používá existující `game-toolbar-frame.png`: stejný výřez 12 px a cílovou šířku okraje 6 logických px jako tlačítka. Tento pás obsahuje přibližně 2px inkoustovou linku; šířka pásu není tloušťka tahu. Zobrazuje se pouze potřebná hrana, původní rovná čára je průhledná. Obrázek ani tlačítka se nemění.
3. Styl je omezen na hlavní obrazovku. Skutečné snímky, vybrané scénáře a stav přejímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18397).

## Mapa bez mezery u linek

1. Navazuje na schválené linky R-0286: mapa má dosahovat přímo k jejich inkoustu, bez světlého pásku pod menu, vedle pravého panelu a nad stavovým řádkem. Zachovává se stejný obrázek, měřítko, barva i ruční tvar.
2. Pouze tyto tři hrany překrývají průhledný vnější okraj rámečku pomocí záporného odsazení obrázku. Vnitřní oddělovače stavových údajů ani tlačítka se nemění.

## Říční koridory

1. Používá stávající šířky a barvu řek.
   [Pravidla koridoru](game-rules.md#river-corridors) odstraňují souběh s
   lesem, orbou a sídlem; běžný rybolov nepotřebuje další značku ryby.
2. Cesta na řece se vykresluje jako krátký mostek v dosavadních barvách cesty,
   s tenkým okrajem a příčkami, natočený napříč viditelným ramenem toku. Stříbro a ruda používají dosavadní drobnou
   značku v horní pravé části políčka. Žádný nový atlas ani asset nevzniká.
   Vykreslení zachovává mlhu, jednotky, výběr a napojení známých úseků toku.
3. Pixelové a hráčské ověření mostku, toku a pokračování hry patří do TC-90;
   [skutečný snímek z Dockeru](graphics-assets/rivers-2026-10-26/implemented-map.png)
   ukazuje příčný mostek a oddělenou značku stříbra.

## Barva jezer

1. Jezera používají stejnou plochou barvu jako řeky (`#426F70`). Zdrojem
   zůstává vektorové `terrain-symbols.svg`; export skupiny `terrain-fog`
   vytváří runtime atlas. Stávající animace K3 zůstává zachovaná.
2. Změna platí pro jezerní terén na generovaných i pevných mapách.
   Oceán a jeho animace se nemění.

## Náhledy připravených světů

1. Galerie nové hry používá pět skutečných vektorových zdrojů v
   `akropia-game/src/graphics/free-play/`. Obrysy vycházejí z terénu připravených
   map, mají jemně nepravidelnou geometrii, černé pero šířky 2 logické pixely
   a ploché barvy moře, pevniny a ledu. Neobsahují bitmapy, gradienty ani stínování.
2. Skupina manifestu `free-play-worlds` definuje opakovatelný export:
   `python3 scripts/graphics/export-graphics.py free-play-worlds --install`.
   `--check` ověřuje shodu exportů. PNG mají 480 × 288 pixelů a galerie je zobrazuje
   jako 240 × 144 logických pixelů, takže šířka pera zůstává stejná.
3. SVG obsahují rozměry mapy a SHA-256 jejího terénu. `FreePlayMapArtworkTest`
   je porovnává se skutečnými daty všech pěti světů a kontroluje rozměry PNG;
   změna terénu vyžaduje upravit vektorový náhled i otisk a opakovat export.
   Test sám neprokazuje vizuální správnost; zobrazení se kontroluje také na
   snímcích Docker/Xvfb scénáře TC24/15.

## Vlajky městských států a místních národů

<a id="greek-player-flags"></a>
<a id="mistni-narody-symboly"></a>

Vlastník má stejnou identitu na mapě, v přehledech i diplomacii. Změna vztahu
nemění vlajku. Při výběru a práci jednotky zůstávají vidět symbol a označení
úkolu. Přiřazení herních profilů popisují [pravidla](game-rules.md#greek-player-identities).

| Vlastník | Symbol | Podklad |
| --- | --- | --- |
| Athény | sova | tmavě modrý |
| Korint | Pegas | červený |
| Milét | lev | tmavý zlatookrový |
| Fókaia | tuleň | fialový |
| Egypťané | ibis | tmavě zelený |
| Féničané | delfín | tmavý tyrkysový |
| Libyjci | antilopa | olivově zelený |
| Etruskové | kanec | pálená terakota |
| Thrákové | jelen | vínový |
| Ilyrové | kozel | břidlicově šedý |
| Skythové | kůň | kaštanově hnědý |
| Arabové | velbloud | tmavý pískově hnědý |

<a id="vybrane-vlajky-03"></a>
### Vybrané vlajky 03 a banner instrukce

1. Pro velké i malé vlajky čtyř mocností je **vybraná varianta 03 — Antická geometrie** z [uložené předlohy](graphics-assets/flags-2026-11-03/03-anticka-geometrie.png). Jejich nahrazení ve všech stávajících použitích vlastní R-0403; názvy a identity nadále vlastní R-0402. Výběr předlohy není hotovou implementací.
2. Nad pravou horní částí každé jednotky na mapě bude svislý banner podle ukázky v barvě vlastníka. **Bez instrukce zůstává viditelný a prázdný; s instrukcí obsahuje právě jedno písmeno její činnosti**, stejné světlé barvy jako zvířata. Písmeno odráží skutečný stav a existující význam značek. Náhodná písmena v návrhových listech nejsou herním pravidlem.
3. Všechna čtyři zvířata jsou celá a mají shodnou světlou výplň; Milét má tmavší okrový podklad. Závazný je [styl černého pera a plochých výplní](#soucasne-zadani-vzhledu), nikoli případné tónování generované předlohy. Produkční SVG, přesné rozměry, kontrast a čitelnost v cílové velikosti teprve projdou přejímkou. Symboly osmi místních národů tento výběr neurčuje.

4. **Schválené značky úkolů (2026-11-03):** `s` — hlídka, `f` — opevnění, `p` — orba, `c` — kácení lesa, `r` — stavba cesty, `g` — cesta k zadanému cíli, `t` — obchodní trasa, `w` — práce pro kolonii včetně rybolovu. Detail jednotky vysvětluje konkrétní práci a příjemce. Banner zůstává prázdný pouze bez přiřazeného úkolu. Při čekání na pohyb, pozastavení nebo blokování písmeno zůstává a detail vysvětluje důvod čekání. Po skončení či zrušení úkolu bez náhrady se banner vyprázdní. Obchodní trasa má `t` i během dílčí plavby k zastávce, nikoli `g`.
5. **Schválené výchozí rozměry pro vizuální ověření:** velká vlajka 120 × 80 logických px, malá 30 × 20 px, banner 16 × 20 px; pravý horní roh políčka s přibližně 2px odstupem. Přesné usazení a rozměry se doladí na skutečně zobrazené lodi, sluhovi a jezdci. Tyto hodnoty nejsou výsledkem herní přejímky; drobná kresba musí zachovat celé zvíře, méně detailů a společné přibližně 2px černé pero. Vizuální ověření je implementační úkol, nikoli nevyřešený výběr stylu.

### Vlajky a rybářský člun

1. Kandidát z 2026-11-03 má skutečné vektorové zdroje
   `akropia-game/src/graphics/national-flags.svg`, `national-flags-small.svg`
   a `fishing-boat.svg`. Velká vlajka má 120 × 80 logických px, malá 30 × 20 px;
   malé celé zvíře má samostatně zjednodušenou geometrii. Atlasy mají průhledný
   prostor pod vlajkami pro čtvercový loader. Zdroj neobsahuje bitmapy.
2. Obě velikosti používají černou konturu `#000000` přibližně 2 logické px a ploché
   výplně. Všechna zvířata mají společnou světlou `#FFF1CA`. Odvozené PNG mají
   dvojnásobné rozlišení. Opakovatelný export je ve skupině `national-flags`
   sdíleného manifestu: `python3 scripts/graphics/export-graphics.py national-flags --check`.
3. Mapový banner ukazuje modelový `getTaskSign()`; práce je `w`, obchodní trasa `t`,
   cíl `g` a běžné instrukce ponechávají schválená písmena. Zbývající pohyb nemění
   existenci úkolu. Rybář používá malý člun jako zobrazení místního rybolovu, nikoli
   samostatně ovladatelnou loď či další herní jednotku.

## Světlé pobřeží navazujících úvodních obrazovek

1. Uživatel schválil variantu „Světlé pobřeží“ pro Nastavení, Načtení hry
   a všechny kroky Nové hry. První hlavní menu zachovává dosavadní kompozici.
   Souvislá krémová plocha `#FFF9EC` dosahuje za obsah; dole zůstává
   56 logických px moře a 16 px země. Samostatný panel nad mořem odpadá.
2. Nadpis přebírá místo názvu Akropia: levý okraj společné vystředěné
   oblasti široké nejvýše 1440 px s bočním odstupem 16 px, spodní inkoust
   písmen 86 px od horního okraje. Existující návratové tlačítko je vpravo
   v záhlaví před sluncem; žádné druhé návratové tlačítko nevzniká.
3. Pod nadpisem zůstává 16px odstup, obsah se posouvá samostatně a končí
   16 px před pobřežím. Slunce na světlých stránkách nemá odraz přes formulář.
   Používají se beze změny skutečně vektorové `menu-sun.svg` a
   `menu-boundary.svg` i jejich stávající exporty; mění se pouze rozmístění
   a ořez při vykreslení. Pero zůstává černé a 2 px, výplně jednobarevné.
4. [UX pravidlo](ux.md#light-coast-2026-12-01) vlastní návraty a čitelnost;
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21944) vlastní
   skutečnou přejímku. Schválený vzhled sám není výsledkem testů.

5. Doplnění z 1. prosince 2026 zarovnává celé formuláře k levému okraji
   této stránky a zachovává podklad posuvných panelů i při fokusu. Editor
   kláves otevřený z menu používá stejné pobřeží; ze hry ponechává herní
   rám. Upřesnění téhož dne vyžaduje společnou šířku celé posuvné plochy
   a obsahu, s posuvníkem na společném pravém okraji. Nastavení, Nová hra,
   Načtení i editor kláves nemají vlastní užší posuvné panely. Rozměry
   ovladačů se nenatahují podle šířky stránky. Jde o rozmístění stávajících
   prvků, bez změny SVG či PNG.

<a id="compact-menu-2026-11-30"></a>

## Úvodní menu s krátkým odrazem

1. Schválená varianta 1 odděluje pevnou oblohu a zem (obě 100 logických px)
   od proměnlivě vysokého moře. Slunce i krátký odraz si při změně okna
   zachovávají rozměry. Pod názvem Akropia nejsou ozdobné vlnky; skutečná
   spodní hrana písmen včetně dolního dotahu písmene p leží na úrovni
   spodního obrysu slunce, 86 px od horního okraje herní plochy.
2. Editovatelné zdroje jsou [menu-sun.svg](../akropia-game/src/graphics/menu-sun.svg)
   a [menu-boundary.svg](../akropia-game/src/graphics/menu-boundary.svg).
   Obsahují vektorové cesty, černý tah `#000000` široký 2 logické px
   a ploché výplně bez textur. PNG se vykreslují v původní velikosti;
   hranice vody se pouze opakují vodorovně. Krátký odraz končí přibližně
   124 px pod horizontem, další výška vody zůstává prázdná.
3. Opakovatelný export vlastní skupina `menu-background` v manifestu:
   `python3 scripts/graphics/export-graphics.py menu-background --install`;
   kontrola používá stejný příkaz s `--check`. Starší `sunset2.svg`, jeho
   exporty a `menu-title-waves.svg` zůstávají zachované jako zdrojová historie;
   současné pozadí menu je nepoužívá. Návrhové obrázky z ImageGen nejsou
   produkčními podklady.
4. Zůstává šířkový limit 1440 px, pravý odstup slunce 16 px a náhled vlevo
   od tlačítek. Nastavení a načítání využívají celou výšku moře mezi pevnými
   pásy.

## Zjemnění ikony poznání

1. Uživatel při skutečném hraní odmítl první převod sovy jako příliš výrazný
   vůči okolním ikonám. Původní automatická přejímka a snímky níže dokládají
   tehdejší zobrazení, nikoli přijatelnou vizuální jemnost.
2. Schválená oprava zachovává sovu s olivovou větvičkou, černé pero přibližně
   2 logické px a ploché sezónní barvy. Hlava má hladký obrys, světlé oči bez
   dalšího černého prstence, větvička je oddělená a nohy tvoří jednoduché tahy.
   Cílem je omezit slévání černých kontur při skutečné velikosti 32 px.
3. Zdroj i export zůstávají `game-toolbar.svg` / skupina `controls`.
   [Evidence opravy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2685)
   odděluje kontrolu zdrojů, automatické testy a vizuální posouzení.
4. Snímky opravy ze skutečného Docker/Xvfb zobrazení: [letní lišta](graphics-assets/knowledge-owl-soft-2026-11-19/toolbar.png)
   a [zimní lišta](graphics-assets/knowledge-owl-soft-2026-11-19/winter.png).
   Vývojářská vizuální kontrola není novým uživatelským potvrzením vzhledu.

## Ikona poznání

1. Vybraná varianta 2 nahrazuje budovu s vlajkou sovou s olivovou větvičkou,
   inspirovanou antickou mincí: tělo z profilu, hlava zpředu a kruhové oči.
   Zdroj `game-toolbar.svg`, skupina `congress`, obsahuje pouze editovatelné
   vektorové cesty. Černá linka `#000000` má 3 jednotky v buňce 48 px,
   tedy 2 logické px při zobrazení 32 px; výplně jsou ploché, bez textur.
2. Sdílený atlas zachovává letní olivovou a zimní modrou variantu.
   Stejný motiv používá tlačítko mapy, nadpis Poznání a příslušná nápověda.
   Význam akce, klávesa K a návrat do hry se nemění.
3. Opakovatelný export: `python3 scripts/graphics/export-graphics.py controls --install`;
   kontrola: `python3 scripts/graphics/export-graphics.py controls --check`.

4. Ověřené Docker/Xvfb snímky: [letní lišta](graphics-assets/knowledge-owl-2026-11-19/toolbar.png)
   a [zimní lišta](graphics-assets/knowledge-owl-2026-11-19/winter.png).

## Ilustrace poznání

[Poznání a historické předlohy](knowledge.md) popisují 24 nových editovatelných
SVG, jejich 25 použití, vybrané motivy a zdroje. Skupina exportu `knowledge`
převádí 240 × 180 logických px na 480 × 360 PNG. Obrysy jsou černé 2 px,
výplně ploché a pohledy 2D.
Zkontrolované snímky: [česká nápověda](graphics-assets/knowledge-2026-11-17/help-cs.png),
[anglická nápověda](graphics-assets/knowledge-2026-11-17/help-en.png)
a [výběr poznání](graphics-assets/knowledge-2026-11-17/knowledge-en.png).

<a id="turn-rowers-2026-11-17"></a>
## Veslaři v čekacím modalu

1. Uživatel vybral druhou, svižnější pohybovou studii: šest horních veslařů,
   plný prkenný bok bez průhledů na další posádku a vlny s kapkami.
   [turn-rowers.svg](../akropia-game/src/graphics/turn-rowers.svg) obsahuje
   skutečné editovatelné vektorové cesty, převedené z vybraných šesti fází;
   neobsahuje vložené rastry. Výplně jsou sjednocené na pět plochých barev,
   kontury jsou černé `#000000`, přibližně 2 logické px v cílovém zobrazení.
2. Atlas má 1881 × 836 px, tři sloupce a dvě řady polí 627 × 418 px.
   `TurnWaitingDialog` střídá šest fází po 220 ms, smyčka trvá 1,32 s.
   Dvoupixelový okraj každého pole se ořízne, aby nebyly vidět dělící čáry.
   Ilustrace v okně zabírá 588 × 392 logických px. Zdroj zůstává autoritativní;
   PNG je odvozený runtime export, nikoli náhrada SVG zdroje.
   Následné upřesnění z téhož dne mění pouze modrou výplň `#4D7FB2` na
   `#649B97`, barvu oceánu hlavní mapy z `terrain-symbols.svg`. Geometrie všech
   cest, ostatní barvy a šest fází zůstávají beze změny. Minimum zobrazení
   modalu je nyní dvě sekundy; rychlost animace se nemění.
   Aktuální snímky z Docker/Xvfb (`run-Fbw7I5`):
   [česky](graphics-assets/turn-rowers-2026-11-17/map-ocean-cs.png),
   [anglicky](graphics-assets/turn-rowers-2026-11-17/map-ocean-en.png).
3. Opakovatelný export: `python3 scripts/graphics/export-graphics.py turn-rowers --install`;
   ověření shody: `python3 scripts/graphics/export-graphics.py turn-rowers --check`.
   Používá existující manifest a renderer, bez nové runtime závislosti.
4. [Chování čekání](ux.md) a [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3203)
   popisují minimální dobu, uzavření a kontrolu skutečně vykresleného výsledku.
5. Původní zobrazení před sjednocením modré, z Docker/Xvfb (`run-wZ9lsW`):
   [anglická verze](graphics-assets/turn-rowers-2026-11-17/turn-wait-rowers.png)
   a [česká verze](graphics-assets/turn-rowers-2026-11-17/turn-wait-rowers-cs.png).
   Kontrola potvrdila čitelný text, plný bok bez spodních veslařů a ploché
   barevné výplně s černými konturami. Funkční scénáře kontrolují střídání fází.

<a id="help-topic-menu-2026-11-14"></a>
## Ikony menu nápovědy

1. Schválený návrh přebírá velikost ikon a uspořádání karet z detailu statistik.
   Čtrnáct významových motivů odpovídá tématům: sídla, směrovník, náklad,
   kolonie, kladivo, obchodní šipky, podání rukou, meče, vlajka, sloupce skóre,
   hory, rostlina, lidé a budovy.
2. Editovatelný vektorový zdroj [help-topic-icons.svg](../akropia-game/src/graphics/help-topic-icons.svg)
   má buňky 32 × 32, černé pero `#000000` o šířce 2 logické px,
   mírně nepravidelnou geometrii a plochou olivovou výplň. Neobsahuje rastry,
   stíny, gradienty ani textury. Karty používají samostatnou vektorovou CSS
   konturu se stejnou černou linkou 2 px a okrovou výplň výběru jako statistiky.
3. Opakovatelný export: `python3 scripts/graphics/export-graphics.py help-topics --install`;
   ověření `python3 scripts/graphics/export-graphics.py help-topics --check`.
   Atlas PNG má buňky 96 × 96, `ButtonIcon` je zobrazuje při 32 × 32.

4. Obsahový panel článku používá stejný černý tah `#000000` o šířce
   2 logické px. Jeho stávající editovatelná vektorová CSS kontura má jemně
   nepravidelné křivky; tloušťka tahu se při změně velikosti okna nemění.

5. Snímek implementace z Docker/Xvfb; nejde o návrhový mockup:

![Menu nápovědy s jednotlivými kartami a ikonami](graphics-assets/help-topic-menu-2026-11-14/implemented.png)

## Pruhy stavby a malé ikony

1. Schválený třetí návrh stavebního panelu používá dva kompaktní pruhy s plnými olivovými/okrovými výplněmi a jemně nepravidelnou černou konturou širokou 2 logické px. Geometrie ovládacího prvku je SVG cesta v `Colony.css`, bez gradientů, stínů a textur; nejde o rastrovou ilustraci.
2. Malé ikony zachovávají motivy existujícího kladiva a nástrojů. Jejich samostatné skutečné vektorové zdroje [hammer.svg](../akropia-game/src/graphics/construction/hammer.svg) a [tools.svg](../akropia-game/src/graphics/construction/tools.svg) používají černé pero přibližně 2 px při zobrazení 22 × 22. Skupina `construction-panel` ve společném manifestu exportuje 44px PNG pro ostré zobrazení. Původní ikony zboží se nemění.
3. Opakovatelný export: `python3 scripts/graphics/export-graphics.py construction-panel --install`, kontrola shody `python3 scripts/graphics/export-graphics.py construction-panel --check`. Skutečné zobrazení a přejímka jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5531); koncept z ImageGen není runtime zdroj.

## Výstraha duplicitní zkratky

1. Zdroj `akropia-game/src/graphics/shortcut-warning.svg` je editovatelná vektorová kresba bez rastrů: mírně nepravidelný trojúhelník, černá linka `#000000` o 2 logických pixelech a jednolitá žlutá výplň; bez stínování a textur.
2. Skupina `controls` exportuje `shortcut-warning.png` 96 × 96 px, který `ButtonIcon.WARNING` zobrazuje při 32 × 32 logických pixelech. Opakování: `python3 scripts/graphics/export-graphics.py controls --install`, kontrola `--check`.
3. Skutečné zobrazení a přejímku vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5542).

## Rámečky klávesových zkratek

1. `shortcut-key-frame.svg` přebírá nepravidelnou geometrii sdíleného papírového rámečku, ale používá černý tah `#000000` o šířce 2 logické pixely. Obsahuje pouze vektorovou cestu; plochou výplň kláves a zvýraznění kreslí CSS. Používají jej jen klávesy a křížky editoru zkratek.
2. Manifest skupiny `controls` exportuje `shortcut-key-frame.png` v měřítku 2× (192 × 96); CSS používá řezy 12 px v logické šířce 6. Opakování: `python3 scripts/graphics/export-graphics.py controls --install`, ověření `--check`. Zobrazený výsledek a přejímku vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20610).

## Zelené značky potvrzení a zrušení

1. Přebírá vybraný návrh „1 — Soft corners“: samostatná zelená fajfka a křížek, bez papírových podkladů i bez nápisů přidaných do výtvarného náhledu. Existující lokalizované texty tlačítek zůstávají zachované.
2. Skutečné vektorové cesty jsou v prvních dvou buňkách [action-icons.svg](../akropia-game/src/graphics/action-icons.svg), černý obrys `#000000` má 3 jednotky na plátně 48, tedy 2 logické px při zobrazení 32 × 32. Výplň je jediná olivová `#71864B`; rohy jsou měkké, geometrie jemně nepravidelná. Žádná textura, stínování ani vložený bitmapový podklad.
3. Export: `python3 scripts/graphics/export-graphics.py controls --install`, ověření `--check`. Ostatních 42 buněk atlasu se nemění. Skutečnou hráčskou přejímku a snímek vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20577).

## Rámeček záložek přepravní cesty

1. Používá pro nové záložky a rozbalovací sekce vlastní `akropia-game/src/graphics/trade-route-frame.svg`: skutečná vektorová nepravidelná kontura s černou linkou `#000000`, šířkou 2 jednotky na plátně 96 × 48, bez bitmap. Sdílený starší rámeček ostatních obrazovek se nemění.
2. Recept ve skupině `controls` v exportním manifestu vytváří `trade-route-frame.png` 192 × 96. Opakovatelná kontrola `python3 scripts/graphics/export-graphics.py controls --check` prošla pro všech šest exportů. CSS používá stejnou velikost rohů a devítidílné vykreslení jako existující ovládací prvky.
3. Nový export je zkontrolovaný ve zdrojích i na skutečných Docker/Xvfb snímcích všech tří záložek; vykreslení a konečnou přejímku zachycuje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20171). Kontrola všech šesti exportů a cílená UI přejímka prošly.

<a id="menu-hamburger-2026-11-04"></a>
## Ikona herního Menu — výběr 2026-11-04

1. Uživatel z pěti návrhů vybral **01 — hamburger**, tři černé vodorovné linky. Nahradí dveře se šipkou v pravém krajním tlačítku herní lišty; název Menu a jeho funkce zůstávají. Rozsah a přejímku vlastní R-0411.
2. [Vektorový podklad](graphics-assets/menu-icon-2026-11-04/hamburger.svg) obsahuje pouze cesty, černou linku 2 px v návrhovém plátně 48 × 48 a jemně nepravidelnou geometrii. Platí [trvalý vizuální brief](#soucasne-zadani-vzhledu) a [SVG kontrakt](#zdrojovy-format-herni-grafiky). Výběr návrhu sám nebyl přijetím runtime assetu. Implementace používá samostatný `menu-hamburger.svg`, export `menu-hamburger.png` a `ButtonIcon.MENU`; sdílené ikony odchodu se nemění. Zdrojová linka 3 px na plátně 48 × 48 dává při zobrazení 32 × 32 linku 2 logické pixely. Export a kontrola: `python3 scripts/graphics/export-graphics.py controls --install`, poté `--check`.
3. [Původní porovnání pěti návrhů](graphics-assets/menu-icon-2026-11-04/proposals.png) a [orientační vizualizace v liště](graphics-assets/menu-icon-2026-11-04/toolbar-mockup.png) uchovávají podklad výběru. Vizualizace vznikla pomocí ImageGen a není přesným screenshotem hry; okolní ikony ani její rozložení nejsou zadáním dalších změn.

## Evropský přístav — vybrané rozestupy varianty C

> Historický návrh. Aktuální podobu popisuje [Řecký přístav s chrámem](#recky-pristav-s-chramem).

1. Uživatel 31. října 2026 vybral **variantu C**: obě sekce plavby mírně níže pod horizontem a nejmenší navržená mezera mezi nadpisem a řádkem lodí. Písmo, velikost lodí, barvy a společné ovládání zůstávají podle R-0380. Autoritativní rozsah zaznamenává R-0381, stav `done`.
2. [Uložená varianta C](graphics-assets/europe-voyage-spacing-2026-10-31/variant-c.png) je rastrová návrhová reference vytvořená vestavěným ImageGen z uživatelova snímku. Není herním assetem, pixelově závazným měřením ani důkazem implementace. Přesné odsazení bylo doladěno při implementaci; reference zachovává vybraný návrh.
3. Lokálně přijatá implementace z 31. října 2026 mění jen rozvržení JavaFX: skupiny se umísťují pod namalovaný horizont (čtvrtina výšky moře nad molem) a horní konce obou tras se posouvají s nimi. SVG zdroje a PNG exporty tras i přístavu zůstávají beze změny, nový export není potřeba. Shoda s variantou C byla zkontrolována na runtime snímcích TC194 a TC06; výsledky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6036).

## Evropský přístav — objevitelné odplutí

Původní návrh R-0380 z 31. října 2026 umisťoval tlačítko vedle seznamu
lodí. [Současná varianta](#recky-pristav-s-chramem) spojuje povel pod
nákladem s označením konkrétní lodi.

## Společné okraje přístavu

Název přístavu, nadpis zakotvených lodí, bedny a první ikona zboží
začínají na levém okraji obsahu lišt. Krajní ikony zboží dosahují k oběma
okrajům, mezery mezi ikonami jsou rovnoměrné a ceny jsou vystředěné pod nimi.

Od 29. října 2026 platí pro všechny obrazovky [pravidlo bez vyskakovacích bublin](ux.md#zadne-vyskakovaci-bubliny). Starší zmínky tooltipů níže popisují historický stav.

## Nadpisy herních pohledů, 29. října 2026

1. Používá společný Playpen Sans Regular 28 v levé části horní lišty, existující tlačítka zarovnává doprava a ponechává jejich vzhled. Horní výška 72, boční odsazení 16 a společný limit obsahu 1 440 logických pixelů mají jediného vlastníka v `GameScreenBars.css`.
2. `GameScreenHeader` zarovnává viditelný spodní okraj nadpisu podle [společného pravidla záhlaví](ux.md#nadpisy-hernich-pohledu-navrh-2026-10-29). Zohledňuje tvar písmen v aktuálním textu.
3. Původní snímky z Docker/Xvfb z října 2026 zachycují [mapu světa s nápovědou](graphics-assets/game-headings-2026-10-29/mappa-mundi.png), [Evropu na širokém okně](graphics-assets/game-headings-2026-10-29/europe-wide.png) a [českou nápovědu na širokém okně](graphics-assets/game-headings-2026-10-29/help-czech-wide.png).

## Teplý přístav — vybraná paleta 7, 29. října 2026

> Historický návrh. Aktuální podobu popisuje [Řecký přístav s chrámem](#recky-pristav-s-chramem).

1. Uživatel vybral sedmý návrh „Teplý přístav“. R-0343 nahrazuje pouze `images/europe-harbor.png`: tlumená zelenomodrá voda, světlé šedozelené nebe, teplý kámen, olivová zeleň a několik cihlových střech. Rozměr 1586 × 992 a rozdělení čela mola na 82,5 % výšky zůstávají stejné.
2. Ukazatel přistěhovalectví má průhledné pozadí a dosavadní tmavý text `#27271f` přímo na nebi. Lodě, lidé, nákladové bedny, zboží i společné lišty a ovládání používají dosavadní grafiku a barvy. Hlavní mapa se nemění.
3. Samostatnou ilustraci upravil vestavěný ImageGen podle vybraného návrhu; [přesné zadání a původ](../akropia-game/src/graphics/europe-harbor-palette-07.json) jsou součástí zdrojů. Pozadí neobsahuje UI ani herní data. Stav přejímky a skutečné snímky patří do [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6439); historické návrhy níže zůstávají referencí.
4. Skutečné Docker/Xvfb snímky: [český přístav](graphics-assets/harbor-palette-07-2026-10-29/r0343-harbor-czech.png), [anglický přístav s konci seznamů](graphics-assets/harbor-palette-07-2026-10-29/r0343-harbor-full.png), [prázdný přístav](graphics-assets/harbor-palette-07-2026-10-29/r0343-harbor-empty.png), [menší okno posunuté k nákladu](graphics-assets/harbor-palette-07-2026-10-29/r0343-harbor-small.png) a [víceřádkové oznámení přistěhovalce](graphics-assets/harbor-palette-07-2026-10-29/immigration-pending-english.png). Běžný i delší text zůstává čitelný na světlém nebi; zboží a ovládání zachovávají původní barvy.

## Široké herní lišty

1. Ponechává souvislé krémové pozadí a kreslené hrany přes celé okno, ale omezuje vycentrovaný obsah podle [společného pravidla šířky](ux.md#sirka-obsahu-hernich-list). Nevznikají plovoucí panely ani nové obrázky.
2. Limit i oba styly zůstávají v `GameScreenBars.css`; jednotlivé obrazovky je nepřepisují.
3. Skutečné snímky z úspěšné cílené přejímky při 2 560 × 900: [Evropa](graphics-assets/game-bar-width-2026-10-29/europe.png) a [česká nápověda](graphics-assets/game-bar-width-2026-10-29/help-czech.png). Nejde o návrhové makety; vnitřní oblast lišt má 1 440 pixelů, pozadí a hlavní obsah pokračují přes celé okno.

## Společné kreslené posuvníky

1. Přebírá uživatelem zvolený svislý posuvník nápovědy jako společný výchozí vzhled. Vodorovná podoba má stejné barvy a otočené ručně kreslené tvary.
2. Jediný zdroj je `gui/ScrollBars.css`, importovaný z `Akropia.css` i `dialogs.css`: krémová `#FFF9EC`, obrys dráhy `#716858`, pískový jezdec `#DEC79B` s obrysem `#302D27` a stavem najetí/stisku `#CBB17F`. Oba směry jsou široké/vysoké 20 bodů a používají nativní JavaFX ScrollBar; Slider pro množství či nastavení se nemění.
3. Nápověda už nepotřebuje vlastní svislé pravidlo, Evropa nepoužívá původní olivový jezdec. Čtyři přístavní lišty se zobrazí jen při přetečení. Řádky jednotek drží stejnou výšku nad molem, i když lišta chybí. Původní snímky přístavu níže jsou historií před touto úpravou.
4. Skutečné JavaFX snímky z cílených testů v Docker/Xvfb: [prázdný přístav bez lišt](graphics-assets/shared-scrollbars-2026-10-29/r0337-harbor-empty.png), [český přístav se 43 jednotkami](graphics-assets/shared-scrollbars-2026-10-29/r0337-harbor-czech.png), [všechny seznamy na konci](graphics-assets/shared-scrollbars-2026-10-29/r0337-harbor-full.png), [menší okno s oběma směry posouvání](graphics-assets/shared-scrollbars-2026-10-29/r0337-harbor-small.png) a [zachovaný vzhled nápovědy](graphics-assets/shared-scrollbars-2026-10-29/r0325-help-units-en.png).

## Evropský přístav — Námořní skicář (28. října 2026)

> Historický návrh. Aktuální podobu popisuje [Řecký přístav s chrámem](#recky-pristav-s-chramem).

Aktuální zarovnání podle výběru uživatele z 29. října 2026: dvojice cen prodej/nákup má společný vodorovný střed s ikonou příslušného zboží. Platí pro všech 16 položek i řádky s označením bojkotu. Pořadí cen, písmo, velikost ikon a jejich atlas zůstávají zachované. Obsah zboží včetně nadpisu má podle následného zadání stejné nejméně 16pixelové boční odsazení a vystředěnou maximální šířku 1 440 pixelů jako horní a spodní lišta; krémový podklad zůstává přes celou šířku.

Skutečné snímky R-0346 z Docker/Xvfb, 29. října 2026: [široké okno 2 560 × 1 000](graphics-assets/europe-goods-2026-10-29/r0346-goods-wide.png) a [užší okno 1 000 × 1 000](graphics-assets/europe-goods-2026-10-29/r0346-goods-narrow.png).

1. Uživatel vybral rozložení dvou plaveb vedle sebe, přístav vlevo a lidi vpravo nad dlouhým vysokým kamenným molem. Původní implementaci vlastní R-0335; následné upřesnění R-0336 nahrazuje světlý panel plochými bednami přímo před čelní stěnou. Výklenky, perspektiva a stíny nejsou součástí vybraného vzhledu; ukázková čísla návrhu se nenahrazují pevnými herními údaji.
2. Pozadí `akropia-game/src/main/resources/images/europe-harbor.png` je samostatná ilustrace bez ovládání, jednotek a čísel. Moře se přizpůsobuje výšce, čelo mola si ponechává 112 bodů pro skutečný náklad. Původní obrázky lodí a lidí zůstávají 45 × 45; čtyři seznamy mají samostatné vodorovné posuvníky, nikoli limit 42 jednotek.
3. Vybraný pás **09 — Olivové pobřeží** převádí šestnáct obchodovatelných druhů do společného atlasu `images/goods-olive.png` (180 × 180, čtyři řádky po čtyřech buňkách 45 × 45). Stejné obrázky používá trh, náklad, kolonie a dialogy. Zvony, kladiva a kříže zůstávají původní.
4. Produkční ilustrace a průhledná zdrojová sada byly vytvořeny nástrojem ImageGen 28. října 2026 podle vybraného návrhu. Zdroj ikon je `akropia-game/src/graphics/goods-olive-source.png`; přesné výřezy a mechanický export popisuje sousední `goods-olive-crops.json`. Export odstranil téměř průhledné pozadí (alfa pod 16), ořízl podle alfy a vepsal obrázky do 43 × 43 uprostřed buňky se zachováním poměru stran. Žádný text ani herní údaj není součástí atlasu.
5. Historické JavaFX snímky původního R-0335 z TC194 v Docker/Xvfb zachycují [anglický přístav](graphics-assets/europe-harbor-2026-10-28/r0335-harbor-full.png), [menší okno](graphics-assets/europe-harbor-2026-10-28/r0335-harbor-small.png) a [český přístav R-0335](graphics-assets/europe-harbor-2026-10-28/r0335-harbor-czech.png). Každá skupina má v této testovací partii 43 jednotek.

6. Upřesnění z 28. října: průhledné okolí lodí bez čísel pod obrázky, ruční rámeček výběru, světle modré nebe a ploché kamenné čelo. Trh používá krémovou `#FFF9EC` jako lišty. Jednotkové přepínače jsou výslovně vybranou výjimkou z papírových akčních tlačítek. Příkazy plavby jsou v místní nabídce.
7. Vybraná varianta 2 má šest plochých okrových čel: ruční obvod, svislé spáry prken nebo kříž pro nedostupné místo. `dock.PanelCrateView` kreslí evropská čela pomocí SVGPath v nativní velikosti; kolonie zachovává původní obrázky. Množství leží nad nákladem na malé okrové ploše, nikoli na světlé kartičce. Pozadí bylo upraveno nástrojem ImageGen; stále neobsahuje ovládání ani herní data.

8. Historické snímky R-0336 z Docker/Xvfb: [anglický přístav](graphics-assets/europe-harbor-2026-10-28/r0336-harbor-full.png), [menší okno](graphics-assets/europe-harbor-2026-10-28/r0336-harbor-small.png) a český přístav níže. Zachycují původní velikost jednotek, průhledné okolí, ruční výběr a šest plochých čel beden.

![Český evropský přístav s průhlednými loděmi a plochými bednami](graphics-assets/europe-harbor-2026-10-28/r0336-harbor-czech.png)

## Kongres jako herní obrazovka

1. Zachovává variantu Karty a původní herní
   linky, ikony, písmo a barvy popsané níže. Kongres nově vyplní hlavní okno
   bez vnějšího modálního rámu. Horní návrat má sdílenou šipku `ButtonIcon.BACK`.
2. Dřívější snímky R-0331 níže dokumentují původní modalitu.
3. Skutečné snímky z Docker/Xvfb zachycují širokou obrazovku níže,
   [menší okno s označenou kartou](graphics-assets/congress-screen-2026-10-28/congress-small-en.png)
   a [českou obrazovku](graphics-assets/congress-screen-2026-10-28/congress-small-cs.png).
   Horní návrat a spodní stavový řádek zůstávají mimo posouvaný obsah.

![Kongres jako samostatná obrazovka s pěti kartami](graphics-assets/congress-screen-2026-10-28/congress-wide-en.png)

## Karty Kongresu

1. Uživatel vybral variantu **Karty**, kterou realizuje
   R-0331. Pět kandidátů ukazuje obor, jméno a stručný
   přínos; menší okno je zalomí do více řádků. Výběr má společnou světlou
   zelenou výplň a slovní označení.
2. Karty používají výchozí `ToolbarControls.css` a `game-toolbar-frame.png`.
   Horní lišta a oddělení souhrnu/detailu přebírají stejný řez atlasu jako
   linky hlavní herní obrazovky: slice 12, šířka 6, posun hrany −3.
   Nevzniká jiný generátor čar ani nový herní obrazový asset.
3. Podklad je společný papír `#FFF9EC`, běžný text Playpen Sans Regular 14,
   nadpis a jména zakladatelů mají velikost 20. Ikony kategorií přebírají
   existující motivy z `ButtonIcon`. Širší okno ukáže pět karet v řadě,
   menší tři; při změně velikosti se zachová ukazatel zvonů i výška obsahu.
4. Skutečné snímky z Docker/Xvfb zachycují široké okno níže,
   [označenou kartu v menším okně](graphics-assets/congress-cards-2026-10-28/congress-selection-en.png),
   [český přehled](graphics-assets/congress-cards-2026-10-28/congress-small-cs.png)
   a [rozbalené královské síly](graphics-assets/congress-cards-2026-10-28/congress-roster-cs.png).
   Přesný výběr testů a jejich výsledky uvádí

![Kongres s pěti kartami v širokém okně](graphics-assets/congress-cards-2026-10-28/congress-wide-en.png)

## Kreslené rámečky nápovědy bez pruhování

1. Pro R-0329 uživatel zvolil **Rámečky bez pruhů**.
   Seznam témat a článek mají lehce nepravidelné obrysy v barvě `#716858`,
   široké 1,6 px; fokus seznamu ztmaví obrys na `#302D27`.
2. Běžné řádky seznamu mají jednotnou papírovou výplň `#FFFDF6`. Vybrané téma
   zachovává pískovou `#DEC79B` a podtržení. Hledání, posuvník, rozložení,
   krémový podklad, původní ilustrace a Playpen Sans Regular 14 zůstávají.
3. Nadpis článku, tabulkové hlavičky a oddělovací linky zůstávají zachované.
   Čtyřpixelové odsazení chrání kreslený obrys před obsahem nativních panelů.
   Dlouhé názvy témat se v menším okně zalamují, aby seznam nepotřeboval vodorovný posuvník.

![Nápověda s kreslenými rámečky bez pruhování](graphics-assets/help-frames-2026-10-28/r0329-help-units-en.png)

## Sjednocené pozadí nápovědy

1. Mění prostřední podklad nápovědy
   z `#EAE2CC` na `#FFF9EC`, shodnou s horní a spodní lištou. Stejnou barvu
   dostává podklad svislého posuvníku. Rozložení R-0325, vnitřní světlejší
   panely a pískový výběr tématu se nemění.

## Spodní řádek Čistá linka

1. Uživatel vybral **Čistou linku** z pěti návrhů a menší mince se zachováním
   optické síly obrysu. R-0327 používá společný
   papírový panel s jedinou horní linkou, bez svislých dělicích čar a rámečků.
   Vlevo je kontext, vpravo mince s částkou a `AD` s rokem; sezóna se zachovává.
2. Písmo zůstává Playpen Sans Regular 14. Ikona má 32×26 logických px,
   tah 1,6 px, inkoust `#302D27` a jednolité okrové výplně. Zmenšení ikony
   proto neztenčuje obrys. Číslo pokladny se nezmenšuje.
3. Vektorová předloha [status-gold.svg](../akropia-game/src/graphics/status-gold.svg)
   navazuje na schválenou siluetu mincí a kreslené herní postavičky.
   [Runtime PNG](../akropia-game/src/main/resources/images/status-gold.png)
   má 64×52 px; export: `rsvg-convert -w 64 -h 52 -o akropia-game/src/main/resources/images/status-gold.png akropia-game/src/graphics/status-gold.svg`.

## Odlehčení nápovědy

1. Pro R-0325 uživatel vybral **Přímou úpravu**: název v horní liště, odstraněný společný vnější rám, hledání nad levým rejstříkem a článek začínající vedle hledání. Jemné rámečky seznamu a článku zůstávají.
2. Hledání a svislé posuvníky mají nepravidelný obrys pera; používají nativní ovládání JavaFX. Pískový výběr tématu s podtržením, původní ilustrace a Playpen Sans Regular 14 navazují na návrh. Spodní stavová lišta a společné tlačítko OK se nemění.
3. Snímky implementace: [plná plocha](graphics-assets/help-refinement-2026-10-27/r0325-help-full-en.png), [menší okno](graphics-assets/help-refinement-2026-10-27/r0325-help-small-en.png), [čeština](graphics-assets/help-refinement-2026-10-27/r0325-help-czech.png), [jednotky a posuvník](graphics-assets/help-refinement-2026-10-27/r0325-help-units-en.png).

## Nápověda přes celou herní plochu

1. Používá pro Help celý hlavní herní rám jako
   Cíle. Modální obrys se na tuto obrazovku nevztahuje. Horní ovládání, spodní
   stav, papírový panel, stávající ilustrace a Playpen Sans Regular 14 zůstávají.
2. Seznam témat a obsah rostou s oknem; nepoužívají rozměry samostatného dialogu.

3. Skutečné snímky hry: [plná plocha](graphics-assets/full-window-help-2026-10-27/help-full-en.png),
   [menší okno](graphics-assets/full-window-help-2026-10-27/help-small-en.png) a
   [čeština](graphics-assets/full-window-help-2026-10-27/help-cs.png).

## Atlas statistik

1. Uživatel vybral směr Atlas z návrhů obrazovek.
   První implementaci vlastní R-0323: vlevo stálý
   rejstřík všech dvanácti přehledů, vpravo nadpis a jeden graf nebo report.
   Papírový podklad sjednocuje celou plochu; dvě části odděluje jemná linka.
2. Přepínače používají stávající společná tlačítka s ikonami. Písková výplň
   a podtržení označují výběr. Grafy používají zelenou křivku, jemné neutrální
   vodorovné linky a pojmenované osy. Nadpisy i hodnoty zachovávají Playpen Sans
   Regular 14; návrhová galerie nezavádí výjimku z dohodnuté typografie.

   Skutečné snímky implementace: [graf zlata](graphics-assets/statistics-atlas-2026-10-27/r0323-atlas-gold-en.png),
[loďstvo v malém okně](graphics-assets/statistics-atlas-2026-10-27/r0323-atlas-fleet-small.png)
a [česká prázdná historie](graphics-assets/statistics-atlas-2026-10-27/r0323-atlas-empty-cs.png).

Tento krok neupravuje další obrazovky z galerie.

## Ručně kreslená modální okna

1. Uživatel vybral variantu **01 — Klidný rukopis**: jemně prohnuté hrany,
   mírně nestejné rohy a jediný tmavohnědý tah `#302D27` o síle 2 logických px,
   jako u současných tlačítek. R-0322 přebírá pouze
   vnější obrys návrhu. Tlačítka z návrhu nejsou zadáním; jejich současná
   grafika, velikost, ikony a stavy se zachovávají.
2. Modal překrývá podklad okrajovou linkou a neprůhlednou plochou uvnitř.
   Vně nepravidelného obrysu je průhledný, včetně rohů. Společný papírový
   rám používá `#FFF9EC`; dosavadní obsah a jeho barevné panely zůstávají
   uvnitř. Nevzniká obdélníková podložka za kresleným okrajem.
3. Implementace používá jedinou křivku v `gui.util.ModalFrame`, sdílené
   `dialogs.css` a průhledný základ `AbstractMessageWindow`. Geometrie se
   přizpůsobuje velikosti okna, tah zůstává 2 px. Stejný tvar ořezává celý
   obsah, aby vnitřní pozadí nevystoupilo ven. Odstup obsahu od rámu roste
   s velikostí okna, aby zvlněný tah nezasahoval do ovládání. Nativní systémový výběr
   souboru zůstává ve správě operačního systému.

   Tento popis sám nepotvrzuje dokončení testů ani publikaci.

## Prolínání vody v ústí

1. Uživatel vybral tři ploché odstíny: říční vodu, prostřední tón a mořskou
   vodu. Dvě zvlněná barevná rozhraní leží uvnitř ústí před pobřežím;
   mořská barva tak zasahuje proti proudu. Nejde o plynulý gradient.
2. Černý obrys zůstává pouze na březích a navazuje na pobřeží. Barevné
   plochy zůstávají uvnitř vodního tvaru, bez příčné inkoustové čáry.
   Šířka toku, suroviny, mosty a dohled se nemění. Mapa i pravý náhled
   používají stejné vykreslování.
3. Realizuje tento navazující krok k R-0320.
   [Vybraný obrázek](graphics-assets/river-mixing-2026-10-27/selected.png)
   je výtvarná reference; skutečné výsledky ověření patří do

4. [Mapa](graphics-assets/river-mixing-2026-10-27/implemented-map.png),
   [náhled pevniny](graphics-assets/river-mixing-2026-10-27/preview-land.png)
   a [náhled moře](graphics-assets/river-mixing-2026-10-27/preview-sea.png)
   pocházejí z úspěšného cíleného testu v Dockeru/Xvfb dne 27. října 2026.

![Tři odstíny vody ve skutečném rendereru, zvětšeno 4×](graphics-assets/river-mixing-2026-10-27/implemented-mouth.png)

## Úzké ústí a obrys řeky

1. Uživatel vybral **variantu 1: úzký tok obtažený po obou březích** a zadal
   její realizaci v R-0320. Nahrazuje dřívější
   dvouramenné ústí s ostrůvkem. Břehové linky mají stejnou optickou tloušťku
   jako pobřeží; u ústí se malým obloukem napojí na jeho čáru. Napříč vodou
   není uzavírací čára, ostrůvek ani pás pevniny.
2. Stávající šířky a jemné vlnění toku zůstávají. Nejprve se kreslí obrysy
   všech propojených pásů, potom jejich vodní výplň; uvnitř soutoku ani na
   hranici polí tak nemají vznikat inkoustové přepážky. Náhled vybraného
   pole používá stejný renderer jako mapa. Pravidla dohledu, suroviny,
   mosty, ukládání a rozmístění řek se nemění.
3. [Vybraný návrh](graphics-assets/river-banks-2026-10-27/selected-1.png)
   je výtvarná reference. Následující čtyřnásobný náhled pochází ze skutečného
   rendereru nad Original World; není to náhrada hráčských testů.
4. [Snímek skutečné hry](graphics-assets/river-banks-2026-10-27/implemented-map.png)
   pochází z úspěšného cíleného testu v Dockeru/Xvfb dne 27. října 2026.

![Úzké ústí a obtažené břehy ve skutečném rendereru](graphics-assets/river-banks-2026-10-27/implemented-mouth.png)

## Rám herních obrazovek

1. Přebírá z uživatelova obrázku pevnou horní
   lištu, obsah uprostřed a spodní stavový řádek. Pozadí obsahu je `#EAE2CC`,
   lišty a reportové karty `#FFF9EC`, oddělení `#292824` a `#A49B86`.
   Používá společné písmo Playpen Sans 14 a existující ovládací prvky.
2. Přehledy používají běžné rozložení a posouvání bez absolutních posunů.
   Kolonie a Evropa zachovávají své ilustrace uvnitř prostřední plochy.
   [UX pravidla](ux.md#jednotny-ram-hernich-obrazovek) popisují
   navigaci; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18581)
   odlišuje implementaci od ověřených výsledků.

3. Snímky skutečné hry z cíleného Docker/Xvfb ověření, 27. října 2026:
   [statistiky](graphics-assets/in-game-frame-2026-10-27/statistics.png),
   [kolonie](graphics-assets/in-game-frame-2026-10-27/colony.png),
   [nákup](graphics-assets/in-game-frame-2026-10-27/market-buy.png) a
   [nápověda](graphics-assets/in-game-frame-2026-10-27/help-czech.png).
   Nejde o studii s hráči; úplný stav přijetí uvádí výše odkazovaná evidence.

## Jednotná papírová tlačítka (2026-10-27)

Položky [kontextových nabídek jednotek](ux.md#unit-order-menus) mají od
15. prosince 2026 vlastní pravidlo. Rámeček zůstává kolem celé nabídky
a klávesových zkratek. Příkazy i podnabídky zvýrazňuje pouze výplň řádku.

1. R-0316: všechna aplikační akční tlačítka vycházejí
   z hlavního herního menu. Platí to také pro dialogy, Kongres, statistiky,
   nastavení, editor, přepínače a rozbalovací tlačítka. Starší dřevěné varianty
   a samostatné vzhledy tlačítek se ruší. Nativní systémový výběr souboru
   zůstává systémovým dialogem; checkboxy a radiobuttony si zachovávají
   vlastní indikátor volby.
2. Jediným společným základem je `gui/ToolbarControls.css`: papír `#FFF9EC`,
   inkoust `#302D27`, existující rám `game-toolbar-frame.png`, Playpen Sans
   Regular 14 a odsazení 6/3/7/3 logických px. Najetí myši, fokus a vybraný
   přepínač používají `#E7E7D0`, stisk `#DCDCC5` a posun o 1 px. Fokus a
   výběr mají také podtržení; nedostupná akce neprůhlednost 0,45.
3. `gui.util.ActionButtons` vyžaduje významovou ikonu z `gui.image.ButtonIcon`.
   Obrazovky určují význam akce, společný základ její vykreslení. Standardní
   JavaFX ovládání zachovává klávesnici a přístupnost. Ikona má 32 × 32
   logických px; tlačítko výběru konkrétní lodi používá její skutečný obrázek.
   Původní ikony hlavního a úvodního menu zůstávají zachované.
4. Chybějící ikony jsou ve zdroji
   [action-icons.svg](../akropia-game/src/graphics/action-icons.svg): 44 buněk
   po 48 jednotkách, tah 2,4, zaoblené konce, stejný inkoust a olivový akcent
   `#71864B`. Export do průhledného atlasu s buňkami 96 × 96 px:

   ```sh
   rsvg-convert -w 4224 -h 96 -o akropia-game/src/main/resources/images/action-icons.png akropia-game/src/graphics/action-icons.svg
   ```

5. [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19004)
   odlišuje implementaci od skutečného ověření. Historické snímky zůstávají
   záznamem tehdejšího stavu, nikoli výjimkou z tohoto pravidla.
6. Snímky skutečné hry z úspěšného cíleného Docker/Xvfb běhu:
   [uložit / odejít / zrušit](graphics-assets/buttons-2026-10-27/save-confirmation.png),
   [statistiky](graphics-assets/buttons-2026-10-27/statistics.png) a
   [Kongres česky](graphics-assets/buttons-2026-10-27/congress-czech.png).

## Papírové pole názvu obchodní trasy

1. Používá pro pole názvu trasy papír `#FFF9EC`, při fokusu ploché zvýraznění `#E7E7D0` a černý tah `#000000` přibližně 2 logické pixely. Písmo zůstává Playpen Sans. Lehce nepravidelná geometrie vychází ze společného rámečku tlačítek; bez stínů, textur a gradientů.
2. Editovatelný zdroj je `akropia-game/src/graphics/trade-route-name-frame.svg`; export v manifestu má skupinu `trade-route-name`. Příkaz `python3 scripts/graphics/export-graphics.py trade-route-name --install` obnoví runtime PNG, `--check` ověří shodu. Devítidílný okraj používá výřez 12 rasterových pixelů zobrazený v pásu 6 logických pixelů.
3. Od 11. listopadu 2026 stejný rám sdílí název ukládaného souboru přes
   `.paper-input` v `ToolbarControls.css`. Seznam souborů používá podtržení
   kreslené vektorovou geometrií CSS, koše bez rámečků a papírové pozadí.
   [Pravidla a vzhled](save-load-navigation.md#rucne-kreslene-ovladani-souboru-11-listopadu-2026)
   a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5331).

### Společné radiobuttony v celé hře

1. Rozšiřuje vzhled radiobuttonů z Nastavení
   na všechny herní obrazovky a dialogy včetně Goto. Jediný společný styl
   používá stávající kreslený rámeček, světlý střed a černou tečku výběru.
   Platí černá linka přibližně 2 logické px a ploché jednobarevné výplně.
2. Obrazovky nepřidávají vlastní varianty stylu. Nativní ovládání klávesnicí,
   výlučný výběr, fokus a odezva na stav zůstávají zachované. Rozšíření se
   týká radiobuttonů; původní dohoda o ostatních prvcích Nastavení se nemění.

## Mlha v plánovači tras

1. Plánovač používá pro neobjevená pole i navazující zaoblené okraje jednolitou tmavě šedou `#464647`, shodnou s pozadím nad mapou podle dodané reference. Běžná mapa zachovává své šedobéžové pozadí.
2. Otazníky používají společný výběr podle souřadnic a stejnou kresbu černým perem o šířce 2 logické pixely. Přepnutí přes Trade routes a návrat přes Back to map tak zachovává orientační body; průzkum ani herní stav se nemění.
3. Okraje dál vycházejí z vektorového `background.svg` a opakovatelného exportu skupiny `terrain-fog` v grafickém manifestu. Plánovač mění pouze barvu exportované masky, zachovává průhlednost a obrysy. Nevzniká nový rastrový zdroj.
4. Ověření UC-029/030 vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20626); popis implementace sám není potvrzením přejímky.

![Ověřený plánovač se sjednocenou mlhou a otazníky](graphics-assets/planner-fog-2026-11-10/planner-fog.png)

## Modal button contour

1. Modal buttons reuse the existing irregular toolbar geometry with the agreed
   black `#000000` 2-logical-pixel stroke. The editable source is
   [modal-button-frame.svg](../akropia-game/src/graphics/modal-button-frame.svg),
   a genuine vector path without raster references. The
   [runtime PNG](../akropia-game/src/main/resources/images/modal-button-frame.png)
   is its 2× export. Nine-slice settings remain 12 source pixels / 6 logical
   pixels; button fills are flat CSS colors. The common toolbar source is unchanged.
2. Repeatable export:

   ```sh
   rsvg-convert --zoom 2 -o akropia-game/src/main/resources/images/modal-button-frame.png akropia-game/src/graphics/modal-button-frame.svg
   ```

3. Behavior and positioning follow [modal UX](ux.md#tlacitka-modalnich-oken).
   Displayed-result verification is recorded with the
   [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4091).

## Ikony nákladu obchodní trasy

1. Uživatel vybral variantu 5B: jednoduchý povoz a širší oblouková šipka dovnitř pro nakládání, po zrcadlení schváleném 17. listopadu 2026 zleva dole doprava nahoru pro vykládání. [Vektorový zdroj](../akropia-game/src/graphics/trade-route-cargo-icons.svg) obsahuje pouze editovatelné cesty, černou linku a ploché okrové/olivové výplně, bez bitmap, stínování a textur.
2. Dvě buňky 48 × 48 jednotek mají linku 3 jednotky; ButtonIcon je zobrazuje ve společné velikosti 32 × 32 logických px, tedy s linkou 2 px. Manifest exportuje atlas 192 × 96: `python3 scripts/graphics/export-graphics.py trade-route-cargo --install`; opakovatelnost ověří `--check`.
3. [UX kontrakt](ux.md#trade-route-direct-editing) určuje velikost tabulky a dostupnost při menší šířce.

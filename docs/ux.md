<a id="colony-four-columns-2026-12-14"></a>
<a id="colony-eight-columns-2026-12-14"></a>
<a id="colony-axes"></a>
## Detail kolonie se společnými osami — 15. prosince 2026

1. Hráč vidí všech šestnáct rodin budov v osmi sloupcích a dvou řadách.
   Šest částí spojuje stejně velký nadpis a ručně kreslená linka.
   Výuka a Plán sousedí s příslušným nadpisem. V prázdném překladišti
   nezabírají místo seznam lodí ani prostor pro náklad.
   Obrázky, názvy, výrobní údaje i pracovní místa zachovávají svou velikost.
2. Pod budovami je všech 19 položek skladu ve dvou pevných řadách po
   deseti a devíti položkách. U každé ikony je název a pod ním množství
   se změnou za tah. Pořadí i přetažení zboží zůstávají stejné. Vývoz je
   v jejich záhlaví, pouze pokud kolonie má celnici. Zachovává vysvětlení,
   klávesovou zkratku i dialog nastavení. Horní lišta nadále obsahuje
   návrat do hry a podmíněnou akci pokladu. Vedle názvu kolonie ukazuje
   počet obyvatel, svobodu a podíl krále. Při nedostatku místa nejprve
   zmizí kresba pobřeží a potom se údaje přesunou nad budovy.
   [Společné lišty](graphics.md#colony-axes) zachovávají výšku i barvu papíru.
3. Pod zásobami je celé [okolí města](#colony-field-panel-2026-12-04).
   Následuje řádek škola – cargo depot s jednotkami mimo kolonii – výstavba.
   Všechny tři oblasti zůstávají v jednom řádku a mají stejnou podílovou
   šířku, nejméně 320 logických pixelů. Při zúžení se řádek nezalamuje;
   stránka zpřístupní přesah společným vodorovným posuvníkem. Stejný posun
   platí pro obě řady zásob i okolí města; záhlaví a stavový pruh zůstávají na místě.
4. Přehledy školy a výstavby mají výšku 360 logických pixelů, aby se vedle
   sebe vešly i skutečné podrobné stavební údaje. Práce a nástroje mají
   samostatné řádky s množstvím a přírůstkem nad ukazatelem. Škola zachovává vlastní posuvník pro více kurzů.
   Pořadí částí je pevné. Přesouvání jednotek a zboží zachovává dosavadní
   cíle a modelová pravidla; cesta z doků k budovám je delší a může vyžadovat
   posun stránky. Dialogy, zrušení a návrat popisují jednotlivé oblasti níže.
5. Jde o schválený návrh a implementaci, nikoli hráčskou studii.
   Skutečný stav přejímky vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12).

## Práce přímo z lodě — doplnění 10. prosince 2026

1. Hráč v detailu kolonie vybere vlastní loď v jejím přístavu a přetáhne
   konkrétního pasažéra z nákladového prostoru na dostupné pracovní místo
   v budově nebo v okolí města, včetně rybolovu. Samostatné přetažení na břeh
   není potřeba. Podmínky a cenu vlastní
   [společné pravidlo](gap-analysis.md#workers-on-world-map).
2. Budova využije volné místo; plná budova vysvětlí obsazenost. Přesun do
   budovy na stejném políčku nevyžaduje pohybové body. Pole zachovávají cenu
   pohybu, práva k půdě, omezení produkce a u rybolovu požadavek na dok.
   Škola přijímá pouze způsobilého učitele; konvertita nesmí do výroby.
3. Odmítnutí ukáže důvod z modelu a další krok: například uvolnit sklad pro
   výstroj, zvolit volné místo, aktivovat pracovníka nebo počkat na pohyb.
   Obecná hláška nesmí vydávat změnu nabídky za zjištěnou příčinu odmítnutí.
   Zrušení otázky na půdu ani odmítnutý přesun neodeberou pracovníka z lodi
   a nevrátí část výstroje do skladu.
4. Po úspěchu se uvolní nákladový prostor, pracovník se objeví na cílovém
   místě a aktualizují se zásoby i produkce. Body lodě zůstávají stejné.
   Původní přejímka je v [evidenci z 7. prosince](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22283);
   rozšíření a jeho aktuální stav v [nové evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L456).
   Automatizované scénáře nejsou náhradou hráčské studie.

<a id="menu-focus-2026-12-06"></a>
## Neutrální fokus úvodního menu — 6. prosince 2026

1. Po otevření úvodního menu ani po návratu z jiné stránky není tlačítko
   barevně zvýrazněné jen proto, že má klávesový fokus. Platí to i pro
   Pokračovat, je-li dostupné, a vývojářský vstup do editoru map.
2. Najetí myši mění podklad tlačítka; po odjetí se vrátí běžná barva.
   Zpětná vazba stisku zůstává. Tab, aktivace klávesnicí a zkratky fungují
   dál, ale samotný fokus zde nemá viditelné označení. Jde o výslovně
   schválenou výjimku pro úvodní menu, nikoli změnu ostatních obrazovek.
3. Automatizované ověření a jeho omezení vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L597).

## Nápověda Poznání — 6. prosince 2026

1. Hráč nejprve zjistí, co jsou sovy, kde vznikají a jak potvrdit získání
   poznání. Pod postupem jsou jediné společné podmínky a vysvětlení ceny.
2. Katalog odděluje název a účinek poznání od historické inspirace.
   Menší ilustrace má popisek památky; názvy a nadpisy mají zřetelnou
   velikostní hierarchii. Článek má omezenou šířku, text se zalamuje.
3. Hledání zahrnuje nové instrukce. Návrat i Escape zachovávají hru.
   Jde o uživatelem schválený návrh první ukázkové stránky, nikoli
   hráčskou studii ani realizaci ostatních návrhů nápovědy.
4. Obsah a zdroje vlastní [Poznání](knowledge.md); skutečnou přejímku
   vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L809).

## Rozpoznání pojmenované jednotky — 6. prosince 2026

1. Hráč potřebuje poznat téhož pracovníka nebo loď po přesunu, výuce a načtení.
   Vlastní jméno vzniká automaticky; příchod jednotky neotevírá další dialog.
2. Výběr či prohlédnutí jednotky na mapě ukáže jméno a zachovaný typ na kartě.
   V okolí města jsou jména u jednotek v seznamu. Přístav používá
   jméno v přístupném označení lodě a v nadpisu jejího nákladu. Jméno pracovníka
   zůstává stejné po změně práce; typ stále vysvětluje aktuální schopnosti.
3. Žádný nový potvrzovací, rušící ani přejmenovací krok nevzniká. Neplatná
   uložená identita se odmítne při načítání běžnou chybovou cestou; UI ji
   potichu nenahrazuje novým jménem. Pravidla vlastní
   [pojmenování jednotek](gap-analysis.md#unit-personal-names).
4. Chování ověřily cílené automatizované UI scénáře, nejde o výsledek
   hráčské studie. [Přejímka a její rozsah](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L844).

<a id="colony-field-panel-2026-12-04"></a>
<a id="colony-panel-order-2026-12-05"></a>

<a id="colony-unit-activity-columns-2026-12-14"></a>
<a id="colony-field-columns"></a>
## Okolí města a výběr jednotky — aktualizace 15. prosince 2026

1. Mapka s údaji o poli, vlastní jednotky a činnost mají tři stejně široké
   sloupce se společnou horní hranou nadpisů. Jejich okraje navazují na
   [školu, překladiště a výstavbu](#colony-axes). Řádek má výšku 224 logických
   pixelů. Při zúžení okna zůstává vcelku a posouvá se společně se stránkou.
   Delší údaje, seznam jednotek a volby produkce mají vlastní svislý posuv.
   Mapka 3 × 3 si zachovává velikost 135 × 135. Vedle ní je náhled s názvem
   pole, cenou pohybu, obranou, dalšími vlastnostmi terénu a výnosem za tah.
   U produkce okolního pole je stejná ikona jako na mapce.

2. Pokud pole ještě nebylo vybráno, panel vybírá střed a ukazuje jeho
   automatickou produkci.
   Střed nemá běžného pracovníka ani přepínače produkce. Ostatní jednotky,
   které stojí na městském poli, lze prohlížet, ale jejich výběr nemění práci.
3. Kliknutí na okolní pole nebo výběr šipkami předvolí jeho pracovníka.
   Seznam identifikuje vlastní přítomné jednotky jménem a typem; interní ID
   zobrazuje pouze ve vývojovém režimu.
   U pracovníka uvádí, že na poli pracuje. Vpravo začíná hned pod nadpisem
   „Produkce“ seznam voleb a jejich výnosů za tah. Jméno, odbornost ani
   označení pracovníka se zde neopakují. Jednotky uvnitř budov a cestující v nákladu
   nepatří mezi jednotky stojící na poli. Pole, které využívá jiná kolonie,
   místo nabídky práce vysvětlí svou nedostupnost.
4. Výběr jiné jednotky ponechá její typ v seznamu. Vpravo pod nadpisem
   „Činnost“ se ukáže „Na tomto poli nepracuje“ nebo důvod nedostupnosti.
   Výrobní přepínače nejsou dostupné a aktuální výnos pole vlevo se nemění.
   Na neobsazeném poli se jednotka sama nestane pracovníkem; panel vyzve
   k výběru jednotky nebo ukáže chybějícího pracovníka. Prohlížení nemění
   model, zásoby ani pracovní zařazení. Obnova stejného pole zachová vybranou
   jednotku, dokud na něm zůstává.
5. Skutečný pracovník volí jeden produkt rádiovým přepínačem. Změnu ověřuje
   stávající modelová operace a výnos se ihned obnoví. Odmítnutá zastaralá
   nabídka zachová herní stav a vysvětlí odmítnutí. Pravidlo nejvýše jednoho
   pracujícího na světovém poli se nemění. Místní rybář po zrušení práce
   zachovává stávající možnost znovu vybrat rybolov; bez zadané práce je
   skutečná produkce nulová.
6. Mapka zachovává přetahování a kontextové akce pracovníka. Enter nebo Space
   přesune fokus z mapky na vybranou produkci, šipky ovládají její přepínače;
   zaměřená volba se odhalí ve vlastním posuvníku i na stránce města.
   Escape dál zavírá město. Šířka pracovního sloupce se nemění podle
   počtu jednotek či výrobků; zmenšuje se pouze s dostupnou šířkou okna.
7. Jde o schválené rozložení a implementaci, nikoli hráčskou studii.
   Stav přejímky a použité scénáře vede
   [funkční evidence sloupců](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1).
   Přeskupení panelů, textový nadpis a přesun obrázku pole mají
   [navazující evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1106).

<a id="fixed-colony-panels-2026-12-03"></a>

## Trvalé přehledy školy a výstavby — 3. prosince 2026

1. Hráč vidí School i Construction současně, bez přepínání. Oba panely mají
   od 14. prosince společný řádek s dokem uprostřed, stejnou podílovou šířku
   a pevnou výšku 360 logických pixelů. School má vlastní svislý posuvník
   pro delší obsah; Construction se zobrazuje bez posuvníku.
   Při změně obsahu ani otevření dialogu se jejich rozměry nemění.
   V užším podporovaném okně zůstává řádek pohromadě a posouvá se vodorovně.
2. School ukazuje stupeň školy, skutečná místa učitelů, přiřazené studenty,
   odbornost a dokončené/potřebné tahy s ukazatelem průběhu. Rozlišuje chybějící
   školu, volné místo, učitele bez žáka i pozastavený kurz po odchodu učitele.
   Jednotky identifikuje jejich jméno a odbornost.
3. Tlačítko Teaching / Výuka otevírá stávající dialog pro přiřazení učitele,
   studenta a odbornosti nebo zrušení kurzu. Učitel obsadí místo ve škole,
   student zůstává na své práci; povolené možnosti i změny ověřuje model.
4. Construction ukazuje současný projekt, zásobu a přírůstek kladiv a nástrojů,
   nedostatek, překážku dokončení a odhad. Dole uvádí pouze první čekající
   projekt jako „Další stavba: Povoz“; pokud žádný nečeká (i při prázdné frontě),
   uvádí „Další stavba není naplánována.“ Názvy odpovídají jazyku hry.
   Kladiva a nástroje mají pod sebou vlastní ukazatele. Plan / Plán
   otevírá stávající formulář s celou frontou pro přidávání,
   řazení, odstranění a nákup dokončení.
5. Zavřít i Escape zavřou dialog a vrátí hráče k přehledům; další Escape
   zavře kolonii. Změny se ihned promítají do přehledů. Přehledy neupravují
   herní pravidla. Okolí má vlastní
   [trvalý panel se čtyřmi sloupci](#colony-field-panel-2026-12-04);
   prázdná plocha rezervovaná pro stavební a školní formuláře odpadá.
6. Toto zadání nahrazuje starší přepínání těchto dvou karet a školní volby
   přímo ve sloupcích. Jde o implementované chování, nikoli hráčskou studii;
   výsledky přejímky uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1293).

<a id="light-coast-2026-12-01"></a>

## Světlé pobřeží před zahájením hry — 1. prosince 2026

1. Z hlavního menu hráč otevře Nastavení, Načtení nebo Novou hru. Všechny
   tři stránky mají světlé pracovní pozadí a nadpis na místě názvu Akropia.
   První menu se nemění. Rozměry a zdroje vlastní
   [grafická dokumentace](graphics.md#light-coast-2026-12-01).
2. Každá stránka přemisťuje svůj existující návratový ovladač do záhlaví;
   žádný další Zpět se nepřidává. Nadpis a návrat jsou viditelné i při
   posouvání dlouhého obsahu. Nová hra zachovává návrat do předchozího kroku
   i jeho vstupy; první krok vrací menu. Pokračování zůstává u formuláře.
3. Nastavení zachovává okamžité použití voleb, Načtení výběr a potvrzení
   existující pozice. Escape a návraty do rozehrané hry si zachovávají
   dosavadní význam; sdílené stránky otevřené ze hry používají herní rám.
4. Jde o výslovně schválenou úpravu vzhledu. Automatické ověření a snímky
   v češtině, angličtině a různých velikostech okna vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21944), nikoli
   hráčská studie.

5. Doplnění schválené 1. prosince 2026: formuláře Nové hry, Nastavení a
   Načtení začínají vlevo na stejné ose jako nadpis, uvnitř vystředěné
   stránky o maximální šířce 1440 logických px včetně bočních okrajů 16 px.
   Celá posuvná plocha i její obsah vyplňují tuto společnou šířku, proto
   svislý posuvník všech čtyř stránek leží na stejném pravém okraji.
   Ovládací prvky zůstávají vlevo a mají přirozené rozměry. Dřívější úzké
   limity jednotlivých formulářů nejsou limity posuvné plochy.
   Kliknutí ani klávesový fokus posuvného panelu nemění jeho podklad.
6. Editor kláves přebírá prostředí podle vstupu: z menu světlé pobřeží,
   ze hry herní rám se stavovým řádkem. Platí to i pro menu s rozehranou
   partií v paměti. Oba vstupy sdílejí konfiguraci, zachytávání, konflikty
   a návrat do původního Nastavení; podrobnosti vlastní
   [editor kláves](keyboard-shortcuts.md#6-editor-v-nastaveni).

## Pevné okraje úvodního menu — 30. listopadu 2026

1. Hráč po otevření aplikace dál nachází náhled vlevo a hlavní akce vpravo.
   Horní obloha a spodní zem mají stejnou pevnou výšku; větší okno přidává
   prostor vodě, nikoli prázdným okrajům. Nadpis je bez ozdobných vlnek,
   jeho spodní hrana je zarovnaná se sluncem. Krátký odraz zůstává dekorací
   mimo ovládání. Přesné rozměry vlastní [grafika](graphics.md#compact-menu-2026-11-30).
2. Nastavení a načítání přizpůsobují obsah výšce vody; nadpis a návrat
   zůstávají viditelné, posouvá se jen obsah. Akce, předpoklady pokračování,
   zrušení a návraty se nemění. Jde o uživatelem schválenou úpravu,
   nikoli novou hráčskou studii. Ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1495).

<a id="main-menu-simplification-2026-11-26"></a>

## Zjednodušení hlavního menu — 26. listopadu 2026

1. Hlavní menu nabízí Pokračovat, Otevřít hru (Open Game), Nová hra (New Game),
   Nastavení a ukončení. Editor map zůstává vývojářskou volbou. Dostupnost
   Pokračovat nadále závisí na existující pozici. Od 6. prosince 2026 se
   nedostupné Pokračovat a Otevřít hru úplně skrývají bez prázdných řádků;
   nový hráč má jako první akci Novou hru. Návrat po uložení či odstranění
   souboru nabídku obnoví podle [pravidel dostupnosti](save-load-navigation.md#menu-save-availability).
2. Obsah je vystředěný v šířce nejvýše 1440 logických pixelů včetně bočních
   okrajů 16 px. Vlevo je neinteraktivní ukázka, 24 px za ní vpravo menu.
   Nadpis je zarovnaný k levé hraně náhledu a horní hrana rámečku ukázky k horní
   hraně tlačítka Pokračovat; toto doplnění uživatel schválil téhož dne.
   Ve vývojářském režimu šířka menu zahrnuje i celé tlačítko editoru vedle
   Nastavení, aby ho náhled nepřekrýval.
   Slunce a odraz sledují pravý okraj tohoto prostoru; odraz zůstává
   v pozadí pod obsahem. Ukázka běží automaticky, bez tlačítka pozastavení.
   Ukázku a její popisek obklopuje společný světlý podklad v barvě nebe
   a tlačítek, s tenkým černým kresleným rámečkem a vnitřním odstupem
   12 px. Moře v náhledu tak nenavazuje přímo na pozadí menu. Rámeček
   se přizpůsobuje dostupné šířce; ukázka zůstává neinteraktivní.
   Ověření prohozeného pořadí vlastní
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1618).
3. Kampaň, mise a jejich restart jsou odstraněny. Konec běžné partie vrací
   hráče do hlavního menu. Síň slávy zůstává ve statistikách a výsledku,
   vstup z hlavního menu mizí. Zrušení načítání a přípravy zachovává
   dosavadní návraty; pravidla rozehrané hry se nemění.
4. Toto je dílčí úprava stávající kompozice. Společná hlavička a stavový
   řádek z [R-0453](requirements/R-0453.md) čekají na samostatný návrh.
   [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1776) odděluje
   první push bez testů od následného automatického ověření a kontroly
   snímků. Nejde o studii použitelnosti s hráči.

## Okamžitý výsledek dostavění — 23. listopadu 2026

1. Hráč v otevřené kolonii zvolí nákup dokončení prvního projektu a potvrdí
   jeho nabídku. Po úspěchu ihned vidí hotovou budovu nebo její nový stupeň,
   aktuální produkci, zásoby, frontu a peníze bez zavření kolonie. Zachová se
   otevřená část obrazovky a stávající stručné potvrzení nákupu.
2. Dokončená budova nahradí příslušnou kartu; ostatní karty zůstanou připojené
   a aktualizují své produkční údaje. Tentýž mechanismus oznámení používá
   běžné dostavění; dokončení jednotky obnoví také její zobrazení.
3. Zrušení ani odmítnutí změněné nebo nezaplatitelné nabídky neoznamují
   dokončení a nevymění kartu budovy. Existující vysvětlení odmítnutí zůstává.
4. Jde o implementované chování, nikoli výsledek hráčské studie.
   Ověření UC-043/044/045 vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2127).

## Úpravy z vizuálního přehledu — 21. listopadu 2026

1. Schválený rozsah VD-01, VD-03–10 a VD-14–16 zachovává papírové plochy,
   písmo a černou propisku. VD-02 a VD-11–13 nejsou součástí změny.
2. Buňky skladu obsahují ikonu, celý název a hned pod ním řádek zásoby
   se změnou za tah. Od 22. listopadu 2026 se jejich šířka řídí obsahem
   s minimem 45 logických pixelů. Šířku sloupce nyní určuje širší z jeho
   položek. [Aktuální rozložení](#colony-axes) nahrazuje jediný řádek
   z 14. prosince dvěma pevnými řadami se společným posunem stránky.
   Sdílené pochodně a sovy nadále zobrazují jen produkci; nulové změny
   a herní pravidla se nemění. Přetažení obchodovatelného zboží zůstává dostupné.
3. Při otevření kolonie jsou Okolí, Construction a School skryté.
   Přepínač otevře jedinou část včetně jejího souhrnu a zavře ostatní;
   opětovné stisknutí ji skryje. Přepnutí nic nepřesouvá ani neruší frontu
   či výuku. Depo zůstává dostupné. Toto nahrazuje dřívější výchozí Okolí.
   Rezervace výšky otevřeného detailu brání poskakování při výběru pole.
4. Výstavba používá krátkou úplnou instrukci a společné řádky pro nadpisy,
   souhrn, oba seznamy, podpůrné informace a akce. Přidání projektu stále
   vyžaduje potvrzení a modelové ověření.
5. Diplomacie nahoře ukazuje mocnost a vztah na papírovém podkladu.
   Pod tabulkou následují vždy viditelné sekce mocností ve stejném pořadí,
   s údaji nebo důvodem jejich utajení a se vztahy a dostupnými akcemi.
   Stránka používá společné posouvání; neznámé údaje se neodhalují.
6. Článek Nezávislost odděluje podmínky, postup, důsledky a zrušení potvrzení.
   Čtení ani zrušení nepotvrzené deklarace nemění hru.
7. Volba množství při nákupu a částečném prodeji je modální dialog nad
   domovským přístavem. Používá společný ručně kreslený rám, dva sloupce
   ceny včetně odvodu a odlišený součet a zůstatek. Zrušit a Escape nic
   neobchodují; potvrzení zachovává ověření původní nabídky modelem.
   Rychlý nákup i přímý prodej zůstávají dostupné dosavadními gesty.
8. Vnější položky trhu mají doplněný levý a pravý odstup; názvy, ceny,
   pořadí ani způsob ovládání pásu se nemění.
9. Seznam a náhledy pozic vlastní [pravidla ukládání](save-load-navigation.md#vizualni-prehled-ulozenych-her-21-listopadu-2026).
   Jde o schválené chování, nikoli hráčskou studii. Skutečnou přejímku
   vlastní [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2176).

## Cestující při příjezdu do přístavu — 21. listopadu 2026
1. Hráč může vplout do vlastní pobřežní kolonie při přepravě jednotek do
   dalšího cíle. Příjezd ponechá jednotky i jejich výbavu a pohybové body
   na palubě; žádnou automaticky nevylodí ani nezařadí mezi pracovníky.
2. V detailu kolonie hráč vybere loď a použije existující přetažení konkrétní
   jednotky z nákladového prostoru mezi jednotky venku. Ostatní cestující
   zůstanou na palubě. Bez tohoto pokynu příjezd, prohlížení kolonie ani
   uložení a načtení nepřesunou cestující. Prázdný prostor a jednotka venku
   ukazují výsledek ručního přesunu; není potřeba nový dialog ani přepínač.
3. Platí stávající modelové podmínky ručního přesunu. Nemožnost vystoupení
   konkrétního cestujícího sama nebrání legálnímu vplutí lodě.
   [Pravidlo CARGO-007](gap-analysis.md#transport-ships-and-atlantic-travel)
   a [ověření UC-025](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2267)
   rozlišují dohodnuté chování a testovou evidenci; hráčská studie neproběhla.
4. Upřesnění nápovědy podle A-UX-006 (23. listopadu 2026): český i anglický
   článek „Náklad a cestující“, nápověda depa a hlášení příjezdu do vlastní
   kolonie výslovně rozlišují příjezd lodi od ručního vylodění. Prázdné
   okolí vysvětluje, že cestující na palubě do tohoto seznamu nepatří,
   a ukazuje přetažení z nákladového prostoru. Dialog vykládání je označen
   jako vyložení zboží; nápověda je odlišuje od přesunu cestujícího.
   Vylodění nepřiděluje práci; ostatní cestující zůstávají na lodi. Delší
   pokyn se zalamuje.
   Tato úprava textů sama nedokládá vyřešení potíží s přetahováním
   hlášených při hráčském testu.

## Rozbalovací detail terénu — 21. listopadu 2026

1. Hráč vybírá známé políčko na mapě a porovnává jeho možné výnosy.
   Schválená varianta 2 zachovává minimapu, náhled políčka, vlastnictví,
   informace o sídle a karty jednotek. Název terénu se šipkou je tlačítko;
   kliknutí nebo klávesa Space rozbalí či sbalí detail. Šipka míří doprava
   při zavření a dolů při otevření. Výchozí stav je zavřený, volba otevření
   se zachovává při změně vybraného políčka.
2. Název terénu je pouze v záhlaví vedle šipky. Detail obsahuje cenu pohybu
   (včetně kontextové ceny konkrétního kroku), u pevniny řádek vlastnictví
   a případný zvláštní zdroj s číselným příspěvkem. Od 23. listopadu 2026
   je „Unowned land“ nebo konkrétní vlastník součástí rozbaleného detailu
   mezi cenou pohybu a bonusem, nikoli pod výnosy. Základní cena má popisek
   „Move cost“ / „Cena pohybu“.
   Následují nenulové výnosy: herní ikona, název produktu a konečné číslo
   zarovnané vpravo. Jediný nadpis výnosů je „Base turn yield“ /
   „Základní výnos za tah“, bez další vysvětlující věty (úprava 23. listopadu
   2026). Bez výnosu je uvedeno výslovné vysvětlení.
3. Jde o možné výnosy terénu za tah, nikoli současný přírůstek skladu.
   Čísla zahrnují aktuální les, orbu, cestu, říční pravidla, zdroj a omezení
   zbývající zásobou ložiska. Nezahrnují profesi ani úpravy kolonie;
   jeden pracovník volí jeden produkt. Popisek připomíná úpravy pracovníka
   a kolonie.
   Vyčerpaný zdroj zachovává jméno s nulovým příspěvkem, aby nezmizela
   jeho identita. Prohlížení nic nespotřebovává ani nepřiděluje práci.
4. Neprozkoumané políčko ukazuje pouze neznámý terén a nepovolí rozbalení;
   předchozí výnosy se vymažou. Delší detail se posouvá ve stávající oblasti
   pod minimapou. Nevzniká vyskakovací bublina ani nový dialog.
5. Toto je schválené chování, nikoli hráčská studie. Ověření a případná
   omezení zaznamenává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2418).

## Domorodá přízeň a půda — 20. listopadu 2026

1. Hráč z mapy a přehledu osad pozná národ, přízeň a jeho současného přítele.
   Půda má samostatně uvedeného vlastníka. Zobrazení respektuje znalost mapy.
2. Misionář na sousedním políčku nabídne návštěvu s konkrétními změnami přízně
   a výslovným upozorněním, že se spotřebuje. Zpět a Escape nic nemění.
   Potvrzení znovu ověří jednotku i vztahy; při změně podmínek akci odmítne.
3. Neutrální půda nabízí zaplacení nebo zrušení, nikoli bezplatné zabrání.
   Nepřátelskou půdu nelze nově používat. Původně zaplacená půda zůstává;
   bezplatná po ztrátě přátelství vyžaduje trvající obsazení.
4. Osada nenabízí obchod, smlouvání, výuku, náčelníka, tribut ani placené
   podněcování. Misionář umožňuje přetahovat přízeň i od soupeře.
5. Implementaci ověřují modelové a hráčské scénáře v Dockeru; nejde o hráčskou
   studii. Výsledky vlastní [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2510).
   Přesná pravidla vlastní
   [vztahy a půda](gap-analysis.md#native-and-european-relations).

6. Doplnění 10. prosince 2026: pokus jednotky bez dostupné misie či útoku
   o vstup do známé sousední osady zobrazí důvod a požadované role. OK
   nebo Escape hlášení zavře; poloha, zbývající pohyb i ostatní herní stav
   se nemění. Encyklopedie poutníka popisuje dohled do dvou polí i bez koně
   a lepší výsledky průzkumu zvěstí, nikoli zrušené návštěvy náčelníka.
   Ověření uvádí [cílená evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L417).

## Čitelné datum výpravy — 20. listopadu 2026

1. Krátký zápis `Léto 5 · Rok 1` ukazuje den období, číslovaný 1–21.
   Měsíc se v něm nezobrazuje. Najetí na datum ukáže dole kontextovou nápovědu
   `5. den Hekatombaionu · Podzim začne za 17 tahů.` Stejný text dostane čtečka
   obrazovky; samostatný vyskakovací tooltip nevzniká.
2. Den měsíce a den období jsou různé údaje: `Léto 12 · Rok 1` odpovídá
   `5. den Metageitnionu · Podzim začne za 10 tahů.` Při přechodu období
   se den vrátí na 1. Délky tahů, měsíců a let se nemění.
3. Jde o schválené zjednodušení zobrazení; ověření zaznamenává
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2613).

## Pozadí seznamů v dialozích — 19. listopadu 2026

1. Posuvné oblasti vlastních modálních dialogů splývají s krémovým papírovým
   pozadím okna; kolem obsahu nezůstává šedá systémová plocha ani její rámeček.
   Týká se varování před koncem tahu, pokladů, nákupu jednotek v Evropě,
   oprav lodí, síně slávy a výběru obchodní trasy dopravce. Také seznam
   domorodých osad používá krémové pozadí včetně prázdných řádků.
2. Výslovné výjimky: stavební fronta, vzdělávání v kolonii a okolí kolonie
   s poli si zachovávají dosavadní podbarvení. Zvýraznění výběru, fokusu
   a najetí myší zůstává funkční; ovládání, posouvání a herní pravidla se nemění.
3. Jde o schválený vzhled, nikoli hráčskou studii. Skutečnou přejímku vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2643).


## Neutrální potvrzovací tlačítka — 19. listopadu 2026

Potvrzovací tlačítka mají stejný krémový podklad jako ostatní akce.
Hlavní akci rozlišuje název, ikona a poloha vpravo, nikoli trvalá zelená
výplň. Najetí myší, fokus, stisk a neaktivní stav používají společné
stavy tlačítek. Výběr cíle, potvrzení, zrušení a klávesové ovládání se nemění.
Jde o schválené pravidlo vzhledu, nikoli závěr hráčského testování.
## Datum výpravy — 2026-11-18

## Dostupnost stavby při přesunu pracovníka — 18. listopadu 2026

1. Otevřená záložka Construction po přesunu pracovníka dovnitř nebo ven
   z kolonie znovu vyhodnotí dostupnost vybraného projektu podle modelu.
   Od 19. listopadu 2026 nabídka obsahuje pouze budovy splňující všechny
   modelové předpoklady kromě zásoby tesařské práce a nástrojů. Chybějící
   populace, předchozí budova, zakladatel nebo pobřeží budovu skryjí;
   již postavené a frontou blokované budovy se také nenabízejí.
   Při změně populace se seznam obnoví bez zavírání záložky. Dostupný výběr
   zůstane zachovaný; skrytý projekt se odznačí a po návratu do nabídky jej
   hráč znovu vybere. Nabídka jednotek zachovává dosavadní pravidla.
2. Přidání stavby nadále vyžaduje potvrzení. Přesun pracovníka sám nic
   nezařazuje do fronty a model při potvrzení znovu ověřuje podmínky.
   [Testovací evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2889)
   rozlišuje změnu zdroje a dokončené ověření.


Hráč pozná rok, den období a období ve stavovém řádku. Po najetí na datum získá
řecký název měsíce a počet tahů do pojmenovaného dalšího období; tentýž popis je přístupný
asistenčním technologiím. Datum je pouze informace, bez potvrzení či rušení.
Začínáme kolem roku 1000 př. n. l., ale rok 1 označuje začátek výpravy.
[Pravidla kalendáře](gap-analysis.md#calendar-and-starting-expeditions) vlastní
přesné převody. Jde o návrh ověřovaný automatickými scénáři, ne o pozorování hráčů.


## Podtržení a zrušení dialogů — 17. listopadu 2026

1. Texty tlačítek, záložek, odkazů, nápovědy a uložených her nemají
   podtržení ani při zaměření či výběru. Jediná výjimka je název kolonie
   při najetí myší, který upozorňuje na možnost přejmenování.
2. Escape odpovídá dostupnému tlačítku Zrušit, Zpět či jinému bezpečnému
   opuštění dialogu. Nepotvrdí rozepsané změny; platí i při fokusu na
   seznamu, vstupu nebo potvrzovacím tlačítku. Otevřený rozbalovací výběr
   se nejprve zavře, další Escape zruší dialog.
3. Prohlížení a správa s okamžitými změnami zachovávají již provedené akce.
   Čekání na tah ostatních hráčů nemá zrušovací akci a Escape je nepřeruší.
4. Nejde o hráčskou studii. Skutečné výsledky přejímky vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3069).

## Čekání na tahy ostatních hráčů — 17. listopadu 2026

1. Po potvrzeném konci tahu se před spuštěním výpočtu otevře modální okno
   s veslující posádkou a textem „Ostatní hráči hrají, prosím čekejte.“
   Anglická verze zní „Other players are playing, please wait.“
   Případné varování před koncem tahu zůstává před tímto oknem.
2. Okno nemá tlačítka ani křížek; Escape, požadavek na zavření ani kliknutí
   do hlavního okna tah nepřeruší. Zůstává viditelné nejméně dvě sekundy
   a déle, dokud zpracování neskončí. Animace běží na UI vlákně nezávisle
   na modelové práci; její pohyb není ukazatelem procent dokončení.
3. Po zavření následuje obvyklé hlášení, případně rozhodnutí o přistěhovalci,
   dani, žoldnéřích nebo skóre. Při výjimce výpočtu se čekání ukončí a hra
   zobrazí existující zprávu o neúplném tahu a možnosti obnovy uložené hry.
4. Použita je druhá, svižnější šestifázová varianta veslařů s plným bokem.
   Zdroj a export vlastní [grafická dokumentace](graphics.md#turn-rowers-2026-11-17).
   [Testovací evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3203)
   rozlišuje implementaci a skutečně dokončenou přejímku.

<a id="unit-order-menus"></a>

## Kontextové nabídky jednotek — 15. prosince 2026

1. Na mapě, v kolonii, na evropském molu i u lodí na moři začíná nabídka
   jménem a profesí nebo typem jednotky. Číslo jednotky se přidává jen ve
   vývojářském režimu. Záhlaví nelze vybrat a pod ním je právě jedna linka.
2. Přímé příkazy i vstupy do podnabídek tvoří řádky bez rámečků. Ikony jsou
   vlevo, za nimi následují popisky. Vpravo je případná klávesová zkratka
   nebo šipka do podnabídky. Obrys papíru a kláves zůstává viditelný.
3. Najetí myší nebo výběr klávesnicí zvýrazní řádek pískovou výplní.
   Také v podnabídkách výběru jednotky a práce zůstávají řádky bez rámečků.
   Ukazatel aktuální volby odlišuje zvolenou jednotku či produkci od řádku,
   který si hráč právě prohlíží.
4. Rozpuštění je poslední, s větší mezerou bez druhé linky. Nadále vyžaduje
   potvrzení. Escape zavře otevřenou úroveň nabídky bez zadání příkazu.

## Kontextové příkazy pracovníka — 16. listopadu 2026

1. Hráč pravým kliknutím nebo klávesovým otevřením nabídky zjistí všechny
   příkazy dostupné pro vybraného pracovníka na jeho současném místě a v
   současném stavu. Stejný kontrakt platí na mapě, na poli kolonie i v budově.
   Vzhled určuje [společná nabídka jednotek](#unit-order-menus).
2. Nedostupné příkazy se nezobrazují; nabídka neobsahuje zašedlá tlačítka ani
   odstavce s jejich podmínkami. Práce na poli nabízí jen plodiny současného
   pole. Práce v budovách se nabízí uvnitř kolonie nebo na jejím políčku,
   pouze pro dostupná pracoviště. Prázdná podnabídka se nezobrazí.
3. Přesun je dostupnou akcí, pokud jej lze nyní zadat. Nabídka ale nenabízí
   zahájení práce vyžadující nejprve přesun na jiné políčko. Přímé přetahování
   pracovníků mezi pracovišti zůstává samostatnou cestou se stávajícími pravidly.
4. Nabídka vybavení, vysvěcení, zrušení práce, návratu a odstranění odbornosti
   respektuje aktuální modelové podmínky. Rozpuštění je oddělené na konci
   nabídky a nadále vyžaduje potvrzení. Zavření nabídky nic nemění; model
   znovu ověřuje podmínky při provedení a zachovává odmítnutí zastaralé volby.
5. Nevzniká nová karta pracovníka. Jde o schválenou úpravu současného ovládání,
   nikoli výsledek hráčského výzkumu. Ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3330).

## Přehled událostí — 14. listopadu 2026

Doplnění schválené 18. listopadu 2026: zpráva o jednotce začíná její herní
ikonou, zpráva o kolonii ikonou města. Konkrétní typ jednotky se bere ze
zaznamenané události; obecné hlášení o novém obyvateli používá kolonistu.
Dokončená budova má ikonu města, dokončená jednotka svou vlastní ikonu.
Ikona doplňuje text, nenahrazuje název ani identifikátor. Zpráva o návratu
lodi na mapu nabízí terčík „Show on map“ pro uložené místo příjezdu;
pozdější pohyb lodi cíl tohoto odkazu nemění. U hlášení cesty s uloženým
mapovým cílem vede terčík k tomuto cíli. Příjezd do domovského přístavu
používá stávající „Open Home port“. Návrat do přehledu ani kliknutí na
navigační tlačítka nevydává rozkaz a nespotřebuje tah. Automatické plavby
obchodních tras zůstávají bez nových příjezdových hlášení.
Ověření vlastní [evidence ikon a příjezdů](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L2836).


1. Přehled tahu používá stejné světlé pozadí jako záhlaví a stavový řádek.
   Zprávy odděluje mezera, bez čar a vnějšího rámečku. Dlouhý text se zalamuje;
   od 19. listopadu 2026 mají řádky tři společně zarovnané sloupce: ikonu
   jednotky či města, popis a dostupné navigační akce. Bez ikony zůstává
   první buňka prázdná. Tlačítka jsou vedle sebe a při nedostatku místa se
   zalomí uvnitř pravého sloupce. Tabulka nemá vodorovné ani svislé čáry.
2. „Open colony“ otevírá existující detail vlastní, dosud platné kolonie.
   „Show on map“ / „Zobrazit na mapě“ se stávající ikonou centrování přepne
   na mapu, vybere a vycentruje místo události; nevydává jednotce rozkaz.
   Událost s kolonií a místem může nabídnout obě akce. Ztracené město nelze
   otevřít; při změně hry se staré tlačítko vrací na aktuální mapu.
3. Poloha pochází z uložené události (orba, ztráta dřeva, rybáře nebo dobytí
   domorodé osady), případně z dosud existující známé kolonie. Události bez
   uloženého místa a bez určitelné kolonie nenabízejí odhadnutou polohu.
4. Přehled lze z mapy znovu otevřít běžným tlačítkem Hlášení. Zachovává zprávy
   a posunutí při návratu z mapy i po návštěvě detailu města. Nová sada událostí
   nebo jiná hra začíná nahoře. Back to game a Escape nadále zavírají přehled.
5. Implementace a skutečné výsledky kontrol jsou v
   [evidenci přehledu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3798).

## Obrazovka cílů — 14. listopadu 2026

Úprava 15. listopadu 2026: obsah cílů nemá rámeček ani jeho vnitřní
odsazení. Text začíná vlevo nahoře v obsahové ploše, s běžným vnějším
odstupem od záhlaví a okrajů.


1. Obsahová plocha a panely cílů mají stejné světlé pozadí jako záhlaví
   a stavový řádek. Sdílené tlačítko návratu zachovává běžný vzhled.
2. Hráč otevře Objectives z herního panelu. Pokud mise nemá cíle,
   obsah zobrazí „Žádné cíle nebyly stanoveny. Užij si hru!“; anglicky
   „No objectives have been set. Enjoy the game!“. Existující cíle dál
   zobrazují popis a značku splnění. Back to game nebo Escape vrací do hry
   bez změny herního stavu.
3. Ověření UC-114/119 vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4028).

## Menu nápovědy — 14. listopadu 2026

1. Colonizopedia používá samostatné kreslené karty témat jako detail statistik.
   Ikona vlevo má 32 × 32 logických px a vyjadřuje obsah tématu; dlouhý název
   se zalomí. Vybraná karta má okrovou výplň; název není podtržený.
2. Vyhledávání zůstává nad seznamem a prohledává dosavadní názvy i obsah.
   Seznam a článek se posouvají nezávisle. Šipky mění vybrané téma,
   kliknutí otevře jeho obsah a Escape nebo Back to game vrací hráče do hry.
   Prázdný výsledek hledání zachovává dosavadní zprávu. Čtení nemění herní stav.
3. Grafický zdroj a export popisuje [grafická dokumentace](graphics.md#help-topic-menu-2026-11-14).
   Stav přejímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4049).

# UX a pravidla ovládání Akropia

## Tlačítka modálních oken — 14. listopadu 2026

1. Schválené pravidlo: dokončovací tlačítka mají společnou spodní lištu
   zarovnanou doprava. Hlavní akce je poslední, Zrušit bezprostředně před ní.
   Také jediné OK je vpravo. Lišta má odstup od obsahu 20 logických pixelů,
   mezery 12 pixelů, tlačítka výšku 48 pixelů a minimální šířku 96 pixelů;
   delší text šířku zvětší a nesmí se oříznout. Pořadí je stejné v EN/CS.
2. Informace a chyby mají OK. Potvrzení a formuláře pojmenují výsledek:
   Přesunout, Koupit, Přepsat uloženou hru, Smazat uloženou hru apod.
   Zrušit opouští nepotvrzenou akci, Zpět vrací předchozí krok a Zavřít
   zavírá prohlížení nebo správu již provedených změn. Tyto významy se
   nezaměňují. Dosavadní specifické názvy bezpečných návratů zůstávají.
3. Stejné písmo, odsazení a kreslený rámeček používají všechna tlačítka.
   Nejvýše jedna hlavní akce má výraznější plochou výplň. Platí
   [grafický kontrakt](graphics.md#soucasne-zadani-vzhledu): nepravidelný
   černý obrys přibližně 2 logické pixely, bez stínování a textur.
   Destruktivní akce musí být srozumitelná z názvu a popisu následků;
   barva sama nenese její význam. Zaměření je viditelně rozlišeno.
4. Dvě stručné alternativy a návrat mohou zůstat v liště. U rovnocenných
   nebo dlouhých možností s následky se vybírá v těle dialogu a následně
   provádí konkrétně pojmenovaným tlačítkem. Nárok na půdu nemá předvolenou
   platbu ani pokračování bez platby; do výběru je provedení zakázané.
   Výběr sám nemění svět. Nedostupná platba má vysvětlení; změna stavu
   při provedení je znovu ověřena stávající modelovou operací.
5. Escape ruší rozpracovanou akci, u informace odpovídá OK. Enter může
   provést běžnou platnou výchozí akci, pokud jej nepotřebuje aktivní vstup.
   Otevření závažného rozhodnutí nesmí samo připravit nevratnou akci
   k náhodnému potvrzení Enterem. Tab sleduje logické pořadí prvků.
   Po zavření se ovládání vrací do místa otevření. Kliknutí mimo modal
   nic neprovádí; případné zavření okna má význam zrušení nebo zavření.
6. Průběžné akce, například nákup jednotky, úprava stavební fronty nebo
   přiřazení výuky, zůstávají u příslušného obsahu. Nejde o potvrzení
   celého dialogu. Vložené panely kolonie nemají přidanou zavírací lištu.
   Nativní systémový výběr souboru používá ovládání operačního systému;
   společná lišta patří vlastním herním modalům.
7. Jde o dohodnuté UX, nikoli hráčskou studii. Implementaci a skutečné
   výsledky ověření vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4091).


## Plovoucí panel hlavní mapy a plánovače — 14. listopadu 2026

1. Mapa vyplňuje celou šířku okna, také pod panelem. Pravá hrana panelu
   sleduje pravou hranu vystředěného obsahu o maximální šířce 1440 logických
   pixelů; na širším okně pokračuje mapa i napravo od panelu.
2. Oba režimy používají panel široký 260 logických pixelů, ukotvený
   16 pixelů pod horní hranou mapy. Výška odpovídá obsahu, nejvýše však
   končí 16 pixelů nad spodní hranou mapy. Na úzkém okně zachovává panel
   stejné pravé odsazení 16 pixelů jako horní Menu; na širokém okně sdílí
   vystředěný limit 1440 pixelů. Neprůhledná krémová výplň má nepravidelný
   černý obrys o síle dvou logických pixelů.
3. Minimapa zůstává nahoře mimo posuvný obsah v obou režimech, vždy
   220 × 180 logických pixelů. Nezmenšuje se. Její levé a horní odsazení
   je 16 pixelů; náhled políčka a obsah pod ní sdílejí levou linii.
   Minimální výška herního okna zahrnuje lišty, minimapu, odsazení,
   tlačítka plánovače a alespoň 120 pixelů pro posuvný obsah.
   Výška systémového rámu se změří jednou při prvním ustálení mapy v okenním
   režimu (150 ms bez změny rozložení) a potom se používá uložená hodnota.
   Ve fullscreenu se minimum okna neaktualizuje; po návratu do okenního
   režimu se znovu použije. Pokud hra začíná ve fullscreenu, měření počká
   na první přechod do okenního režimu.
4. Náhled políčka, údaje o poli a jednotkách se posouvají společně pod
   minimapou. Náhled má jemně nepravidelný černý rámeček o síle 2 pixelů.
   Řádek „On move: …“ se nezobrazuje. Plánovač posouvá seznam a podrobnosti
   tras; úprava trasy a návrat zůstávají dostupné dole. Svislý posuvník
   se objeví při přetečení, vyhrazené místo pro něj brání změně šířky
   obsahu. Texty se zalamují, vodorovný posuv není.
5. Kliknutí a posouvací gesta nad panelem ovládají pouze panel, také na
   konci posuvné oblasti. Mapa kolem panelu zůstává ovladatelná. Přepínač
   režimu je nadále vlevo nahoře a přechod nemění herní stav.
6. Automatické zaměření vybraného pole nebo jednotky používá střed části
   mapy nalevo od panelu. Vykreslovaný výřez a minimapa nadále zahrnují
   celou šířku mapy; panel nesmí zaměřenou jednotku zakrýt.
7. Jde o dohodnuté chování, nikoli hráčskou studii. Stav ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4489).

## Fokus při otevření kolonie — 14. listopadu 2026

1. Po vstupu do kolonie má fokus stránka, aby klávesa použitá pro výběr
   v nabídce neaktivovala přejmenování v nadpisu. Název zůstává dostupný
   kliknutím a běžným klávesovým přechodem na ovládací prvek.
2. TC188/03 kontroluje otevření bez dalšího dialogu; TC20 chrání explicitní
   přejmenování a validaci názvů. Výsledky vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4327).

## Vzhled nápovědy — 14. listopadu 2026

1. Seznam témat a obsah používají stejné pozadí jako stránka; vybrané téma zůstává zvýrazněné. Vnitřní vodorovné oddělovače nejsou v žádném tématu. Vnější rámečky zůstávají.
2. Přehledy mají kompaktní sloupec obrázků a zalamovaný popis vedle něj. Vlajky zachovávají výšku řádků 120 logických pixelů; mezera k textu je 16 pixelů.
3. Terén bez lesa a jeho lesní varianta mají dva po sobě jdoucí řádky, každý s vlastním obrázkem a vlastnostmi. Hledání, otevření z mapy a návrat tlačítkem nebo Escape zůstávají stejné.
4. Ověření UC-114 a TC100 zaznamenává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21137).

## Nástroje a dostupnost orání — 13. listopadu 2026

1. Pravý panel vlastní pracovní jednotky ukazuje aktuální počet nástrojů,
   včetně nuly. U cizích jednotek se množství vybavení neodhaluje; lodě
   nemají řádek nástrojů pracovníka.
2. Od 16. listopadu 2026 se „Plow field“ zobrazí pouze tehdy, když lze
   orání právě zahájit. Nedostatek nástrojů, vyčerpaný pohyb, rozpracovaný
   příkaz nebo nevhodný terén položku skryjí. Platí společný
   [kontrakt kontextové nabídky](#kontextove-prikazy-pracovnika-16-listopadu-2026).
3. Klávesa P nadále používá společnou kontrolu modelu a při odmítnutí
   vypíše důvod bez modálního dialogu. Při probíhajícím orání zůstává
   dostupné jeho zrušení. Povolené zahájení spotřebuje pohyb a panel
   ukáže zbývající dobu práce; dokončení aktualizuje také počet nástrojů.
4. Jde o schválené chování, nikoli nové hráčské pozorování ani změnu
   vhodnosti terénů. Stav ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4794).


## Přepínač mapy obchodních tras — 13. listopadu 2026

Od 30. listopadu 2026 má plánovač horní nadpis **Mappa mercatoria**
v českém i anglickém rozhraní. Najetí myší nebo fokus klávesnicí vysvětlí
v místním jazyce význam „obchodní mapa“ a zobrazení vlastních obchodních tras.
Návrat přepínačem nebo Escape obnoví **Mappa Mundi** a jeho vysvětlení.
Přístup přes přepínač Obchodní trasy a práce s trasami zůstávají stejné.
Ověření vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L1577).

1. Přepínač běžné mapy a plánování obchodních tras sleduje levou hranu
   nadpisu a obsahu stavového řádku, také při změně šířky okna. V obou
   režimech zůstává nahoře nad mapou na stejném místě. Řídí se společným
   maximem obsahu lišt 1440 logických pixelů, nikoli levým okrajem celé mapy.
2. Při najetí myší stavový řádek vysvětlí přechod do plánovače, případně
   návrat na běžnou mapu, a uvede aktuálně nastavenou zkratku přepnutí.
   Prohlížení tras nezadává rozkazy ani nemění herní stav.
3. Jde o schválenou úpravu ovládání, nikoli hráčskou studii. Ověření vede
   [původní funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20953)
   a [kontrola změny šířky okna](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20984).


## Odmítnutí změny práce v kolonii — 2026-11-13

1. Pokud se pracovník nebo pole změní mezi otevřením nabídky a potvrzením práce, model akci odmítne bez dalších změn. Vysvětlení ve stavovém řádku se chová jako výsledek akce: samotné zavření nabídky nebo událost opuštění prvku je nesmaže. Další pohyb ukazatele nebo stisk myši opět dovolí běžnou kontextovou nápovědu; hráč může otevřít aktuální nabídku a zvolit platnou práci. Stav ověření vede [evidence opravy regrese](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4882).

## Spodní karty kolonie — 13. listopadu 2026

1. Pořadí je Surrounding area, Construction, School a společný Cargo Depot.
   Nadpisy nemají číslování. Přetažení záhlaví prvních tří karet zůstává dostupné.
2. Cargo Depot je trvale viditelná oblast bez vnějšího rámečku: přepravci, náklad a pod ním
   Outside colony. Nemá mořské podbarvení ani přepínací tlačítka Cargo a Outside
   colony. Nadpis začíná v úrovni horní hrany sousedních tlačítek. Výběr přepravce změní nadpis například na Cargo Depot - Wagon #14.
   Nakládání, vykládání a přetahování používají dosavadní pravidla.
3. V horním menu nejsou Education ani Trade route. Dosavadní dialogy zůstávají
   dostupné klávesovými zkratkami E a R. Vývoz se zobrazuje pouze po dokončení
celnice, Poklad pouze při přítomnosti vlastního povozu s pokladem na poli kolonie
(včetně povozu čekajícího na vyzvednutí). Skryté akce nezabírají místo.
Route cargo, Load a Unload v liště nejsou. Náklad obchodních tras se nastavuje
ve správě tras; dosavadní zkratka C zůstává dostupná. Ruční přesuny zboží
probíhají přetažením mezi skladem a vybraným dopravcem. Návrat do hry zůstává
vždy dostupný. Zobrazení se přepočítá při překreslení i při otevření jiné kolonie.
4. School otevře pod přehledem tři sloupce podle skutečných pracovních míst
   školy. Sloupce mají šířku nejvýše 300 logických pixelů a neroztahují se
   přes celou širokou obrazovku. Učitele představuje portrét pracovníka na daném místě; bez učitele
   je vidět zpráva a volby studenta a dovednosti jsou skryté. Rozbalovací
   pole nemají zelené podbarvení ani zástupné hodnoty Student a Skill. Výběr
   dovednosti rovnou přiřadí výuku; Bez výuky ji zruší.
   Před zadáním jiného studenta stejnému učiteli je nutné jeho kurz zrušit.
   Průběh a pozastavení jsou u příslušného sloupce, nikoli v dalším seznamu.
   Samostatná tlačítka Assign teaching, zrušení a Close nejsou součástí panelu.
   Jiná karta ponechá aktuální výuku a přepne podrobný panel.
   Escape zavře celý detail kolonie a vrátí hráče na mapu.
5. Construction se otevírá záhlavím, oba stavební seznamy mají vlastní plochu
   a vstupy sdílí papírový vzhled. Kliknutí na pracovníka v mapce okolí zachová
   focus mapky a pozici posuvníku; Enter nadále umožní přejít na volbu produkce.
6. Jde o schválené zadání, nikoli hráčskou studii. Výsledky kontrol uvádí
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5098).


7. Stavební seznamy nemění barvu celého pole při focusu. Výběr řádku je
   nadále rozlišitelný. Nabídka skrývá vylepšení bez skutečně dokončené
   předchozí budovy; pouhé zařazení předchůdce do fronty nestačí. Od úpravy
   15. listopadu 2026 skrývá také již postavené budovy a nižší stupně nahrazené
   vylepšením. Nedostatek kladiv nebo nástrojů položku neskrývá. Nedostatečný
   počet obyvatel a již zařazený projekt zůstávají vysvětlené u nabídky; model
   podmínky znovu kontroluje při akci.
   Nabídka rovněž skrývá jednotky bez požadované zbrojnice nebo loděnice a
   stavby bez požadovaného člena kongresu. Dvojklik na dostupnou položku ji
   jednou přidá na konec fronty; dvojklik ve frontě odebere právě tuto položku.
   Kontextové nabídky pracovníků na poli, mimo kolonii i v budovách používají
   společné papírové pozadí hlavní mapy. Historická obnova Choose work předcházela
   [sjednocení práce](#volba-prace-kolonisty-r-0056) dohodnutému později
   15. listopadu 2026.
   Potvrzení, odebrání a řazení zůstávají také tlačítky. Podrobný panel nemá
   opakovaný nadpis Construction — kolonie ani tlačítko Close / cancel selection;
   Výběr jiné karty přepne panel bez zrušení fronty; Escape zavře celý detail
kolonie. Vnitřní panely Construction a School Escape nezachytávají.
8. Detail vybraného pole doplňuje základní cenu vstupu v bodech pohybu,
   obranný bonus terénu a přítomný les, zorání, cestu, řeku a zvláštní zdroj.
   Základní cena není počet tahů konkrétní jednotky; propojená cesta cenu
   snižuje na třetinu bodu. Výnosy voleb zahrnují aktuální bonusy i pracovníka.
   Detail nemá levou svislou oddělovací čáru. Volby práce mají šířku nejvýše 480 logických pixelů. Nápověda ke změně
   produkce se zobrazuje ve stavovém řádku při přejetí myší přes tuto část.

## Jednodušší načítání — 11. listopadu 2026
1. Hráč vybírá soubor vlevo a vidí jeho náhled a souhrn vpravo, bez dalšího
   nadpisu seznamu a opakování názvu nad náhledem. Načíst hru zůstává
   výslovným potvrzením výběru; stejnou akci vyvolá dvojklik na soubor.
   Bez platného výběru je tlačítko neaktivní; nečitelnou či nepodporovanou
   pozici nenačte ani dvojklik. Ochrana neuloženého postupu zůstává účinná.
2. Koš v každém řádku vyžaduje potvrzení, zrušení soubor zachová. Import
   a samostatné mazací tlačítko nejsou součástí formuláře. Otevřít složku,
   návrat a prázdné či nečitelné pozice zachovávají stávající cestu.
3. Seznam sdílí levou hranu s nadpisem a status barem, využívá dostupnou
   výšku a má tlačítko složky pod sebou v Load i Save. Přehled rozlišuje
   typ hry, odděluje zlato a podporu rebelů a uvádí rok s AD.
4. Jde o schválené zadání, nikoli hráčskou studii. Pravidla vlastní
   [ukládání a načítání](save-load-navigation.md); ověření uvádí
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5387).


## Jednodušší ukládání — 10. listopadu 2026

1. Hráč ukládá aktuální hru jedinou akcí Uložit hru; soubor vybírá seznamem
   nebo upravitelným názvem. Výchozí název je nepoužitý, výběr ukáže uložený
   stav cíle. Dvojklik je zkratkou stejné akce, stále s potvrzením přepsání.
2. Potvrzení zůstává nad stránkou ukládání; zrušení zachová výběr a název.
   Koš v řádku má přístupný název a vyžaduje potvrzení. Pravidla,
   chyby a návrat vlastní [ukládání](save-load-navigation.md#3-ulozit-hru).
3. Jde o uživatelem schválenou změnu, nikoli pozorování hráčské studie.
   Skutečné ověření zaznamenává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20640).


## Průběh stavby ve městě — 10. listopadu 2026

1. Hráč přímo pod tlačítkem Construction vidí aktuální projekt a dva zarovnané řádky: práci tesařů a nástroje. Každý potřebný zdroj má ikonu, pruh se zásobou / požadavkem, čistý přírůstek za tah a odhad tahů nebo chybějící množství. Obrázek budované stavby se nezobrazuje.
2. Nulový požadavek zůstává ztlumený s textem „Není potřeba“, bez nesmyslného poměru zásoby k nule. Pruh je omezený na 0–100 %, číselná zásoba zůstává skutečná i při přebytku. Splněný požadavek má označení „Připraveno“.
3. Celkový odhad používá existující modelový výpočet při současné čisté produkci; nulový nebo záporný přírůstek chybějícího zdroje znamená neznámé dokončení. Chybějící předpoklad stavby má přednost před časovým odhadem. Dostatek zdrojů znamená připravenost pro příští stavební fázi, nikoli okamžitou dostavbu.
4. Nedostatek nástrojů je popsán textem i okrovým pruhem; práce má olivovou výplň. Prázdná fronta zobrazuje místo obou pruhů návod: otevřít Construction, vybrat projekt ve spodním panelu a zajistit alespoň jednoho pracovníka na pile a dostatek dřeva. Vybraná stavba oba pruhy zachovává i bez pracovníka, dřeva nebo nástrojů; samostatná hláška „Waiting for hammers“ se nezobrazuje. Construction nadále otevře stávající výběr, jeho zrušení nic nespotřebuje. Jde o schválený třetí vizuální návrh a implementaci, nikoli nové hráčské pozorování. Ověření vede [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5531).

5. Upřesnění 14. listopadu 2026: detail kolonie dědí společnou výchozí velikost písma 14 logických pixelů z `Typography.css`, shodnou se stavovým řádkem. `Colony.css` běžný text lokálně nezmenšuje. Jde o pravidlo prezentace, nikoli změnu stavební produkce.


## Odmítnuté přetažení pracovníka — R-0448, 10. listopadu 2026
1. Při přetahování na nepřípustné okolní pole stavový řádek vysvětluje odmítnutí. Po puštění následuje modální zpráva s tlačítkem OK; původní práce a herní stav se zachovají. Samotné zrušení gesta dialog neotevírá.
2. Důvod vychází z podmínek pole a pracovníka. Tundra sama není zákaz práce; počáteční přiřazení přetažením potřebuje produkci potravin. Platí také obsazenost, přístup k vodě a pohybová pravidla.
3. Schválené chování a přejímka jsou v [R-0448](requirements/done/R-0448.md); nejde o nezávislé hráčské pozorování.


## Společná osa nastavení — R-0438, 9. listopadu 2026

1. Schválená varianta A sjednocuje všechny řádky nastavení: popisky jsou zarovnané doprava, ovládací prvky začínají za společnou mezerou. Dlouhé popisky se zalamují; vodicí čára se nekreslí.
2. Stejné rozložení platí pro vstup z hlavního menu i ze hry, v češtině i angličtině. Menší okno posouvá obsah. Popisek checkboxu zůstává klikací, klávesnice a okamžité ukládání voleb se nemění; Zpět a Escape zachovávají původní cíl.
3. Návrh a přejímka: [R-0438](requirements/done/R-0438.md). Změna zachovává existující grafické prvky; nejde o nový grafický styl ani hráčskou studii.


## Klávesové zkratky — kontrakt R-0433, 8. listopadu 2026

1. Každá herní klávesová akce i posun mapy je v jediné [inventuře zkratek](keyboard-shortcuts.md) s kontextem a platformními výchozími kombinacemi. Obsluhy kláves i zobrazené zkratky čtou tutéž účinnou konfiguraci; nová obsluha nepřidává pevně zapsaný `KeyCode` ani text „(X)“ do překladu.
2. Kombinace platí s přesnými modifikátory. Akce má nejvýše jednu kombinaci; popisek ji ukazuje jako `text (zkratka)` a nepřiřazená akce závorku vynechá.
3. Escape, Tab, Enter, Space a šipky zůstávají ovládáním zaměřeného prvku, formulářů a dialogů; myší modifikátory se nenastavují. Psaní, otevřený dialog a nedostupná akce dál zkratku blokují.
4. Hráč najde editor v Nastavení. Cíl, zachytávání s Escape, konflikty, Obnovit výchozí, Zrušit a Uložit a zpět popisuje [kapitola editoru](keyboard-shortcuts.md#6-editor-v-nastaveni). Lokální Docker ověření uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20516); hráčské pozorování tím není nahrazeno.

5. Schváleno 2026-11-10 v [R-0439](requirements/done/R-0439.md): editor je samostatná obrazovka s pevnou horní lištou a posuvným seznamem. Pořadí akcí a dvoustupňový význam Escape vlastní [kontrakt editoru](keyboard-shortcuts.md#6-editor-v-nastaveni). Návrat vždy vede do Nastavení; nejde o pozorování hráčské studie.

6. Rozložení editoru doplňuje [R-0443](requirements/done/R-0443.md): pevné společné zápatí, úvod ve stejném posuvném obsahu jako operace a názvy zarovnané doprava ke zkratkám. Přesný kontrakt vlastní [editor](keyboard-shortcuts.md#6-editor-v-nastaveni).

7. Vybraná varianta editoru z 10. listopadu 2026 nabízí jednu kombinaci na akci, klávesy v samostatných rámečcích, prázdné klikatelné pole a sousední křížek. Rámečky kláves a křížek jsou výslovnou výjimkou z akčních ikon; vznikají přes sdílenou továrnu tlačítek. Blikání doprovází textová výzva a instrukce Escape. Jde o schválený návrh a automatizovanou přejímku, nikoli pozorování hráčské studie; detaily vlastní [editor](keyboard-shortcuts.md#6-editor-v-nastaveni).

## Horní lišta správy obchodní trasy

Esc v detailu otevřeném z mapového plánovače vrací mapu obchodních tras se zachovaným výběrem, také při fokusu na nabídce trasy nebo uvnitř karet. Stávající dvojí potvrzení odchodu s neuloženými změnami zůstává zachované; viz [R-0428](requirements/done/R-0428.md).

1. [R-0422](requirements/done/R-0422.md), zadání 2026-11-06: hráč pozná obrazovku podle nadpisu vlevo. Vpravo vybírá trasu společnou papírovou nabídkou a úplně vpravo se vrací standardním tlačítkem Zpět s ikonou návratu. Nabídka ukazuje aktuální trasu; dlouhý název nesmí vytlačit návrat mimo okno.
2. Nabídka obsahuje dostupné vlastní trasy. Změna výběru obnoví zastávky a náklad; jejich pravidla a dosavadní zacházení s neuloženými úpravami zůstávají zachované. Typ trasy a počet zastávek patří nad obsah. Myš, klávesnice, Zpět i Escape zachovávají běžnou cestu do původní obrazovky.
3. Jde o dohodnuté rozložení, ne nezávislé hráčské pozorování. [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5752) rozlišuje implementaci a skutečné ověření.

## Návrh editoru přepravní cesty — 6. listopadu 2026

1. [R-0421](requirements/done/R-0421.md) zachycuje návrh tří záložek se společnou identitou trasy a rozpracovanou editací. Stejné pořadí stanic propojuje plán cesty a matici zboží; řádek dopravce ukazuje ID, cíl, náklad a důvod čekání. Symboly `+`/`−` a prázdná buňka doplňují barvu. Ikony bez popisků mají dostupné názvy v nápovědě a pro asistivní technologie.
2. Uživatel potvrdil společný režim celé trasy, nakládání i vykládání podle pořadí ikon a použití tabulky také pro domovský přístav (`+` nákup, `−` prodej). Stav dopravce rozlišuje čekání na zásoby, místo ve skladu nebo peníze. Přesný dohodnutý kontrakt vlastní [pravidlo](gap-analysis.md#route-editor-2026-11-06) a analýza. Náhled je návrhová demonstrace, nikoli pozorování hráče nebo přejímka hry.

## Inventura hlavní mapy — 4. listopadu 2026

1. [Akce, vstupy a srovnání ovládání](map-controls.md) zachycují zdrojový stav revize `953992ffa0fc`, kolizi města s jednotkou, přístup ke skupinám a pracovníkům a doložené vzory FreeCol, Civilization VI a Old World. Nejde o nový hráčský test ani změnu přijatých pravidel.
2. [R-0410](requirements/R-0410.md), status `new`, vlastní následný požadavek na jednoznačný přístup k městu a jednotkám. Doporučené nové mapování gest je podkladem k výběru; samotná inventura neautorizuje implementaci.
3. Doplnění stejného dne zkoumá okrajové scénáře aktivace, opevnění, skupin a přerušených rozkazů ve FreeCol a dalších hrách. [Doporučení pro macOS, Linux a Windows](map-controls.md#jak-slozite-zkratky-pouzivat-na-macos-linuxu-a-windows) preferuje jednoduché klávesy, nejvýše jeden běžný modifikátor a viditelné alternativy. Jde o návrh k projití, nikoli změnu zavedených zkratek nebo herních pravidel.


## Pracovníci kolonie na mapě světa

1. **Dohodnuté budoucí chování z 3. listopadu 2026, zatím neimplementované:** [R-0405](requirements/done/R-0405.md) zpřístupní venkovního pracovníka na jeho skutečném poli a zadání práce přímo z hlavní mapy. Pracovníci budov a vnitřní posádka zůstanou uvnitř města; pouze skutečně venkovní jednotky se zobrazí na mapě/Outside colony.
2. Pohyb na pole i návrat se řídí terénem a zbývajícími body. Neexistuje zvláštní zákaz dalšího pole po návratu ani pevná cena návratu jeden bod. Práci na již dosaženém poli lze zadat i bez pohybu; zadání zbývající body nespotřebuje. Vnitřní přeřazení je zdarma. Zrušení práce pozemního pracovníka člověka nepřenese a nemožný návrat ho ponechá na poli. Pro rybáře platí [placený návrat při zrušení práce](#map-selection-and-work). [Herní kontrakt](gap-analysis.md#workers-on-world-map) je společný pro mapu i město.
3. Zevnitř města práce zásobuje toto město. U pozemní práce mapa nabízí každou činnost samostatně pro každou způsobilou vlastní kolonii v dosahu, s jejím jménem v položce. První výnos patří následujícímu Next turn; potraviny platí příjemce pouze za své aktuálně pracující lidi. Nečinné jednotky spotřebu nevytvářejí. Zrušená nabídka nemění stav.
4. **Schválený popis příjemce práce:** podle [R-0420](requirements/done/R-0420.md) pravý panel u obrázku vlastního pracovníka uvede pod stávajícími údaji například „Pracuje pro Utrecht“ / „Works for Utrecht“, vždy podle aktuálního příjemce produkce; dlouhý název se zalomí. Na hlavní mapě se nápis příjemce nevykresluje, aby nezakrýval terén; značka `w` a vlajka zůstávají. Po změně výběru nebo zrušení práce panel nesmí tvrdit původní zaměstnání. Návrhem zůstává doplnění očekávaného výnosu a důvodu nedostupného příkazu. V náhledu okolí jiného města se pole využívané jinou kolonií celé zakryje šedým políčkem bez terénu, pracovníka, výnosu nebo názvu města. Přidělení práce na obsazené pole je nedostupné; po jeho uvolnění se obnoví aktuální běžný náhled. Hlavní mapa pracovníka ani popis příjemce v pravém panelu tímto zakrytím neskrývá.
5. Uživatel hlásí opakované nepochopení neviditelných pracovníků, odchodu přes Outside colony a výběru práce ve vzdáleném pravém panelu. Jde o hlášené pozorování; přínos nového návrhu ještě nebyl ověřen hráčským testem.

6. **Schválené ovládání rybolovu:** rybář kolonie s molem je vidět ve člunu na vodním pracovním poli v jejím dosahu. Kliknutí otevře tuto kolonii a vybere člověka, místo běžných mapových příkazů. Popisek vysvětlí „Rybář kolonie Delft. Práci spravujete v kolonii.“ Zadání i zrušení rybolovu patří do kolonie. Tato výjimka platí pouze pro rybáře; pozemní pracovníci zůstávají přímo ovladatelní na mapě. Vyslání, změna vodního pole i návrat stojí každý jeden pohybový bod, takže při nule je dobrovolný přesun nedostupný.

7. **Schválené výsledky ztráty rybáře:** vlastní bojeschopná loď na stejném poli brání rybáře jako první. Po porážce rybáře lodí je pracovník zajat do nákladu útočící lodi; pokud není místo, utopí se. Při ztrátě kolonie/rybolovu se automaticky přesune na nejbližší volnou pevninu mimo město, zůstane původnímu hráči bez domova a práce a ztratí všechny pohybové body. Na pevnině se ovládá běžně z mapy. Není-li vhodné místo, utopí se. Oba případy utopení oznámit dosavadnímu hráči textovou zprávou s příčinou a místem při vypořádání události, jednou a srozumitelně i bez zvuku; viz [společná pravidla](gap-analysis.md#workers-on-world-map). Nový zvukový efekt tím není zadán.

## Jednorázová plavba Go to

1. Dohoda z 2. listopadu 2026 v [R-0396](requirements/done/R-0396.md) přejmenovává Goals na Objectives (O), česky Cíle. G otevírá Go to… / Plout do… pro vybranou vlastní loď. Dosavadní nabídka kolonií přechází z O na I, bez Shiftu a shodně v obou jazycích. I je výslovně dohodnutá výjimka z odvozování zkratky podle názvu. P zůstává pro Plow field (orání).
2. Nabídka zpřístupní Evropu a vlastní přístavy. Zrušení nic nezmění; po potvrzení loď zobrazuje cíl a umožní změnu či zrušení rozkazu. Výsledek nebo nemožnost pokračovat vysvětlí jednorázová zpráva Turn reportu se jménem lodi, cílem a případným důvodem. [Pravidla plavby](gap-analysis.md#r-0396-ship-destinations) vlastní model. Implementaci a cílené ověření zachycuje [evidence R-0396/R-0398](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19673); nejde o nové pozorování hráčů.

## Plánování obchodních tras
Pořadí zakládání trasy dohodnuté **6. prosince 2026** je: přepínače
**Námořní / Pozemní**, název a číslovaný seznam zastávek. První zastávkou je
vlastní kolonie; při otevření z kolonie se předvybere tato kolonie, z mapy
první vlastní kolonie. Další prázdný řádek se ukáže po výběru předchozího.
Námořní volba nabízí jako první zastávku jen vlastní pobřežní přístavy,
pozemní neobsahuje Home port. Změna druhu dopravy smaže všechny zastávky
včetně první, ale zachová název. Opětovné kliknutí na již zvolený druh
rozpracované zastávky nemaže. Uložené pořadí odpovídá zobrazenému seznamu;
pro okruh kolonie → Home port → kolonie stačí dvě zastávky.
Vytvořit lze až platnou trasu; zrušení ani výběr neposouvají jednotky nebo
zboží. [Pravidla dostupnosti](gap-analysis.md#automated-trade-routes)
a [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L629).


Výchozí město je od zadání z **2. prosince 2026** běžnou zastávkou ve stejném seznamu jako ostatní. Nová trasa mezi dvěma městy obsahuje obě města. Editor, pravý panel, mapa i dopravce používají tento společný cyklus; původní město lze běžně přesunout, upravit nebo odebrat. Nemá zvláštní označení ani skrytou přístupovou cestu.


1. Dohodnuté zadání z 1. listopadu 2026 zachycuje [R-0395](requirements/done/R-0395.md): přepínač vlevo nahoře přepne mapu do režimu barevných obchodních tras na tmavém podkladu. Najetí ukáže jméno a vlastnosti; výběr otevře popis a editaci konkrétní trasy v místě běžného pravého panelu.
2. Po přepnutí do režimu obchodních tras se nahoře v hlavní herní liště zobrazí tlačítko pro novou trasu. Použije existující podobu tlačítka „Trade route…“ z detailu kolonie, které uživatel přiložil jako referenci. Hráč vybírá zastávky a jejich vlastnosti, cestu mezi městy volí hra podle [pohybových pravidel tras](gap-analysis.md#automated-trade-routes). Zrušení zakládání nevytvoří trasu; správa existující trasy používá [průběžné změny](#trade-route-direct-editing).
3. Zobrazují se všechny vypočtené cesty, nejen vybraná trasa. Vedou přibližně středy dlaždic jako měkké, ladně zahýbající křivky s viditelnými nepravidelnostmi ruční kresby. Stylizace nemění modelovou cestu ani její cenu. Čitelnost a možnost jednotlivého výběru zůstávají nutné i při překryvu. Jde o dohodnutý návrh, nikoli implementovaný nebo hráčsky ověřený výsledek.

4. Trasa bez dopravce má šedý náhled: zobrazuje pouze legální cestu uloženého druhu trasy (pozemní nebo námořní), nikdy alternativu druhého druhu. Při shodné nejnižší ceně se stabilně vybere jedna cesta pro každou variantu; překreslení ji náhodně nemění. Evropa je zastávkou v high seas, ke které vede nejrychlejší legální námořní cesta podle pohybové ceny. Zobrazení nemění dobu samotné plavby ani návratové místo. Pravidla výpočtu vlastní [obchodní trasy](gap-analysis.md#automated-trade-routes).
5. Implementováno 2. listopadu 2026, přejímka čeká na konec dávky. Přepínač „Obchodní trasy“ je v levém horním rohu mapy a v režimu se mění na „Zpět na mapu“; návrat umožní také Escape (tlačítko v panelu bylo odstraněno podle bodu 6). Lišta v režimu nahradí Vycentrovat tlačítkem „Nová obchodní trasa“ s ikonou tlačítka Trade route… z kolonie, takže zachová šířku. Editor z mapy navíc nabídne výchozí kolonii.
6. Aktualizace 15. listopadu 2026: pravý panel obsahuje pouze posuvný detail trasy vybrané na mapě, bez seznamu tras a bez tlačítek „Zastávky, zboží a dopravci…“ a „Zpět na mapu“. Detail ukazuje název, druh, dosažitelnost zastávek, dopravce, pro koho náhled platí, zastávky se zbožím a úseky s počtem kroků a cenou nebo důvodem, proč úsek není nakreslen. Bez výběru vyzve k výběru na mapě; nově vytvořená trasa se také vybírá na mapě. Kliknutí zasáhne pouze viditelný tah čáry včetně jejího obrysu, nikoli celé mapové pole. Opakované kliknutí přepíná trasy pouze tam, kde se jejich čáry skutečně překrývají; najetí vypíše zasažené trasy ve stavovém řádku bez bubliny (upřesněno 2. prosince 2026). Dvojklik otevírá stávající editor; návrat z plánovače zůstává vlevo nahoře a přes Escape. Minimapa zůstává. Kliknutí v režimu nevybírá jednotku, nepohne jí ani neotevře kolonii; klávesy rozkazů jednotkám jsou vypnuté. Ověření sleduje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3669).
7. Mapa je ztmavená, kolonie zůstávají jasné a mlha se kreslí až nad trasami. Přiřazené trasy mají stálou barvu podle ID, nevybrané jsou užší a vybraná je kreslena navrch. Šedá plná čára je cesta vozem, čárkovaná lodí; Evropa je kroužek se jménem na poli odjezdu. Hráčské ověření vzhledu zatím neproběhlo, snímky pořizují scénáře TC116–TC119.
8. [R-0425](requirements/done/R-0425.md) (implementováno 6. listopadu 2026, přejímka čeká): spojení mezi dvěma zastávkami se kreslí jednou čarou za druh dopravy. Cesta tam a zpět po stejných polích nevytváří druhou čáru a čára nemá druhý tenčí doprovodný tah. Mezi stejně levnými cestami hra stabilně volí tu s nejmenším počtem šikmých kroků. Je-li zpáteční cesta po jiných polích skutečně levnější, zůstává samostatnou čarou, protože po ní dopravce jede. Hráčské ověření vzhledu zatím neproběhlo.

9. Upřesnění 2026-11-08, [R-0427](requirements/done/R-0427.md), nahrazuje listový dvojklik z R-0426: hráč dvojklikne na čáru trasy **v mapě** a otevře stejnou správu jako „Stops, goods and carriers…“. První klik vybírá trasu; druhý ji otevře bez dalšího cyklení při překryvu. Dvojklik na prázdné pole neotevře dřívější výběr. Výběr nyní probíhá pouze na mapě podle bodu 6; Zpět/Escape z editoru vrací hráče do plánovače. Platí dosavadní mapový výběr podle pole a povolení editace. Přejímku sleduje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20233).

## Zbývající tahy orání — zadání 1. listopadu 2026

1. Dohodnutý [R-0391](requirements/done/R-0391.md) zobrazí v panelu vlastní jednotky textový odpočet orání podle skutečného stavu práce, obdobně jako u silnice. Text se aktualizuje při posunu práce, zachová po Continue a zmizí při dokončení či zrušení. Jde o připravené zadání k nálezu UX-20, nikoli implementovaný nebo nově hráčsky ověřený výsledek.

## Vylodění pasažérů — R-0379

1. Implementováno a lokálně přijato 31. října 2026: při vylodění z lodi na vybrané sousední pole rozhoduje počet pasažérů způsobilých vystoupit právě tam, nikoli celkový počet lidí na palubě. Jediný způsobilý pasažér vystoupí přímo bez dialogu; při více způsobilých se otevře výběr. Rozsah a příklady vlastní [R-0379](requirements/done/R-0379.md).
2. Výběr používá checkboxy, při každém otevření všechny zaškrtnuté podle
   [R-0423](requirements/done/R-0423.md), dohodnuto 2026-11-06. Hráč může
   odškrtnout libovolné pasažéry. Nadpis „Vyberte pasažéry k vylodění“ mluví o více pasažérech a tlačítko „Vylodit vybrané“ je neaktivní, dokud není někdo označený. Potvrzení vylodí pouze označené; Zrušit a Escape nevylodí nikoho. Ovládání zůstává dostupné klávesnicí (Tab a mezerník).
3. Přímé vylodění jediného pasažéra nemá dodatečný krok zrušení. Zachovávají se pravidla způsobilosti, pohybu a odmítnutí neplatného převodu; změna se netýká přístavního příjezdu ani jiných operací s nákladem. Historické [R-0022](requirements/done/R-0022.md) a jeho výsledky zůstávají záznamem původního chování.


## Potvrzení nákupu v Evropě — 31. října 2026

1. Implementace [R-0378](requirements/done/R-0378.md) dává hráči při běžném přetažení z trhu do lodního nákladu potvrzení s předvoleným dostupným maximem. Číselný limit a jeho důvod, celková cena a zbývající zlato vysvětlují výsledek před utracením peněz; Zpět a Escape nic nekoupí, nula nejde potvrdit.
2. Viditelná nápověda vysvětluje okamžitý nákup maxima držením Command ⌘ na Macu nebo Ctrl na ostatních systémech při upuštění. Rozhoduje klávesa právě při upuštění. Stavová lišta sdělí skutečné množství a cenu nebo důvod blokace. Prodej a přesuny vlastního nákladu zachovávají dosavadní ovládání; pravidla a odmítnutí zastaralé nabídky vlastní model.
3. Modelové, cílené Docker a nativní macOS scénáře prošly 1. listopadu 2026; snímky EN/CZ a úzkých/širokých oken byly zkontrolovány. Nejde o uživatelskou studii. Konečný smoke celé vybrané série zůstává podle pokynu uživatele odložen; [aktuální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5969). Původní zachycení návrhu bez testů zůstává v [historické evidenci](publishing.md#r-0378-europe-purchase-requirement-2026-10-31).

## Obrysy posuvného Nastavení — 10. listopadu 2026

1. [R-0447](requirements/done/R-0447.md): v herním Nastavení a editoru klávesových zkratek zůstávají celé oddělovací linky horní a dolní lišty viditelné i při posunu obsahu a změně velikosti okna. Oprava ponechává dosavadní ovládání a návrat do Nastavení; stav ověření vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5632).

## Panely Nastavení a Načíst hru — schválený návrh 31. října 2026

1. Schválený, dosud neimplementovaný [R-0377](requirements/done/R-0377.md) vkládá obsahové panely do oblasti moře v menu nebo do současného herního rámu podle skutečného místa otevření. Posouvá se jen obsah; nadpis a Zpět / Zpět do hry zůstávají dostupné. Společné volby mají stejné pořadí a návrat obnoví konkrétní původní obrazovku.
2. Dohodnuté zkratky jsou ⌘O / Ctrl+O pro přehled načítání a ⌘S / Ctrl+S pro ukládání. Rozsah dostupnosti, bezpečnost načtení a výjimky při vnořených operacích vlastní požadavek; stávající chování nadále popisuje [ukládání a navigace](save-load-navigation.md). Jde o dohodu, nikoli nové runtime nebo uživatelské ověření.

## Kontext mapy a návrat po konci hry — 31. října 2026

1. [R-0374](requirements/done/R-0374.md) zachovává popis políčka po kliknutí z horní lišty zpět na mapu. Ztráta fokusu tlačítka nesmí ponechat stavový řádek prázdný, když ukazatel zůstává na platném políčku; neprozkoumané území dál neodhaluje informace o soupeři.
2. Načtení uložené pozice po ukončené hře nevyžaduje potvrzení uložení ukončeného světa. Potvrzení zůstává pro živou partii. Výsledky opravy a skutečné ověření se zaznamenávají ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6086).

## Překladiště a lidé vně města — 31. října 2026

1. [R-0373](requirements/done/R-0373.md) sdružuje lodě a vozy pod názvem **Překladiště** v pravém sloupci kolonie. Pod řádkem dopravních jednotek jsou bedny vybraného nákladu; nadpis ukazuje typ a číslo vybrané jednotky. Bez výběru výzva zmiňuje loď i vůz.
2. Sekce **Lidé vně města** je pod Překladištěm. Výběr dopravce sám nic nepřesouvá; zboží se dál přenáší stávajícím ovládáním slotů. Kapacita, vlastnictví, rušení přesunu i zpětná vazba při odmítnutí zůstávají ve stávající cestě.
3. Jde o uspořádání a popisky nad existujícími seznamy modelu. Testy ani vizuální ověření se pro tuto iteraci na výslovné přání uživatele neprovádějí; skutečná kontrola je ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6169).

## Produkce kolonie ve spodním řádku — 31. října 2026

1. [R-0372](requirements/done/R-0372.md) umístil kladiva, pochodně a sovy do spodního přehledu zboží a odstranil horní souhrn i větu o obecních zdrojích. [R-0400](requirements/done/R-0400.md), vybraný k implementaci 3. listopadu 2026, rozlišuje zásobu města a čistou změnu za kolo i u kladiv; pouze pochodně a sovy ukazují samotný místní příspěvek.
2. Podle [R-0418](requirements/done/R-0418.md) (implementováno a lokálně ověřeno 5. listopadu 2026) je pod názvem zboží jediný řádek hodnot: neutrální zásoba a za ní změna v příštím tahu bez závorek a bez `/kolo` (EN `/turn`), například `79 +19` nebo `12 -3`. Kladná změna má znaménko `+` a zelenou barvu, záporná znaménko `-` a červenou barvu; znaménko nese směr i bez barvy. Nulová změna se skrývá, nulová zásoba zůstává viditelná jako `0`. Pochodně a sovy ukazují jen nenulovou změnu, nikdy uložený stav. Varování před hladem zůstává u změny obilí.
3. Kladiva, pochodně a sovy se nepřetahují do lodě; najetí ve stavové liště vysvětlí nepřepravitelnost. Běžné zboží zachovává přesuny. Údaje se obnovují ze stavu otevřeného města po práci, přepravě i novém kole; zobrazení samo nic nevyrábí.
4. Pravidla výroby a nákladu se nemění. Testy a vizuální kontrolu popisují [pravidla ověřování](functional-tests.md); historické vynechání testů R-0372 není přejímkou R-0400.

## Názvy a nápověda akcí města — 30. října 2026

1. [R-0360](requirements/done/R-0360.md) doplňuje osm akcí horní lišty města. Široké okno ukazuje stručné názvy; při zúžení zůstávají ikony a text návratu. Naložení a vyložení pracují s vybranou lodí a nadále vyžadují původní potvrzení.
2. Najetí ukáže ve spodní stavové liště české nebo anglické vysvětlení účelu, u nedostupného vývozu požadavek postavit celnici. Stejné vysvětlení je přístupné asistivním technologiím. Nevzniká plovoucí bublina; zákaz tooltipů podle R-0345 zůstává v platnosti.
3. Pouhé najetí ani změna velikosti nemění partii. Potvrzení, zrušení a návrat zachovávají původní akce. Ověření rozložení a najetí patří do [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6220); nejde o uživatelskou studii.


## Přehled budov v nápovědě — 30. října 2026

1. [R-0351](requirements/done/R-0351.md) pomáhá vybrat další stavbu: z mapy otevřít nápovědu tlačítkem nebo H, zvolit **Budovy** a porovnat obrázky, přínosy a náklady všech úrovní. Řady vylepšení zůstávají pohromadě; názvy lze hledat bez diakritiky.
2. Cena patří celé cílové úrovni, nejde o rozdíl cen sousedních budov ani o cenu urychlení za zlato. Vedle ceny jsou předpoklady a základní výrobní hodnoty; skutečný výnos závisí na pracovnících, zásobách a bonusech. U velkých stájí se výslovně uvádí, že nyní nezvyšují chov nad účinek běžných stájí.
3. Přehled nemá stavební akci. Zpět do hry i Escape vracejí hráče na mapu bez změny partie. Ilustrace mají přístupné názvy, dlouhý obsah používá stávající posuvník a sdílenou typografii. Automatické ověření popisují [pravidla přejímky](functional-tests.md); nejde o pozorování nezávislého hráče.

## Správa města v samostatných sekcích — 30. října 2026

1. [R-0349](requirements/done/R-0349.md) zachovává hráčovu pracovní smyčku: zkontrolovat obyvatele a zásoby, přiřadit práci, vybrat výstavbu a odbavit dopravce. Šestnáct rodin budov drží stejné pozice při změně úrovně; pasivní budovy nemají pracovní sloty.
2. Kliknutí nebo šipky na mapě vybírají pouze políčko. Podle [R-0362](requirements/done/R-0362.md) detail vybrané sekce ukazuje terén a pracovníka ve stejné velikosti jako jedno políčko mapy. Obsluhované pole nabízí přímo viditelné řádky surovin a skutečné modelové výnosy za tah; aktuální surovina je označená. Podle [R-0416](requirements/done/R-0416.md) je každá surovina uvedena právě jednou s výnosem tohoto pracovníka na tomto poli a volba ponechá pracovníka na místě i tehdy, když jiné pole dává víc; přesun na nejvýhodnější pole zůstává v samostatné nabídce práce. Výběr jiného řádku ihned mění produkci, Enter či mezerník na mapě přesouvá fokus na aktuální řádek. Změněný stav odmítne zastaralou volbu bez částečné změny a obnoví detail. Samostatná nabídka práce s potvrzením/zrušením zůstává v kontextové nabídce. Prázdné pole ukazuje terén a pokyn k přiřazení kolonisty; střed města ukazuje automatické výnosy bez možnosti změnit plodinu.
3. Přetahování, kontextové nabídky, fronta, náklad a zprávy při odmítnutí zůstávají zachované. Okolní lidé a dopravci mají vlastní vodorovný posun; celá pracovní plocha je při malém okně posuvná. Stavová nápověda nahrazuje tooltipy. Čistá bilance zásob už zahrnuje spotřebu.
4. Toto jsou implementované ovládací záměry, nikoli závěr uživatelského výzkumu. Výsledky ověření jsou v [reportech](functional-tests.md#kde-hledat-vysledky).
### Pět přehledů kolonie — 12. listopadu 2026

1. Vybraná varianta mění pořadí pracovní plochy: pod trvale viditelným počtem obyvatel a procenty svobody/krále jsou dvě řady po osmi budovách, jeden řádek zásob a společný řádek přehledů okolí, výstavby, překladiště, lidí venku a školy. Aktuální úroveň a pracovníci zůstávají u každé budovy. Zásoby uvádějí skutečnou čistou bilanci dalšího tahu.
2. Hlavička přehledu otevře jeho detail pod společným řádkem. Výstavba a škola používají stejné modelové operace jako dosavadní dialogy; původní tlačítka a zkratky zůstávají dostupné. Kliknutí na dopravce vybere jeho náklad. Výběr mapového políčka zpřístupní jeho nabídku produkce. Přesun hlavičky nebo tlačítka vlevo/vpravo mění pouze pořadí přehledů v otevřené aplikaci, nikoli save ani pravidla.
3. Škola shrnuje učitele, žáka, odbornost, postup a případné pozastavení; žákovo pracoviště zůstává podle současného pravidla mimo školu. Tato změna nezavádí společné umístění obou jednotek ve škole. Neobsazená škola a prázdné překladiště mají výslovný stav.
4. Od navazující úpravy 12. listopadu 2026 sklad tvoří jediný řádek. Při otevření se pro detail rezervuje výška nejvyššího editoru podle aktuální šířky a stylu; přepnutí mezi okolím, výstavbou, nákladem, lidmi a školou nemá měnit výšku stránky ani přidávat/ubírat posuvník. Výstavba zobrazuje ukazatele práce a nástrojů i bez vybraného projektu: prázdné ukazatele s pomlčkou neznamenají nulové náklady. U aktivního projektu dál ukazují skutečný postup, produkci a odhad modelu.
5. Při menším okně zůstává stránka posuvná; nedostupné stavební a učební akce dál vysvětlují modelové podmínky. Zrušení editoru vrací detail okolí. Jde o implementaci vybraného návrhu; důkazy a omezení ověření vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20880).

### Menší položky budov — 2026-10-30

1. [R-0371](requirements/done/R-0371.md) navazuje na uživatelův výběr **Trochu těsnější**. Při otevření kolonie hráč vidí obrázek, název a pracovní místa vlevo a skutečnou produkci hned vedle obrázku. Menší mezery zachovávají čitelnost názvů i rozlišení volných a obsazených míst; delší překlad se zalamuje.
2. Přiřazení a přesun práce se dál provádí přetažením nebo existující nabídkou pracovníka. Modelové podmínky, zrušení a odmítnutí zastaralé akce se nemění. Automatické a vizuální ověření se eviduje odděleně od tohoto návrhového rozhodnutí.

<a id="presah-kamery-2026-11-04"></a>

## Přesah kamery hlavní mapy — zadání 2026-11-04

1. [R-0412](requirements/done/R-0412.md) umožňuje přisunout krajní políčka včetně High Seas do vnitřní části hlavního pohledu pomocí nehratelného prostoru za hranicemi mapy. Implementace byla lokálně ověřena 2026-11-04; výsledky a omezení vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20117).
2. Uživatel výslovně požaduje zachovat význam kliknutí a tažení na minimapě: světový bod pod kurzorem určuje **střed kamery**. Minimapě se nepřidávají okraje, zobrazuje pouze skutečný svět a jeho dosavadní průzkum. Přesah hlavního pohledu nesmí svět na minimapě zmenšit.
3. Rámeček se ořízne na skutečnou mapu; u hranice jeho viditelný geometrický střed nemusí ležet pod kurzorem. Tažení stále míří středem kamery na zvolený světový bod. Zachovat dosavadní ukončení a ignorovaná gesta podle R-0355.
4. Uživatel 2026-11-04 potvrdil přesah až o polovinu šířky hlavního mapového výřezu vlevo i vpravo a polovinu jeho výšky nahoře i dole, včetně rohů; rozměry nezahrnují lišty ani boční panel a přepočítávají se při resize. Pro přesah zvolil vzhled neobjeveného území, který má působit tajuplně a současně srozumitelně nepřístupně; návrh prázdného papíru se nepoužije. Prostor není hratelný, neposkytuje cíl rozkazů a nelze jej prozkoumat. Nový popisek High Seas ani změna pravidel plavby do tohoto kroku nepatří. Podle následného [R-0413](requirements/done/R-0413.md) se hranice skutečného světa neobkresluje rámečkem; prostor za ní přebírá plochou barvu neobjeveného území bez mřížky a značek průzkumu. Odstranění rámečku uživatel výslovně zadal bez testů; níže odkazovaná přejímka platí pro předchozí verzi. Skutečné ověření vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20117).

## Minimapa světa — 2026-10-30

1. [R-0350](requirements/done/R-0350.md) dává hráči trvalý přehled celého světa nahoře v pravém panelu. Známé oblasti používají terénní barvy, neprůhledné neznámo nic dalšího neprozrazuje a kontrastní rámeček odpovídá hlavnímu pohledu.
2. Kliknutí do mapy ihned přesune pouze kameru. Podle [R-0355](requirements/done/R-0355.md) držení levého tlačítka a tažení průběžně přesouvá pohled za kurzorem, i po vyjetí mimo minimapu. Uvolnění tlačítka posun ukončí; pravé tlačítko ani tažení zahájené v papírovém okraji kameru neovládá. Podle [R-0412](requirements/done/R-0412.md) se na svět omezuje střed kamery; hlavní výřez může přesahovat i při malém světě. Kliknutí do papírového okraje nemění pohled. Nejde o rozkaz jednotce, neodkrývá území ani nevyžaduje potvrzení či zrušení.
3. Podle [R-0417](requirements/done/R-0417.md) (implementováno a lokálně ověřeno 5. listopadu 2026) nahrazuje dřívější nadpis R-0356 minimapa umístěná na začátku pravého panelu s běžným horním okrajem panelu 12 px. Přístupný název zůstává Minimap / Minimapa a kliknutí, tažení a šipky popisuje přístupná nápověda. Najetí ukazatelem zobrazí ve stavové liště „Minimapa. Ve starém Řecku se příliš neujala. Čekalo se na vynález monitoru.“ (EN „Minimap. It never really caught on in ancient Greece. They were waiting for the invention of the monitor.“); odchod vrátí běžnou nápovědu pravého panelu. Podle [R-0419](requirements/done/R-0419.md) zaměření kliknutím ani klávesnicí nepřidává kolem minimapy vnější rámeček; mapa zůstává zaměřená pro šipky a Tab zaměření předá dál. Jemné zaoblení obrysů nemění pravidla průzkumu; [přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6230) zaznamenává stav ověření. Šipky posunou kameru o jedno pole, Tab přejde na další ovládací prvek. Ostatní běžné způsoby posunu mapy i změna velikosti okna aktualizují rámeček.
4. Uživatel při práci s minimapou 30. října 2026 intuitivně očekával tažení; to je konkrétní podnět R-0355, nikoli obecná uživatelská studie. Jde o implementovaný návrh; [automatické ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6392) a vizuální kontrola nejsou uživatelská studie.


## Zarovnání evropského přístavu — 2026-10-29

[R-0348](requirements/done/R-0348.md) navazuje přistěhovalectví, příchozí lodě,
přístav a náklad na společný levý okraj lišt. Trh rovnoměrně rozmístí ikony
od levého k pravému okraji při zachování vystředěných cen. Vstup do Evropy,
výběr lodi, obchod, samostatné posouvání seznamů a návrat do hry se nemění.
Ověření zahrnuje široké i úzké okno a oba jazyky; automatické kontroly rozložení
nejsou pozorováním nezávislého hráče.

## Ceny evropského zboží — 2026-10-29

1. Hráč při prohlížení evropského trhu přiřadí dvojici prodej/nákup k ikoně přímo nad ní podle [společného středu](graphics.md#evropsky-pristav-namorni-skicar-28-rijna-2026). Jde o uživatelem vybranou prezentaci [R-0346](requirements/done/R-0346.md), bez nové akce nebo potvrzení; pravidla nákupu, prodeje a bojkotu se nemění.
2. Obsah zboží přebírá také [šířku a boční odsazení herních lišt](#sirka-obsahu-hernich-list-r-0342), aby při rozšiřování okna udržel stejné okraje.
3. Rozhodnutí není výsledkem hráčské studie. Skutečné ověření obou jazyků, velikostí okna a obchodních cest patří do [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6404).

## Žádné vyskakovací bubliny — 2026-10-29

1. Dohoda [R-0345](requirements/done/R-0345.md): nikde ve hře ani v úvodním menu nezobrazovat plovoucí nápovědu po najetí nebo zastavení myši. Toto pravidlo nahrazuje starší požadavky na tooltipy uvedené níže i v historických analýzách.
2. Popisky a přístupné názvy zůstávají. Dosavadní kontext ve spodní stavové liště, vysvětlení přímo v nabídce rozkazů a samostatná herní nápověda zůstávají běžnými cestami k informacím; klávesové ovládání ani herní pravidla se nemění.


## Viditelný návrat do hry — 2026-10-29

1. [R-0344](requirements/done/R-0344.md): pravé návratové tlačítko v horní liště kolonie, Evropy, cílů, přehledů, zpráv tahu, Kongresu, nápovědy a herního Nastavení má šipku a společný text „Back to game“ / „Zpět do hry“. Popisek zůstává viditelný i v kompaktní liště; ostatní akce dál používají dosavadní pravidla přizpůsobení šířce.
2. Kliknutí vrací do stejné partie. Nastavení otevřené z menu zachovává „Back“ / „Zpět“ a návrat do menu. Vnořené dialogy ani odchod z partie tento popisek nepřebírají.
3. Dohodnuté chování prošlo lokálními UI kontrolami v angličtině a češtině, včetně menšího okna; výsledky a jejich omezení vede [evidence R-0344](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6427).

## Šířka obsahu herních lišt — R-0342

1. Dohoda z 29. října 2026: horní a dolní lišta mají společnou vycentrovanou vnitřní oblast širokou nejvýše **1 440 logických pixelů**. Pozadí a kreslené vodorovné hrany lišt pokračují přes celé okno; mapa si ponechává celou dostupnou šířku.
2. Na menších oknech se obsah přizpůsobí dostupné šířce s nejméně 16 logickými pixely na každé straně. Od vnitřní šířky okna 1 472 se obsah již neroztahuje. Text ani tlačítka se nezvětšují a stávající přechod na ikony zůstává zachovaný.
3. Hráč může okno kdykoli znovu zmenšit. Stejné pravidlo platí na mapě, v kolonii, Evropě, obchodních obrazovkách, přehledech, Kongresu, nápovědě a herním nastavení. Úvodní nabídka a samostatné dialogy nejsou součástí této úpravy.
4. [R-0342](requirements/done/R-0342.md) vlastní implementaci této dohody; [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6472) odděluje návrhové rozhodnutí od skutečně provedených kontrol.

## Společné posouvání — R-0338

1. Posuvník se v evropských seznamech lodí a lidí objeví až při přetečení; prázdná i krátká skupina ponechává nadpis a aktivní oblast pro příslušné přetažení. Dlouhé skupiny se stále posouvají nezávisle a změna velikosti okna nesmí skrýt jejich konec.
2. Hráč pozná posuvník podle stejné kreslené dráhy a pískového jezdce v nápovědě, Evropě, ostatních obrazovkách i dialozích. Kolečko, klávesnice a tažení zůstávají nativní. Zobrazení lišty nesmí posunout lidi mimo molo, změnit výběr nebo zasáhnout do nákladu.
3. [R-0338](requirements/done/R-0338.md) vlastní tuto přijatou úpravu, [grafika](graphics.md#spolecne-kreslene-posuvniky-29-rijna-2026) je autoritativní pro vzhled. Jde o požadavek uživatele a následnou implementační kontrolu, nikoli novou hráčskou studii.

## Evropský přístav — R-0335 a R-0336

1. Přijatý směr z 28. října 2026: [Námořní skicář](graphics.md#evropsky-pristav-namorni-skicar-28-rijna-2026). Hráč vybere loď v levé části mola a v jeho stěně prohlíží či plní její náklad; lidé čekají vpravo, trh s prodejní/nákupní cenou je vždy pod kresbou.
2. Každá skupina má nadpis, aktuální počet a vlastní vodorovné posouvání. Průhledný ruční rámeček rozlišuje vybranou loď; identifikátor zůstává v popisku, přístupném názvu a detailu. Pod lodí není samostatné číslo. Posouvání nemění výběr ani náklad; prázdná skupina zůstává dosažitelným cílem příslušného přetažení.
3. Předpoklady a odmítnutí určují dosavadní pravidla. Výběr sám nic nekupuje; množství, potvrzení, zrušení, daně, bojkot a uzavření Evropy používají existující cesty. Menší okno posouvá stránku, nikoli zmenšené jednotky. Klávesnice nadále ovládá výběr, nabídky i návrat.
4. Náklad vybrané lodi tvoří šest plochých okrových beden přímo na kameni: obsah a množství, prázdná dostupná místa a kříž pro nedostupná. Bez lodi nadpis vyzývá k výběru. Přetahování používá původní pravidla a cíle.
5. Příkazy plující lodi se otevírají pravým tlačítkem nebo klávesou nabídky / Shift+F10; tooltip tuto cestu vysvětluje. Otevření vybere správnou loď. Escape zavře nabídku beze změny, potvrzení či zrušení operace zůstává v původním dialogu. Velká tlačítka pod plavbami se nezobrazují.
6. [R-0335](requirements/done/R-0335.md) vlastní původní implementaci, [R-0336](requirements/done/R-0336.md) její následné vizuální upřesnění a nabídku příkazů. Zde je zaznamenaná přijatá specifikace; nejde o novou studii ani pozorování skutečného hráče.

7. [R-0343](requirements/done/R-0343.md) přebírá uživatelem vybranou teplou paletu 7. Přistěhovalecký údaj je přímo na nebi bez světlého pásu; aktuální pochodně, práh a případná čekající volba zůstávají čitelné v obou jazycích. Jde o vizuální úpravu existující cesty, bez nové akce či potvrzování. Skutečné kontroly jsou oddělené v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6439).

## Kongres v hlavním okně — 28. října 2026

1. [R-0332](requirements/done/R-0332.md) přesouvá zvolené Karty do celé herní plochy
   uvnitř stávajícího okna, stejně jako nápovědu. Otevření nemění velikost okna
   ani systémový režim celé obrazovky a nevytváří další okno.
2. Horní Zpět do hry a Escape obnoví mapu bez potvrzení označené karty. Nové
   otevření zobrazí aktuální přehled od začátku. Pevný stavový řádek zachovává
   pokladnu a datum; dlouhý obsah se posouvá mezi ním a horní lištou.
3. Níže popsané karty, potvrzení a odmítnutí zůstávají. Skutečnou přejímku
   zaznamenává [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6601),
   nikoli návrhový náhled nebo hráčská studie.
4. Od 29. října 2026 doplňuje [R-0339](requirements/done/R-0339.md) na mapě
   klávesu **K**. Český i anglický kontextový popis tlačítka uvádí „(K)“
   stejně jako Evropa „(E)“. Klávesa otevře tentýž Kongres během připraveného
   tahu člověka; návrat nepotvrdí výběr ani nezmění herní stav.
   [Přejímka zkratky](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6509)
   je oddělená od původního ověření vzhledu.

## Karty Kongresu — 28. října 2026

1. [R-0331](requirements/done/R-0331.md) používá vybraný návrh **Karty**. Hráč otevře
   Kongres z mapy a porovná přínosy nabízených zakladatelů. Označení karty
   pouze zobrazí detail; samostatné tlačítko vedle detailu potvrzuje cíl sov.
2. Karty se podle šířky zalamují. Detail a potvrzení lze posunout do záběru;
   tlačítko návratu zůstává v horní liště. Escape zavírá bez potvrzení výběru.
   Odmítnutí zastaralé nabídky nadále vysvětlí potřebu znovu otevřít Kongres.
3. Národní podpora, sovy a členové jsou nahoře. Královské síly mají součty
   a rozbalitelné podrobnosti; Jonesova odměna a intervence zachovávají
   dosavadní zprávy. Před první kolonií a po získání všech zakladatelů
   zůstává příslušné vysvětlení místo nabídky.
4. Jde o zvolený návrh a jeho implementaci, nikoli výsledek hráčské studie.
   [Přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6752) zaznamenává
   skutečné testy a vizuální kontrolu odděleně.

## Jednoduchý spodní řádek — 27. října 2026

1. [R-0327](requirements/done/R-0327.md) zachovává vlevo existující popis objektu
   pod myší nebo nápovědu zaměřeného ovládání. Dlouhý text se zalamuje;
   údaje o pokladně a datu zůstávají vpravo čitelné a nepřekrývají jej.
2. Kreslené mince nahrazují slovní předponu zlata. Částka používá nezalomitelné
   mezery mezi tisíci; přístupný název stále obsahuje lokalizované Zlato/Gold.
   Stávající nápověda po najetí na peníze a datum zůstává zachovaná.
3. Datum začíná `AD`, následuje rok a případné lokalizované roční období.
   Změny zlata, tahu a jazyka i Pokračovat používají skutečný modelový stav.
   Jde o informační panel bez nových akcí. Vzhled určuje
   [grafické pravidlo](graphics.md#spodni-radek-cista-linka-27-rijna-2026).
4. Přejímku uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6963);
   nejde o pozorování hráčů při uživatelském testování.


## Nápověda v hlavním okně — 2026-10-27

1. [R-0324](requirements/done/R-0324.md) sjednocuje Help s Cíli: tlačítko na mapě i H
   otevřou celou herní plochu uvnitř stávajícího okna. Jeho velikost ani systémový
   režim celé obrazovky se nemění; nevzniká další okno.
2. Po otevření je hledání prázdné a fokus má seznam témat. Seznam i článek využívají
   dostupnou výšku, článek se rozšiřuje s oknem. Dlouhý obsah má vlastní posouvání.
   České i anglické texty, stav bez výsledků a obrázkové tabulky zůstávají dostupné.
3. Horní OK a Escape vracejí hráče na mapu bez změny partie. Sdílený stavový panel
   zůstává viditelný. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7001)
   odděluje automatické a vizuální kontroly od případného pozorování hráčů.
4. Následná [Přímá úprava R-0325](requirements/done/R-0325.md) umisťuje název do horní lišty a hledání pouze nad rejstřík. Článek začíná vedle hledání; při nenalezeném výrazu lze hledání upravit či vymazat. Kreslené ovládání zachovává textový fokus, kolečko a tažení posuvníku. Jde o rozložení zvolené uživatelem, nikoli výsledek hráčské studie.

## Atlas přehledů ve Statistikách — 2026-10-27

1. Hráč z mapy otevře Statistiky, vybere jeden z dvanácti přehledů v levém
   rejstříku a čte jeho obsah vpravo. [R-0323](requirements/done/R-0323.md) navazuje
   na uživatelem vybraný Atlas. Existující akce reportů mají stejné důsledky
   a potvrzení; prohlížení a návrat nemění tah ani zlato.
2. Výběr zůstává viditelný i po opakovaném kliknutí. Rejstřík se posouvá
   samostatně a při ovládání klávesnicí odhalí fokusovanou položku. Escape
   i horní Zpět vedou na mapu; spodní stav zůstává dosažitelný.
3. Souhrn grafu výslovně označuje poslední historický záznam; není příslibem
   stejné hodnoty v aktuální pokladně. Prázdná historie má vysvětlení a jeden
   záznam se ukáže jako bod. Další otevření přehled obnoví ze skutečné hry.
4. [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7074) rozlišuje
   automatické kontroly a vizuální přejímku. Snazší orientace je návrhový záměr,
   nikoli nové pozorování hráčů.


## Obrys modálních oken — 27. října 2026

1. [R-0322](requirements/done/R-0322.md) mění pouze vnější vizuální hranici modalu
   podle [zvolené varianty](graphics.md#rucne-kreslena-modalni-okna-27-rijna-2026).
   Hráč otevírá stejné dialogy ze stejných míst, čte stávající obsah a potvrzuje
   či ruší původními tlačítky a klávesami. Výsledek akce i důvody odmítnutí
   zůstávají u dosavadního vlastníka.
2. Obsah uvnitř obrysu zakrývá podklad; průhledné okolí není novou cestou
   k ovládání zablokovaného rodičovského okna. Stejně fungují vnořená
   potvrzení, Escape i návrat po zavření. Návrh vzhledu není pozorováním
   hráčů; skutečná přejímka je v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7138).

## Režim vývojáře — 2026-10-27

1. [R-0311](requirements/done/R-0311.md) přidává v Nastavení sekci Vývojář s volbou
   „Režim vývojáře (F3)“ a stručným vysvětlením. Přepínač je dostupný z hlavního
   menu i rozehrané hry. Nový profil začíná s vypnutou volbou; poslední stav se
   ukládá do nastavení aplikace, nikoli do partie.
2. Podle navazujícího [R-0312](requirements/done/R-0312.md) F3 mění stejnou volbu
   na každé obrazovce hry, včetně úvodního menu a herních dialogů. Přepne se
   při uvolnění klávesy, takže držení režim opakovaně nepřepíná. Funguje také
   při psaní do textového pole, aniž změní jeho obsah nebo zavře dialog.
   Kombinace s modifikátory a systémová okna pro výběr souborů si ponechávají
   vlastní ovládání. Na Macu může být nutná Fn+F3.
3. Stav režimu ukazuje zaškrtávátko v Nastavení. Stavový řádek neobsahuje
   značku DEV ani dočasnou zprávu o zapnutí/vypnutí. Běžný popis pole zůstává;
   zapnutý režim přidá `x=12, y=8 · …` i bez pohybu myši. Souřadnice odpovídají
   mapě: levý horní roh `[1, 1]`, x doprava a y dolů. Opuštění mapy odstraní
   souřadnice; neprozkoumané pole neprozradí terén ani skryté objekty.
4. Změna nepotřebuje potvrzení ani restart a neruší připravený rozkaz jednotky.
   [Přejímka R-0312](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18853)
   prošla dne 27. října 2026. Automatické testy a kontrola snímků nejsou novým pozorováním hráčů.

## Klidná hladina jezera — K3, 27. října 2026

1. Hráč při otevření nebo obnovení mapy rozpozná souvislé jezero; jeho dekorace
   nevytváří další malá jezírka. Vybraná [animace K3](graphics.md#jezero-se-tremi-kruhy-k3-27-rijna-2026)
   přidává pouze tři jemně se rozbíhající kruhy. Není potřeba nová akce,
   potvrzení ani cesta ke zrušení; ovládání mapy a rychlosti animace zůstává stejné.
2. Břeh a ryby mají přednost před pohybem hladiny. Voda nesmí vyzrazovat skrytou
   mapu ani měnit dostupnost plavby a rybolovu. Kruhy přirozeně doznějí před
   další volbou dekorace a nevydávají zvuk.
3. Volba K3 je rozhodnutí uživatele. Automatické kontroly a stav přijetí jsou
   v [evidenci R-0314](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19191);
   nejde o nové pozorování hráčů ani změnu pravidel.

## Čitelné hranice krajiny — R-0294

1. Hráč při otevření nové i rozehrané mapy uvidí souvislé barevné oblasti s mírně nepravidelným okrajem podle [grafického pravidla](graphics.md#nepravidelne-hranice-terenu-26-rijna-2026). Střed políčka, název pod kurzorem a stávající výběr zachovávají přesnou informaci o terénu; klikání a pohyb stále patří čtvercové herní mřížce.
2. Změna je automatická a nepřidává nastavení, potvrzení ani akci ke zrušení. Posun, průzkum, návrat do menu a Continue zachovávají současnou obsluhu. Nově objevená souš může doplnit společnou hranici; skrytý typ nesmí ovlivnit známé barevné plochy.
3. Přirozenější vzhled je výtvarný záměr. [Automatická a vizuální evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7880) se nepovažuje za pozorování skutečných hráčů.

## Vlna s dopadem a rozplynutím — 26. října 2026

1. [R-0293](requirements/done/R-0293.md) přebírá schválené „Široké rozlití“: převis padá dopředu, dopadne a rozpustí se do hladiny. Statická ukázka vždy obsahuje čitelný převis; název terénu, bonusy a směrová značka dalekého moře zůstávají dostupné.
2. Pohyb je automatický a používá běžné otevření mapy, posun a Continue. Nepřidává ovládání, potvrzení ani zvuk. Výběr návrhu uživatelem je podkladem vzhledu; technické ověření a dosud neprovedené pozorování při hraní rozlišuje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7898). Nahrazuje pohyb předchozí varianty 04 popsané níže.


## Rozpoznatelné vlny — 2026-10-26

1. Podle [R-0289](requirements/done/R-0289.md) hráč pozná moře podle tenké nízké
   přelévající se vlny; vhodná políčka dalekého moře mají značku vždy, také
   ve statickém náhledu. Název terénu a významové bonusy zůstávají dostupné.
   Změna je automatická, nevyžaduje nastavení ani potvrzení a nepřidává akci
   k rušení. Posun mapy, návrat a Continue používají dosavadní ovládání.
2. Lepší rozlišení vody od kopců je výtvarný záměr podle uživatelovy volby 04.
   [Automatické a vizuální ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7918)
   je oddělené od dosud neprovedeného pozorování hráčů.

Nastavení podle [R-0248](requirements/done/R-0248.md) zachovává okamžité účinky
voleb a návrat tlačítkem Zpět. Dřevěné rámečky rozlišují nezávislý výběr
fajfkou a jedinou volbu tečkou; pravítko ukazuje hodnotu polohou jezdce.
Klávesnice, fokus a čitelnost se ověřují na skutečné obrazovce, nikoli jen
na návrhu; výsledky jsou v [automatických reportech](functional-tests.md#kde-hledat-vysledky).

Akropia má zachovat strategickou hloubku a současně hráči pomáhat pochopit jeho možnosti, ovládání a důsledky rozhodnutí. Při nové funkci proto řešíme také to, kde ji hráč najde, jak ji použije a jak pozná výsledek.

Tato stránka je společným místem pro pravidla UX, popis současného ovládání a zjištění z jeho ověřování. Navazuje na [grafické zadání](graphics.md#soucasne-zadani-vzhledu) a [pravidla zvukové odezvy](audio.md). Platná pracovní dohoda z **11. října 2026**. Technická pozorování níže vycházejí z kódu na větvi `develop`, revize `77f75eb03c74f07ad0253595d14fb0b31ac6e78a`; nejsou výsledkem pozorování hráčů.

Výtvarné provedení společných prvků od **18. října 2026** určuje
[minimalistický grafický manuál](graphics.md#minimalisticky-graficky-manual),
včetně stavů ovládání a tloušťky čar při výsledné velikosti UI.

Pro běžná tlačítka uživatel vybral [dřevěnou tabulku bez bočních zářezů](graphics.md#drevena-tlacitka-bez-bocnich-zarezu).
[R-0246](requirements/done/R-0246.md) zachovává existující umístění akcí,
potvrzení a zrušení i vlastní vzhled individuálně upravených tlačítek.
Nejde o uživatelskou studii ani přepracování modalit; skutečné ověření
myši, klávesnice a výsledků vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10942).

## Společná pravidla pro další změny

| Pravidlo | Jak se projeví ve hře |
| --- | --- |
| Hráč pozná aktuální stav. | Je zřejmé, která jednotka či kolonie je vybraná, kdo je na tahu, kolik zbývá pohybu a zda se právě zadává nebo provádí příkaz. Výběr a provedení akce jsou rozlišitelné. |
| Důsledky jsou srozumitelné před akcí. | U nákupu ukázat cenu a podmínky, u změny práce dostupnou informaci o očekávané produkci. U nejistých výsledků vyjádřit nejistotu; neprozrazovat skryté herní informace. |
| Nedostupná akce má dohledatelný důvod. | V relevantním kontextu vysvětlit například chybějící nástroje, peníze či pohyb. Pouhé zmizení nebo zešednutí ovládacího prvku nemusí hráči vysvětlit, co má změnit. |
| Stejné činnosti mají stejné ovládání. | Sjednotit význam kliknutí, přetažení, kontextového menu, potvrzení a zrušení. Zachovávat názvy, ikony a umístění běžných akcí napříč obrazovkami. |
| Klíčové možnosti lze objevit. | Důležitá činnost má mít viditelnou cestu nebo nápovědu v místě použití. Klávesové zkratky a gesta pomáhají zkušeným hráčům, ale jejich znalost nemá být jedinou cestou k základním akcím. |
| Rozpracovanou akci lze opustit. | Před provedením příkazu nabídnout jasné zrušení bez vedlejších změn. U závažných nevratných akcí vysvětlit důsledky a použít přiměřené potvrzení; běžné opakované kroky nemají vyžadovat zbytečné dialogy. Vrácení již provedené herní akce zavádět jen v souladu s pravidly hry. |
| Odezva odpovídá výsledku a důležitosti. | Potvrdit skutečně dokončenou akci, chybu vysvětlit včetně dalšího možného kroku. Hrozící hladomor odlišit od běžného příjezdu lodi. Přerušující dialog používat tam, kde je pozornost nebo rozhodnutí hráče potřebné. |
| Informace je čitelná a dostupná více způsoby. | Důležitý význam nesmí záviset pouze na zvuku nebo barvě. Držet kontrast, čitelné texty a viditelné klávesové zaměření. U měněné obrazovky prověřit relevantní velikosti okna, ovládání klávesnicí a délky lokalizovaných textů. |
| Nápověda zůstává dostupná. | Úvodní výuka může naučit základ; zapomenutý postup má jít později dohledat bez opakování celé výuky. Texty používají názvy známé hráči, nikoli interní názvy tříd a událostí. |

Pravidla vycházejí také z [principů použitelnosti NN/g](https://www.nngroup.com/articles/ten-usability-heuristics/) a herních [doporučení k vizuální a zvukové odezvě](https://learn.microsoft.com/en-us/xbox/accessibility/xbox-accessibility-guidelines/103). Konkrétní způsob jejich použití se řídí kontextem Akropia a zjištěními z hraní.

### Kdy akci skrýt a kdy vysvětlit její nedostupnost

Akci, která se k vybranému objektu vůbec nevztahuje, lze skrýt. Pokud ji hráč v daném kontextu může očekávat a chybí pouze splnitelná podmínka, upřednostnit dohledatelnou akci s důvodem nedostupnosti. Vysvětlení musí být dostupné také u neaktivního ovládacího prvku; samotná existence tooltipu v kódu to nezaručuje.

Toto je pravidlo pro návrh dalších změn, nikoli tvrzení, že tak nyní fungují všechny panely. Při úpravách zohlednit také stabilitu polohy tlačítek a množství zobrazených možností.

## Krátké zadání UX pro novou funkci

Před jednotlivými změnami vyjasnit potřebnou strukturu [vybrané oblasti](requirements/areas.md):
A01 vlastní menu a navigaci aplikace, A02 nastavení partie a A03 obrazovky volné
hry se společným jazykem UI. Struktura a ovládání se připravují už před prvním
řezem; pozdější hlavní ladění grafiky a UX neznamená odklad těchto základů.
Současná cesta obrazovkami je podklad k posouzení, nikoli automaticky finální návrh.

Před implementací funkce ovlivňující hráče doplnit do jejího zadání následující body. U malé změny stačí několik vět; podrobný návrh každé obrazovky ani samostatná studie nejsou automaticky potřeba.

| Otázka | Co má zadání obsahovat |
| --- | --- |
| Co chce hráč udělat | Cíl vyjádřený herním jazykem, například získat novou jednotku nebo zvýšit výrobu potravin. |
| Kde možnost najde | Obrazovka, vybraný objekt, viditelná akce a případná kontextová nápověda. |
| Co potřebuje vědět předem | Cena, podmínky, dostupné kapacity a očekávané důsledky. |
| Jak akci provede a zruší | Základní cesta ovládání, případná zkratka, potvrzení a chování při zrušení. |
| Jak pozná výsledek | Změna stavu, text, ikona nebo animace; zvuk pouze tam, kde pomáhá. |
| Co se stane při nesplněných podmínkách | Konkrétní vysvětlení a možný další krok; zachování rozpracovaných údajů, kde to dává smysl. |
| Jak navazuje na další práci | Co zůstane vybrané, kam se hráč vrátí a jak snadno činnost zopakuje. |
| Jak funkci ověříme | Pozorovatelný scénář, očekávaný výsledek a potřebný druh kontroly. |

Například nová jednotka potřebuje srozumitelný popis účelu, místo pořízení, cenu a podmínky před nákupem, vysvětlení nedostupnosti a jasný výsledek po získání. Vlastní dialog, nová ikona ani vlastní zvuk nejsou automatickou podmínkou: vhodné existující prvky lze použít znovu.

## Současné ovládání a místa pro další práci

### Pojmenování a přejmenování kolonie — Z02

Uživatel **12. října 2026** zvolil modální dialog po kliknutí na jméno,
nikoli inline editor. Založení používá stejnou podobu s jiným potvrzovacím
tlačítkem. Chybné jméno má červené pole i vysvětlující text; samotná barva
nestačí. Zrušit/Escape nic nezmění, Enter potvrzuje platný návrh. Jméno je
dostupné také klávesnicí a po přejmenování se do něj vrací fokus.
Podrobná pravidla patří do [Z02](implementation-plan.md#z02-zalozeni-pojmenovane-kolonie).
Jde o přijatý návrh; automatické testy nejsou uživatelskou studií.

Následující přehled zachycuje vybrané vazby ve zdrojovém kódu. Nejde o úplný audit ovládání ani hodnocení skutečné úspěšnosti hráčů.

| Oblast | Současný stav doložený kódem | Co potřebujeme ověřit při používání |
| --- | --- | --- |
| Výběr a pohyb na mapě | [GamePanelMouseListener](../akropia-game/src/main/java/org/akropia/gui/screen/game/gamepanel/GamePanelMouseListener.java) při primárním stisku na poli s pohyblivou vlastní jednotkou z běžného režimu zkouší přejít do režimu pohybu; zpracovává také uvolnění myši, posouvání mapy a modifikátory Ctrl/Alt. | Zda hráč pozná rozdíl mezi výběrem, zadáním příkazu a posouváním mapy a dokáže rozpracovaný příkaz zrušit. |
| Dostupnost akcí | [ButtonsGamePanelController](../akropia-game/src/main/java/org/akropia/gui/screen/game/components/ButtonsGamePanelController.java) podle stavu přidává či odebírá akce pro založení kolonie a orbu. [ButtonsGamePanel](../akropia-game/src/main/java/org/akropia/gui/screen/game/components/ButtonsGamePanel.java) je umísťuje do panelu. | Zda hráč pochopí důvod chybějící akce a zda změny polohy tlačítek nekomplikují naučené ovládání. |
| Popisky ikon | [ButtonImage](../akropia-game/src/main/java/org/akropia/gui/buttonpanel/ButtonImage.java) při najetí myši posílá lokalizovaný popis do stavového řádku a při opuštění jej odstraňuje. | Zda si hráč popisku všimne, rozpozná ikonu a dostane obdobnou pomoc při ovládání klávesnicí. |
| Práce a vybavení v kolonii | [PanelOutsideColonyUnit](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelOutsideColonyUnit.java) používá přetažení a kontextové menu vybavení. [PanelColonyFields](../akropia-game/src/main/java/org/akropia/gui/screen/colony/PanelColonyFields.java) nabízí změnu produkce přes kontextové menu obsazeného pole. | Zda hráč najde tyto možnosti bez náhodného zkoušení, pozná platný cíl přesunu a potřebné suroviny. |
| Přehled tahu | [ShowTurnEvensOnTurnStartedEvent](../akropia-game/src/main/java/org/akropia/gui/screen/turnreport/ShowTurnEvensOnTurnStartedEvent.java) otevírá report pro čerstvý tah člověka s neprázdným seznamem. [TurnEventPanel](../akropia-game/src/main/java/org/akropia/gui/screen/turnreport/TurnEventPanel.java) zobrazuje zprávu jako text s odrážkou. | Zda hráč pozná naléhavost zprávy, najde dotčenou kolonii a ví, co může udělat dál. |
| Výuka a následná nápověda | [Default_0_mission](https://github.com/jajir/microcol/blob/88be89b442720c20beeab18b5f8dc5686ea8dd84/akropia-game/src/main/java/org/akropia/model/campaign/Default_0_mission.java) obsahuje kontextové instrukce k počátečním úkolům. Tlačítko na mapě a klávesa H otevírají [ColonizopediaDialog](../akropia-game/src/main/java/org/akropia/gui/screen/colonizopedia/ScreenColonizopedia.java) s tématy pravidel, hledáním a zprávou o prázdném výsledku ([R-0206](requirements/done/R-0206.md)); cílené automatizované ověření prošlo, společná regrese dávky ještě následuje. | Zda hráč zvládne první kolonii a později dokáže znovu dohledat zapomenutý postup. Existence třídy dialogu neprokazuje dostupnou a úplnou nápovědu. |

Při vstupu do hry mají zaměřené pole a skutečný výběr jednotky odpovídat:
[R-0310](requirements/done/R-0310.md) vybírá vlastní jednotku nezávisle na úvodním
tahu AI, aby hráč mohl po převzetí tahu rovnou použít `M` nebo tažení myší.
Výběr sám neprovádí pohyb ani neobchází omezení tahu. Stav ověření je vedený
ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L7478).

### Přehled práce — R-0198

1. Cíl hráče: zjistit, kolik kolonistů jednotlivých typů má národ a kde každý
   stojí, bez hledání na mapě. Přehled je v **Statistiky → Práce**; vybraný typ
   vypíše své osoby s číslem a místem.
2. Tlačítko **Zobrazit** otevře kolonii, dlaždici mapy nebo evropský přístav.
   Pokud místo nemá dostupný cíl (plavba, domorodé sídlo, ostatní místa),
   tlačítko je vypnuté a text místa to vysvětlí. Zavření přehledu klávesou
   Escape nic nezmění a nespotřebuje tah.
3. Osoba, která mezitím zanikla, byla zajata nebo už není v národě, nic
   neotevře; přehled se obnoví a zobrazí se srozumitelné hlášení.
4. Stav je zatím ověřen jen modelovými testy; cílený UI scénář TC166 je napsán,
   ale dosud nebyl spuštěn.

### Náboženský přehled — R-0199

1. Cíl hráče: zjistit, kolik pochodní dává každá kolonie v příštím tahu, kolik
   jich národ už nasbíral a kolik chybí do dalšího přistěhovalce. Přehled je
   v **Statistiky → Náboženství**.
2. Aktuální výstup, nasbíraný postup a stav získaného přistěhovalce mají vlastní
   nadpisy. Kolonisté v kapli nebo kostele se projeví okamžitě, bez posunu tahu;
   nasbírané pochodně se tím nemění.
3. Přistěhovalec, který dorazí na začátku příštího tahu, čeká na výběr v Evropě,
   nebo se u národa, který vyhlásil nezávislost, nepřipíše. Pochodně v posledním
   případě zůstávají uložené a přehled to říká textem. Otevření, zavření ani
   opětovné otevření přehledu nic nestojí.
4. Záložka přibyla do postranní lišty statistik, která má nyní deset položek.
   Výška lišty, klávesová navigace a čitelnost na snímcích zatím nejsou ověřeny.
   Stav ověření a známé mezery vede [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10460).

### Přehled kolonií — R-0200

1. Cíl hráče: zjistit, kolik kolonistů má každá kolonie, co zůstane v zásobě,
   co se vyrobí a spotřebuje a co se při dalším tahu změní, bez otevírání každé
   kolonie. Přehled je v **Statistiky → Kolonie**.
2. U každé kolonie je název s počtem kolonistů, věta o růstu nebo hladu, tabulka
   zboží (zásoba, výroba, spotřeba, utraceno nebo prodáno, změna a příští stav)
   a věta o projektu. Význam nesou slova a čísla; barva nestačí. Tabulka začíná
   zásobou, změnou a příštím stavem; nadpisy se nelámou uvnitř slov a širší
   tabulka se posouvá vodorovně, zatímco věty se zalamují ve viditelné šířce.
   Tlačítko **Otevřít kolonii** stojí vedle názvu kolonie a otevře ji, pokud je
   ještě vlastní a platná. Jinak
   přehled obnoví a vysvětlí, že kolonie už není vaše.
3. Projekt, který při dalším tahu nemá dost kladiv nebo nástrojů, ukazuje stejný
   chybějící počet nástrojů jako hlášení tahu; přehled žádné nové upozornění
   nevytváří. Při nedostatku jídla přijde náhodný kolonista o život dřív, než se
   přepočte výroba a projekt. Přehled proto u takové kolonie ukazuje zásobu
   a upozornění, ale místo výroby, spotřeby, změny a příštího stavu jen `?`. Otevření, zavření ani Pokračovat nic nestojí a nic nespotřebuje.
4. Stav: model a scénář TC_168 jsou napsány, ještě nebyly spuštěny. Záznam
   ověření vede [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L10345).

### Evropské vztahy — R-0026

1. Rozpracované [R-0026](requirements/done/R-0026.md) přidává přehled **Statistiky →
   Evropské vztahy**. Zobrazuje všechny dvojice kolonizačních hráčů a mír/válku,
   bez skrytých vojenských či hospodářských údajů. Upravený název doplňuje národ,
   aby dvě stejná zobrazovaná jména nezaměnila soupeře.
2. Během vlastního tahu lze u mírového soupeře otevřít potvrzení vyhlášení války.
   Text pojmenuje oba hráče a důsledek pro útoky a zabrání kolonií. Zrušit/Escape
   nic nemění; válka vznikne až po výslovném potvrzení. Po změně hry, vztahu nebo
   zobrazeného jména se stará volba odmítne a přehled obnoví.
3. Výsledek a odmítnutí jsou textové a nezávislé na zvuku. Samostatné vyjednání
   míru ještě nemá hráčskou cestu. Implementace a automatické scénáře jsou
   rozpracované; výsledky dílčích kontrol obsahují [reporty](functional-tests.md#kde-hledat-vysledky).
   Tento popis není výsledkem uživatelské studie.

## První scénář k ověření

Souvislý průchod navazuje na [cíl běžné nové hry](implementation-plan.md#cil-bezne-nove-hry):
hráč začne z hlavního menu bez nutnosti dokončené kampaně. Níže uvedený úkol
je zadání pro ověření použitelnosti, nikoli povinná mise odemykající volnou hru.

Výchozím návrhem je **založení první fungující kolonie**. Pokrývá souvislou činnost od mapy po ekonomický výsledek:

1. Vybrat jednotku a zjistit, co s ní lze provést.
2. Přesunout ji na vhodné místo a založit kolonii.
3. Přidělit pracovníka k práci a zjistit, co bude vyrábět.
4. Ukončit tah a rozpoznat, co se změnilo.
5. Vysvětlit vzniklou produkci a najít případný problém nebo další potřebný krok.

Zadání pro hráče popisuje cíl, například „Založ kolonii a zajisti v ní výrobu potravin“. Konkrétní kliknutí jsou součástí interního funkčního scénáře, nikoli návodem při ověřování, zda hráč sám najde potřebné ovládání. Výchozí uložená hra, pravidla a podmínky musí tento úkol skutečně umožňovat.

Sledujeme dokončení úkolu bez zásahu pozorovatele, místa zaváhání, mylná očekávání, potřebu nápovědy a schopnost hráče poznat výsledek. Počet kliknutí či rychlost slouží jako doplňující údaje; promyšlené strategické rozhodování samo o sobě není problém UX.

Scénář je **navržený, dosud zde není zaznamenáno ověření s hráči**. Další vhodné cesty jsou naložení a vyložení lodě, obchod v Evropě, reakce na hladomor a získání nové jednotky. Rozšiřovat je podle skutečných změn a nalezených problémů.

## Jak pravidla udržovat v implementaci

Opakované chování zavádět do společných komponent, aby je nové obrazovky přebíraly. Existujícími místy jsou například [ButtonImage](../akropia-game/src/main/java/org/akropia/gui/buttonpanel/ButtonImage.java), [AbstractButtonsPanel](../akropia-game/src/main/java/org/akropia/gui/buttonpanel/AbstractButtonsPanel.java) a základ dialogů [AbstractYesNoDialog](../akropia-game/src/main/java/org/akropia/gui/util/AbstractYesNoDialog.java). Hráčské texty zapojovat přes existující [I18n](../akropia-game/src/main/java/org/akropia/i18n/I18n.java) a jazykové resources.

Při změně sdílené komponenty projít její dotčená použití. Změna jednoho tlačítka nemá nechtěně změnit chování ostatních obrazovek. Novou abstrakci zavádět tehdy, když řeší skutečně společné chování; samotné přijetí těchto pravidel nevyžaduje přepis celého UI.

Před dokončením změny ovlivňující ovládání:

- Projít základní hráčskou cestu a relevantní nedostupný, chybový či zrušený stav.
- Zkontrolovat srozumitelnost textů, stav výběru, návrat z dialogu a návaznost na další krok.
- Ověřit dotčené ovládání myší a klávesnicí, čitelnost a lokalizaci v přiměřeném rozsahu.
- Sladit vizuální a případnou zvukovou odezvu s jejich vlastními pravidly.
- Zapsat důležité nové zjištění nebo změnu společného pravidla sem; konkrétní podrobnosti funkce ponechat u jejího zadání a kódu.

Automatické testy se řídí [pravidly funkčních scénářů](functional-tests.md): každá změna chování má odpovídající pokrytí a úpravy vzhledu zachovávají herní očekávání. Úspěšný skriptovaný průchod není důkaz, že nový hráč ovládání objeví nebo pochopí. Rozsah ověřování volit podle změny; drobná textová oprava nepotřebuje nové uživatelské testování.

## Ověřování s hráči a záznam zjištění

Pro první malé kolo lze zvolit několik lidí s různou zkušeností se strategiemi. Pozorovatel zadá cíl a sleduje postup, očekávání a záseky; pokud pomůže, pomoc zaznamená. Hráč může nahlas popisovat, co očekává. Po úkolu ověřit, zda rozumí výsledku, a zjistit, co mu připadalo nejasné.

Nejdříve řešit překážky dokončení, nechtěné závažné akce a opakované nedorozumění. Následují zbytečné kroky a další nepohodlí. Upravenou cestu znovu ověřit. Malá skupina pomůže najít konkrétní potíže, ale sama nedokazuje použitelnost pro všechny hráče ani zábavnost celé kampaně. Delší hraní je potřeba pro tempo, opakování činností a pozdní fáze hry.

Rozpočet a rozsah plánovaných kol zůstávají v [odhadu pracnosti](implementation-estimate.md#real-player-test-plan-and-completion-evidence); tato pravidla automaticky nezahajují nábor ani další kolo. Průchod kódem a aplikací může připravit implementátor, skutečné porozumění a dlouhodobý dojem potřebují také zkušenost hráčů.

### Druhy důkazů

| Označení | Co skutečně dokládá |
| --- | --- |
| Návrh nebo hypotéza | Očekávaný problém či zlepšení, které je potřeba ověřit. |
| Doloženo kódem | Konkrétní implementovaná vazba; nemusí být ověřená v běžící aplikaci. |
| Ověřeno v aplikaci | Popsaný scénář proběhl v konkrétní verzi a prostředí. Uvést datum, postup a výsledek. |
| Ověřeno s hráči | Záznam konkrétních pozorování, počtu a zkušenosti účastníků, podmínek a výsledku. Nezobecňovat mimo rozsah ověření. |

Tyto značky popisují důkaz, nikoli automaticky úspěch. Zvlášť uvádět stav řešení: otevřeno, plánováno, upraveno nebo uzavřeno. Za potvrzený problém nepovažovat pouhý předpoklad odvozený z neobvyklého kódu.

### Počáteční seznam k ověření

| ID | Otázka | Dosavadní důkaz a stav |
| --- | --- | --- |
| UX-001 | Rozpozná hráč výběr jednotky, režim pohybu a zrušení příkazu? | Hypotéza z mapového ovládání popsaného výše; otevřeno. |
| UX-002 | Pochopí, proč chybí akce založení kolonie nebo orby? | Skrývání akcí doloženo kódem; dopad na hráče je hypotéza, otevřeno. |
| UX-003 | Najde přidělení práce, změnu produkce a podmínky vybavení? | Přetažení a kontextové nabídky doloženy kódem; nalezení těchto možností hráčem je k ověření, otevřeno. |
| UX-004 | Dokáže podle zprávy o hladomoru najít kolonii a navázat řešením? | Textový report doložen kódem; porozumění a návaznost jsou k ověření, otevřeno. |
| UX-005 | Dokáže po úvodní výuce znovu najít zapomenutý postup? | Výuka a prázdný obsah encyklopedie doloženy kódem; hráčská cesta je k ověření, otevřeno. |

Při práci na položce doplnit scénář a verzi hry, datum, očekávané a skutečné chování, druh důkazu, dopad a četnost, navrženou úpravu, stav řešení a výsledek následného ověření. Ke skutečnému pozorování patří i podmínky, například velikost okna, způsob ovládání a použitá nápověda. Podle potřeby připojit odkaz na úkol, změnu kódu nebo snímek.

## Údržba pravidel

Pravidla lze průběžně upřesňovat podle ověřených zkušeností. Při změně uvést důvod a datum, upravit příslušné společné komponenty v rozsahu dané práce a ponechat zde jedinou aktuální verzi pravidla. Rozhodnutí o herních mechanikách patří také do jejich vlastní dokumentace; výtvarné detaily do [grafiky](graphics.md), zvukové soubory a jejich spouštěče do [audia](audio.md).

Při založení stránky **11. října 2026** byly zkontrolovány uvedené zdrojové vazby. Nebyl proveden nový průchod běžící hrou ani test s hráči; první scénář a seznam hypotéz zůstávají připravené k budoucímu ověření.

Dokumentace byla téhož dne ověřena přísným sestavením `target/docs-venv/bin/python -m mkdocs build --strict`, kontrolou odkazů a vizuálním náhledem.

## Volná hra a vybavení — 13. října 2026

1. Nová volná hra otevírá nastavení se dvěma skutečnými mapami a samostatným
   zobrazovaným jménem hráče. Výběr národa výslovně uvádí, že jde o náhled bez
   změny skutečného vlastníka. Back/Escape zachovává existující uložení.
2. Nabídka Kolonie (O) uvádí pouze vlastní kolonie. Myš a šipky/Enter otevírají
   stejnou obrazovku; Escape vrací hráče zpět. Samotné prohlížení nemění tah ani
   zlato. Dílčí TC21 a TC24 tyto cesty ověřily.
3. Kontextové menu kolonisty nabízí vybavení i při nedostatku zboží. Dialog
   ukazuje spotřebu, vracené zboží a textový důvod nedostupnosti. Přístup zůstává
   pravým tlačítkem nebo Shift+F10; nápověda a obrys označují klávesové zaměření.
   Při změně množství vyžaduje aktualizovaná volba nové potvrzení.
4. Sdílený dialog se centruje až po zobrazení nativního okna. Opakované otevření
   nesmí ponechat jiné souřadnice v JavaFX než na obrazovce; stejná tlačítka musí
   fungovat i při druhém a dalším potvrzení. Cílené TC05/TC06/TC25 po opravě prošly.
5. Toto jsou implementační rozhodnutí a automaticky ověřované cesty,
   nikoli výsledky uživatelské studie. Přijetí a kontrola snímků obrazovek jsou doložené v [záznamu implementace](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L11906).

## Stavění — 14. října 2026

1. Cílem hráče je najít dostupný projekt, porozumět ceně a podmínkám,
   výslovně jej zařadit a zjistit důvod čekání. Viditelné tlačítko v dílně
   otevírá stejnou nabídku myší i klávesnicí; výběr ještě frontu nemění.
2. Zrušení musí fungovat také s fokusem uvnitř seznamu. V TC22 se ukázalo,
   že samotná obsluha Escape na konci průchodu události nestačí, protože
   klávesu spotřebuje seznam. Opravený dialog a přímá kontrola jeho zavření
   prošly cílenými scénáři. Potvrzené přesuny/odebrání z fronty jsou samostatné
   provedené akce; „Zavřít / zrušit výběr“ zahazuje pouze nepotvrzený výběr.
3. České a anglické texty, náklady, důvod nedostupnosti a čekání na nástroje
   byly zkontrolovány na skutečných snímcích. Výsledky TC32 včetně výroby a
   Continue jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L12567).
   Nejde o pozorování hráčů ani úplnou přejímku všech pravidel staveb.

## Výchozí výprava soupeře — 14. října 2026

1. R-0027 přidává do běžné volby mapy možnost „Soupeřova výprava“
   / „Rival expedition“. Hráč ji volí stejným ovládáním jako dosavadní mapy;
   původní světy s francouzskými městy zůstávají dostupné. Nový svět začíná
   soupeřovou lodí s kolonistou. Strategie nyní v referenčním světě založí
   první kolonii ve třetím tahu přes běžné pohybové a zakládací operace.
2. TC34 ověřil skutečný start a Continue i zachování této volby po návratu přes
   nastavení jazyka. Anglické a české snímky byly zkontrolované. Tyto výsledky
   potvrzují nastavení počátečního světa; TC34/06 navíc ověřuje Continue během
   plavby, viditelnou kolonii ve třetím tahu a její další tři tahy bez druhé
   kolonie. Úplná lokální regrese [R-0027](requirements/done/R-0027.md) prošla všemi 135 hráčskými/podpůrnými případy; stav publikace vlastní analýza požadavku.

3. TC34/07 ověřuje také dvě další kola bez dosažitelného břehu: ovládání
   dalšího tahu zůstává použitelné a nevzniká kolonie ani změna lidské flotily.
   Jde o automatické ověření cesty, nikoli pozorování skutečných hráčů.

### Obnova po nedokončené přípravě tahu (R-0052)

Během přípravy dalšího národního tahu sdílí mapa, herní klávesy a tlačítko
dalšího tahu stejnou podmínku připravenosti modelu. Při selhání přípravy
hráč může odejít do menu; pokus o uložení nepřepíše předchozí soubor a
dialog vysvětlí návrat přes Pokračovat nebo načtení. Upozornění je textové
a nevyžaduje zvuk. Platná uložená pozice se načte bez opakování přípravy.
Automatizované ověření patří k [R-0052](requirements/done/R-0052.md); nejde o
výsledek uživatelského výzkumu.


## Čekat a vynechat tah — R-0053

1. Hráč může ponechat jednotku na později v tomtéž tahu nebo jí zbývající
   pohyb vyčerpat. Toolbar nabízí **Čekat (Tab)** a **Vynechat tah (Mezerník)**;
   vysvětlivky rozlišují zachování a spotřebu pohybu. Anglické popisky jsou
   Wait (Tab) a Skip turn (Space). Oba příkazy používají živou dostupnost
   modelu, včetně probíhající přípravy a práce; GUI blokuje také animaci.
2. Akce je okamžitá. Před volbou lze ponechat současný výběr nebo stiskem
   Escape zavřít náhled trasy. Volba jiného pořadí náhled zruší a neprovede
   pohyb. Další vybraná jednotka a její body poskytují výsledek bez zvuku;
   odmítnutí vysvětlí status bar. Prázdný výběr neukončuje celý tah.
3. Ruční prohlížení vyčerpané jednotky je možné; opětovné vynechání není.
   Pokračovat nevrací pohyb. Obnovení patří až následujícímu tahu vlastníka.
   Pravidlo je v [jednotkových příkazech](gap-analysis.md#unit-turn-orders),
   stav přijetí v [R-0053](requirements/done/R-0053.md). Pozdější ladění vzhledu
   nebo zkratek není dosud výsledkem hráčského pozorování.

## Náhled plavby a zrušení — R-0054

1. Náhled rozlišuje plavbu do vlastního pobřežního přístavu od samostatného
   vylodění pasažéra na pevninu. Vnitrozemská kolonie není cíl plavby;
   podmínky a náklady vlastní [pravidlo přístavu](gap-analysis.md#coastal-port-movement).
2. Escape ruší nepotvrzený náhled i po návratu přes Pokračovat, když zůstane
   klávesové zaměření na menu kolonií. Bez aktivního náhledu Escape nadále
   zavírá menu. Přijetí a regresní ověření opravy spotřebované klávesy eviduje
   [R-0054](requirements/done/R-0054.md); automatický průchod není uživatelská studie.


## Volba práce kolonisty — R-0056

1. **Změna dohodnutá 15. listopadu 2026:** panel vybraného políčka,
   kontext pracovníka v kolonii a kontext na hlavní mapě používají stejné
   řádky produkce: přepínač, ikona, lokalizovaný název a výnos za tah.
   Pořadí surovin je společné a nemění se podle výnosnosti.
2. Na mapě otevírá „Práce pro město …“ tabulku pro konkrétní přípustnou
   kolonii. Sdílené volné políčko může nabídnout více měst. V detailu kolonie
   se nabízí pouze právě otevřené město. Změna produkce nepřesouvá pracovníka.
3. Jednotka má společné příkazy na mapě i v kolonii; dostupnost vychází
   z jejího stavu. Příkaz vyžadující výběr cíle na mapě tam přejde.
   Práce v budovách zůstává dostupná přímo v podnabídce; podrobnosti o
   vstupních surovinách a nedostatku jsou v nápovědě řádku.
4. Samostatný dialog „Choose work“ a hráčská volba nejlepšího políčka byly
   odstraněny. Hráč určuje cílové políčko výslovně přetažením nebo pohybem.
   Přetažení na pole přednostně nastaví obilí; pokud je terén nepodporuje,
   použije první podporovanou surovinu ve společném pořadí. Výběr další
   suroviny probíhá v tabulce na témže políčku.
5. Zrušení odbornosti má vlastní potvrzení. Odmítnuté přetažení do budovy
   zobrazí vysvětlení a nepřidělí náhradní místo. Pravidla a kontrolu
   zastaralého příkazu stále vlastní
   [model práce](gap-analysis.md#colony-job-choices-and-yield-previews).
6. Vzhled navazuje na první referenční tabulku: černé pero přibližně
   2 logické pixely, ruční obrysy a ploché výplně. Výsledky nynějšího ověření
   patří do [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3418).
   [Přejímka původního dialogu](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13733)
   zůstává historickým záznamem, nikoli důkazem nové implementace.


### Volba obtížnosti — R-0064

Nastavení nové volné hry nabízí pojmenovaný výběr pěti obtížností vedle mapy,
ve stejném stylu jako ostatní volby. Výchozí volba je Dobyvatel (Conquistador).
Start použije vybranou identitu; Zpět a Escape zahodí pouze rozpracované spuštění
bez změny rozehrané nebo uložené partie. Název obtížnosti je viditelný také
v herním panelu a po Pokračovat. Změna jazyka nemění vybranou úroveň.
Jde o implementaci profilu; jednotlivé číselné dopady zůstávají u svých
požadavků. [R-0064](requirements/done/R-0064.md) rozlišuje ověření od návrhu.
Tento popis není záznam uživatelské studie.

### Referenční výprava — R-0066

Volba mapy obsahuje samostatné „Výpravy čtyř národů“ vedle tří autorských
scénářů. Start sestaví čerstvou partii na známém terénu se čtyřmi výpravami;
obtížnost určuje jejich počáteční zlato. R-0063 zpřístupňuje volbu všech čtyř národů
u referenčního profilu. U autorských scénářů je národ zamčený na Nizozemsko
a vysvětlený poznámkou; přepnutí zpět na scénář volbu národa resetuje. Zpět zachová rozehranou i uloženou hru,
Pokračovat obnoví identity a vybavení výprav. Generování terénu má vlastní požadavek. Automatizované ověření je v
[evidenci R-0066](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L13940);
nejde o uživatelskou studii.

### Odmítnutí poškozené uložené hry — R-0067

Načíst i Pokračovat při nečitelném nebo poškozeném souboru zobrazí existující
dialog s vysvětlením, že se hra nepodařila načíst a předchozí hra ani soubor
nebyly změněny. Potvrzení zprávy vrací hráče k předchozí obrazovce; může vybrat
jiný soubor. Zrušení výběru je bez účinku. Dialog nenabízí automatickou opravu,
která by změnila hráčova data. Aktuální ověření uvádí
[evidence R-0067](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14021).

### Obrácení plavby — R-0072

1. V evropském přehledu plujících lodí je vedle zbývající doby pojmenované
   tlačítko **Obrátit směr**. Akce patří konkrétní lodi a je dostupná během
   připraveného vlastního tahu. Je ovladatelná klávesnicí.
2. Potvrzení ukáže nový cíl a počet zbývajících tahů podle modelu. Zrušit/Escape
   nezmění směr, čas ani náklad, ani po dříve potvrzeném obrácení. Po potvrzení
   se loď zobrazí v odpovídajícím směru nebo v přístavu; obsazené pobřeží
   ponechá srozumitelný stav čekání. Zastaralá nabídka zobrazí odmítnutí a
   přehled se obnoví.
3. [R-0072](requirements/done/R-0072.md) a [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14247)
   rozlišují implementaci, automatické ověření a dosud neprovedené uživatelské
   pozorování. Popis není výsledkem uživatelské studie.

### R-0073 — Hlídka a automatické nalodění

1. Rozpracováno 2026-10-16: vybraná jednotka na mapě nabízí rozkaz Hlídka,
   po jeho zadání Aktivovat. Na evropském molu jsou stejné rozkazy v nabídce
   jednotky vedle vybavení; Escape nabídku zavře beze změny. Zbývající pohyb
   se samotným přepnutím rozkazu nemění.
2. Značka S označuje hlídku. Odplouvající loď nabere vhodné čekající jednotky
   podle ID do volných míst; ostatní zůstanou viditelné na břehu či molu se
   zachovaným rozkazem. Oprávnění i cenu nastoupení určuje model. Neplatný
   rozkaz zobrazí existující zpětnou vazbu a ovládání se obnoví.
3. [R-0073](requirements/done/R-0073.md) a [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14299)
   rozlišují návrh, implementaci a skutečné ověření. Nejde o pozorování hráčů.


### Nabídka evropských odborníků — 16. října 2026

R-0074 rozšiřuje nabídku nákupu na 19 odborností. Dvousloupcový seznam
se posouvá uvnitř dialogu; zavření zůstává mimo posuvnou plochu. Cena a
nedostupnost používají modelový nákupní kontrakt. Tab/mezerník umožní
najmout i poslední položku, Escape zavře nabídku bez nákupu.
TC30/11–12 ověřily všechny názvy a ceny v EN/CZ, viditelnost po posunutí,
klávesový nákup a Continue. Snímky obou jazyků byly zkontrolovány;
nejde o uživatelskou studii ani přejímku všech neprodukčních schopností.
Podrobnosti uvádí [evidence R-0074](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14393).


### Nábor tří kandidátů — 16. října 2026

Evropská obrazovka má samostatné textové tlačítko Nábor/Recruit vedle nákupu.
Dialog ukazuje tři uložené kandidáty, jejich jména a cenu placené cesty.
Nedostatek peněz znepřístupní potvrzení a zobrazí důvod; Escape nebo OK zavře
nabídku bez změny kandidátů. Tab/mezerník dovoluje vybrat libovolného kandidáta.
Úspěch vrátí hráče na molo s novým člověkem a aktualizovaným zlatem;
zastaralá cena vyžaduje nové otevření nabídky.
Snímky EN/CZ v TC46/F37 byly zkontrolovány: všechny tři názvy a ceny jsou
čitelné bez posouvání. Jde o automatizované ověření, ne uživatelskou studii.
Výsledky a závislosti vede [evidence R-0075](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14575).

### Národní postup přistěhovalectví (R-0076)

Evropa ukazuje národní počet pochodní a další práh. Po dosažení prahu vysvětlí,
že přistěhovalec dorazí na začátku příštího tahu; stejnou zprávu ukáže pokus
zaplatit cestu před tímto příchodem. Výroba v koloniích probíhá až po fázi
příchodů. Příchod oznamuje běžný přehled tahu a člověk je dostupný na molu.
Otevření Evropy ani Pokračovat nevyrábí pochodně a nevytváří další přistěhovalce.
Aktuální stav přejímky vede [R-0076](requirements/done/R-0076.md).

### Cena opakovaného nákupu (R-0077)

Nabídka v Evropě ukazuje aktuální celkovou cenu před potvrzením. Další nákup
stejného typu lodě zvýší jeho další cenu; cena jiného typu se nemění. Zrušení
nabídky nic neúčtuje. Pokud se nabídka změní před potvrzením, dialog nákup
odmítne a vyzve k opětovnému otevření. Neúčtuje automaticky vyšší cenu.
Nedostatek peněz ponechá nabídku otevřenou s nedostupným tlačítkem a vysvětlením.
Historie cen přetrvá přes Pokračovat; stav přejímky vede
[R-0077](requirements/done/R-0077.md).

### Chov koní v kolonii (R-0078)

Hráč sleduje koně a jídlo ve stávajícím skladu kolonie. Náhled přírůstku koní
zahrnuje dostupné jídlo i volnou kapacitu; stáje postaví běžnou stavební
frontou. Jejich účinek se projeví v následujícím výrobním tahu. Jídlo se
nejprve použije pro obyvatele a narození kolonistů, teprve zbytek pro koně.
Plný sklad ani chybějící jídlo nezpůsobí záporné zásoby nebo zbytečné odečty.
Zavření kolonie či Pokračovat samo nic nechová. Stav ověření vede
[R-0078](requirements/done/R-0078.md).

### Výrobní upgrade a nedostatek vstupů (R-0079)

Hráč volí upgrade ve stávající stavební frontě. Po dokončení zůstává
pracovník na svém místě a skladový náhled ukáže novou spotřebu i produkci.
Při nedostatku se náhled omezuje dostupnými surovinami celé budovy;
železárna může ve stejném tahu dodat nástroje zbrojnici. Otevření kolonie
ani Pokračovat výrobu nespouští. Konkrétní hráčské kroky a jejich ověření
vede [evidence R-0079](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L14744).

### Chybějící dok nebo loděnice (R-0080)

Tažení kolonisty na vodní pole bez doku zůstává odmítnuté a stavový řádek
vysvětlí potřebnou stavbu. Po dokončení doku lze stejným gestem přidělit
rybolov; vyšší zařízení tuto možnost zachovají. Stavební nabídka ponechává
lodní projekty viditelné s vysvětlením chybějící loděnice nebo pobřeží.
Zrušení nabídky nemění stav a potvrzení znovu kontroluje aktuální podmínky.
Přejímku hráčských cest a jejich výsledky vede [R-0080](requirements/done/R-0080.md).

### Tisk a příspěvek státníka (R-0081)

Hráč vybírá tiskárnu a noviny ve stávající stavební nabídce; zrušení výběru
nemění frontu. Radnice ukazuje společný výstup včetně základní sovy
a tiskového bonusu. Výběr práce označuje jednotlivý příspěvek státníka
jako hodnotu před bonusy kolonie, aby jej hráč nezaměňoval za celý výstup.
Dokončená stavba zvyšuje další produkci bez přesunu pracovníků.
Automatické hráčské ověření zaznamenává [R-0081](requirements/done/R-0081.md);
nejde o pozorování skutečných hráčů.

### Odchod třetího obyvatele z opevnění (R-0082)

**Změna pravidel schválená 21. listopadu, implementovaný zdroj z 23. listopadu 2026:**
[Autoritativní pravidlo populace a prázdných měst](gap-analysis.md#population-during-construction-and-empty-colonies-2026-11-21)
ruší minimum tří obyvatel po dokončení opevnění. Rozestavěný projekt při
nedostatku obyvatel čeká na začátku fronty; kladiva se dál hromadí, dokončení
ani dostavění za peníze není dostupné. Po obnovení populace pokračuje.
Přeřazení, odchod i rozpuštění posledního obyvatele zachová prázdné město
během hráčova tahu. Až po stisknutí Next turn hráč potvrzuje zprávu, že
stále prázdné město zanikne. Dialog jmenuje prázdná města a ztrátu budov,
zásob i stavebních front. Zrušit nebo Escape ponechá města i tah beze změny;
nové stisknutí Next turn vždy znovu ověří aktuální stav. Doplnění obyvatele
během téhož tahu důvod zániku odstraní. Uložení a načtení prázdné město
zachová. Prázdné město zatím nic nevyrábí. Nejde o nové herní ověření; následující odstavec popisuje
původní implementaci a její historickou přejímku.


Při tažení chráněného obyvatele ven rozhraní nepovolí přesun a ve stavovém
řádku vysvětlí minimum tří obyvatel i možnost změnit práci uvnitř kolonie.
Kontrola se opakuje při dokončení akce; model zůstává autoritou. Čtvrtý
obyvatel může odejít běžným tažením a potom nastoupit na loď. Hlad může
snížit populaci pod minimum, aniž by odstranil opevnění. Automatické
hráčské ověření vede [R-0082](requirements/done/R-0082.md).

### Společná zásoba kladiv (R-0109)

Stavební nabídka ukazuje jednu společnou zásobu práce nad frontou.
U jednotlivých projektů zobrazuje jejich ceny, aby nevypadaly jako
nezávisle rozpracované stavby se stejnými kladivy. Změna či odstranění projektu
zásobu ponechá. Dokončení spotřebuje pouze
cenu prvního projektu a přebytek je dostupný pro další.

### Potvrzení nákupu dokončení (R-0083)

Ve stavební nabídce hráč otevře „Koupit dokončení…“ pro první projekt
fronty. Samostatné okno jmenuje projekt, použitá a dokoupená kladiva
a nástroje, celkovou cenu včetně daně a zbývající pokladnici. Platba
vyžaduje „Zaplatit a dokončit“; zrušení a Escape nic neutratí.
Nedostatek zlata zakáže potvrzení. Změněná nabídka vysvětlí odmítnutí
a vyžádá novou cenu. Po zaplacení se fronta a kolonie překreslí.

### Kongres — R-0104

1. Z mapy otevřít Kongres, prohlédnout národní sovy, cíl, kandidáty podle
   kategorií a členy. Před první kolonií okno vysvětlí podmínku.
2. Označení kandidáta ještě nic nemění; volbu provede samostatné tlačítko.
   Zavření či Escape bez potvrzení ponechá nabídku i svět beze změny.
3. Po potvrzení zobrazit zvolený cíl; po příchodu členství a zprávu v přehledu
   tahu. Jonesova odměna rozlišuje doručení a čekání na bezpečný přístav.
   Staré potvrzení po změně modelu nebo nabídky odmítnout s pokynem znovu otevřít.
4. Ověření vede [R-0104](requirements/done/R-0104.md); popis není samostatným
   tvrzením o provedené hráčské studii.

### Stavby vyžadující otce — R-0084

1. Nabídka staveb při splněné populaci a předchůdci jmenuje chybějícího
   otce: Smitha pro továrny, Stuyvesanta pro celnici. Hráč jej získá
   obvyklým výběrem a výrobou sov v Kongresu.
2. Členství zpřístupní pouze jinak dovolený projekt. Zařazení vyžaduje
   samostatné potvrzení; zavření nabídky nic nezařadí.
3. Rozpracovaná stavba bez potřebného členství zobrazí stejný důvod
   pozastavení. Dokoupení není dostupné a zásoby zůstanou zachované.
   Hotové stavby při změně vlastníka nezmizí. Ověření vede
   [evidence R-0084](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15068).

### Vývoz celnicí — R-0085

1. Z kolonie otevřít „Vývoz celnicí…“. Bez hotové celnice je tlačítko
   nedostupné s vysvětlením podmínky.
2. Zaškrtnout obchodovatelné druhy a výslovně uložit výběr. Okno vysvětluje
   rezervu 100, pořadí po výrobě a stavbě, evropskou cenu po dani a za
   revoluce poloviční příjem. Zrušení a Escape návrh zahodí.
3. Samotné uložení zboží neprodává. Příští běžný tah uvede v přehledu
   kolonii, prodané množství, druh a skutečný příjem. Pokračovat zachová
   nastavení a neopakuje dokončený prodej. Zastaralé potvrzení se odmítne
   s pokynem okno znovu otevřít. Stav ověření vede
   [evidence R-0085](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15100).

### Vyjednání míru — R-0087

1. Hráč najde vyjednání v přehledu evropských vztahů u válečného soupeře.
   Bez viditelného sousedního kontaktu kolonisty je akce nedostupná; tooltip
   vysvětluje potřebný kontakt. Základní přehled vztahů zůstává viditelný.
2. Nabídka ukáže soupeře, kontaktní jednotku, cenu a výsledek platby.
   Nedostatek zlata zakáže potvrzení. Potvrdit, zrušit návrh a rozhodnout
   později jsou oddělené akce; Escape návrh ruší, odložení jej zachová.
3. Continue obnoví původní návrh. Změněné podmínky model odmítne před platbou
   a dialog vysvětlí možnost zrušit návrh a vyžádat nový. Po přijetí přehled
   ukáže mír; další porušení smlouvy používá stávající varování.
4. Implementace 2026-10-16; hráčské ověření a snímek se evidují v
   [R-0087](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15149).
   Nejde o výsledek pozorování skutečných hráčů.

### Šířka horní lišty — ověření 2026-10-16

1. Po přidání dalších akcí se horní řada v úzkém okně stlačila a TC11
   zachytil nedostatečnou šířku popisků. Lišta nyní zalamuje celé ovládací
   prvky při zachování jejich preferované šířky a rezervy pravého panelu.
2. Rozměry a dostupnost akcí ověřuje TC11; dopad společné lišty na ostatní
   obrazovky vyžaduje celou funkční sadu. Aktuální výsledky jsou v
   [evidenci R-0087](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15149).

### Požadavek tributu — R-0088

1. Hráč otevře přehled evropských vztahů a zvolí tribut u sousedního kontaktu
   vojáka, dragouna nebo průzkumníka. Nedostupná akce vysvětlí potřebný kontakt
   nebo počet zbývajících tahů do dalšího požadavku.
2. Dialog před potvrzením ukáže soupeře, kontakt, očekávanou platbu, pokladnu
   a předpokládané odmítnutí či prázdnou pokladnu. Výslovně upozorní, že
   potvrzený požadavek zahájí deset tahů čekání i při odmítnutí.
3. Potvrzení, zrušení a odložení jsou oddělené. Continue zachová nabídku;
   změněné podmínky se odmítnou bez převodu. Výsledek rozlišuje platbu,
   odmítnutí a chybějící zlato a potvrzuje, že vztahy zůstaly stejné.
4. Implementace je připravena v izolovaném worktree; skutečnou přejímku vede
   [evidence R-0088](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15220).


### Franklinova nabídka míru při aktualizaci tahu

1. Nové hlášení uvádí soupeře, cenu a místo, kde lze návrh prohlédnout: evropské vztahy. Samotné hlášení mír neuzavře.
2. Odložený návrh zůstane dostupný po Continue; další tah nevytváří duplicitní nabídku ani nové hlášení k témuž návrhu. Potvrzení znovu ověří původní podmínky.
3. Implementace je připravena v izolovaném pracovním stromu; hráčskou cestu ověřuje nový pátý scénář TC59. Jeho spuštění zatím čeká na dokončení běžící úplné UI sady.

### R-0106 — Opevňování a účinné opevnění

1. Hráč vybere vojáka či dragouna na mapě a použije tlačítko Opevnit.
   Vysvětlení uvádí spotřebu zbývajícího pohybu a účinnost až příští vlastní tah.
2. Popisek se změní na Zrušit opevňování; po aktualizaci na Zrušit opevnění.
   Výběr jiné jednotky, návrat ani Continue rozkaz nezruší a neurychlí.
3. Výslovné zrušení dovolí další dostupné akce, ale neobnoví již utracený pohyb.
   Pokus táhnout opevněnou jednotku vysvětlí nutnost nejprve zrušit rozkaz.
4. F52/TC61 jsou připravené hráčské scénáře; jejich spuštění a vizuální kontrola
   zatím neproběhly. Nejde o výsledek uživatelské studie.


### Viditelnost mapy pod zalomenou lištou

1. Úplný běh 2026-10-16 odhalil, že dvě řady tlačítek zakryly celé severní
   políčko mapy v TC34/06. Zkrácení popisků ani posun kliknutí není opravou.
2. Herní obsah proto rezervuje skutečnou výšku celé lišty a mapa začíná až
   pod ní. Kontrola geometrie doplňuje čitelnost popisků; severní okraj a
   návrat z Continue musí projít skutečnou hráčskou cestou. Ověření opravy čeká.

### Náhled obyčejného pozemního boje — R-0093/R-0094

1. Dialog při přetažení ozbrojené jednotky na protivníka ukáže
   skutečně vybraného obránce, základ a nenulové bonusy obou stran, výsledné
   síly a odpovídající šanci útočníka. Zaokrouhlení je jen pro zobrazení.
2. Potvrzení předem vysvětlí, že poražený ztratí koně nebo zbraně, oba
   účastníci spotřebují pohyb a přeživší zůstanou na původních místech.
   Změněné vybavení během dialogu původní nabídku zneplatní bez boje.
3. Zrušení, Escape a zavření okna svět ani náhodný stav nemění. Po boji
   stavový řádek oznámí ztracené vybavení. Continue výsledek neopakuje.
4. Lokální TC35 průchody a kontrola anglických/českých snímků prošly;
   nejde o uživatelskou studii ani dokončení celého bojového UC.
   [Evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15326)
   rozlišuje opravenou chybu GUI vlákna, lokální výsledky a publikaci.


### Dělostřelectvo R-0095 (2026-10-17)

Hráč najde dělo v běžné nabídce evropských jednotek a kolonijních projektů.
Nedostupná stavba vysvětlí chybějící zbrojnici; nákup ukáže aktuální cenu.
Bojový náhled uvádí venkovní postih a následky prohry ještě před potvrzením.
Poškozené dělo má zlomenou hlaveň i textové označení; zpětná vazba se zobrazí
po animaci boje. Zrušení ponechá svět beze změny, Continue poškození neopraví.
Jde o implementovaný návrh s probíhající přejímkou v
[evidenci R-0095](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15381),
nikoli o poznatek z uživatelské studie.

### Přehled tahu a Evropa — R-0204

1. Cílem hráče je vědět, co se během tahu stalo, a vybrat další krok. Rutinní
   přehled se otevírá na začátku tahu; v Nastavení jej lze vypnout. Hlad, ztráta
   nebo zánik kolonie se otevřou vždy.
2. U přistání lodi v Evropě nabízí přehled tlačítko „Otevřít Evropu“. Otevření
   a zavření přehledu nic nespotřebují; zastaralý přehled po změně hry vrátí na
   mapu, nikoli do cizí hry.
3. Nastavení nabízí dvě volby: rutinní přehled tahu (výchozí zapnuto) a automatické
   otevření Evropy po příjezdu lodi (výchozí vypnuto). Když se přehled otevře, je
   první; automatická Evropa čeká za ním a otevře se až po jeho zavření nebo Escape.
   Bez přehledu se Evropa otevře přímo. Kritické zprávy přehled otevřou i při
   vypnutém rutinním přehledu. Nové tlačítko Otevřít Evropu nic nespotřebuje.
   Oznámení o dokončeném projektu, o zahozeném zboží (kolonie, zboží a množství)
   a o narození jmenují kolonii a nabízejí Otevřít kolonii; zaniklou nebo cizí
   kolonii akce odmítne a nic nezmění. Anglické texty zahozeného zboží a narození
   byly nesprávné (kolonie na místě zboží, chybějící kolonie) a byly opraveny.
4. Stav je napsán a částečně doložen jen v proběhlém běhu bez druhého pokusu:
   [evidence R-0204](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L9764).
   Nejde o pozorování hráčů; čitelnost bez zvuku a barvy zatím není ověřena.

### Přehled oprav lodí — R-0098

Hráč najde tlačítko **Opravy lodí** v Evropě i pro opravy v koloniích.
Přehled ukazuje vlastní lodě, jejich cíl, přepravu/opravu a počet tahů
vlastníka do zprovoznění. Vysvětluje bezplatnost i nedostupnost pohybu,
boje a nákladu; nezobrazuje ovládání, které by opravu obešlo. Zavřít nebo
Escape vrátí hráče do Evropy bez změny průběhu. Prázdný seznam má výslovnou
zprávu. Příjezd, dokončení, změna cíle a potopení se ztrátami se oznamují
v běžném hlášení tahu. Nejde o nové zvukové události.

Čtyři scénáře TC63 i vizuální kontrola EN/CZ přehledu prošly 17. října
2026. Přesné výsledky a samostatnou publikaci vede [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15424).
Pozorování hráčů zatím neproběhlo.

### Námořní bitva — R-0097

Hráč táhne svou bojeschopnou loď na cizí loď. Sdílené potvrzení ukáže
síly, šanci a riziko potopení, opravy a ztráty nákladu; zrušení nic nespotřebuje.
Po animaci samostatné hlášení pojmenuje poraženou loď, kořist vítěze,
ztracené nebo zachované pasažéry a zboží a případný cíl opravy.
Poškozenou vlastní loď hráč najde v existujícím přehledu oprav v Evropě.
Pokračování uložené hry boj ani kořist neopakuje. Jde o implementovaný návrh;
výsledky hráčských scénářů obsahují [reporty](functional-tests.md#kde-hledat-vysledky).

### Korzár a diplomatické potvrzení — R-0099

Při útoku korzára na cizí loď i bojové lodi proti korzárovi hráč předem vidí,
že akce nevyhlašuje válku a zachová dosavadní vztahy. Vypnutí běžného bojového
poradce tuto diplomatickou informaci nepřeskočí. Zrušení nic nespotřebuje;
při změně vztahů během potvrzení hra vyžádá novou volbu útoku. Výsledek,
kořist a opravy sdílejí cestu R-0097. Nejde o ochranu korzára před napadením.
Přejímka hráčských scénářů je vedená v [R-0099](requirements/done/R-0099.md).

### Povýšení vítězného vojáka — R-0111

Po boji hráč uvidí vedle ztráty vybavení poraženého také skutečný krok povýšení
vítěze. Informace o jednotce trvale ukazují veteránský stav odděleně od civilní
odbornosti. Následující bojové potvrzení již používá vyšší základní sílu.
Zrušení útoku nepovyšuje; Continue zachová výsledek bez dalšího losování.
Stav hráčské přejímky vede [R-0111](requirements/done/R-0111.md).

### Kostel, katedrála a kazatelé — R-0110

Hráč zvolí náboženské rozšíření v běžné stavební nabídce, která ověří populaci
a materiál; zrušení nemění frontu. Po dokončení vidí vyšší výrobu u kostela.
Přes nabídku práce přidělí běžného nebo odborného kazatele; odebrání pracovníka
ponechá základ budovy. Penn upraví společný součet a zobrazený přírůstek
odpovídá příštímu skutečnému tahu i národnímu imigračnímu fondu. Continue
nevytvoří další pochodně. Návrh ověřuje TC67; výsledky jsou v
[evidenci testů](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15657).

### Školní výuka a odborná praxe — R-0107

Tlačítko Vzdělávání v kolonii otevírá přehled učitelů, žáků, dovedností
a uloženého pokroku. Nabídku určuje model podle školy a dostupného místa.
Před potvrzením hráč vidí minimální stupeň školy, délku a příští sociální
nebo odborný krok. Zavření návrhu nic nepřidělí. Potvrzení přesune učitele
do školy, žákovi ponechá práci. Zrušení vybraného kurzu smaže pokrok,
učitel zůstane dostupný ve škole pro jiného žáka. Při výměně hráč nejprve
přesune původního učitele na jinou práci; přehled ukáže pozastavení.
Stejná dovednost s novým učitelem pokračuje v zachovaném pokroku.
Změněné účastníky model při potvrzení odmítne bez částečného přiřazení.
Dokončení výuky či odborné praxe se objeví ve hlášení tahu; jeho opětovné
zobrazení ani Continue nepřidává pokrok. Návrh hráčské cesty a výsledky
TC68 jsou odděleny v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15741).


### Čekající výběr přistěhovalce (R-0075/R-0076)

Brewsterova získaná imigrace nabízí tři konkrétní lidi s tlačítkem „Vybrat
zdarma“. Vysvětlení ukazuje pochodně a další hranici, odlišuje výběr od placeného
náboru a říká, že zavření pouze odkládá rozhodnutí. Přes Evropu lze nabídku
znovu otevřít. Během čekání nelze obchodovat ani pokračovat dalším tahem;
uložení a návrat do nabídky zůstávají dostupné. Po poslední volbě hra dokončí
tah a ohlásí skutečné příchody. Jde o implementované zamýšlené chování,
nikoli uživatelskou studii; přejímku vede
[testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15881).

### Současně přijíždějící a odjíždějící lodě

Při ověřování Magellana (2026-10-17) snímek Evropy ukázal překrytí nadpisu
odjezdu tlačítkem obrácení přijíždějící lodi. Oblast odjezdu je posunutá níž,
aby zůstal čitelný směr i dostupný cíl přetažení. TC71 kontroluje oddělení
oblastí i skutečný odjezd; jde o technické ověření cesty, nikoli uživatelskou
studii. Výsledky vede [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L15934).


### Hlášení čekající stavby — 17. října 2026

[R-0086](requirements/done/R-0086.md) přidává k hlášení chybějících nástrojů
akci Otevřít kolonii. Hráč zjistí projekt i chybějící množství v přehledu tahu;
myš nebo Tab/mezerník jej přenesou k zásobám a stavební frontě beze změny
herních zdrojů. Zavření přehledu nic nepotvrzuje ani nespotřebovává. Po ztrátě
kolonie se akce odstraní; odkaz ze staré hry neotevře kolonii v nové hře.
Český automatický průchod a kontrola screenshotu odhalily zkrácený popisek
a přesah tlačítka. Řádek s akcí nyní ponechává místo celému tlačítku a zalamuje
text hlášení. [Testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16028)
rozlišuje ověření v aplikaci od dosud neprovedeného ověření s hráči.

### Stabilita mapy při změně výšky — 2026-10-22

Při zalomení stavového textu nebo svislé změně velikosti okna zůstává horní řádek mapy na místě, pokud to dovolují hranice mapy. Mapa menší než plátno zůstává vystředěná; vodorovné změny zachovávají dosavadní centrování. Tím se při změně výšky stavové zprávy neposune políčko pod ukazatelem. Stejný výpočet používá editor. Cílené ověření a jeho omezení uvádí [základ pokladu R-0175](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17230); úplná regrese ještě následuje.

## Odchod a ukončení bodované hry — R-0194 (2026-10-23)

1. Tlačítko **Odejít** (Exit) zůstává beze změny: uloží rozehranou hru a vrátí do
   menu. Nic nepřepočítává a nic nezapisuje do síně slávy.
2. **Ukončit s výsledkem** (Retire) se nabídne jen v běžící bodované volné hře na
   vlastním tahu. Mimo tento případ tlačítko není vidět. Při čekání na volbu jara
   1800, v misi a po konci hry se nenabízí.
3. Potvrzení ukáže přesný výsledek, který model právě spočítal, a složky základu,
   odečtení, sovy a obtížnost. Vysvětlí důsledek: živé ukončení zapíše nový
   výsledek do síně slávy; pokračování bez bodování zachová dosavadní zapsaný
   výsledek a nic nepřidá. **Ponechat hru** nebo Escape nic nezmění.
4. Po potvrzení hra skončí, zobrazí se výsledek se složkami a místem v síni slávy
   a poté hlavní obrazovka kampaně. Zastaralý náhled model odmítne a hráč dostane
   vysvětlení; nic se nepotvrdí tiše.
5. Stav ověření je v [evidenci R-0194](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17438):
   napsáno, nespuštěno. Nejde o uživatelské ověření.


## Čitelné kontextové nabídky — R-0271

Pro [nabídky jednotek](#unit-order-menus) platí společné záhlaví
s jedinou linkou podle [R-0279](requirements/done/R-0279.md) a zvýraznění
bez obrysu řádku podle rozhodnutí z 15. prosince 2026.

1. Nabídka pojmenuje každou akci a případnou skutečnou zkratku oddělí do
   rámečku vpravo. Zkratku nevkládáme do závorky v názvu ani ji nevymýšlíme
   pro akci, která ji nemá. Myš i klávesnice zvýrazní celou volbu stejnou
   teplou výplní. Seznam kolonií si zachovává inkoustový rámeček podle
   [R-0276](requirements/done/R-0276.md).
   Samotná existence zkratky na mapě neopravňuje
   ukazovat ji jako dostupnou v kolonii či Evropě.
2. Společné [grafické provedení](graphics.md#kontextove-nabidky-r-0271)
   zachovává rozpoznatelné zaměření a nedostupnost. Myš i klávesnice vedou
   ke stejné stávající akci; Escape a kliknutí mimo nabídku ji zavírají bez
   změny herního stavu. Přesun příkazů jednotky do nové nabídky vlastní
   samostatný požadavek R-0270.
3. Jde o implementační pravidlo [R-0271](requirements/done/R-0271.md), nikoli
   pozorování hráčů. Ověření uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17840).


### Příkazy jednotky přímo na mapě — R-0272
1. [R-0401](requirements/done/R-0401.md), vybraný k implementaci 3. listopadu 2026, rozšiřuje R-0272: levé kliknutí na ikonu či text vlastní jednotky v pravém panelu ji vybere pro další příkazy. Panel ji zvýrazní a kontext klávesových příkazů odpovídá přesně této jednotce. Název, pohyb, náklad i stav cesty zůstávají viditelné, tlačítko Akce se nevrací.
   Výběr sám neprovede pohyb ani nezruší dlouhodobý rozkaz; při přepnutí jednotky zruší nepotvrzený náhled. Vyčerpanou jednotku lze vybrat bez zpřístupnění nepovolených akcí. Cizí či odstraněná jednotka, tah AI, probíhající animace pohybu a plánování obchodní trasy nesmějí získat ovládání tímto kliknutím. Opětovné kliknutí na vybranou jednotku je bez změny.
2. Pravé kliknutí nebo Ctrl + levé kliknutí na vlastní jednotku v mapě
   otevře její příkazy u místa kliknutí. Pokud je na políčku více vlastních
   jednotek, jejich výběr je součástí této nabídky. Prázdné políčko ani cizí jednotka vlastní příkazy
   nenabízejí. Při zaměřené mapě vyvolá nabídku vybrané jednotky také Shift+F10
   nebo klávesa kontextové nabídky.
3. Na políčku kolonie levé kliknutí nadále otevře město; pravé kliknutí otevře
   příkazy jednotky bez vstupu do města, včetně lodi v přístavu. Pravé tažení
   mapu posouvá a nabídku neotevírá. Pravé kliknutí nepotvrdí rozpracovaný pohyb.
4. V nabídce slouží šipky k pohybu mezi příkazy, Enter nebo mezerník k aktivaci
   a Escape k zavření. Na mapě zůstávají původní zkratky: Tab vybere další
   jednotku, mezerník vyčerpá její pohyb, šipka Další tah nahoře ukončí tah hráče.
   Při fokusu v horní liště slouží Tab k přechodu mezi ovládacími prvky a mezerník
   k aktivaci zaměřeného tlačítka (doplnění R-0273).
   Nedostupné relevantní příkazy mají vysvětlení a původní potvrzovací dialogy.
5. Podporu Ctrl + levého kliknutí doplňuje [R-0275](requirements/done/R-0275.md).
   Rozpoznává se před běžnou akcí levého tlačítka, také při uvolnění Ctrl
   před tlačítkem myši. Alt + kliknutí zachovává plynulé zaměření políčka.
6. Skutečné kontroly zaznamenává [funkční evidence R-0272](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18009).
   Jde o implementační pravidlo, nikoli pozorování hráčů; historické výsledky
   R-0270 zůstávají zachované.


## Horní lišta 07B — 2026-10-25

1. [R-0273](requirements/done/R-0273.md) používá ikonku a trvalý lokalizovaný název u každé globální akce. Najetí nebo klávesnicové zaměření zobrazí vysvětlení dole. Po I/Escape je fokus na výběru kolonií; Tab postupuje mezi prvky lišty, Shift+Tab se vrací a mezerník aktivuje zaměřené tlačítko bez vyčerpání pohybu jednotky. Fokus je navíc označen přerušovaným rámečkem; barva sama nenese stav akce. Playpen Sans Regular 14 se nemění.
2. Kolonie jsou přímá navigační nabídka s vlastním symbolem, rámečkem a oddělenou šipkou. Klávesa O ji otevře, kurzorové klávesy vyberou položku, Enter otevře kolonii; Escape nebo kliknutí mimo nabídku ji zruší. Prázdný seznam vysvětlí, že zatím není dostupná kolonie. Položky se při otevření znovu načtou a při výběru ověří vlastník i platnost.
3. Další tah, odchod do menu, ukončení se skóre a podmíněná nezávislost zachovávají dosavadní pravidla a potvrzení. Lišta se v užším okně zalomí nad mapou a nezkracuje názvy. Zimní modrá a ostatní zelená slouží atmosféře; neomezují objevitelnost akcí.
4. Automatizovaná přejímka a technická vizuální kontrola jsou v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18183). Nejde o uživatelskou studii.

## Čitelnost řídké krajiny — 25. října 2026

1. [R-0277](requirements/done/R-0277.md) umožňuje rozpoznat terén podle stálé barvy, s řidší kresbou podle [grafických pravidel](graphics.md#ridsi-znacky-terenu-a-ziva-voda-25-rijna-2026). Hráč změnu vidí při otevření mapy bez dalšího nastavení; posun a Continue zachovávají rozmístění na pevnině.
2. Les a ostatní herně významné atributy mají přednost před dekorací. Kopce a hory si ponechávají reliéf; pohybující se vlny nemění stav ani dostupnost políčka. Terén lze nadále pojmenovat ukázáním na políčko a porovnat v nápovědě, kde je kresba vždy přítomná.
3. Předpoklad klidnější a přehlednější mapy je návrhová hypotéza. Automatické vykreslovací kontroly a prohlídka snímků jsou evidované v [testech](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18240); nejsou studií hráčů ani ověřením všech poruch barvocitu.

## Šířka herního menu — 2026-10-25

Dohoda [R-0283](requirements/done/R-0283.md): hráč má při zmenšení okna dál vidět celý horní řádek akcí a co největší část mapy. Názvy se automaticky skryjí všechny současně před zalomením a po rozšíření se vrátí; není potřeba nic přepínat ani potvrzovat. Význam ikon dál vysvětluje stávající nápověda při najetí a zaměření klávesnicí, názvy pro asistivní technologie zůstávají. Výběr kolonie, zrušení menu a výsledky příkazů fungují stejně. Minimum šířky okna chrání dostupnost všech ikon. Jde o dohodnuté chování a místně ověřenou implementaci, nikoli pozorování hráčů; [ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18313) je samostatné.


## Přehled jednotek v nápovědě — 2026-10-25

[Units / Jednotky](requirements/done/R-0284.md) používá stejné téma a dvousloupcový
přehled jako terény. Hráč otevře nápovědu tlačítkem nebo H, vybere téma či
vyhledá název jednotky, porovná obrázek a vlastnosti a vrátí se přes OK nebo
Escape. Základní parametry typu jsou oddělené od účinků výstroje a bojové role;
nedostupný nákup není označen cenou nula. Dlouhý seznam se zalamuje a roluje.
Automatizované kontroly a vizuální přejímku eviduje
[funkční záznam](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18328); nejde o studii hráčů.


## Jednotky v pohybu — návrh a ověření R-0285

1. Uživatel vybral 25. října 2026 sadu 09 — Lehký pohyb a požadoval čitelný tah. Hráč má na mapě poznat typ jednotky a aktuální výbavu; profesní rekvizita sama nepřidává žádnou herní schopnost. Obrázky sdílí mapa a existující panely i nápověda; pojmenování a modelové podmínky akcí zůstávají autoritativní.
2. Cesta zůstává stejná: hráč jednotku vybere na mapě nebo v panelu, použije stávající příkaz či gesto a uvidí výsledek v mapě a stavových údajích. Změna obrázku nepřidává potvrzení ani nový způsob rušení. Skutečné koně, zbraně, nástroje a poškození mají při výběru obrázku přednost před profesí.
3. Zřetelný tmavý obrys, průhledný okraj a vlastní siluety jsou návrhová volba. [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18386) zaznamenává technické kontroly a skutečný snímek hry; nejde o uživatelskou studii ani měření úspěšnosti rozpoznávání profesí.


## Oddělení hlavních panelů — R-0286

1. Schválená tenká ruční linka pomáhá rozlišit mapu, nabídku akcí, informace o výběru a stav hry. Má stejný tah jako tlačítka a nepřidává ovládací prvek ani potvrzení. Hráč dál vybírá jednotku, používá stávající akce a čte jejich odezvu v panelech.
2. Návrh zachovává čitelnost textu, fokus, hover vysvětlení a obsluhu při změně velikosti okna i po Continue. Vizuální volba uživatele je doložená tímto zadáním; automatické kontroly a skutečné snímky vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18397). Nejde o uživatelskou studii.


## Návaznost mapy na linky — R-0288

1. Podle upřesnění uživatele z 25. října 2026 nemá být mezi mapou a oddělovací linkou světlá mezera. Oprava zachovává stávající hráčskou cestu, fokus, stavové zprávy i ovládání; nevytváří novou akci ani potvrzení.
2. [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18418) ověřuje technické provedení v širokém anglickém a úzkém českém okně. Nejde o novou hráčskou studii.

### Síla kresby mapy — 26. října 2026

[R-0291](requirements/done/R-0291.md) přebírá druhý vybraný návrh: lesy, pobřeží, bonusy a kolonie mají být stejně snadno rozpoznatelné jako ikony horní lišty. Cílem je optické sjednocení kontur při zachování velikosti objektů, čitelné výplně a podružné mřížky. Nezavádí nový ovladač ani potvrzování; otevření hry, pohyb pohledu a Continue používají stávající cestu. Lepší čitelnost je návrhový předpoklad, nikoli výsledek hráčské studie; aktuální kontrola patří do funkční evidence.


## Úvodní menu — R-0297

1. Dohoda 26. října 2026: hráč hledá pokračování, obnovu, načtení, kampaň, novou hru, síň slávy, nastavení nebo ukončení v jednom sloupci vlevo. [R-0297](requirements/done/R-0297.md) sjednocuje tlačítka s herní lištou; dostupnost akcí a jejich následné obrazovky nemění.
2. Krátká ikona a úplný jednořádkový název sdělují akci. Když se název nevejde, zůstává ikona a tooltip se stejným názvem; přístupný název se neskrývá. Při zvětšení se popisek vrací. Zaměření klávesnicí a stavy tlačítka přebírají společný styl lišty.
3. Návrat z Nastavení vede do stejného menu i po změně jazyka. Continue bez dostupné poslední hry zůstává nepřístupné podle stávajících pravidel. Nejde o změnu výsledků hry ani o výsledek hráčské studie; ověřené scénáře a omezení uvádí [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18450).

## Ukládání a nabídka rozehrané hry

Vybrané chování z 26. října 2026 popisuje jediná autoritativní
[stránka ukládání a navigace](save-load-navigation.md). Nabídka hry využívá
stejné rozbalovací prvky jako výběr kolonií. Ruční soubory, rychlé pozice a body
obnovy mají jeden přehled a filtr; import/export jsou doplňkové akce.
Zrušení načítání, přepsání, smazání i odchodu zachová původní stav. Nastavení
vrací do obrazovky, ze které bylo otevřeno. Ochrana se v první implementaci
ptá při každé aktivní hře; sledování nezměněného stavu zůstává budoucím
zlepšením. Implementační kontrola ani automatický test nejsou pozorováním
skutečného hráče; výsledky patří do [automatických reportů](functional-tests.md#kde-hledat-vysledky).

## Jednotný rám herních obrazovek — 2026-10-27

1. [R-0307](requirements/done/R-0307.md) sjednocuje cíle, přehled tahu, statistiky
   a jejich záložky, kolonii, Evropu, obchod, nastavení během hry, Kongres
   a nápovědu. Hráč otevře obsah dosavadním tlačítkem nebo klávesou; horní
   lišta drží dostupné akce a návrat, spodní ukazuje aktuální zlato a datum.
2. Obsah se posouvá mezi lištami. Menší okno nezakrývá návrat ani stavový
   řádek; rozsáhlé plochy lze posouvat také vodorovně. Kolonie a Evropa
   zachovávají své pracovní plochy, reporty používají čitelnou papírovou kartu.
3. Zrušení, potvrzení, klávesové zkratky a pravidla akcí se nemění. Kongres
   a nápověda zůstávají modální; úvodní menu má svůj dosavadní vzhled.
   Jde o implementaci uživatelského zadání, nikoli o výsledek studie hráčů.
   Skutečnou přejímku vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L18581).

## Herní pohledy a výška lišt — návrh 2026-10-29

1. **Terminologie:** herní pohledy jsou celoplošné obrazovky rozehrané partie: mapa, kolonie, Evropa, nákup/prodej, Kongres, cíle, přehled tahu, statistiky, nápověda a nastavení během partie. Jejich společné lišty tvoří herní rám. Úvodní stránky, založení hry, editor a běžné dialogy jsou mimo tuto skupinu.
2. **Vybraný krok 29. října 2026:** podle dodaného snímku mapy mají všechny horní lišty pevnou výšku **72 logických pixelů JavaFX**, tedy shodné minimum, preferovanou i maximální výšku. Nepřidáváme vizuální prvky ani nové názvy stránek; zachováváme akce a obsah jednotlivých pohledů.
3. **Jeden vlastník stylu:** `GameScreenBars.css` určuje výšku, odsazení, pozadí, font a kreslený okraj lišt. `Akropia.css`, `GamePanel.css` a `ButtonsPanel.css` jej importují; jednotlivé pohledy lišty dále nestylují. Navazující zadání téhož dne sjednocuje levé i pravé odsazení obou lišt na 16 logických pixelů v jediné společné části `GameScreenBars.css`; obě úplné deklarace jsou vedle sebe a jiné styly je nepřepisují. Vnořené kontejnery nepřidávají další okraj a údaj o roce má nulové vlastní pravé odsazení. Obsah stránky má nadále vlastní rozvržení.
4. **Spodní lišta je nezávislá:** zachovává minimum 72, odsazení 12 nahoře/dole a 16 po stranách a zalamování nápovědy v `StatusBarView`. Není uzamčená na výšku horní lišty a může růst s dlouhou nápovědou. Vlevo zůstává kontextová zpráva, vpravo zlato a rok.
5. **Nedostatek šířky:** horní akce mají jednu řadu; společný panel přebírá [existující chování mapy](graphics.md#jednoradkove-horni-menu-2026-10-25), tedy přechod na ikony při nedostatku místa a minimální šířku okna pro ovládací prvky. Přístupný název/nápověda zůstává. Dřívější dvě řady kolonie se slučují, aby ovládání zůstalo uvnitř pevné lišty. Návrat, Escape a dostupnost akcí se nemění.
6. **Původní širší návrh:** název stránky vlevo, akce vpravo a varianty Úsporný (72/48), Vzdušný (88/64) a Seskupený (80/56) jsou pouze dřívější návrhy. Uživatel nyní vybral menší krok podle snímku; varianty ani nové chování dlouhých nápověd se neimplementují.
7. [R-0337](requirements/done/R-0337.md) je dokončen po společné místní přejímce s R-0341. [Původní evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6497) zachovává vynechání testů na tehdejší žádost uživatele; [následná přejímka](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6449) ověřila společné rozměry, navigaci a úzká i široká okna. Nejde o hráčskou studii ani ověření vzdálené publikace.

## Nadpisy herních pohledů — návrh 2026-10-29

1. Uživatel schválil [R-0341](requirements/done/R-0341.md): společný nadpis vlevo používá Playpen Sans 28, běžný řez; akce jsou vpravo. Pohled bez názvu má levou část prázdnou. Horní lišta má výšku 72 a obě lišty minimální boční odsazení 16. Jejich společně vycentrovaný obsah se zastaví na 1 440 logických pixelech podle R-0342. Vzhled tlačítek zůstává stejný.
2. Mapa má přesný nadpis **Mappa Mundi**. Při najetí nebo fokusu se dole objeví lokalizované vysvětlení latinského názvu „mapa světa“ a dobového používání latiny. Opuštění nadpisu obnoví předchozí kontext, pokud mezitím nepřišla novější zpráva; zlato a rok zůstávají vpravo. Informace je dostupná také bez myši a neprovádí herní akci.
3. Název kolonie si zachovává přejmenování. Při úzkém okně přejdou akce na dosavadní ikonové zobrazení a nadpis s nimi nesmí kolidovat. Společné záhlaví a jeho CSS jsou vlastníkem umístění a typografie, obsah jednotlivých pohledů je nepřepisuje.
4. [Původní náhled](publishing.md#r-0341-game-heading-proposal-2026-10-29) zachycuje návrhovou fázi, nikoli uživatelskou studii. Průběh přejímky implementace zachycuje [evidence funkčních testů](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6449).

## Jednotná akční tlačítka (2026-10-27)

1. Akce na všech obrazovkách používají společný
   [papírový vzhled](graphics.md#jednotna-papirova-tlacitka-2026-10-27) a ikonu
   odpovídající významu. Popisek zůstává hlavním vysvětlením akce; ikonová
   tlačítka mají přístupný název nebo nápovědu. Fokus, stisk, nedostupnost
   a trvalý výběr musí být rozeznatelné i při ovládání klávesnicí.
2. Sjednocení nesmí měnit cíl akce, předpoklady, potvrzení, zrušení ani zpětnou
   vazbu. Zejména u odchodu ze hry zůstávají odlišné akce uložit a pokračovat,
   odejít bez uložení a zrušit odchod. Plné popisky a ikony se nesmějí překrývat.
3. [R-0316](requirements/done/R-0316.md) a jeho
   [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19004)
   zachycují kontrolu implementace; nejde o výsledky uživatelské studie.

## Názvy akcí v horní liště — 2026-10-29

1. [R-0347](requirements/done/R-0347.md): pokud se názvy vejdou, akční tlačítka mají vedle ikony celý text. Evropský nákup používá **Buy units / Koupit jednotky**, odlišený od **Recruit / Nábor**. Hráč tak pozná cíl před otevřením nabídky.
2. Při nedostatku místa zůstává stávající přepnutí horní lišty na ikony; návrat do hry si ponechá text. Rozšíření okna názvy obnoví. Nákup, zrušení a jejich výsledky se nemění. Jde o dohodnuté chování, skutečnou přejímku uvádí [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19489).

## Upozornění před koncem tahu

1. Při každém Next turn se vyhodnotí aktuální upozornění v jednom dialogu. Bez upozornění tah pokračuje rovnou. Původní kontrolu kolonistů v kolonii z [R-0398](requirements/done/R-0398.md) rozšiřuje dohoda z 2026-11-19 na vlastní nečinné jednotky po celé mapě, včetně lodí a kolonistů stojících v lese mimo kolonii.
2. Jednotka se zahrne pouze tehdy, když nyní může provést alespoň jeden povolený krok na sousední pole. Zachovává se dohoda z 2026-11-18: nulový pohyb, nedostatek bodů na všechny dostupné kroky i úplné zablokování okolím ji vyloučí. Zlomkový pohyb se posuzuje podle skutečné ceny kroku, například po cestě. Pracovníci uvnitř kolonie či na jejích polích, cestující, jednotky mimo mapu a jednotky s Fortify, Sentry či jinou probíhající prací se nezahrnují.
3. Platný aktivní Go to, včetně plavby do Evropy, jednotku zaměstnává. Pozastavený nebo skutečně zablokovaný Go to ji z upozornění nevyloučí, pokud ještě může udělat povolený krok. Přiřazení k automatické obchodní trase se považuje za zaměstnání, včetně čekání na její obsluhu; samotné upozornění trasu ani jiný rozkaz nemění.
4. Kolonisté na políčku vlastní kolonie zůstávají seskupeni podle kolonie; kliknutí otevře její obrazovku pro přidělení práce. Ostatní jednotky mají vlastní řádek s typem a souřadnicemi. Kliknutí zavře dialog, vybere danou jednotku a vycentruje mapu. Kolonista uvedený u kolonie se podruhé mezi jednotkami neobjeví. Dlouhý seznam lze posouvat.
5. „Zpět“, Escape a zavření dialogu ponechají tah rozehraný. „Přesto ukončit tah“ potvrdí jen právě ukončovaný tah; nevyřešené upozornění se v příštím tahu znovu objeví a načtení hry jej nepotlačí. Kontrola ani návrat k jednotce nečerpají pohyb a nepřidělují práci. Výchozí akcí dialogu zůstává návrat.
6. Pravidlo navazuje na pozorování UX-24 a hlášení pracovníka v lese z 2026-11-19. [Aktuální funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21648) odlišuje implementaci a automatické ověření od hráčské studie. [Předchozí evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21554) zůstává historická.

## Continue jediným C — R-0404

1. Na aktivní úvodní obrazovce samotné C bez modifikátorů provede stejnou akci jako dostupné tlačítko Continue. Tlačítko nemusí mít fokus; jeho text ani vzhled se nemění a nevzniká oznámení o zkratce.
2. Nedostupné Continue, jiná obrazovka, modální dialog a psaní do textového pole se zkratkou neobcházejí. Chyby samotného načtení se zobrazují stejně jako po kliknutí. Chování je stejné v EN/CS.
3. Implementaci požaduje [R-0404](requirements/done/R-0404.md); výsledky ověření uvádějí [reporty](functional-tests.md#kde-hledat-vysledky). Nejde o pozorování hráčů.


<a id="trade-route-workbench"></a>
## Správa obchodní trasy jako pracovní stůl — historie 2026-11-03

1. [R-0407](requirements/done/R-0407.md) zavedl samostatnou obrazovku s návratem do plánovače nebo kolonie. Původní tři sloupce následně nahradily záložky R-0421. Historické ověření zachovává [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19915).
2. Současné ovládání určuje [průběžná správa trasy](#trade-route-direct-editing); původní ukládání návrhu a jednorázové odbavení již nejsou hráčskou cestou.

<a id="movement-cost-presentation"></a>
## Cena kroku a zbývající pohyb — 2026-11-03

1. [R-0408](requirements/done/R-0408.md) zachycuje schválenou opravu prezentace: nenulový zlomek zbývajícího bodu nemá nulovou celou část (`⅔`, nikoli `0 2/3`); skutečně vyčerpaný pohyb zůstává `0` a hodnoty nad jedním bodem mohou být smíšené, například `1 ⅔`.
2. U vybrané jednotky a sousedního cíle zobrazit modelovou cenu konkrétního kroku a vysvětlit zvýhodnění, například pohyb podél propojené řeky. Samotná přítomnost řeky na cílovém poli neurčuje cenu každého příchodu. Základní cena terénu musí mít odlišný popisek, zejména pokud konkrétní krok není určený. Nedostupnost přesunu nesmí být zakrytá číselnou cenou.
3. Pravidla pohybu a dosavadní ovládání se nemění. Implementace prošla lokální přejímkou 2026-11-04; screenshoty původního nálezu samy neprokazují chybu odečítání bodů. Podrobnou akceptaci vlastní R-0408.


<a id="founding-without-movement"></a>
## Založení kolonie bez pohybových bodů — 2026-11-03

1. Schválené chování v [R-0409](requirements/done/R-0409.md): pokud vhodné jednotce na povoleném místě chybí pohyb pro založení kolonie, příkaz zůstává v nabídce šedý, včetně B. Důvod a dostupnost po obnovení pohybu vysvětluje trvalý text pod položkou, čitelný také bez myši.
2. Stisk B přesto vyvolá jediný modalní informační dialog s konkrétním důvodem a tlačítkem OK. OK, Enter i Escape vracejí ovládání mapě a zachovávají vybranou jednotku. Odmítnutí nespotřebuje prostředky, nezaloží kolonii ani budoucí rozkaz. Otevření nabídky samo dialog nevyvolává.
3. Obě cesty čtou aktuální modelové podmínky. Po obnovení pohybu se příkaz zpřístupní pouze při splnění ostatních pravidel; jiné překážky se nevydávají za nedostatek pohybu. Implementace byla lokálně ověřena 2026-11-04; nejde o výsledek hráčské studie.

Lokální ověření R-0409 dne 2026-11-04 zahrnulo EN/CS, B v nabídce i na mapě, OK/Enter/Escape, nezměněný svět, Continue a obnovení dostupnosti po dalším tahu; viz [evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19915).

<a id="map-selection-and-work"></a>

## Výběr mapy a zrušení práce — zadání 2026-11-04

1. [R-0414](requirements/done/R-0414.md): jednoduchý klik vybírá pole a vlastní jednotku, dvojklik otevírá vlastní město i přes jednotku. Město zůstává dostupné také přes nabídku měst a její klávesové ovládání. První klik dvojkliku nesmí zahájit přesun ani zrušit práci; plánovač tras zachovává svůj oddělený režim.
2. Na hlavní mapě je zaměstnaná jednotka dostupná pro prohlížení; výběr, tažení nebo klávesa pohybu její práci neruší. Před ručním pohybem musí hráč v kontextové nabídce výslovně zrušit práci/rozkaz. Zrušení neobnovuje pohybové body. Pozemní pracovník zůstává na poli. Loď s rozkazem nejprve výslovně zruší původní rozkaz a teprve potom může dostat jiný cíl.
3. Rybář při zrušení práce zaplatí existující jeden pohybový bod a vrátí se do svého města; bez dostupného návratu zůstane rybolov i poloha zachována. Jednoduchý klik rybáře vybírá, dvojklik otevírá jeho město. Jde o schválené chování; skutečné ověření vlastní funkční evidence.


## Přiřazení trasy dopravci — rozhodnutí 2026-11-05

1. [R-0415](requirements/done/R-0415.md) zpřístupňuje změnu přiřazení z panelu vybraného dopravce i jeho kontextu. Hráč vybere jen trasu; počáteční zastávku neřeší, dopravce použije nejbližší dosažitelnou podle [sdíleného pravidla](gap-analysis.md#carrier-route-assignment).
2. Za probíhajícího přechodu Atlantiku musí být současné přiřazení stále čitelné. Změna je nedostupná s vysvětlením, že loď nejprve musí dokončit plavbu; potvrzení nesmí starý úkol zrušit ani zařadit nové přiřazení do fronty. Po příjezdu se dostupnost přepočítá podle aktuálního stavu.
3. Implementace má ověřený model a cílené UI včetně EN/CS dialogu; závěrečnou přejímku vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20153). Běžná plavba po mapě není sama o sobě tímto zákazem; výměna přiřazení zůstává výslovnou akcí.

## Ověření editoru přepravní cesty — 6. listopadu 2026

1. Historické ověření R-0421 (EN/CS, klávesnice, pět stanic, zboží a nákladové boxy) zachovává [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20171). Pozdější změnu ovládání popisuje následující kontrakt.

<a id="trade-route-direct-editing"></a>
## Průběžná správa obchodní trasy — 16. listopadu 2026

1. Hráč upravuje zastávky, zboží a režim čekání přímo. Každá dokončená akce projde modelovou validací a ihned změní uložené rozkazy. Save changes / Cancel changes nejsou přítomné. Back, Escape, přepnutí záložky i výběr jiné trasy provedené změny zachovávají bez dalšího potvrzení. Odmítnutá změna zobrazí důvod a obnoví skutečné nastavení.
2. Změna rozkazů sama nepřesune dopravce ani zboží a neprovede obchod. Nákladové rozkazy dopravci dál přebírají podle stávajícího modelu. Ruční výběr dalšího cíle a odebrání cílové zastávky přesměrují dopravce ihned; pohyb proběhne podle běžných pravidel tahu. Jedna zastávka je nadále platná; poslední zastávku nelze odstranit. Přidání a odebrání dopravce zůstává přímou akcí; smazání celé trasy si ponechává potvrzení.
3. Obsah Stations / Carriers / Goods nemá vlastní barevné pozadí ani vnější rámeček. Dne 5. prosince 2026 byla schválena kartotéková podoba záložek bez žlutého zvýraznění: celá stránka včetně posuvné plochy, záložek, hlavičky a patičky má krémový papír `#FFF9EC`. Aktivní záložka má otevřený spodní okraj navazující na obsah; pod ostatními pokračuje černá linka. Výběr nemění barvu ani tloušťku písma. Řada záložek začíná o 12 logických px vpravo, takže vlevo zůstává krátký úsek spodní linky. Podle upřesnění z 6. prosince 2026 zůstávají názvy záložek bez rámečku, podtržení či jiné dekorace i při fokusu klávesnice; klávesnicové přepínání zůstává funkční. Řádky zastávek nemají vodorovné oddělovací čáry. Rámečky ostatních ovládacích prvků včetně buněk zboží zůstávají. [Vektorový rámeček](graphics.md#trade-route-paper-tabs-2026-12-05) a [ověření poslední úpravy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L747) jsou vedeny samostatně.
4. Sloupce mají prostor pro ikony zboží 48 × 48 logických px. Buňky mají šířku 56 a minimální výšku 48 px (dříve 34 × 30). Na úzkém okně se posouvá jen matice vodorovně; názvy nejsou důvodem zmenšovat ikony. Stav se střídá ignorovat → nakládat → vykládat. Prázdná buňka ignoruje, ostatní zobrazí povoz s obloukovou šipkou vybrané varianty 5B. Vykládání vede zprava doleva nahoru. Sdílená velikost akčních ikon je 32 × 32 px, černá linka 2 px; přístupný popis a stavový řádek vysvětlují význam bez spoléhání na barvu.
5. Celý formulář jednorázového odbavení dopravce byl odstraněn. Ruční překládání v kolonii, nákup/prodej v domovském přístavu a automatická obsluha přiřazených dopravců zůstávají dostupné.
6. Jde o schválené zadání, nikoli hráčskou studii. Skutečné výsledky kontrol vede [evidence změny](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21269).

7. Doplnění schválené 17. listopadu 2026: Carriers má samostatné sloupce pro obrázek jednotky (standardních 45 × 45 logických px), jméno, cíl, stav a náklad; Remove zůstává na konci řádku. Cíl je rozbalovací výběr podle bodu 10; původní odkaz do detailu kolonie byl nahrazen. Náklad používá stejný pohled jako kontejnery v depu včetně obrázků pasažérů, množství vpravo dole a prázdných míst; více kontejnerů se zalomí uvnitř sloupce.
8. Add destination je rozbalovací nabídka: výběr cíle ho okamžitě připojí na konec zastávek. Zavření nabídky bez výběru nic nezmění a po přidání zůstává text Add destination. Samostatné potvrzovací Add není přítomné; dostupné cíle a odmítnutí změny dál určuje model.
9. Delete traderoute je od 5. prosince 2026 v horní liště mezi výběrem trasy a Back, dostupné ze všech tří záložek. Původní spodní tlačítko a jeho oddělovací čára jsou odstraněné; informace o uvolnění dopravců zůstává v záložce Stations. Stisk otevře modální potvrzení s otázkou a dopadem na dopravce. Teprve potvrzení trasu smaže; Cancel, Escape i zavření dialogu zachovají trasu a přiřazení. [Přejímka tabulky a ovládání](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3269) odděluje implementaci od výsledků ověření.

10. Dohodnuto 17. listopadu 2026: každý dopravce má ve sloupci Destination dropdown zastávek v pořadí trasy místo odkazu do kolonie. Volba platí ihned pouze pro něj, bez potvrzení, pohybu či převodu zboží; po příjezdu pokračuje podle pořadí trasy. Výběr aktuálního města umožní běžnou obsluhu při nejbližším zpracování trasy, bez opakování již zpracované návštěvy. Odebrání cíle vybere následující zbývající zastávku v původním cyklickém pořadí; za poslední následuje první. Nedostupné volby a změna během přechodu Atlantiku jsou neaktivní. [Ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21284).

## Rychlost posunu mapy WASD — 2026-11-08

1. [R-0431](requirements/done/R-0431.md) přidává do nastavení společný posuvník s devíti polohami. Hráč jej mění myší nebo klávesami; Home/End nastaví meze, šipky jednu polohu. Výchozí poloha je 2; aktuální rozsah rychlostí popisuje bod 3.
2. Nastavení se ukládá okamžitě. Návrat nevrací předchozí hodnotu; hráč ji může obnovit polohou 2. Výsledek pozná při posunu mapy WASD. Není potřebný zvuk ani restart partie. Výsledky přejímky jsou v [reportech](functional-tests.md#kde-hledat-vysledky).

3. Od 15. listopadu 2026 zůstává devět poloh a výchozí poloha 2, ale rozsah posunu je 10–36 pixelů za krok. Minimum odpovídá původnímu středu, maximum dvojnásobku původního maxima. Mezilehlé hodnoty jsou rovnoměrně rozdělené a zaokrouhlené na celé pixely; výchozí poloha nyní posouvá o 13 pixelů.

## Průvodce novým světem — 2026-11-09
1. [R-0437](requirements/done/R-0437.md) rozděluje přípravu na svět a hráče. První krok obsahuje rozměry, rozložení pevniny a kopírovatelný textový seed; druhý obtížnost, národ a samostatné jméno hráče. Shrnutí neodhaluje mapu.
2. Návrat mezi kroky zachová vstupy; návrat z prvního kroku opustí přípravu. Nový seed vznikne při novém otevření nebo na výslovný stisk tlačítka. Změna národa nepřepisuje jméno.
3. Generování ukazuje stav práce a blokuje opakované spuštění. Chyba zachová nastavení a umožní opravu nebo opakování. Jde o schválené chování, nikoli záznam pozorování hráčů.

## Settings — stručné popisky (2026-11-10)

1. [R-0441](requirements/done/R-0441.md), rozšířeno 18. listopadu 2026: Hudba ani efekty nemají vedle posuvníku další hodnotu. Krajní popisky jsou Silent/Loud, česky Ticho/Nahlas; rychlost posunu mapy má pouze krajní popisky Nízká/Vysoká podle zvoleného jazyka. Vývojářský režim zachovává checkbox s popiskem, bez samostatného nadpisu a vysvětlující věty; navazující [R-0442](requirements/done/R-0442.md) odstraňuje z popisku zkratku. Ovládání a okamžité ukládání voleb se nemění; výsledky ověření vlastní funkční evidence.

## Nastavení: pozadí a popisek vývojářského režimu (2026-11-10)

1. [R-0442](requirements/done/R-0442.md): obsah celoobrazovkového Nastavení a Klávesových zkratek používá stejné světlé pozadí jako záhlaví a zápatí.
2. Ruční přepínač vývojářského režimu ukazuje pouze lokalizovaný název; aktuální klávesová vazba patří do editoru Klávesové zkratky. Změna nemění přepínání ani ukládání předvoleb.

## Odmítnuté přetažení pracovníka bez pohybu — 2026-11-10

Doplnění schválené 6. prosince 2026: políčko s městem uprostřed mapky
okolí je také cílem pro návrat pracovníka mezi volné jednotky. Přetažení
z pracovního pole na město používá stejný přesun jako oblast volných
jednotek: ukončí práci, zaplatí modelovou cenu pohybu a zobrazí jednotku
u města. Nejde o přidělení práce na střed; jeho automatická produkce se
nemění. Escape během tažení ponechá původní stav. Nedostatek pohybu po
puštění vysvětlí dialog s OK/Esc a zachová práci i zásoby. Odchod posledního
obyvatele zachová prázdnou kolonii podle stávajících pravidel.
[Ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22231).


Doplnění schválené 21. listopadu 2026: v kolonii lze pracovníka přímo
přetáhnout z pracovního pole na jiné pracoviště nebo do okolí města, pokud
model dovolí cíl i cenu přesunu. Před tímto přetažením není nutné samostatně
rušit práci; při platném dokončení se stará práce ukončí a provede se celý
přesun, případně nová práce. Při nedostatku pohybových bodů se po puštění
nad budovou, polem i částí Outside colony otevře modální vysvětlení s OK/Esc.
Původní práce, poloha, pohyb i zásoby zůstanou zachované. U posledního
obyvatele se nedostatek pohybu vysvětlí před jakoukoli otázkou opuštění města.
Výběr a běžné pohybové příkazy na hlavní mapě stále vyžadují výslovné zrušení
práce; přímé přeřazení je operací správy kolonie. Populační pravidla a odložený
zánik města vlastní [společný kontrakt](gap-analysis.md#population-during-construction-and-empty-colonies-2026-11-21).
Ověření této úpravy vlastní [evidence přetažení](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669).


1. Schválené chování [R-0451](requirements/done/R-0451.md): hráč při tažení nad jinak dostupným polem předem čte ve stavové liště, že pracovník nemá dostatek pohybových bodů pro přesun. Samotný hover neotevírá dialog.
2. Puštění otevře stejné vysvětlení v modálním okně s OK a zavřením přes Esc. Odmítnutí nezmění původní práci, umístění ani body. Opuštění cíle nebo ukončení tažení odstraní dočasnou pohybovou hlášku.
3. Cena a dostupnost přesunu zůstávají pravidlem modelu; jiné příčiny odmítnutí mají vlastní dosavadní texty. [Testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L5617) rozlišuje implementaci a ověření; nejde o hráčskou studii.

## Čitelné řádky klávesových zkratek — 10. listopadu 2026

1. [R-0452](requirements/done/R-0452.md) zvýrazňuje názvy akcí a samotné kombinace; menší vnitřní okraje tlačítek zachovávají společné ikony a papírový styl. Levé zarovnání usnadňuje hledání akce, širší sloupec omezuje zalamování.
2. Nápověda před seznamem vysvětluje změnu, přidání i odebrání. Zachované cesty uložení, zrušení a kolizí popisuje [autoritativní téma](keyboard-shortcuts.md). Jde o implementační úpravu k uživatelskému snímku, nikoli výsledek nové hráčské studie.

Posuvník množství při přesunu zboží používá sdílený kreslený vzhled pravítka
ze hry včetně popisků a klávesnicového ovládání; rozsah, zrušení a potvrzení
přesunu se nemění.

## Oddělovací linky stránek — 13. listopadu 2026

1. Horní linka pod záhlavím herních stránek zůstává celá viditelná a má
stejnou tloušťku jako linka nad spodním stavovým řádkem. Posuvný obsah
ji nesmí překrývat; pravidlo platí také pro Turn report a Save game.
2. Detail kolonie nemá oddělovací linku mezi budovami a zbožím ani mezi
souhrnnými kartami a jejich podrobným panelem. Prostorové odsazení,
výběr karet, pořadí stavby a zavření detailu klávesou Escape zůstávají zachované.
3. Jde o úpravu prezentace podle uživatelského zadání, nikoli o hráčskou
studii. Ověření sleduje [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4918).

## Rychlý výběr cíle a navigace z hlášení — 13. listopadu 2026

1. Ve výběru cíle jednotky jedno kliknutí označí kolonii nebo domovský přístav.
   Dvojklik levým tlačítkem na volbu nebo její popisek ji rovnou potvrdí stejně
   jako Go. Zrušit a Escape v tomto dialogu stále nic neobjednají.
2. Hlášení, které uvádí vlastní kolonii nebo domovský přístav, nabízí vedle
   zprávy tlačítko pro otevření tohoto místa. Platí i pro hlad, výuku,
   obchod, posily, ztrátu rybáře, plavbu a opravu lodí. Identita kolonie
   v nových hlášeních o plavbě, opravě a rybáři se ukládá se zprávou.
3. Otevření místa nic nespotřebuje. Zničená nebo již nevlastněná kolonie
   nenabízí vstup do soukromého detailu; staré hlášení jiné partie nesmí
   otevřít kolonii současné partie. Hlášení samotného návratu na souřadnice
   oceánu nemá cíl kolonie.
4. Escape z Construction i School zavře celý detail kolonie. Výrobní fronta
   a výuka zůstávají zachovány. Samostatné modální dialogy si zachovávají
   vlastní zrušení pomocí Escape.
5. Stav skutečného ověření uvádí [testová evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L20984).

## Pravý panel mapy — 14. listopadu 2026

1. Při prohlížení mapy pravý panel zobrazuje minimapu, terén
   a jednotky. Dole nezobrazuje údaj „Difficulty: …“. Volba obtížnosti
   při zakládání hry i její herní účinky zůstávají zachovány.
2. Změna nevyžaduje novou akci ani potvrzení hráče. Kontrolují ji scénáře
   `TC_24_F15_free_play_setup_test` (UC-002/004) a
   `TC_196_F228_world_minimap_test` (mapový panel).

3. Úprava 15. listopadu 2026 sjednocuje horní odsazení minimapy, mezeru
   pod její skutečnou kresbou a mezeru mezi terénem a seznamem jednotek na
   16 logických pixelů. Výška minimapy respektuje poměr stran světa;
   široká mapa nezanechává prázdné místo pod kresbou.
4. Karta dopravce ponechává stav obchodní trasy, ale nemá tlačítko přiřazení
   ani změny trasy. Hráč otevře kontextovou nabídku dopravce na mapě a zvolí
   přiřazení nebo změnu. Stávající dialog, zrušení přes Escape, potvrzení
   a zákaz změny během plavby přes Atlantik zůstávají zachovány.
   Ověření UC-016/029/030/114 vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3627).

## Prázdné překladiště a okolí kolonie — 14. listopadu 2026

1. Cargo Depot a Outside colony neodděluje linka. Prázdné překladiště hlásí,
   že v něm není žádná přepravní jednotka; prázdné okolí hlásí, že mimo kolonii
   není žádná jednotka. Hlášky jsou lokalizované a nepřekážejí přetažení jednotky.
2. Nákladové boxy se zobrazují jen pro vybraného přepravce. Nemají barevnou
   výplň a otevřené boxy nemají vnitřní svislé čáry; zůstává černý obrys
   o síle dvou logických pixelů, obsah a počet zboží. Nakládání, vykládání
   a odmítnutí neplatného přesunu nadále používají společné operace modelu.
3. Jde o zadané chování, nikoli hráčskou studii. Ověření je v
   [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4744).

## Společná šířka obsahu stránek — 14. listopadu 2026

1. Obsah herních stránek je vystředěný a má nejvýše 1440 logických pixelů.
   Na menším okně se zúží podle dostupného prostoru. Vnitřní odsazení jednotlivých
   stránek zůstává zachované; hlavička, návrat a stavový řádek zůstávají dostupné
   během posouvání obsahu. Otevření, zavření ani změna velikosti nemění herní stav.
2. Jedinou definicí maxima je společné pravidlo `.game-bar-content,
   .screen-content-limit` v `akropia-game/src/main/resources/gui/GameScreenBars.css`.
   `InGamePage` vystřeďuje obsah společného rámce a pomocí `centerContent` také
   samostatný editor klávesových zkratek. Nápověda, kongres, statistiky, report, cíle,
   nastavení, Evropa, obchod, kolonie a herní ukládání/načítání používají tento rámec.
   Užší formuláře si ponechávají své vlastní menší rozměry.
3. Pozadí a posuvný viewport vyplňují okno. Herní mapa a mapa editoru nemají
   tento limit; rozšiřují se do celého dostupného prostoru. Nabídky vložené do
   úvodní obrazovky nadále používají svůj stávající hostitelský panel.
4. Jde o dohodnuté chování, nikoli hráčskou studii. Ověření UC-114/115/119 vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21099).

## Rozestupy a nápověda depa — 14. listopadu 2026

1. Lodě a povozy mají prostor pro výběrový rámeček rezervovaný stále.
   Výběr ani stisk neposouvá jejich obrázky. Mezera pod vybraným přepravcem
   k nákladovým boxům je zmenšená o 40 %; mezera před označením okolí
   kolonie je zvětšená z 6 na 9 logických pixelů (o 50 %).
2. Prázdné okolí ukazuje jediný text „No units outside colony.“ místo nadpisu
   i druhé hlášky. Při přítomnosti jednotek se zobrazí „Outside colony“ a jednotky.
   České znění nadále odpovídá zvolenému jazyku.
3. Boxy představují pouze skutečnou kapacitu vybraného přepravce. Nedostupné
   boxy nejsou vidět ani nezabírají místo; prázdné dostupné boxy zůstávají.
4. Najetí nad depo vysvětluje překládání mezi skladem, kolonií, loděmi a povozy.
   Nad boxem má přednost nápověda k přepravě lidí, zboží a zvířat přetažením.
   Přechod zpět na depo obnoví obecnou nápovědu; opuštění depa ji odstraní.
   Přetažení a jeho pravidla zůstávají zachované.
5. Jde o schválené chování, nikoli hráčskou studii. Ověření vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4690).

## Prázdné depo, trvalý výběr a odchod pracovníka — 14. listopadu 2026

1. Bez přepravce nahrazuje hláška „No transport units in the cargo depot.“
   nadpis depa. Její původní spodní místo zůstává prázdné, aby text okolí
   kolonie neposkočil nahoru. Při přítomnosti přepravců zůstává jeden vybraný;
   opakované kliknutí jej neodznačí a kliknutí na jiného přepne výběr.
2. Nápověda nad ikonou i kontejnery odpovídá možnostem přepravce. Povoz
   převáží zboží a zvířata, nikoli lidi; loď připouští také přepravu lidí.
   Jde o popis druhu nákladu, nikoli příslib volné kapacity či obcházení pravidel.
3. Prázdné okolí kolonie zůstává aktivní plochou pro přetažení včetně textu
   „No units outside colony.“. Při vstupu jednotky, která smí odejít, se celá
   plocha podbarví. Puštění přesune pracovníka ven, uvolní jeho pracovní místo
   a aktualizuje nadpis i seznam jednotek. Nepovolené přesuny nadále odmítá model.
4. Oprava obnovuje dostupnost cíle skrytého při předchozí úpravě prázdného stavu.
   Jde o implementační zjištění, nikoli novou hráčskou studii. Ověření:
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L4251).

## Fokus přepravce v depu — 14. listopadu 2026

1. Přepravce v kolonii má viditelný ručně kreslený rámeček pouze při výběru.
   Fokus, najetí myší ani stisk nepřidávají přerušovaný rámeček. Nevybraný
   přepravce zůstává bez obrysu i při fokusu; jde o výslovnou výjimku z
   obecného zvýraznění fokusu pro tyto ikony. Klávesnicový výběr zůstává funkční.
2. Ověření zachovává vybraný wagon, zaměří loď a zkontroluje oba obrysy;
   následně loď vybere mezerníkem a opakovaným kliknutím.
   [Funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3905).


## Ovládání mapy a tažení v kolonii — 2026-11-15

1. Obsah horní lišty včetně jeho plochy přijímající myš musí zůstat uvnitř
   viditelné lišty. Prázdný kontejner nesmí překrývat mapu, přepínač
   obchodních tras ani minimapu. Kliknutí a tažení na minimapě nadále
   určují střed kamery; nemění výběr ani herní stav.
2. Při přetahování pracovníka z okolí kolonie, budovy, pole nebo nákladu
   se používá obrázek dané jednotky jako náhled tažení. Přesun se provede
   až platným upuštěním; zrušení zachová původní umístění.
3. Lodě i povozy v seznamu dopravců depa slouží pouze k výběru nákladu.
   Samotné dopravce nelze přetahovat. Přetahování lidí a zboží z jejich
   nákladových boxů zůstává dostupné podle dosavadních pravidel.
4. Stav automatického ověření vede [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3725).


## Výchozí formulářové prvky a cíle freegame — 2026-11-16

1. `FormControls.css` je součástí společného stylu hlavní scény i dialogů.
   Běžné `TextField`, `TextArea`, `ChoiceBox`, `ComboBox`, spinner, checkbox a
   slider dostanou herní vzhled automaticky; jednotlivá obrazovka jej nezapíná
   vlastní opt-in třídou. Zůstává nativní editace, výběr, klávesnice a přístupnost.
2. Vstupy a nabídky používají plochou papírovou výplň a existující skutečný
   vektorový zdroj `trade-route-name-frame.svg` s černým obrysem. Zaměření
   zvýrazňuje černý přerušovaný rámeček, nikoli výchozí modrá záře JavaFX.
   Otevřený seznam, výběr, neaktivní stav a editační část mají společné provedení.
3. Checkboxy a posuvníky sdílejí existující kreslené skiny i mimo Nastavení.
   Platí pravidlo černého pera přibližně 2 logické pixely, nepravidelné geometrie
   a jednobarevných ploch bez gradientů a stínování.
4. Průvodce **Svět → Hráč → Cíle** zachovává rozepsané hodnoty při návratu.
   Jméno a parametry světa se ověří před startem; cíle mají checkboxy, protože
   lze zapnout více alternativ. Stránka vysvětluje shodné podmínky soupeřů,
   vítězství splněním libovolného cíle a absenci časového limitu.
5. Výchozí je Nezávislost. Prázdný výběr je výslovně označené volné budování.
   Obrazovka Cíle ukazuje postup před vyhlášením samostatnosti i během invaze.
   Výsledkové okno nabízí vítězi pokračování bez změny uloženého skóre.
6. Nejde o výsledek nové hráčské studie. Implementační přejímku a snímky vede
   [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21190);
   autoritativní pravidla jsou u [volné hry](free-play-maps.md#cile-a-konec-volne-hry).

## Přiřazení obchodní trasy dopravci — 17. listopadu 2026

1. Hráč otevře přiřazení z kontextové nabídky dopravce. Dialog nabízí pouze
   trasy odpovídající jeho druhu dopravy jako společná herní tlačítka;
   aktuální přiřazení je předvybrané. Volba v seznamu je rozpracovaný výběr,
   který se provede až tlačítkem OK.
2. Za názvem trasy jsou v pořadí zastávek nejvýše tři názvy různých kolonií,
   oddělené čárkami. Další kolonie označuje „…“. Evropa se do počtu kolonií
   nezapočítává. Delší popisek se zalomí.
3. Seznam má omezenou výšku a při přeplnění svislý posuvník. Potvrzení
   a Zrušit zůstávají mimo posuvný obsah. Escape ruší dialog i z právě
   zaměřené volby; stejně jako Zrušit nemění přiřazení, náklad ani pohyb.
4. Nedostupná trasa zobrazí modelový důvod a nepovolí OK. Potvrzení znovu
   ověří stav hry. [Evidence ověření](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L3128)
   uvádí skutečně provedené testy.

## Poznání a nápověda — 17. listopadu 2026

Hráč vyrábí sovy v agoře a chce za ně získat bonus. **Poznání** najde v liště,
menu nebo přes K; na každé kartě vidí cenu, ilustraci a účinek. Volba karty
není nákup. Nedostatek sov blokuje potvrzení, Escape a návrat nic nemění.
Platné potvrzení odečte sovy a ihned zpřístupní bonus, zobrazí potvrzení a novou
nabídku. Neplatná nabídka zobrazí výzvu k obnovení výběru. Tlačítko nápovědy
vede na [historické předlohy](knowledge.md); externí čtení je dobrovolné.
Ověření vizuálního rozložení a funkce je v [evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21300),
nejde o novou uživatelskou studii.

## Citlivost posunu mapy touchpadem / kolečkem — 2026-11-18

1. V Nastavení hráč upraví samostatný posuvník „Citlivost posunu mapy touchpadem / kolečkem“ od 25 do 200 % po 5 procentních bodech; polohu vyjadřuje jezdec a pouze krajní popisky Nízká/Vysoká (Slow/Fast), bez čísel stupnice a bez samostatné hodnoty. Výchozích 100 % zachovává dosavadní rychlost.
2. Změna se ukládá okamžitě mezi nastavení aplikace a platí při příštím scrollování mapy v obou osách. Návrat z Nastavení změnu neruší; původní hodnotu lze nastavit stejným posuvníkem. Není potřeba rozehraná partie.
3. Kolečko a touchpad sdílejí citlivost. Směr přijatých událostí a jejich setrvačný dojezd zůstávají zachované. Tažení mapy pravým tlačítkem a rychlost WASD jsou nezávislé.
4. Jde o implementované chování; skutečné výsledky kontrol vlastní [funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21395). Nejde o měření konkrétního touchpadu ani hráčskou studii.

## Přeřazení pracovníka a prázdné město — 23. listopadu 2026

1. Pracovníka lze v kolonii přetáhnout z pole přímo do jiného zaměstnání nebo na náměstí. Přesun se zaplatí podle společných pravidel pohybu. Pokud body chybějí, po ukončení gesta se zobrazí modální vysvětlení; původní práce i stav hry zůstávají zachované. Dialog lze zavřít tlačítkem nebo Escape.
2. Dokončené opevnění nebrání odchodu. Chybějící obyvatelé pozastavují rozestavěný projekt i placené dokončení; přehled uvádí požadovaný a současný počet. Původní projekt zůstává na čele fronty a zásoba práce se může dál zvyšovat.
3. Odchod posledního obyvatele ponechá město otevřené pro návrat pracovníka. Až ukončení tahu vyvolá potvrzení se jmény prázdných měst a upozorněním na ztrátu budov, zásob a fronty. Zrušení dialogu zachová tah. Poradce odlišuje očekávanou ztrátu posledního obyvatele od potvrzeného zániku; hladomor neodstraňuje město ihned.
4. Jde o implementaci a automatizovanou přejímku, nikoli nové pozorování hráčů. [Pravidla](gap-analysis.md#population-during-construction-and-empty-colonies-2026-11-21) a [průběžná evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L21669) jsou oddělené.

<a id="new-game-gallery-2026-12-05"></a>

## Galerie nové hry — 5. prosince 2026

1. Hráč nejprve volí hotový svět nebo náhodný svět. Kompaktní přepínač odkryje
   buď karty s náhledem a rozměry, nebo parametry generátoru; výchozí je generátor.
   Karty se zalamují podle šířky obsahu a používají společné přepínací tlačítko,
   klávesový fokus a viditelné označení výběru.
2. **Zpět → Pokračovat / Začít** tvoří jedinou horní navigaci. Návrat zachovává
   návrh; opuštění prvního kroku neotevře partii. Neplatné jméno nebo seed blokují
   postup, průběh startu a případná chyba zůstávají viditelné v průvodci.
3. Osobní jméno je předvyplněné a upravitelné. Běžný hráč nevidí vývojářskou
   volbu národa ani její vysvětlující text. Přesná pravidla obsahuje
   [výběr světa a hráče](free-play-maps.md#new-game-gallery-2026-12-05).
4. Automatické scénáře kontrolují galerii při 1280 × 900 a 900 × 750,
   zachování návrhu, polohu navigace, developer mode a spuštění zvoleného světa.
   Skutečné výsledky jsou ve [funkční evidenci](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L22155);
   nejde o uživatelskou studii.

<a id="detail-navigation"></a>
## Přepínání detailů bez návratu do seznamu — 5. prosince 2026

1. Hráč prohlížející vlastní kolonie nebo obchodní cesty může pokračovat
   klávesami `[` a `]` v pořadí příslušného seznamu, včetně přechodu mezi
   první a poslední položkou. Záhlaví a obsah ukazují nově vybranou položku.
2. Zkratky jsou dostupné v nastavení pod společnými akcemi Předchozí detail
   a Další detail. Při jediné položce se nic nezmění; psaní do pole a otevřený
   modální dialog mají přednost. Escape se vrací dosavadní cestou.
3. Přepnutí obchodní cesty zachová aktivní záložku a dokončené úpravy;
   herní čas se neposouvá. Přesný kontrakt vlastní
   [klávesové zkratky](keyboard-shortcuts.md#detail-navigation).
   [Lokální testy](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L912)
   nejsou hráčskou studií.


## Označení konkrétního pracovníka — 6. prosince 2026

Hráč rozpozná stejnou osobu podle `jméno · profese` v nabídce, detailu,
potvrzení i hlášení výsledku. Profese se překládá, osobní jméno zůstává
zachované. Historické zprávy používají profesi v okamžiku události.
Diagnostická přípona `#ID` patří pouze do vývojářského režimu; F3 v otevřeném
hlášení ji zapne nebo vypne bez změny události. Obecné nabídky nákupu profesí
nepředstírají identitu dosud neexistujícího pracovníka.

[Pravidla identity](gap-analysis.md#unit-personal-names) vlastní rozsah;
[funkční evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L671) zaznamenává
ověření. Nejde o výsledek hráčské studie.

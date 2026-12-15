# Oblasti požadavků

Pro každý [otevřený požadavek](backlog.md) vybereme hlavní oblast podle
výsledku pro hráče. Rozhodnutí a hodnoty patří do [pravidel hry](../game-rules.md),
scénáře a jejich přejímka do [use cases](../use-cases.md).

## Co oblast znamená

1. Každé R má **jednu hlavní oblast** podle výsledku, který mění, a podle potřeby
   související oblasti. Závislost pojmenuje konkrétní potřebné rozhodnutí nebo
   schopnost; obecné „čeká na celou ekonomiku“ nestačí.
2. Oblast je téma práce, **nikoli Java vrstva**. Pravidla všech herních oblastí
   patří do modelu, rozhodování soupeře do AI a ovládání do GUI podle
   [mapy odpovědností](../architecture.md). Hráč, jednotka, kolonie, vlastnictví,
   kapacita a dovolené převody zůstávají modelovým stavem a operacemi i tehdy,
   když je řešíme v různých oblastech.
3. **Hra / Nastavení / Regrese** jsou nadále samostatné kategorie přejímky UC.
   Oblast A02 například obsahuje výběr obtížnosti, ale její skutečné účinky
   musí být převzaté v příslušných herních oblastech. Zařazení do oblasti
   nemění stav pravidla ani nezmenšuje rozsah manuálu.
4. Menu, společné ovládání, grafický jazyk a zvuk mají také projektové požadavky
   mimo původní pravidlový audit. Nevymýšlíme jim dodatečná manuálová ID.
   P01 (rozhodnutí), P31 (ověření) a P32 (vydání) doprovázejí každou oblast.

## Deset oblastí

### A01

**Menu a navigace aplikace.** Hlavní menu, menu v rozehrané hře, dostupné
cíle, přechody, návrat, zrušení a vstupy do nové nebo uložené partie.
Příprava vychází z existujících obrazovek a ověřených přechodů; chybějící
chybové stavy mají vlastní malé požadavky.
A02 vlastní nastavení a vytvořenou partii, A04 obnovu pozice a A10 význam
odchodu se skóre. Společné ovládací prvky a texty přebíráme z A03.

### A02

**Nastavení a zahájení volné partie.** Volba mapy, jména, národa, obtížnosti,
výchozí výprava a referenční profil běžné hry. Patří sem i návrh složení partie:
kteří protivníci se účastní, co lze měnit a co je přednastavené. Samostatná
volba počtu, jmen nebo „inteligence“ soupeřů zatím není přijatým požadavkem;
je potřeba odlišit možnosti Akropia od pravidel manuálu. A08 vlastní stav
národů a rozhodování AI, A04 kalendář. Výstupem přípravy je seznam voleb,
výchozích hodnot, validací a výsledek potvrzení či zrušení nastavení.

### A03

**Obrazovky volné hry a společný jazyk UI.** Má dvě propojené části: co hráč
vidí a odkud ovládá mapu, kolonii, Evropu, reporty a nápovědu; a společné
pojmy, ovládání, fokus, klávesnici, chyby, potvrzení, ikony a zpětnou vazbu.
Výstupem je přehled obrazovek s dostupnými informacemi a jejich návazností
na sdílená [UX pravidla](../ux.md), [grafiku](../graphics.md) a [zvuk](../audio.md).
Herní hodnoty a příkazy dodává příslušná oblast modelu; UI je nepřepočítává
a nezpřístupňuje skryté údaje. Celá běžná partie UC-115–118 propojuje všechny
oblasti, není pouze úkolem vykreslení obrazovek. Detailní výtvarné ladění může
počkat, základní struktura a srozumitelné ovládání patří už k přípravě funkce.

### A04

**Tahy, kalendář a pokračování uložené hry.** Kdo hraje, pořadí fází, okamžik
produkce, posun času, ukládání, načítání a autosave. Výstupem přípravy je
přehled stavů a přechodů včetně míst, odkud lze bezpečně pokračovat bez
opakování událostí. Doménové stavy ukládáme spolu s jejich funkcí; kompatibilitu
starších save souborů během vývoje nevyžadujeme podle [platného kontraktu](../architecture.md#identita-kolonii-a-textove-vstupy).

### A05

**Svět, jednotky a rozkazy.** Terén, průzkum, viditelnost, identita a vlastnosti
jednotek, výstroj, pohyb, dlouhodobé rozkazy a práce pionýrů. Připravíme
schopnosti objektů, jejich platné stavy a podmínky akcí včetně ceny a odmítnutí.
Kapacita lodě je vlastnost jednotky; konkrétní převod nákladu řeší A06.
Výnos pole používá A07, obranu A09.

### A06

**Doprava, Evropa a zahraniční obchod.** Náklad, cestující, přestupy, Atlantik,
obchodní trasy, evropský trh, imigrace, nábor a nákupy jednotek. Potřebujeme
popsat umístění lidí a zboží, kapacity, podmínky a účtování převodů, stavy
plavby a obchodní cyklus. Limity kolonie dodává A07, schopnosti lodí A05,
daně a bojkot A10. Anglický imigrační a nizozemský tržní efekt mají hlavní
oblast zde; výběr národa je nepřesouvá do UI nastavení.

### A07

**Kolonie a jejich hospodářství.** Založení a jméno, obyvatelé, práce, sdílená
pole, jídlo, růst, hlad, sklad, výroba, stavby a vzdělávání. Výstupem je
přehled stavů kolonie, pořadí výpočtů a nezávislé příklady vstupů a výstupů.
Zobrazení použije A03, aktualizace A04, venkovní data A05 a převody A06.

### A08

**Ostatní národy, diplomacie a AI.** Evropské i domorodé společnosti, jejich
identita a vztahy, osady, kontakt, nabídky a rozhodování počítače. Oddělíme
stav a dovolené akce v modelu od strategie, která je vybírá; AI používá stejné
operace jako člověk. Příprava určí role účastníků, stavy vztahů a malé
ověřitelné cíle soupeře (například obstarat zásoby a ukončit tah).
Volby složení partie jsou A02, hospodářské možnosti A06/A07 a boj A09.

### A09

**Boj a jeho následky.** Povolení útoku, síly a modifikátory, řízená náhoda,
pozemní i námořní výsledek, zajetí, poškození, oprava, kořist a obsazení.
Nejdřív popíšeme podmínky útoku, výpočet a jednotlivé následky včetně
odmítnutí bez změny stavu. Jednotky a terén dodává A05, kolonie A07 a vztahy
A08. Španělská výhoda patří sem; zvláštní podmínky revoluce navazují z A10.

### A10

**Politika, nezávislost a výsledek hry.** Daně, bojkot, sovy, podpora,
Kongres, všech 25 zakladatelů, revoluce, královská armáda, intervence,
výhra/prohra, skóre a síň slávy. Připravíme stavy politiky a konce hry,
podmínky přechodů a místo zapojení každého efektu. Nábor a životní cyklus
zakladatele patří sem; jeho efekt používá pravidla ovlivněné oblasti.
Ukončení aplikace, odchod se skóre a pokračování bez skórování se nesmějí
slít do jedné operace jen proto, že jsou dostupné z menu A01.

## Úplné přiřazení pravidel manuálu

Každé existující katalogové ID má v tabulce právě jednu hlavní oblast.
Rozsahy jsou včetně krajních hodnot. Jde o počet položek katalogu, nikoli
odhad práce nebo počet implementačních úkolů. A01 má projektový rozsah,
přestože nemá výhradně přiřazené pravidlo původního auditu.

| Oblast | Hlavní pravidla | Počet | Související balíky |
| --- | --- | ---: | --- |
| [A01](#a01) | Žádné výhradní ID; vstupy do funkcí ostatních oblastí. | 0 | P28; vstupy P02/P26/P25 |
| [A02](#a02) | SETUP-001–003, SETUP-008 | 4 | P02 |
| [A03](#a03) | SUPPORT-002–004 | 3 | P27–P30 |
| [A04](#a04) | TURN-001–002, SETUP-009, SUPPORT-001 | 4 | P03/P26 |
| [A05](#a05) | MAP-001–009, UNIT-001–004, MOVE-001–009, PION-001–006 | 28 | P04–P07 |
| [A06](#a06) | CARGO-001–016, ROUTE-001–004, IMM-001–004, IMM-007, TRADE-001–009, SETUP-004, SETUP-007 | 36 | P08/P09/P14–P16 |
| [A07](#a07) | COL-001–012, PROD-001–011, BUILD-001–019, EDU-001–006 | 48 | P10–P13 |
| [A08](#a08) | NAT-001–021, DIP-001–008, SETUP-005 | 30 | P18–P21 |
| [A09](#a09) | COMBAT-001–016, SETUP-006 | 17 | P17 |
| [A10](#a10) | GOV-001–022, FATHER-001–025, END-001–004, SCORE-001–009 | 60 | P22–P25 |
| **Celkem** | **Všechna současná katalogová ID, bez duplicit** | **230** | P01/P31/P32 průběžně |

Referenční [terény](../game-rules.md#terrain-reference-data-audit) patří
k A05, [budovy](../game-rules.md#building-data-matrix) a
[dovednosti](../game-rules.md#skills-matrix) k A07 ve vazbě na typy jednotek
A05, [bojové síly](../game-rules.md#unit-strength-reference-matrix) k A09.
Zařazení pravidla nezastupuje ověření všech buněk tabulek ani variant UC.
IMM-005/006 neexistují; mezery v ID nedoplňujeme.

### Přesahy, které nesmíme ztratit

1. SETUP-002/003: A02 připraví zvolený a uložený profil. Účinky obtížnosti
   a národa se přijímají také v dotčených herních oblastech; nastavení samo
   nesplňuje pravidla soupeřů, výroby nebo boje.
2. COL-010: skladový limit A07 a vyložení A06 mají společnou bezpečnou
   transakci. PROD-008/009: výroba pochodní A07 ještě neznamená imigraci A06.
3. EDU-006: domácí vzdělávání A07 se propojuje s domorodou výukou A08.
   BUILD-010: možnost pracovat na vodě spojuje stavbu A07 s terénem A05.
4. DIP-007: pravidlo zpřístupnění informací vlastní A08, zobrazení A03.
   GOV a FATHER propojují A10 s trhem, výrobou, pohybem i bojem; nesmějí
   vytvořit druhé výpočty těchto pravidel.
5. UC-115–118 jsou souvislé cesty přes oblasti. UC-119, save/load, společná
   přístupnost a ověření dodávky se prověřují průběžně, ne až na konci plánu.

## Pracovní balíky

Označení P upřesňují téma napříč oblastmi. Čísla neurčují pořadí prací.

| ID | Téma |
| --- | --- |
| P01 | Pravidlová rozhodnutí a referenční data |
| P02 | Nová hra |
| P03 | Tahy a kalendář |
| P04 | Mapa a průzkum |
| P05 | Jednotky a vybavení |
| P06 | Pohyb a rozkazy |
| P07 | Pionýři |
| P08 | Náklad a přestupy |
| P09 | Atlantik |
| P10 | Kolonie a zásoby |
| P11 | Výroba a profese |
| P12 | Stavby |
| P13 | Vzdělávání |
| P14 | Imigrace a nákupy jednotek |
| P15 | Evropský trh |
| P16 | Obchodní trasy |
| P17 | Boj a následky |
| P18 | Domorodé společnosti |
| P19 | Domorodé interakce |
| P20 | Evropská diplomacie |
| P21 | Chování soupeřů |
| P22 | Daně a podpora nezávislosti |
| P23 | Kongres a 25 zakladatelů |
| P24 | Revoluce |
| P25 | Konec hry a skóre |
| P26 | Ukládání a obnova |
| P27 | Informace a nápověda |
| P28 | Ovládání a přístupnost |
| P29 | Grafika |
| P30 | Zvuková odezva |
| P31 | Celková kvalita a vyvážení |
| P32 | Předání a vydání |

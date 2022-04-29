# Oblig 4  *Infinite Jumper*
Team: *Team 5* (Gruppe 5): *Mikkel, Torbjørn, Ole, Jonas, Andrei*

**Project Board:**
https://github.com/TBearz97/Team-5/projects/1

**Tidligere erfaring:**

   Torbjørn og Ole har gått spillprogrammering på FHS Torbjørn har gjort mer i ettertid også (Unity og Unreal).
    Jonas, Andrei og Mikkel er OK i det meste.

**Roller**

   -    Torbjørn: Teamlead

   -    Jonas: Kundekontakt

   -    Mikkel: Testing

   -   Ole: Design

   -    Andrei: Testing


### Referat fra møter siden forrige leveranse:

**Møte 19/04 (Mikkel, Torbjørn og Jonas tilstedet):**

 I dette møtet startet vi med å diskutere punktene fra deloppgave 1 før siste obligatorisk oppgave. Vi ble enig i om at alt fortsatt fungerte bra. Rollene vi har er tilstrekelig og fungerer bra. I tillegg er alle medlemer er fornøyd med både gruppedynamikken og kommunikasjonen.

Retrospektiv: I løpet av de siste månende har vi blitt flinkere til å samarbeide på å programmere sammen med andre, noe vi har hatt lite erfaring med tidligere. Vi har blitt bedre til å møtes for å diskutere fremtidige oppgaver, og gi sammendrag av hva vi har gjort. Ved spørsmålet om hva som kan forbedres så føler vi at det er lite forbedringspotensialle på prosjektstrukuren sånn som den er nå. Det ble sagt at om gruppen hadde vært større kunne vi hatt problemer med kommunikasjon når det gjelder forklaring/kommentering av kode osv, men siden vi har møtes såpass ofte har dette gått veldig greit. 

 - Jobbet med manuelle tester, power ups og HUD


**Møte 22/04 (Mikkel, Ole, Torbjørn og Jonas tilstedet):**

- Ble enige om hva alle må gjøre for at vi skal bli ferdig til oblig4 frist.
- Briefing om strukturendring i animation handling
- Snakket om og fikset HUD.

**Møte 26/04 (Ole, Torbjørn, Jonas, Andrei tilstede):**

- Valgte tidspunkt for gruppepresentasjon
- Diskuterte abstraksjon av klassene før ferdigstilling av prosjekt
- Diskuterte inventory-systemet og hvordan vi ønsker det skal se ut


**Møte 29/04 (Ole, Torbjørn, Jonas, Mikkel tilstede):**

-  Finpussing før innlevering 





## Deloppgave 1:
    
De fleste punktene ble nevnt i møtereferatet fra 19/4. 

Forklaring av grupperoller:
Teamlead: Organisering av møter, fikser grupperom, dytter oppgaven videre. Tar beslutninger dersom det er uenighet. Kundekontakt: Mellomleddet mellom bedrift og kunde. Passer på at kunden opplever et bra produkt. Testing: Teste ulike aspekter ved koden og sørge for at ting fungerer korrekt i samsvar med brukerhistorier. Developer: Ansvar for å skrive og revidere kode. Design: Ansvar for pixelart og animasjon.

**Prosjektmetodikk**:
Vi valgte å bruke prosjektmetodikken kanban. Kanban har fokus på å visualisere arbeidsflyten gjennom et project board, hvor man har tre kolonner for ting man tenker å utføre, ting man holder på med, og ting man har fullført. Kanban har som mål å begrense mengden arbeid som er pågående, slik at det er lettest mulig å holde oversikt over hva som foregår og unngå konflikter i koden. Kanban er en fleksibel fremgangsmetode, som forsøker å redusere mengden tid som går til bortkastet arbeid.Vi føler at Kanban har fungert godt for oss gjennom hele prosjektet, og vi er svært fornøyde med valgene vi har tatt.

**Gjør et retrospektiv hvor dere vurderer prosjektet har gått. Hva har dere gjort bra, hva hadde dere gjort annerledes hvis dere begynte på nytt?**

Vi er alle enig om at prosjektet har i sin helhet gått veldig bra. **Hva har vi gjort bra:**

- Vi har gjennom prosjektet hatt god kommunikasjon på discord
- Alle har møtt opp til gruppetimene hvor vi har hatt mulighet til å diskutere videre oppgaver og møter 
- Vi har hatt flere møter som har gitt oss god oversikt over hvordan vi ligger ann i forhold til de obligatoriske oppgavene
- Fordeling av oppgaver har vært bra
- Vi har alle gjort det vi skal og vi har vært flinke til å spørre om hjelp og til å hjelpe andre dersom det trengs

**Hva hadde vi gjort annerledes:**

- Hvis vi hadde startet med prosjektet nå hadde vi vektlagt god kommunikasjon fra start. Vi brukte litt tid før vi skjønte hvor viktig kommunikasjon var for oppgaven. 
- Vi hadde startet med en bedre plan om hva slags spill vi skulle lage.
- Når det gjelder selve programmeringsdelen av oppgaven burde vi lest oss litt opp på libgdx før vi staret.

## Deloppgave 2:

### **Stretch Goals:**

- Power ups: Vi skal lage en rekke med power ups som rage(kan løpe gjennom fiender), platformer (spiller kan spawne platformer) Disse skal man kunne plukke opp underveis og legge til i en inventory og brukes når ønskes


- Musikk og lydeffekter: Musikk mens spillet kjører og i hovedmenyen. Lydefekkter nårr spiller hopper, faller, plukker opp coins og dør


- Tester: Skrive manuelle tester som kan teste deler av koden som ikke kan testes automatisk grunnet at det er koblet opp mot grafikk 


- HUD - Vise tilgjenlig power ups 


- "Death screen": meny som kommer opp når spilleren dør


- Flere fiender: Større variasjon i fiender som også beveger seg annerledes.

### **MVP og annet:**
**Prioriteringer og hva vi har gjort siden forrige gang**
- I denne omgangen har den øverste prioritering vært tester, men grunnet at spillet vårt er koblet til grafikk måtte disse testene være manuelle. Vi har skrevet manuelle tester i filen (obligatoriskOppgave4.md)
- Etter testingen har prioritering vært å fulløre kravene i stretch goals. 
- Musikk/lyd, power ups, manuelle tester, nye fiender, HUD har blitt gjort siden forrige gang





#### **Brukerhistorie:**
![alt text for screen readers](brukerhistorietabell1.png "Brukerhistorietabell").
![alt text for screen readers](brukerhistorietabell2.png "Brukerhistorietabell").




## Deloppgave 3:

### **Produkt og kode:**


#### **Utbedring av feil:**
Etter forrige obligatorisk oppgave hadde vi fått trekk på Testet. Testene våre funket ikke grunnet at koden er koblet til tekstur, vi har dermed skrevet manuelle tester 

Vi hadde også fått trekk på brukerhistorie, dette har vi fikset opp i. 

Vi har også fått brukt spotbugs for å rydde opp i koden og bugs. 

#### **Klassediagram:**
![Klassediagram](Infinite%20Jumper%20Diagram.png "Klassediagram").

## **Manuele tester**

Grunnet at hele spillet vårt et knyttet opp til texture måtte vi teste spillet manuelt. 

### **GUI test**
**Hover test**
- Svev musepilen over knappene i GUI det vil komme ny grafikk for knappene.

**Single player knapp test**
- Trykk på single player knappen. Det vil spilles en lydeffekt også vil spillet lastes. Det blir spawnet en spiller.

**Multiplayer knapp test**
- Trykk på multiplayer knappen. Det vil spilles en lydeffekt også vil spillet lastes. Det blir spawnet to spillere.

**Exit knapp test**
- Trykk på exit knappen så skal spillet bli avsluttet.


### **Spiller bevegelse**

**Single Player:**

**Test bevegelse høyere**
- trykk "D" og se spilleren beveger seg til høyere 

**Test bevegelse venstere**
- trykk "A" og se spilleren beveger seg til venstere


**Test bevegelse hopp**
- trykk "W" og se spilleren hopper


**Test bevegelse fall gjennom plattform**
- trykk "S" mens spiller står på en plattform. Spilleren vil deretter falle gjennom platformen

**Multiplayer**

**Test bevegelse høyere**
- trykk "piltast høyere" og se spiller #2 beveger seg til høyere

**Test bevegelse venstere**
- trykk "piltast venstere" og se spiller #2 beveger seg til venstere


**Test bevegelse hopp**
- trykk "piltast opp" og se spiller #2 hopper


**Test bevegelse fall gjennom plattform**
- trykk "piltast ned" mens spiller står på en plattform. Spiller #2 vil deretter falle gjennom platformen

### **Fiende bevegelse test**
**BUG (grønne monsteret)**
- Start spillet, gå forbi en møtende grønn bug og se at den endrer retning når distansen er større enn 50 units (og buggen er på bakken). Sjekk for både høyre og venstre.

**BUG (røde monsteret)**
- Start spillet, se at rød bug beveger seg seg i rett linje til den kolliderer med siden av skjermen, deretter snu og fly tilbake (endless loop)

**BUG (Brunt og oransj monsteret)**
- Stat spillet, set at en sort bug faller nedover i rett linje, den skal falle gjennom platformer og ut av skjermen. 






### **Kollisions test**
**Kollision spiller og gullmynt**
- Beveg spilleren mot en gullmynt. Gullmynt skal bli plukket opp "forsvinne" og bli lagt til i inventory. En mynt lydeffekt vil også bli spilt

**Kollision spiller og fiende**
- Beveg spilleren mot en fienede. Spilleren vil dø, og spillet vil starte på nytt. En døds lydeffekt vil bli spilt 

**Kollision spiller og platform (isgrounded)**
- Spilleren skal ikke falle gjennom bakken dersom den står på en platform (sÃ¥ lenge "S" eller "piltast ned" ikke blir trykket pÃ¥). Dersom spilleren ikke er på en platform skal den ikke kunne hoppe.
- Beveg spilleren under en platform og hopp ("trykk W") spilleren skal kunne hoppe gjennom platformen. 

### **Score test**
**Basic score**
- Start spillet deretter vil score gå opp med 1 per sekund 

**Gold coin brukt**
- Beveg spilleren mot en coin deretter trykk "Q" for å bruke  gold coin så skal score gå opp med 10

### **Kamera test**
**Kamera bevegelse**
- Etter spiller blir startet, beveger kamera seg oppover. Kamera bevegelsen blir raskere det høyere score er. NÃ¥r score er 600 slutter kamera å bli raskere

### **Spawning test**
**Platform spawning**
- Start spillet og begynn å beveg spilleren oppover platformene. Nye platformer skal bli spawnet mens kamera beveger seg oppover. De nederste platformene som er ute av kamerat syn blir borte.

**Fiende spawning**
-Start spillet og begynn å beveg spilleren oppover platformene. Nye fiender skal bli spawnet på platformer når kamera beveger seg oppover. 


### **Power Ups**
**Rage test**
- Beveg spiller mot en rage power up (flamme grafikk), deretter trykk på "Q" for å bruke den. Når brukt skal spilleren bli rød og en nedtelling i HUDEN starter. Så lenge rage != off kan spilleren kollidere med fiender. Da skal fienden forsvinne. Når nedettelingen i HUDen er ferdig vil spilleren komme tilbake til vanlig farge og det vil stå rage = off i Huden. 5 sekunder vil bli lagt til i nedtelling per rage power up som blir brukt

**Platform Power up test**
- Beveg spiller mot en rage power up (platform grafikk), deretter trykk på "Q" for å bruke den. En ny 32 pixel platform skal spawne der brukeren trykket Q. Den nye platformen blir 16 pixler større per platform power up som blir brukt dersom det blir brukt mer enn 1.

**Multilayer respawn test**
- I multiplayer modus drep den ene spilleren. Da skal multiplayer respawn power upen(+ graikk) starte å spawne. Beveg den levende spilleren mot denne power upen og bruk den med Q. Når power upen blir brukt skal den døde spilleren gjenopplives. 


### **HUD test**
**Single player HUD test**
- Start spillet og se at HUDen er oppe i venster hjørnet det skal stå:

1st 2nd 

Rage:off

Jump: W

Left: A

Right: D

Down: S

Active: Q

Escape: Esq

**Multiplayer HUD test**
- Start spillet i multiplayer. En synlig HUD i både høyere og venstere skal dukke opp. Den til venstere skal være samme som single player (se test Single player HUD test). Den til høyere skal være lik, men istedet for WADSQ er knappene "Up", "Left", "Down", "Right", "Right Shift" 


**Inventory test**
- Beveg spilleren mot en power up eller mynt. Graffiken av dette objektet vil vises under 1st i HUDen, under grafikken skal antallet av objektet i inventory stå. 
- Beveg spiller mot en annen power up ellet mynt som først plukket opp. Som tidligere skal grafikken av dette objektet vises i HUDen, men under 2nd
- Trykk på Q for å bruke en power up eller mynt. Når brukt vil 1st objektet forsvinne objektet under 2nd bli flyttet til 1st. Dersom spilleren har plukket opp mer enn to objekter vil neste objekt komme opp under 2nd 


### **Pause/Resume test**

**Pause test**
- Trykk på P og se at spillet blir satt på pause.

**Resume test**
- Trykk på P når spiller et satt på pause og se at spillet starter igjen.







### **Død test**
**Fall test**
- Beveg spilleren slik at den ikke lenger er i kamera sitt synspunkt. Spilleren skal deretter død og spillet skal starte på nytt

**Kolission med fiende test**
- Beveg spilleren slik at den kolliderer med en fiende. Spilleren skal dø og spillet skal startes på nytt

**Respawn test**
- Etter spilleren dør, vil src/main/resources/Music/death.wav lydeffekten bli spilt. Spille blir satt på pause trykk på "R" for å restarte, deretter skal score bli satt til 0, og spilleren skal respawne på startplatformen.









### **Kilder:**
**All grafikk er laget av oss.**

Lydeffekter (alle filer i resources/music) er tatt fra: https://mixkit.co/free-sound-effects/















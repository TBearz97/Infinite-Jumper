# Oblig 4 â€“ *Infinite Jumper*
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


### Referat fra mÃ¸ter siden forrige leveranse:

**Møte 19/04 (Mikkel, Torbjørn og Jonas tilstedet):**

 I dette møtet startet vi med å diskutere punktene fra deloppgave 1 før siste obligatorisk oppgave. Vi ble enig i om at alt fortsatt fungerte bra. Rollene vi har er tilstrekelig og fungerer bra. I tillegg er alle medlemer er fornøyd med både gruppedynamikken og kommunikasjonen.

Retrospektiv: I løpet av de siste månende har vi blitt flinkere til å samarbeide på programmerings oppgaver, noe vi har hatt lite erfaring med tidligere. Vi har blitt bedre til å møtes for å diskutere fremtidige oppgaver, og gi sammendrag av hva vi har gjort. Ved spørsmålet om hva som kan forbedres så føler vi at det er lite forbedringspotensialle på prosjektstrukuren vår. Det ble sagt at om gruppen hadde vært større kunne vi hatt problemer med kommunikasjon nÃ¥r det gjelder kommentering av kode osv.

â€¢ Jobbet med manuelle tester, power ups og HUD


**MÃ¸te 22/04 (Mikkel, Ole, Torbjørn og Jonas tilstedet):**

*Ble enige om hva alle må gjøre for at vi skal bli ferdig til oblig4 frist.
*Briefing om strukturendring i animation handling
*Snakket om og fikset HUD.

**Møte 26/04 (Ole, Torbjørn, Jonas, Andrei tilstede):**

*Valgte tidspunkt for gruppepresentasjon
*Diskuterte abstraksjon av klassene før ferdigstilling av prosjekt
*Diskuterte inventory-systemet og hvordan vi ønsker det skal se ut
*

**Møte 29/04 (Ole, Torbjørn, Jonas, Mikkel tilstede):**

- Finpussing før innlevering 





## Deloppgave 1:
    
De fleste punktene ble nevnt i møtereferatet fra 19/4. 

**Gjør et retrospektiv hvor dere vurderer prosjektet har gått. Hva har dere gjort bra, hva hadde dere gjort annerledes hvis dere begynte på nytt?**

Vi er alle enig om at prosjektet har i sin helhet gått veldig bra. **Hva har vi gjort bra:**

- Vi har gjennom prosjektet hatt god kommunikasjon på discord
- Alle har møtt opp til gruppetimene hvor vi har hatt mulighet til å diskutere videre oppgaver og møter 
- Vi har hatt flere møter som har gitt oss god oversikt over hvordan vi ligger ann i forhold til de obligatoriske oppgavene
- Fordeling av oppgaver har vært bra
- Vi har alle gjort det vi skal og vi har vært flinke til å spørre om hjelp og til å hjelpe andre dersom det trengs

**Hva hadde vi gjort annerledes:**

- Hvis vi hadde startet med prosjektet nå hadde vi vektlagt god kommunikasjon fra start. Vi brukte litt tid før vi skjønte hvor viktig kommunikasjon var. 
- Vi hadde startet med en bedre plan om hva slags spill vi skulle lage.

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
- Start spillet, gå forbi en møtende bug og se at den endrer retning når distansen er større enn 50 units (og buggen er på bakken). Sjekk for både høyre og venstre.

**BUG (røde monsteret)**
- Start spillet, se at rød bug beveger seg seg i rett linje til den kolliderer med siden av skjermen, deretter snu og fly tilbake (endless loop)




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
- bruk/plukk opp en gold coin så går score opp med 10

### **Kamera test**
**Kamera bevegelse**
- Etter spiller blir startet, beveger kamera seg oppover. Kamera bevegelsen blir raskere det høyere score er. NÃ¥r score er 600 slutter kamera å bli raskere

### **Spawning test**
**Platform spawning**
- Start spillet og begynn å beveg spilleren oppover platformene. Nye platformer skal bli spawnet mens kamera beveger seg oppover. De nederste platformene som er ute av kamerat syn blir borte.
  
**Fiende spawning**
-Start spillet og begynn å beveg spilleren oppover platformene. Nye fiender skal bli spawnet på platformer når kamera beveger seg oppover. 





### **Død test**
**Fall test**
- Beveg spilleren slik at den ikke lenger er i kamera sitt synspunkt. Spilleren skal deretter død og spillet skal starte på nytt

**Kolission med fiende test**
- Beveg spilleren slik at den kolliderer med en fiende. Spilleren skal dø og spillet skal startes på nytt

**Respawn test**
- Etter spilleren dør, vil src/main/resources/Music/death.wav lydeffekten bli spilt. Deretter skal score bli satt til 0, og spilleren skal respawne på startplatformen.









### **Kilder:**
**All grafikk er laget av oss.**

Lydeffekter (alle filer i resources/music) er tatt fra: https://mixkit.co/free-sound-effects/















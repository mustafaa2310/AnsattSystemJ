AnsattSystem

Et Java-program som håndterer ansatte i en bedrift. Programmet leser ansattdata fra en tekstfil, bygger opp objekter gjennom arv og polymorfi, og lar brukeren utforske dataene via en enkel menybasert konsoll-applikasjon.

Funksjonalitet
Leser ansattdata automatisk fra en tekstfil (ansatte.txt)
Viser alle registrerte ansatte
Viser totalt antall ansatte
Finner ansatt med høyest lønn
Robust feilhåndtering ved ugyldig data i filen
Konsepter demonstrert

Dette prosjektet ble laget som en øvelse i sentrale objektorienterte prinsipper i Java:

Arv og polymorfi – Leder og Utvikler arver fra den abstrakte superklassen Ansatt, og implementerer sin egen beregnLonn()-metode
Abstrakte klasser – Ansatt er abstrakt og kan ikke instansieres direkte
Interface – Rapporterbar sikrer at alle ansatte-typer kan generere en rapport
Innkapsling – alle felter er private, med kontrollert tilgang via metoder
Egendefinert exception – UgyldigDataException håndterer feilformatert data i filen
Filhåndtering – FilLeser leser og tolker data fra tekstfil med try-catch
God ansvarsfordeling – ansvar er delt mellom FilLeser (fillesing), Meny (brukerinteraksjon) og Main (oppstart)
Klassestruktur
Ansatt (abstrakt, implementerer Rapporterbar)
├── Leder
└── Utvikler

FilLeser   – leser og tolker data fra ansatte.txt
Meny       – håndterer brukerinteraksjon via konsollmeny
Main       – starter programmet
UgyldigDataException – egendefinert unntaksklasse
Kjøre programmet
Klon repoet
Åpne prosjektet i IntelliJ IDEA (eller annen Java-IDE)
Sørg for at ansatte.txt ligger i riktig mappe (samme sti som programmet forventer)
Kjør Main.java
Eksempel på datafil-format
LEDER;Kari Hansen;45000;10000;Salg
UTVIKLER;Ola Nordmann;40000;Java;5

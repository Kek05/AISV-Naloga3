# AISV Naloga 5 – Vzorec veriga odgovornosti

---

 Dodajte VAO za uporabnika

Ustvarite nov razred User.java, ki bo vseboval:

- Ime in email (za personalizirana obvestila)
Stanje računa (balance) – Simulirano stanje uporabnika, ki se preveri pred začetkom polnjenja.
Vrsto vozila (carType) – Pomembno za preverjanje kompatibilnosti s polnilnico.
Podobno kot pri polnilnicah in ponudnikih, mora biti UserDAO edinec. Poslovna pravila v UserService.

---
Implementirajte vzorec Veriga odgovornosti

- Ko uporabnik želi začeti polnjenje, mora sistem preveriti:

  1. Ali je polnilnica sploh na voljo?
  2. Ali ima uporabnik dovolj sredstev na računu?
  3. Ali je polnilnica kompatibilna z uporabnikovim vozilom?

---

Scenariji v Main.java

- V Main.java morate implementirati naslednje scenarije:
   1. Uporabnik želi začeti polnjenje, a polnilnica je zasedena – polnjenje zavrnjeno.
   2. Uporabnik želi začeti polnjenje, a nima dovolj sredstev – polnjenje zavrnjeno.
   3. Uporabnik želi začeti polnjenje, a vozilo ni kompatibilno s polnilnico – polnjenje zavrnjeno.
   4. Uporabnik uspešno začne polnjenje.
## Zagon
Run:
> Main.java

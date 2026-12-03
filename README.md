# Bistro Buba 🪲🌿

Bistro Buba je Java Swing aplikacija za upravljanje malim šumskim restoranom
sa neobičnim menijem. Napravljena je kao projekat iz objektno-orijentisanog
programiranja.

## Šta aplikacija radi

- prikazuje i dodaje stavke menija (obična jela, jela sa insektima,
  lažna jela sa insektima i pića) i menja njihovu dostupnost
- registruje goste i dodaje im poene lojalnosti
- zakazuje tematske događaje
- kreira porudžbine, računa ukupnu cenu i menja status porudžbine

## Primenjeni principi OOP-a

- **Enkapsulacija:** svi atributi su `private`, a setteri proveravaju ispravnost podataka
- **Nasleđivanje:** `StavkaMenija` je roditelj klasama `ObicnoJelo`,
  `JeloSaInsektima`, `LaznoJeloSaInsektima` i `Pice`
- **Polimorfizam:** redefinisana metoda `prikaziDetalje()` poziva se preko
  `ArrayList<StavkaMenija>`
- **Apstrakcija:** apstraktna klasa `StavkaMenija` i interfejs `MozeSnizeno`
- **Kolekcije:** `ArrayList` u klasi `Restoran` čuva stavke menija, goste,
  događaje i porudžbine

## Struktura projekta

| Paket | Sadržaj |
| --- | --- |
| `model` | `StavkaMenija`, `ObicnoJelo`, `JeloSaInsektima`, `LaznoJeloSaInsektima`, `Pice`, `Gost`, `Porudzbina`, `TematskiDogadjaj` |
| `interfaces` | `MozeSnizeno` |
| `service` | `Restoran` |
| `gui` | `GlavniProzor` |

## Tehnologije

- Java
- Swing
- Eclipse IDE

## Kako se pokreće (Eclipse)

1. Klonirati repozitorijum ili ga preuzeti kao ZIP.
2. U Eclipse-u izabrati **File → Import → Existing Projects into Workspace**
   i izabrati folder projekta.
3. Proveriti da se slike `b.jpg` i `buba.png` nalaze u folderu `resources`
   koji je podešen kao source folder.
4. Otvoriti klasu `gui/GlavniProzor.java`.
5. Desni klik → **Run As → Java Application**.

# Izveštaj o softverskoj metrici i statičkoj analizi koda

## 1. Softverska metrika (LOC)

* **Ukupan LOC (izvršne linije koda za ceo projekat):** 148
  * `Calculator.java`: 127 linija koda
  * `Start.java`: 21 linija koda
* **Komentari:** 5 linija
* **Prazne linije:** 61 linija
* **Ukupno fizičkih linija:** 214 linija

---

## 2. Izveštaj statičke analize i pregleda koda

### `Start.java`
* Start.java – linija 6 – Promenljiva `Expression` počinje velikim slovom (PascalCase), što krši standardnu Java konvenciju imenovanja lokalnih promenljivih (camelCase).
* Start.java – linija 12 – Objekat `Scanner` se kreira iznova u svakoj iteraciji `while` petlje umesto jednom pre petlje, što nepotrebno troši resurse.
* Start.java – linija 15 – Provera izlaza pomoću `Expression.equals("exit")` ne pokriva različita velika i mala slova (npr. `"EXIT"`) i može izazvati `NullPointerException` ako je unos `null` (bolje je `"exit".equalsIgnoreCase(Expression)`).
* Start.java – linija 16 – Poziv `scanIn.close()` zatvara i sam `System.in` ulazni tok aplikacije, što onemogućava dalje čitanje sa konzole u ostatku programa.
* Start.java – linija 19 – Poziva se metoda `Calculator.Run(...)` čiji naziv počinje velikim slovom, suprotno Java konvencijama.

### `Calculator.java`
* Calculator.java – linija 6 – Statičko polje `finalResult` nema modifikator pristupa (`private`), što narušava enkapsulaciju i zadržava stanje između različitih poziva kalkulatora (nije *thread-safe*).
* Calculator.java – linija 18 – Naziv metode `ToString()` počinje velikim slovom umesto malim (`toString`), što krši Java konvenciju imenovanja metoda.
* Calculator.java – linija 19 – Konverzija karaktera u `String` pomoću konkatenacije sa praznim stringom (`"" + ...`) je nečitljiva i neefikasna u odnosu na `String.valueOf()`.
* Calculator.java – linija 24 – Naziv metode `Run()` počinje velikim slovom umesto malim (`run`), suprotno Java konvencijama.
* Calculator.java – linija 32 – Poziv `expression.charAt(0)` vrši se bez provere da li je `expression` `null` ili prazan string (`""`), što izaziva `NullPointerException` ili `StringIndexOutOfBoundsException`.
* Calculator.java – linija 34 – Sabiranje celog broja `0` sa stringom (`0 + expression`) oslanja se na implicitnu konverziju tipova; jasnije je koristiti string literal `"0"`.
* Calculator.java – linija 37 – Karakter `-` u regularnom izrazu unutar uglastih zagrada (`"[" + Operations.ToString() + "]"`) nalazi se na kraju stringa, što u regex sintaksi može biti problematično ako se doda još neki karakter (može se protumačiti kao opseg karaktera).
* Calculator.java – linija 41 – Petlja ide do `expression.length() - 1`, čime se ignoriše poslednji karakter izraza (ako korisnik unese npr. `"5+"`, operator na kraju se zanemaruje umesto da se prijavi greška).
* Calculator.java – linije 55–57 – Uslovi `numbers[i].equals("-Infinity")` i `numbers[i].equals("Infinity")` su suvišni jer `Float.parseFloat()` već prirodno prepoznaje i parsira te vrednosti, a znak `-` je prethodno već uklonjen operacijom `split`.
* Calculator.java – linija 62 – Hvata se generički `Exception` umesto konkretnog `NumberFormatException`, što može sakriti druge nepredviđene greške.
* Calculator.java – linije 69–70 – Promenljiva `textResult` je suvišna (*inline variable* Code Smell); rezultat se može direktno vratiti sa `return Float.toString(finalResult);`.
* Calculator.java – linija 73 – Naziv metode `Calculate()` počinje velikim slovom umesto malim (`calculate`), a sama metoda je predugačka (114 linija) i radi previše operacija (Code Smell: *Long Method*).
* Calculator.java – linija 75 – U slučaju da korisnik unese prazan izraz ili listu bez brojeva (`numbers.size() == 0`), rekurzija se nikada neće zaustaviti i izazvaće `StackOverflowError` ili `IndexOutOfBoundsException`.
* Calculator.java – linija 80 – Lokalna promenljiva `result` se inicijalizuje na `0`, a zatim se koristi `result += ...` umesto direktnog dodeljivanja `result = ...`, što je zbunjujuće.
* Calculator.java – linija 97 – Prilikom deljenja (`numbers.get(indexDivide) / numbers.get(indexDivide + 1)`) ne postoji provera deljenja sa nulom, pa program vraća `"Infinity"` ili `"NaN"` umesto poruke o grešci.
* Calculator.java – linije 85–184 – Postoji veliko dupliranje koda (Code Smell: *Duplicate Code*): isti blok od desetak linija za računanje, ažuriranje listi i rekurzivni poziv ponavlja se osam puta za različite kombinacije operatora (`*`, `/`, `+`, `-`).
* Calculator.java – linija 93 – Korišćenje rekurzije (`Calculate(numbers, operations)`) za prolazak kroz listu operacija nepotrebno opterećuje *call stack* kod dugačkih izraza; znatno čistije i bezbednije je koristiti iterativnu petlju (`while`).


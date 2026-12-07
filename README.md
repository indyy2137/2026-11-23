# Zadanie 1 – pasek, menu i nawigacja dolna

Zbuduj aplikację z rozdziału 10. Oddajesz w pięciu commitach:

1. `chore: motyw NoActionBar i Toolbar w ukladzie`
2. `feat: menu opcji z trzema pozycjami`
3. `feat: obsluga pozycji menu`
4. `feat: ekran O aplikacji ze strzalka powrotu`
5. `feat: nawigacja dolna z dwiema sekcjami`

W `README.md` odpowiedz na dwa pytania:

- **Co się stanie, jeśli w `menu_main.xml` zamienisz `app:showAsAction`
  na `android:showAsAction`?** Sprawdź w praktyce, nie zgaduj.
- **Dlaczego ostatnia linia `onOptionsItemSelected` to
  `return super.onOptionsItemSelected(item)`, a nie `return false`?**


# Zadanie 2 – pasek we własnej aplikacji

Weź **swoją aplikację dwuekranową z poprzednich zajęć** i dodaj do niej
pełną nawigację.

**Wymagania:**

1. `Toolbar` na **obu** ekranach, każdy z własnym tytułem.
2. Menu opcji na ekranie głównym: **minimum trzy pozycje**, w tym
   co najmniej jedna z ikoną i `showAsAction="ifRoom"`.
3. Ikony utworzone przez **Vector Asset**, nie pobrane z internetu.
4. Strzałka powrotu na ekranie podrzędnym, działająca.
5. Jedna pozycja menu otwiera **nowy ekran** „O aplikacji",
   jedna wykonuje **czynność** na bieżącym ekranie, jedna uruchamia
   **intencję niejawną**.
6. Tytuł ekranu podrzędnego ustawiony z kodu i **zawierający dane**
   przekazane z pierwszego ekranu – na przykład „Zamówienie: pizza".

**O co zapytam:** czym różni się `ActionBar` od `Toolbar` i skąd wiesz,
który masz w swoim projekcie.


# Zadanie 3 – ekran ustawień

Rozbuduj sekcję ustawień z nawigacji dolnej o **cztery** przełączniki:
powiadomienia, tryb ciemny, dźwięk, automatyczny zapis.

Pod nimi umieść `TextView` pokazujący na bieżąco, które opcje są włączone –
aktualizowany przy każdej zmianie, bez żadnego przycisku.

Dołóż do menu paska górnego pozycję **„Przywróć domyślne"**, która po
potwierdzeniu w `AlertDialog` ustawia wszystkie przełączniki w stan wyjściowy.

Na razie ustawienia **znikają po zamknięciu aplikacji** – to normalne
i naprawimy to na zajęciach o zapisie danych. Napisz w `README.md`, dlaczego
tak się dzieje.


# Zadanie 4 – `[bez AI]`

Bez agenta i bez czatu, wyłącznie ten materiał i dokumentacja.

Napisz aplikację **„Licznik z paskiem"**:

- `Toolbar` z tytułem „Licznik",
- duża liczba na środku ekranu,
- menu z trzema pozycjami: **„+1"** i **„−1"** jako ikony na pasku
  (`showAsAction="always"`) oraz **„Zeruj"** pod trzema kropkami,
- „Zeruj" pyta o potwierdzenie w `AlertDialog`,
- tytuł paska zmienia się na „Licznik: N" przy każdej zmianie wartości,
- licznik nie schodzi poniżej zera – przy próbie `Toast`.

Commit z prefiksem `[bez AI]`. Na następnych zajęciach opowiadasz,
co było trudniejsze: menu czy zmiana tytułu paska.
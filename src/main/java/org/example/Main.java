package org.example;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.*;


public class Main {
    public static void main(String[] args) {

        //GLOWNE 4 INTERFEJSY FUNKCYJNE

        //FUNCTION -  wez, przerob i oddaj
        //metoda: apply()
        //lambda: T -> R
        Function<String, Integer> returnLength = text -> text.length();

        Integer len = returnLength.apply("String");
        System.out.println(len);

        //Predicate - sprawdza warunek
        //metoda: test()
        //lambada: T -> boolean
        Predicate<Integer> isEven = number -> number % 2 == 0;
        boolean result = isEven.test(5);
        System.out.println(result);

        //Consumer - Bierze, wykonuje, nie zwraca
        //metoda: accept()
        //lambda: T -> void

        Consumer<String> consumer = text -> System.out.println(text.toUpperCase());
        consumer.accept("Hello");

        //Supplier - Nic nie bierze ale cos zwraca
        //metoda: get()
        //lambda: () -> T

        Supplier<String> defaultName = () -> "Adix";
        String name = defaultName.get();
        System.out.println(name);

        //poczytaj o wariantach Bi
        //np dla fucntion T -> R czyli a + 2
        //a dla biFucntion T,U -> R czyli bedzie a + b

        //ZADANIE 1:
        //
        //Predicate.
        //
        //Przygotuj warunek dla liczb całkowitych, który uzna liczbę za poprawną tylko wtedy, gdy:
        //	•	jest dodatnia,
        //	•	jest podzielna przez 2,
        //	•	nie jest większa niż 100,
        //	•	i jej ostatnia cyfra nie jest równa 0.
        //
        //Przetestuj rozwiązanie na kilku różnych liczbach.
        //Wypisz wynik sprawdzenia dla każdej z nich.
        //Na końcu wypisz tylko te liczby, które spełniły warunek.
        System.out.println("---------------");
        System.out.println("Zadanie 1");
        System.out.println();

        Predicate<Integer> calkowita = number ->
                number % 2 == 0 && number < 100 && number > 0 && number % 10 != 0;

        System.out.println(calkowita.test(5)); // f
        System.out.println(calkowita.test(-1)); // f
        System.out.println(calkowita.test(7)); // f
        System.out.println(calkowita.test(101)); // f
        System.out.println(calkowita.test(9)); // f
        System.out.println(calkowita.test(10)); // f
        System.out.println(calkowita.test(2)); // t
        System.out.println(calkowita.test(20)); // f
        System.out.println(calkowita.test(44)); // t


        //ZADANIE 2:
        //
        //Function
        //
        //Przygotuj przekształcenie dla tekstu, które dla podanego napisu zwróci informację w postaci:
        //	•	samego tekstu bez spacji z początku i końca,
        //	•	oraz liczby znaków tego tekstu.
        //
        //Przetestuj na kilku różnych napisach.
        //Dla każdego przypadku wypisz wejście i wynik działania.
        System.out.println("-------------------");
        System.out.println("Zadanie 2");
        System.out.println();

        Function<String, String> specialText = text -> {
            String textCleaned = text.trim();
            return textCleaned + ", length: " + textCleaned.length();
        };

        System.out.println(specialText.apply(" Hello "));
        System.out.println(specialText.apply(" Hello, what's up    "));

        //ZADANIE 3:
        //
        //Consumer.
        //
        //Przygotuj operację dla liczby całkowitej, która po otrzymaniu liczby wypisze:
        //	•	samą liczbę,
        //	•	informację czy jest parzysta,
        //	•	jej kwadrat,
        //	•	oraz informację czy jest większa od 50.
        //
        //Uruchom to dla kilku różnych liczb z listy.
        System.out.println("----------------------------");
        System.out.println("Zadanie 3");
        System.out.println();

        Consumer<Integer> operacjaSpecjalna = number -> {
            System.out.println("Numer: " + number);
            boolean parzysta = number % 2 == 0;
            System.out.println("Czy jest parzysta: " + parzysta);
            System.out.println("Kwadrat liczby: " + number * number);
            boolean wiekszaOd50 = number > 50;
            System.out.println("Czy jest większa od 50: " + wiekszaOd50);
        };

        operacjaSpecjalna.accept(5);
        operacjaSpecjalna.accept(50);
        operacjaSpecjalna.accept(101);

        //ZADANIE 4:
        //
        //Supplier.
        //
        //Przygotuj mechanizm zwracający losowy komunikat z kilku możliwych komunikatów.
        //Każdy komunikat ma mieć formę krótkiego statusu, np. informację o powodzeniu, błędzie albo oczekiwaniu.
        //
        //Wywołaj go kilka razy i wypisz wyniki.
        //Sprawdź, czy wyniki nie są zawsze takie same.

        System.out.println("---------------------");
        System.out.println("Zadanie 4");
        System.out.println();

        List<String> comunicate = new ArrayList<>();
        comunicate.add("Przetwarzanie");
        comunicate.add("Powodzenie");
        comunicate.add("Błąd!");

        Random random = new Random();
        Supplier<String> randomizer = () -> {
            int index = random.nextInt(comunicate.size());
            return comunicate.get(index);
        };
        System.out.println(randomizer.get());
        System.out.println(randomizer.get());
        System.out.println(randomizer.get());
        System.out.println(randomizer.get());
        System.out.println(randomizer.get());

        //ZADANIE 5:
        //
        //BiFunction<T, U, R>.
        //
        //Przygotuj rozwiązanie, które dla dwóch wartości:
        //	•	tekstu,
        //	•	oraz liczby całkowitej,
        //
        //zwróci nowy napis złożony z tylu powtórzeń tekstu, ile wskazuje liczba, ale każde powtórzenie ma być oddzielone myślnikiem.
        //
        //Przetestuj na kilku parach danych.
        //Dodatkowo obsłuż przypadek, w którym liczba jest mniejsza lub równa 0.
        //
        //Podpowiedz:
        //Do generowania losowych liczb możesz uzyc Math.random() moze ci sie przydac w zad 4

        System.out.println("--------------------");
        System.out.println("Zadanie 5");
        System.out.println();

        BiFunction<String, Integer, String> repeat = (text, number) -> {
            if (number <= 0) {
                return "0 results";
            }
            String doubledText = "";
            for (int i = 0; i < number; i++) {
                doubledText += text;
                if (i < number - 1) {
                    doubledText += "-";
                }
            }

            return doubledText;
        };
        System.out.println(repeat.apply("trala", 5));
        System.out.println(repeat.apply("lala", 0));
        System.out.println(repeat.apply("tamtam", 15));

        System.out.println("------------------");
        System.out.println("Zadanie 6 od czata");
        System.out.println();

        //Zadanie 1 — Supplier
        //Stwórz funkcję, która nie przyjmuje żadnych danych i zwraca jeden stały napis, na przykład komunikat powitalny albo nazwę miasta.
        //
        //Cel:
        //zrozumieć, że Supplier nic nie dostaje na wejściu, tylko coś oddaje.
        //
        //Masz sobie odpowiedzieć na pytanie:
        //„Jeśli funkcja nic nie dostaje, to skąd bierze wynik?”
        //Odpowiedź: ma go po prostu zwrócić sama z siebie.

        String comunicate1 = "Welcome!";
        Supplier<String> theSameText = () -> comunicate1;
        System.out.println(theSameText.get());

        System.out.println("------------------");
        System.out.println("Zadanie 7 od czata");
        System.out.println();
        //Zadanie 2 — Consumer
        //Stwórz funkcję, która przyjmuje jeden napis i go wypisuje w konsoli z jakimś dodatkiem, na przykład przed tekstem ma się pojawić słowo „Wynik:”.
        //
        //Cel:
        //zrozumieć, że Consumer coś dostaje, ale nic nie oddaje.
        //
        //Masz sobie odpowiedzieć:
        //„Czy ja chcę coś zwrócić, czy tylko coś zrobić z przekazaną wartością?”
        //Tu tylko zrobić.

        Consumer<Integer> numer = numerek -> {
            if (numerek < 0) {
                System.out.println(numerek + " jest liczbą ujemną");
            } else if (numerek > 0) {
                System.out.println(numerek + " jest liczbą dodatnią");
            } else {
                System.out.println(numerek + " jest liczbą równą 0");


            }
        };
        numer.accept(5);
        numer.accept(10);
        numer.accept(-15);
        numer.accept(0);

        System.out.println("------------------");
        System.out.println("Zadanie 8 od czata");
        System.out.println();
        //Zadanie 3 — Function
        //Stwórz funkcję, która przyjmuje jeden napis i zwraca jego długość.
        //
        //Cel:
        //zrozumieć najprostszy model: jedno wejście, jeden wynik.
        //
        //Masz sobie odpowiedzieć:
        //„Co wpada?”
        //napis
        //
        //„Co ma wyjść?”
        //liczba
        //
        //To jest bardzo czysty przykład, bo nie ma żadnych warunków, tylko zwykłe przekształcenie.

        Function<String, Integer> stringLength = text -> text.length();
        System.out.println(stringLength.apply("String"));

        System.out.println("------------------");
        System.out.println("Zadanie 9 od czata");
        System.out.println();

        //Zadanie 4 — Predicate
        //Stwórz funkcję, która przyjmuje liczbę całkowitą i sprawdza, czy jest dodatnia.
        //
        //Cel:
        //zrozumieć, że Predicate zawsze odpowiada czymś w stylu „tak albo nie”.

        Predicate<Integer> czyDodatnia = number -> number > 0;
        System.out.println(czyDodatnia.test(5));
        System.out.println(czyDodatnia.test(-1));
        System.out.println(czyDodatnia.test(10));
        System.out.println(czyDodatnia.test(0));

        System.out.println("------------------");
        System.out.println("Zadanie 10 od czata");
        System.out.println();
        //Zadanie 5 — BiFunction
        //Stwórz funkcję, która przyjmuje dwa napisy i zwraca je połączone spacją.
        //
        //Przykład logiczny:
        //pierwszy napis to imię, drugi to nazwisko, a wynik to pełne dane.
        //
        //Cel:
        //oswoić BiFunction w łatwiejszej wersji niż powtarzanie tekstu i myślniki.
        //
        //Masz sobie odpowiedzieć:
        //„Mam dwa wejścia. Co chcę z nich złożyć w jeden wynik?”
        //To jest najprostszy sens BiFunction.

        BiFunction<String, String, String> polaczoneNapisy = (imie, nazwisko) -> imie + " " + nazwisko;
        System.out.println(polaczoneNapisy.apply("Monika", "Nie"));

        System.out.println();
        System.out.println("Zadanie 11 od czata");
        System.out.println();

        //Zadanie 1 — Supplier
        //Wyobraź sobie aplikację pogodową, która po uruchomieniu ma zwrócić domyślny komunikat dnia,
        // na przykład informację w stylu „Dziś warto zabrać kurtkę”.
        String komunikatDnia = "Dziś warto zabrać kurtkę";
        Supplier<String> pogoda = () -> komunikatDnia;
        System.out.println(pogoda.get());

        System.out.println();
        System.out.println("Zadanie 12 od czata");
        System.out.println();

        //Zadanie 2 — Consumer
        //Masz numer zamówienia i chcesz go tylko elegancko wypisać w konsoli, na przykład z dopiskiem „Numer zamówienia: ...”.
        Consumer<Integer> nrZamowienia = number -> System.out.println("Numer zamówienia: " + number);
        nrZamowienia.accept(5);
        nrZamowienia.accept(10);
        nrZamowienia.accept(915);

        System.out.println();
        System.out.println("Zadanie 13 od czata");
        System.out.println();

        //Zadanie 3 — Function
        //Masz cenę produktu netto i chcesz dostać cenę brutto po doliczeniu VAT.
        //
        //Twoje zadanie:
        //stwórz funkcję, która przyjmuje jedną liczbę zmiennoprzecinkową i zwraca nową wartość powiększoną o 23%.

        Function<Double, Double> cenaBrutto = number -> number + (number * 0.23);


        System.out.println(cenaBrutto.apply(20.5));
        System.out.println(cenaBrutto.apply(11.5));
        System.out.println(cenaBrutto.apply(111.2));

        // druga opcja decimalami:

        Function<BigDecimal, BigDecimal> cenaBrutto2 = number -> {
            BigDecimal vat = new BigDecimal(0.23);
            BigDecimal cenaZVat = number.multiply(vat);
            BigDecimal brutto = number.add(cenaZVat).setScale(2, BigDecimal.ROUND_HALF_UP);


            return brutto;

        };
        System.out.println(cenaBrutto2.apply(BigDecimal.valueOf(100.00)));
        System.out.println(cenaBrutto2.apply(BigDecimal.valueOf(99.99)));
        System.out.println(cenaBrutto2.apply(BigDecimal.valueOf(1675.87)));

        System.out.println();
        System.out.println("Zadanie 14 od czata");
        System.out.println();
        //Zadanie 4 — Predicate
        //Masz hasło logowania i chcesz szybko sprawdzić, czy spełnia prosty warunek bezpieczeństwa: ma co najmniej 8 znaków.
        //
        //Twoje zadanie:
        //stwórz funkcję, która przyjmuje napis i zwraca informację, czy długość hasła jest wystarczająca.
        //
        //Utrwalasz:
        //jedno wejście, odpowiedź tylko tak albo nie.
        //
        //Pytanie kontrolne:
        //czy wynik ma być tekstem? Nie.
        //Czy ma być oceną warunku? Tak.

        Predicate<String> passwordLength = password -> password.length() >= 8;
        System.out.println(passwordLength.test("Password"));
        System.out.println(passwordLength.test("motyka"));
        System.out.println(passwordLength.test("dupa"));

        System.out.println();
        System.out.println("Zadanie 15 od czata");
        System.out.println();

        //Zadanie 5 — BiFunction
        //Masz nazwę produktu i jego cenę, i chcesz złożyć z tego jeden czytelny napis, na przykład coś w stylu: „Olej silnikowy - 129.99”.
        //
        //Twoje zadanie:
        //stwórz funkcję, która przyjmuje dwa argumenty:
        //nazwę produktu i cenę,
        //a potem zwraca jeden połączony napis w estetycznej formie.
        //
        //Utrwalasz:
        //dwa wejścia, jeden wynik.
        //
        //Pytanie kontrolne:
        //czy oba argumenty mają zostać użyte jednocześnie? Tak.
        //Czy wynik ma być jednym napisem? Tak.

        BiFunction<String, Integer, String> nazwaIcena = (nazwa1, cena1) -> "Produkt: " + nazwa1 + ", koszt: " + cena1;
        System.out.println(nazwaIcena.apply("Krzesło", 200));

        System.out.println();
        System.out.println("Zadanie 16 od czata");
        System.out.println();

        // Function + warunek wewnętrzny
        //Masz tekst reprezentujący kod rabatowy. Chcesz stworzyć funkcję, która:
        //
        //przyjmuje jeden napis,
        //
        //jeśli napis ma mniej niż 5 znaków, zwraca "Kod za krótki",
        //
        //jeśli ma od 5 do 10 znaków, zwraca ten kod zamieniony na wielkie litery,
        //
        //jeśli ma więcej niż 10 znaków, zwraca "Kod za długi".
        //
        //Tu musisz pomyśleć:
        //co jest wejściem, co jest wynikiem i kiedy zwykłe przekształcenie zamienia się w kilka możliwych wyników.

        String kodRabatowy = "Sush666";
        String kodRabatowy2 = "InterfejsyFunkcyjneToWiocha";
        String kodRabatowy3 = "dupa";

        Function<String, String> walidator = text -> {
            if (text.length() < 5) {
                return "Kod jest za krótki!";
            } else if (text.length() > 10) {
                return "Kod jest za długi!";
            } else {
                text = text.toUpperCase();
            }
            return text;
        };

        System.out.println(walidator.apply(kodRabatowy));
        System.out.println(walidator.apply(kodRabatowy2));
        System.out.println(walidator.apply(kodRabatowy3));

        System.out.println();
        System.out.println("Zadanie 17 od czata");
        System.out.println();

        //Predicate z kilkoma warunkami
        //Masz login użytkownika. Chcesz sprawdzić, czy jest poprawny. Login ma być uznany za poprawny tylko wtedy, gdy:
        //
        //ma co najmniej 6 znaków,
        //
        //nie zawiera spacji,
        //
        //zaczyna się literą.
        //
        //Masz stworzyć jedną funkcję sprawdzającą to wszystko naraz.
        //
        //Tu trzeba pomyśleć:
        //jak połączyć kilka warunków w jeden sensowny test i nie pomylić logiki.

        Predicate<String> loginValidator = login ->
                login.length() >= 6 &&
                        !login.contains(" ") &&
                        Character.isLetter(login.charAt(0));

        System.out.println(loginValidator.test("Wanda15"));
        System.out.println(loginValidator.test("15Fabian"));
        System.out.println(loginValidator.test("Wan da15"));

        System.out.println();
        System.out.println("Zadanie 18 od czata");
        System.out.println();
        //BiFunction z decyzją logiczną
        //Masz nazwę produktu i jego stan magazynowy jako liczbę sztuk. Chcesz zwrócić jeden komunikat tekstowy według zasad:
        //
        //jeśli stan wynosi 0, zwróć informację, że produkt jest niedostępny,
        //
        //jeśli stan jest od 1 do 5, zwróć informację, że zostało mało sztuk,
        //
        //jeśli stan jest większy niż 5, zwróć informację, że produkt jest dostępny.
        //
        //Przykładowo wynik ma być w stylu:
        //nazwa produktu plus odpowiedni status.
        //
        //Tu już nie wystarczy samo sklejenie dwóch rzeczy. Trzeba podjąć decyzję na podstawie liczby.

        BiFunction<String, Integer, String> stanMagazynowy = (nazwaProduktu, stan) -> {
            if (stan == 0) {
                return "Produkt: " + nazwaProduktu + " niedostępny";
            } else if (stan <= 5) {
                return "Produkt: " + nazwaProduktu + " zostały ostatnie sztuki! Ilość: " + stan;
            } else {
                return "Produkt: " + nazwaProduktu + " dostępny, pozostała ilość sztuk: " + stan;
            }
        };
        System.out.println(stanMagazynowy.apply("Bluzka z kotem", 5));
        System.out.println(stanMagazynowy.apply("Bluzka z bielikiem", 0));
        System.out.println(stanMagazynowy.apply("Bluzka z kotem", 6));


        System.out.println();
        System.out.println("Zadanie 19 od czata");
        System.out.println();
        //Function licząca cenę końcową
        //Masz cenę produktu jako liczbę. Chcesz stworzyć funkcję, która zwróci cenę końcową według takich zasad:
        //
        //jeśli cena jest mniejsza niż 100, dolicz 15 kosztu dostawy,
        //
        //jeśli cena jest od 100 do 200, dolicz 5 kosztu dostawy,
        //
        //jeśli cena jest większa niż 200, dostawa jest darmowa.
        //
        //Tu trzeba uważać na zakresy i kolejność warunków, żeby nic Ci się nie nakładało.

        Function<Integer, Integer> cenaCalkowita = cena -> {
            if (cena< 100) {
                return cena + 15;
            } else if (cena >= 100 && cena <= 200) {
                return cena + 5;
            } else {
                return cena;
            }
        };
        System.out.println(cenaCalkowita.apply(15));
        System.out.println(cenaCalkowita.apply(150));
        System.out.println(cenaCalkowita.apply(215));
        System.out.println(cenaCalkowita.apply(200));

        System.out.println();
        System.out.println("Zadanie 20 od czata");
        System.out.println();
        //BiFunction z budowaniem opisu zamówienia
        //Masz dwa argumenty:
        //nazwę produktu i liczbę zamówionych sztuk.
        //
        //Masz zwrócić pełny opis zamówienia według zasad:
        //
        //jeśli liczba sztuk jest mniejsza lub równa 0, zwróć komunikat o błędnej liczbie,
        //
        //jeśli liczba sztuk wynosi 1, zwróć komunikat w liczbie pojedynczej,
        //
        //jeśli liczba sztuk jest większa niż 1, zwróć komunikat w liczbie mnogiej.
        //
        //Czyli wynik ma się różnić nie tylko liczbą, ale też sensem zdania.
        //
        //To zadanie jest dobre, bo zmusza do myślenia:
        //nie tylko skleić dane, ale jeszcze dopasować komunikat do sytuacji.

        BiFunction<String, Integer,String> opisZamowienia = (nazwaProduktu, liczba) -> {
            if (liczba <= 0) {
                return "Błędna liczba!";
            } else if (liczba== 1) {
                return nazwaProduktu + " w ilości jednej sztuki";
            } else {
                return nazwaProduktu + " w ilości "  + liczba + " sztuk";
            }
        };

        System.out.println(opisZamowienia.apply("Stół", 0));
        System.out.println(opisZamowienia.apply("Wiertarka", 1));
        System.out.println(opisZamowienia.apply("Szminka", 2));



//        Order order = new Order();
//        processOrder(order,true, false, false, true, true,
//                true, 2, "Format"); //TO JEST ZLE!

        //PODEJSCIE Z INTERFEJSEM FUNKCYJNYM
//        processOrder1(order, o -> {sendEmail(o); logToFile(o); sendSms(o)});

    }


    public static void processOrder(Order order, boolean sendEmail, boolean sendSms, boolean logToFile, boolean notifyWarehouse, boolean generateInvoice,
                                    boolean applyDiscount, int processingMode, String outputFormat) {
        order.validate();
        order.save();
//        if(sendEmail) sendEmail();
//        if(sendSms) sendSms();
//        if(logToFile) logToFile();
//        ...
        if (processingMode == 1) {
            //handleModeOne(order)
        } else if (processingMode == 2) {
            //to cos tam innego
        }
    }

    public static void processOrder1(Order order, Consumer<Order> postProcessing) {
        order.validate();
        order.save();
        postProcessing.accept(order);
    }


    void sendEmail() {
    }
}
package Model;

import java.io.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class main {
    private static final String PLIK_DANYCH = "dane.bin";

    public static void main(String[] args) {
        wczytajDane();
        Scanner scanner = new Scanner(System.in);
        boolean programDziala = true;

        while (programDziala) {

            System.out.println("\n=== SYSTEM ZARZADZANIA SILOWNIA ===");
            System.out.println("1. Wyswietl wszystkich klubowiczow");
            System.out.println("2. Dodaj nowego klubowicza");
            System.out.println("3. Usun klubowicza");
            System.out.println("4. Dodaj certyfikat klubowiczowi");
            System.out.println("5. Usun certyfikat klubowiczowi");
            System.out.println("6. Zmien minimalny wiek w systemie (Aktualnie: " + Klubowicz.getMinWiek() + ")");
            System.out.println("7. Zmien numer szafki klubowicza");
            System.out.println("8. Znajdz klubowiczow po certyfikacie");
            System.out.println("9. Oblicz staz klubowicza");
            System.out.println("10. Zapisz i zamknij program");
            System.out.print("Wybierz opcje: ");

            String wybor = scanner.nextLine();

            try {
                switch (wybor) {
                    case "1":
                        System.out.println("\n--- LISTA KLUBOWICZOW ---");
                        List<Klubowicz> wszyscy = ObjectPlus.getExtent(Klubowicz.class);
                        if (wszyscy.isEmpty()) {
                            System.out.println("Brak klubowiczow w systemie.");
                        } else {
                            for (Klubowicz k : wszyscy) {
                                System.out.println(k);
                                System.out.println("-------------------------");
                            }
                        }
                        break;

                    case "2":
                        System.out.println("\n--- DODAWANIE KLUBOWICZA ---");
                        System.out.print("Imie: ");
                        String imie = scanner.nextLine();

                        System.out.print("Nazwisko: ");
                        String nazwisko = scanner.nextLine();

                        System.out.print("Wiek: ");
                        int wiek = Integer.parseInt(scanner.nextLine());

                        System.out.print("Numer szafki (zostaw puste jesli brak): ");
                        String szafkaWejscie = scanner.nextLine();
                        Integer szafka = szafkaWejscie.isEmpty() ? null : Integer.parseInt(szafkaWejscie);

                        System.out.print("Ulica (Adres): ");
                        String ulica = scanner.nextLine();

                        System.out.print("Miasto (Adres): ");
                        String miasto = scanner.nextLine();

                        System.out.print("Kod pocztowy (Adres): ");
                        String kod = scanner.nextLine();

                        Adres adres = new Adres(ulica, miasto, kod);
                        new Klubowicz(imie, nazwisko, wiek, LocalDate.now(), szafka, adres);

                        System.out.println("Dodano nowego klubowicza.");
                        break;

                    case "3":
                        System.out.println("\n--- USUWANIE KLUBOWICZA ---");
                        System.out.print("Podaj nazwisko klubowicza do usuniecia: ");
                        String nazwiskoDoUsuniecia = scanner.nextLine();

                        if (Klubowicz.usunPoNazwisku(nazwiskoDoUsuniecia)) {
                            System.out.println("Usunieto klubowicza.");
                        } else {
                            System.out.println("Nie znaleziono klubowicza o podanym nazwisku.");
                        }
                        break;

                    case "4":
                        System.out.println("\n--- DODAWANIE CERTYFIKATU ---");
                        System.out.print("Podaj nazwisko klubowicza: ");
                        String nazwiskoDoCertyfikatu = scanner.nextLine();

                        Klubowicz doCertyfikatu = Klubowicz.znajdzPoNazwisku(nazwiskoDoCertyfikatu);

                        if (doCertyfikatu != null) {
                            System.out.print("Podaj nazwe certyfikatu: ");
                            String certyfikat = scanner.nextLine();
                            doCertyfikatu.setCertyfikaty(certyfikat);
                            System.out.println("Dodano certyfikat.");
                        } else {
                            System.out.println("Nie znaleziono klubowicza o podanym nazwisku.");
                        }
                        break;

                    case "5":
                        System.out.println("\n--- USUWANIE CERTYFIKATU ---");
                        System.out.print("Podaj nazwisko klubowicza: ");
                        String nazwiskoOdCertyfikatu = scanner.nextLine();

                        Klubowicz odCertyfikatu = Klubowicz.znajdzPoNazwisku(nazwiskoOdCertyfikatu);

                        if (odCertyfikatu != null) {
                            System.out.print("Podaj nazwe certyfikatu do usuniecia: ");
                            String certyfikatDoUsuniecia = scanner.nextLine();
                            odCertyfikatu.delCertyfikat(certyfikatDoUsuniecia);
                            System.out.println("Usunieto certyfikat.");
                        } else {
                            System.out.println("Nie znaleziono klubowicza o podanym nazwisku.");
                        }
                        break;

                    case "6":
                        System.out.println("\n--- ZMIANA MINIMALNEGO WIEKU ---");
                        System.out.print("Podaj nowy minimalny wiek: ");
                        int nowyWiek = Integer.parseInt(scanner.nextLine());
                        Klubowicz.setMinWiek(nowyWiek);
                        System.out.println("Zmieniono minimalny wiek w systemie na: " + nowyWiek);
                        break;

                    case "7":
                        System.out.println("\n--- ZMIANA NUMERU SZAFKI ---");
                        System.out.print("Podaj nazwisko klubowicza: ");
                        String nazwiskoSzafka = scanner.nextLine();

                        Klubowicz klubowiczSzafka = Klubowicz.znajdzPoNazwisku(nazwiskoSzafka);

                        if (klubowiczSzafka != null) {
                            System.out.print("Podaj nowy numer szafki (zostaw puste, aby usunac szafke): ");
                            String nowaSzafkaStr = scanner.nextLine();
                            Integer nowaSzafka = nowaSzafkaStr.isEmpty() ? null : Integer.parseInt(nowaSzafkaStr);
                            klubowiczSzafka.setNumerSzafki(nowaSzafka);
                            System.out.println("Zmieniono numer szafki.");
                        } else {
                            System.out.println("Nie znaleziono klubowicza o podanym nazwisku.");
                        }
                        break;

                    case "8":
                        System.out.println("\n--- WYSZUKIWANIE PO CERTYFIKACIE ---");
                        System.out.print("Podaj nazwe certyfikatu: ");
                        String szukanyCertyfikat = scanner.nextLine();

                        List<Klubowicz> znalezieni = Klubowicz.znajdzKlubowiczaZCertyfikatem(szukanyCertyfikat);

                        if (znalezieni.isEmpty()) {
                            System.out.println("Nie znaleziono klubowiczow z tym certyfikatem.");
                        } else {
                            for (Klubowicz k : znalezieni) {
                                System.out.println(k);
                                System.out.println("-------------------------");
                            }
                        }
                        break;

                    

                    case "9":
                        System.out.println("\n--- OBLICZANIE STAZU KLUBOWICZA ---");
                        System.out.print("Podaj nazwisko klubowicza: ");
                        String nazwiskoStaz = scanner.nextLine();

                        Klubowicz klubowiczStaz = Klubowicz.znajdzPoNazwisku(nazwiskoStaz);

                        if (klubowiczStaz != null) {
                            long staz = klubowiczStaz.getStazWDniach();
                            System.out.println("Klubowicz jest w klubie od " + staz + " dni.");
                        } else {
                            System.out.println("Nie znaleziono klubowicza o podanym nazwisku.");
                        }
                        break;
                        
                    case "10":
                        zapiszDane();
                        programDziala = false;
                        break;

                    default:
                        System.out.println("Nieprawidlowy wybor. Sprobuj ponownie.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Blad: Wprowadzono nieprawidlowa wartosc liczbowa.");
            } catch (Exception e) {
                System.out.println("Blad: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void wczytajDane() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(PLIK_DANYCH))) {
            ObjectPlus.readExtents(in);
            System.out.println("Zaladowano zapisane dane systemu.");
        } catch (FileNotFoundException e) {
            System.out.println("System uruchomiony po raz pierwszy - brak pliku z danymi.");
        } catch (Exception e) {
            System.out.println("Wystapil problem podczas ladowania danych: " + e.getMessage());
        }
    }

    private static void zapiszDane() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(PLIK_DANYCH))) {
            ObjectPlus.writeExtents(out);
            System.out.println("Poprawnie zapisano dane systemu.");
        } catch (Exception e) {
            System.out.println("Wystapil problem podczas zapisu danych: " + e.getMessage());
        }
    }
}
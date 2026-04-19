package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Klubowicz extends ObjectPlus{

    private String imie;
    private String nazwisko;
    private Integer wiek;
    private LocalDate dataZapisu;
    private Integer numerSzafki;
    private Adres adres;
    private List<String> certyfikaty = new ArrayList<>();
    private static Integer minWiek = 16;
    


    public Klubowicz(String imie, String nazwisko, Integer wiek,  LocalDate dataZapisu, Integer numerSzafki, Adres adres) {
        super();
        if(imie == null || imie.isEmpty()){
            throw new IllegalArgumentException("Imie nie moze byc pusta");
        }
        if(nazwisko == null || nazwisko.isEmpty()){
            throw new IllegalArgumentException("Nazwisko nie moze byc puste");
        }
        if(wiek == null){
            throw new IllegalArgumentException("Wiek pocztowy nie moze byc pusty");
        }
        if(dataZapisu == null){
            throw new IllegalArgumentException("Data doalczenia pocztowy nie moze byc pusty");
        }
        if(adres == null){
            throw new IllegalArgumentException("Adres pocztowy nie moze byc pusty");
        }
        if (wiek < minWiek) {
            throw new IllegalArgumentException("Wiek klienta nie moze byc mniejszy niz dopuszczalny w systemie: " + minWiek);
        }
        if (numerSzafki != null && numerSzafki <= 0) {
            throw new IllegalArgumentException("Numer szafki musi byc wiekszy od zera.");
        }           

        this.wiek = wiek;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.dataZapisu = dataZapisu;
        this.numerSzafki = numerSzafki;
        this.adres = adres;


    }
    public static void setMinWiek(Integer nowyWiek) {
        if(nowyWiek < 16){
            throw new IllegalArgumentException("Minimalny wiek musi byc powyzej 16 roku zycia");
        }else {
            minWiek = nowyWiek;
        }
    }

    public Integer getNumerSzafki() {
        return numerSzafki;
    }

    public LocalDate getDataZapisu() {
        return dataZapisu;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getImie() {
        return imie;
    }

    public Adres getAdres() {
        return adres;
    }


    public static List<Klubowicz> znajdzKlubowiczaZCertyfikatem(String nazwaCertyfikatu){
        List<Klubowicz> klubowiczZnaleziony = new ArrayList<>();
        for(Klubowicz k :  ObjectPlus.getExtent(Klubowicz.class) ){
            if (k.getCertyfikaty().contains(nazwaCertyfikatu)) {
                klubowiczZnaleziony.add(k);
            }
        }
        return klubowiczZnaleziony;

    }

    public void setCertyfikaty(String certyfikat) {
        if(certyfikat == null || certyfikat.isEmpty()){
            throw new IllegalArgumentException("Certyfikat nie moze byc pusty");
        }else {
            this.certyfikaty.add(certyfikat);
        }
    }

    public void setNumerSzafki(Integer numerSzafki) {
        if (numerSzafki != null && numerSzafki <= 0) {
            throw new IllegalArgumentException("Numer szafki musi byc wiekszy od zera.");
        }
        this.numerSzafki = numerSzafki;
    }

    public void setCertyfikaty(String certyfikat, String poziom) {
        if (certyfikat == null || certyfikat.isEmpty()) {
            throw new IllegalArgumentException("Certyfikat nie moze byc pusty");
        } else {
            this.certyfikaty.add(certyfikat + " [" + poziom + "]");
        }
    }
    public void delCertyfikat(String certyfikat) {
        if(!certyfikaty.contains(certyfikat)){
            throw new IllegalArgumentException("Brak danego certyfikatu - nieporpawna nazwa");

        }else {
            certyfikaty.remove(certyfikat);
        }
    }
    public static Klubowicz znajdzPoNazwisku(String nazwisko) {
    for (Klubowicz k : ObjectPlus.getExtent(Klubowicz.class)) {
        if (k.getNazwisko().equalsIgnoreCase(nazwisko)) {
            return k;
        }
    }
    return null;
}
    public static boolean usunPoNazwisku(String nazwisko) {
    Klubowicz znaleziony = znajdzPoNazwisku(nazwisko);
    if (znaleziony != null) {
        znaleziony.delFromExtent();
        return true;
    }
    return false;
}
    public List<String> getCertyfikaty() {
        return new ArrayList<>(certyfikaty);
    }
    public static Integer getMinWiek() {
        return minWiek;
    }

    public long getStazWDniach() {
        return java.time.temporal.ChronoUnit.DAYS.between(this.dataZapisu, LocalDate.now());
    }

    @Override
    public String toString() {
        return "Imie : " + imie + "\nNazwisko :  " + nazwisko + "\nWiek : " + wiek + " \nData dolaczenia :  " + dataZapisu + "\nNumer szafki :  " + (numerSzafki == null ? "brak zajetej szafki" : numerSzafki) + " \nAdres :  " + adres + "\nJak dlugo dni jest klientem: " + getStazWDniach();
    }

}

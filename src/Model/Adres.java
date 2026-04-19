package Model;

import java.io.Serializable;

public class Adres implements Serializable {

    private String ulica;
    private String miasto;
    private String kodPocztowy;

    public Adres(String ulica, String miasto, String kodPocztowy) {
        if(ulica == null || ulica.isEmpty()){
            throw new IllegalArgumentException("Ulica nie moze byc pusta");
        }
        if(miasto == null || miasto.isEmpty()){
            throw new IllegalArgumentException("Miasto nie moze byc puste");
        }
        if(kodPocztowy == null || kodPocztowy.isEmpty()){
            throw new IllegalArgumentException("Kod pocztowy nie moze byc pusty");
        }
        this.ulica = ulica;
        this.miasto = miasto;
        this.kodPocztowy = kodPocztowy;
    }


    public String getKodPocztowy() {
        return kodPocztowy;
    }

    public String getMiasto() {
        return miasto;
    }

    public String getUlica() {
        return ulica;
    }

    @Override
    public String toString() {
        return ulica + ", " + kodPocztowy + " " + miasto;
    }
}


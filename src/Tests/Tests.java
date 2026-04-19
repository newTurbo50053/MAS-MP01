package Tests;

import Model.Adres;
import Model.Klubowicz;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Tests {

    private Adres adres;
    private Klubowicz klubowicz;

    @BeforeEach
    void setUp() {
        Klubowicz.setMinWiek(16);
        adres = new Adres("MOGTOWN", "Warszawa", "67-001");
        klubowicz = new Klubowicz("Jan", "Karp", 25, LocalDate.now(), 10, adres);
    }

    @Test
    void testConstructorAndGetters() {
        assertAll(
                () -> assertEquals("Jan", klubowicz.getImie()),
                () -> assertEquals("Karp", klubowicz.getNazwisko()),
                () -> assertEquals(LocalDate.now(), klubowicz.getDataZapisu()),
                () -> assertEquals(10, klubowicz.getNumerSzafki()),
                () -> assertEquals(adres, klubowicz.getAdres()),
                () -> assertTrue(klubowicz.getCertyfikaty().isEmpty())
        );
    }

    @Test
    void testConstructorThrowsExceptionOnInvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Klubowicz("Anna", "Nowak", 15, LocalDate.now(), 12, adres);
        });
    }

    @Test
    
    void testConstructorThrowsExceptionOnNullValues() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Klubowicz(null, "Nowak", 20, LocalDate.now(), 12, adres);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Klubowicz("Anna", "Nowak", 20, LocalDate.now(), 12, null);
        });
    }

    @Test
    void testSetMinWiek() {
        Klubowicz.setMinWiek(18);
        assertEquals(18, Klubowicz.getMinWiek());

        assertThrows(IllegalArgumentException.class, () -> {
            new Klubowicz("Anna", "Nowak", 17, LocalDate.now(), 12, adres);
        });
    }

    @Test
    void testSetNumerSzafki() {
        klubowicz.setNumerSzafki(20);
        assertEquals(20, klubowicz.getNumerSzafki());

        klubowicz.setNumerSzafki(null);
        assertNull(klubowicz.getNumerSzafki());

        assertThrows(IllegalArgumentException.class, () -> {
            klubowicz.setNumerSzafki(-5);
        });
    }

    @Test
    void testSetCertyfikatySingle() {
        klubowicz.setCertyfikaty("Trener Personalny");
        List<String> certyfikaty = klubowicz.getCertyfikaty();
        assertEquals(1, certyfikaty.size());
        assertTrue(certyfikaty.contains("Trener Personalny"));
    }

    @Test
    void testSetCertyfikatyWithLevel() {
        klubowicz.setCertyfikaty("Trener", "Senior");
        List<String> certyfikaty = klubowicz.getCertyfikaty();
        assertEquals(1, certyfikaty.size());
        assertTrue(certyfikaty.contains("Trener [Senior]"));
    }

    @Test
    void testDelCertyfikat() {
        klubowicz.setCertyfikaty("Joga");
        klubowicz.delCertyfikat("Joga");
        assertTrue(klubowicz.getCertyfikaty().isEmpty());

        assertThrows(IllegalArgumentException.class, () -> {
            klubowicz.delCertyfikat("Nieistniejacy Certyfikat");
        });
    }

    @Test
    void testGetStazWDniach() {
        Adres adres2 = new Adres("Lesna", "Krakow", "30-002");
        Klubowicz staryKlubowicz = new Klubowicz("Piotr", "Zyla", 30, LocalDate.now().minusDays(5), 15, adres2);
        assertEquals(5, staryKlubowicz.getStazWDniach());
    }

    @Test
    void testZnajdzKlubowiczaZCertyfikatem() {
        klubowicz.setCertyfikaty("Crossfit");
        List<Klubowicz> znalezieni = Klubowicz.znajdzKlubowiczaZCertyfikatem("Crossfit");

        assertFalse(znalezieni.isEmpty());
        assertTrue(znalezieni.contains(klubowicz));
    }
}
package tv.inditv.home;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** The Gujarati calendar against dates from printed panchangs. */
public class PanchangTest {

    @Test public void printedDates() {
        check(2025, 10, 22, "Kartak Sud Ekam", "Bestu Varas · New Year");
        check(2025, 10, 20, "Aso Vad Chaudas", "Diwali");
        check(2025, 8, 16, "Shravan Vad Atham", "Janmashtami");
        check(2025, 8, 9, "Shravan Punam", "Raksha Bandhan");
        check(2025, 9, 22, "Aso Sud Ekam", "Navratri · Day 1");
        check(2025, 10, 2, "Aso Sud Dasham", "Dussehra");
        check(2026, 2, 15, "Maha Vad Teras", "Maha Shivratri");
        check(2026, 3, 3, "Fagan Punam", "Holi");
        check(2026, 3, 4, "Fagan Vad Ekam", "Dhuleti");
        check(2026, 1, 14, null, "Uttarayan");
        check(2026, 11, 8, "Aso Vad Chaudas", "Diwali");
        check(2026, 11, 10, "Kartak Sud Ekam", "Bestu Varas · New Year");
        check(2026, 5, 20, "Adhik Jeth Sud Choth", "");
    }

    @Test public void gujaratiLabelForBestuVaras() {
        Panchang.Day ny = Panchang.day(2026, 10, 10);
        assertEquals("કારતક સુદ એકમ", ny.labelGu());
        assertEquals("વિ.સં. ૨૦૮૩", ny.samvatGu());
        assertEquals("બેસતું વર્ષ", ny.festivalGu());
    }

    @Test public void gujaratiDigits() {
        assertEquals("૨૦૮૩", Panchang.digitsGu(2083));
    }

    /** Sunset in Ahmedabad on 10 Nov 2026 is 5:57 PM; the aarti that evening is 6:05. */
    @Test public void ahmedabadSunsetAndAarti() {
        int set = Panchang.sunMinutes(2026, 10, 10, false);
        assertTrue("sunset " + set, Math.abs(set - (17 * 60 + 57)) <= 2);
        Family.Auto aarti = null;
        for (Family.Auto a : Family.AUTO) if ("auto.aarti".equals(a.id)) aarti = a;
        assertTrue(aarti != null);
        int rounded = aarti.minuteOn(2026, 10, 10);
        assertEquals((set + Family.AARTI_AFTER_SUNSET) / 5 * 5, rounded);
        assertEquals(18 * 60 + 5, rounded);
    }

    private static void check(int y, int m, int d, String label, String festival) {
        Panchang.Day day = Panchang.day(y, m - 1, d);
        String got = day.festival == null ? "" : day.festival.name;
        if (label != null) assertEquals(y + "-" + m + "-" + d, label, day.label());
        assertEquals(y + "-" + m + "-" + d, festival, got);
    }
}

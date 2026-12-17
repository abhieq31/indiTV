package tv.inditv.home;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** Rules that decide the home row, without a TV. */
public class FamilyRulesTest {

    @Test public void simpleHomeOpensOnWeekendsAndHolidays() {
        assertTrue(Family.simpleHome(true, false));
        assertFalse(Family.simpleHome(true, true));
        assertFalse(Family.simpleHome(false, false));
        assertFalse(Family.simpleHome(false, true));
    }

    @Test public void videoIdFromAWatchLink() {
        assertEquals("LUx8wlA_dk8", Family.videoId(Family.HANUMAN_CHALISA));
        assertNull(Family.videoId(Family.NEWS));
    }

    @Test public void placeStaysInsideIndia() {
        double lat = Family.lat, lon = Family.lon;
        try {
            Family.usePlace("21.17,72.83");
            assertEquals(21.17, Family.lat, 0.001);
            assertEquals(72.83, Family.lon, 0.001);
            Family.usePlace("1,1");
            assertEquals(21.17, Family.lat, 0.001);
            Family.usePlace("not-a-place");
            assertEquals(21.17, Family.lat, 0.001);
        } finally {
            Family.lat = lat;
            Family.lon = lon;
        }
    }

    @Test public void nightPoolAddsTheYoungOnesOnlyWhenEveryoneIsHome() {
        List<Family.Card> weekday = Family.poolFor(3, false);
        List<Family.Card> holiday = Family.poolFor(3, true);
        List<Family.Card> morning = Family.poolFor(0, true);
        assertFalse(weekday.contains(Family.AOT));
        assertTrue(holiday.contains(Family.AOT));
        assertTrue(holiday.contains(Family.NAVAL));
        assertTrue(holiday.contains(Family.NEWS));
        assertFalse(morning.contains(Family.AOT));
        assertTrue(morning.contains(Family.HANUMAN_CHALISA));
    }
}

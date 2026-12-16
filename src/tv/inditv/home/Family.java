package tv.inditv.home;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * Everything personal about this TV lives in this one file: who watches what, and when.
 *
 * Edit it on github.com (pencil icon), commit, and GitHub builds a new indiTV release. The TV
 * offers the update by itself within 12 hours, or straight away from indiTV Settings > About >
 * Check for updates. No computer needed.
 *
 * To play one exact video instead of a YouTube search, put its link in the {@code video} field,
 * e.g. "https://www.youtube.com/watch?v=XXXXXXXXXXX" (copy it from Share > Copy link on your phone).
 */
final class Family {

    // ------------------------------------------------------------------ what to watch

    static final String YOUTUBE = "com.google.android.youtube.tv";

    /** Shown in the greeting: "Good evening, Patel family". */
    static final String FAMILY_NAME = "Patel";

    /** One card in the "Right now" row. */
    static final class Card {
        final String id, title, subtitle, who;
        /** YouTube search, used when {@link #video} is empty. */
        final String query;
        /** Exact YouTube link to play; "" to use {@link #query}. */
        final String video;
        /** HDMI port number to switch to (1 = HDMI 1), or 0. */
        final int hdmi;
        /** Apps to try first, in order (e.g. Crunchyroll for anime), before falling back. */
        final String[] apps;
        /** Wallpaper (assets/wallpapers/NAME.jpg) used as the card picture, or null for a colour. */
        final String art;
        final int color;
        /**
         * A YouTube channel handle ("@TV9GujaratiNews") whose live stream (or newest video) the card
         * plays; indiTV looks it up each time Home opens, so news is always today's. "" if none.
         */
        String channel = "";
        /** 'P' prayer, 'T' talk, 'E' everything else: used to notice the family's habits (see Stats). */
        char kind = 'E';

        Card live(String handle) {
            channel = handle;
            return this;
        }

        Card(String id, String title, String subtitle, String who, String query, String video,
             int hdmi, String[] apps, String art, int color) {
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.who = who;
            this.query = query;
            this.video = video;
            this.hdmi = hdmi;
            this.apps = apps;
            this.art = art;
            this.color = color;
        }
    }

    private static final String[] NONE = {};
    /** For {@code apps}: open Google TV's search for the card's words (it lists every app that has them). */
    private static final String[] GOOGLE_SEARCH = {"google-search"};

    // Cards with a video play that exact video with one press and show its own YouTube thumbnail.
    // Cards with a search open YouTube's results and show the app's own banner.
    static final Card HANUMAN_CHALISA = new Card("chalisa", "Shree Hanuman Chalisa", "Hariharan · T-Series Bhakti Sagar", "Mummy",
            "hanuman chalisa", "https://www.youtube.com/watch?v=LUx8wlA_dk8", 0, NONE, null, 0xFFB5651D);
    static final Card MORNING_AARTI = new Card("morning", "Om Jai Jagdish Hare", "Anuradha Paudwal · Morning aarti", "Mummy",
            "om jai jagdish hare aarti", "https://www.youtube.com/watch?v=3ucCEjXS9n8", 0, NONE, null, 0xFFC98A2B);
    static final Card BHAJAN = new Card("bhajan", "Krishna Bhajans", "Hun To Vari Re Girdharlal · Non-stop", "Mummy",
            "gujarati krishna bhajan", "https://www.youtube.com/watch?v=YuvUv8KDYGA", 0, NONE, null, 0xFF7A4E9C);
    static final Card ADHYASHAKTI = new Card("aarti", "Jay Adhyashakti Aarti", "Kinjal Dave · Ambe Maa aarti", "Everyone · 7 PM",
            "jay adhyashakti aarti", "https://www.youtube.com/watch?v=SU8aghkgeCQ", 0, NONE, null, 0xFFD9822B);
    static final Card NEWS = new Card("news", "News on Tata Play", "Set-top box · HDMI 1", "Papa & Dada · 8:30 PM",
            "", "", 1, NONE, null, 0xFF1F5FA8);
    static final Card GUJARATI_NEWS = new Card("gjnews", "Gujarati News Live", "YouTube", "Papa & Dada",
            "gujarati news live", "", 0, NONE, null, 0xFF2D6E8E);
    static final Card GUJARATI_FUN = new Card("gujarati", "Rang Chhe Rajja", "Siddharth Randeria · Comedy natak", "Papa & Dada",
            "gujarati comedy natak", "https://www.youtube.com/watch?v=oieLUJIyT0Y", 0, NONE, null, 0xFF3C7A55);
    static final Card GUJARATI_SONGS = new Card("songs", "Killol Nonstop Garba", "Kinjal Dave · Gujarati songs", "Everyone",
            "gujarati songs", "https://www.youtube.com/watch?v=XN5MYcku-wQ", 0, NONE, null, 0xFF9C4A6B);
    static final Card AOT = new Card("aot", "Attack on Titan", "Anime", "Little brother",
            "attack on titan", "", 0, new String[]{"com.crunchyroll.crunchyroid", "com.netflix.ninja"}, null, 0xFF5A3A2E);
    static final Card SHORTS = new Card("shorts", "YouTube Shorts", "YouTube", "Little brother",
            "", "https://www.youtube.com/shorts", 0, NONE, null, 0xFFCC2B2B);
    static final Card NETFLIX = new Card("netflix", "Netflix", "Movies & series", "Everyone",
            "", "", 0, new String[]{"com.netflix.ninja"}, null, 0xFF8E1B1F);
    static final Card FAMILY_MOVIE = new Card("movie", "Movie Night", "JioHotstar", "Everyone",
            "", "", 0, new String[]{"in.startv.hotstar", "in.startv.hotstar.dplus.tv", "com.jio.media.ondemand"}, null, 0xFF6E3B8C);
    /** Opens the Darshan screensaver straight away, for when guests are in the room. */
    static final Card DARSHAN = new Card("darshan", "Darshan", "Devotional screensaver", "For guests",
            "", "", 0, NONE, "night-vishnu-among-the-stars", 0xFF2A2350);

    static final Card ASHAPURA = new Card("ashapura", "Aashapura Maa Aarti", "Hemant Chauhan · Utaro Aarti", "Everyone",
            "ashapura maa aarti", "https://www.youtube.com/watch?v=sOQejx9us8U", 0, NONE, null, 0xFFB03A2E);
    static final Card SUNDARKAND = new Card("sundarkand", "Sampoorna Sundarkand", "Ashwin Kumar Pathak", "Mummy",
            "sundarkand", "https://www.youtube.com/watch?v=EQn9Yzy0jq8", 0, NONE, null, 0xFFB5651D);
    static final Card KATHA = new Card("katha", "Ram Katha · Morari Bapu", "Gujarati prasang · Chitrakutdham", "Everyone",
            "morari bapu ram katha", "https://www.youtube.com/watch?v=WXWgTI0cpXw", 0, NONE, null, 0xFF7A4E9C);
    static final Card TV9 = new Card("tv9", "TV9 Gujarati", "Live news", "Papa & Dada",
            "", "https://www.youtube.com/@TV9GujaratiNews/live", 0, NONE, null, 0xFF1F5FA8).live("@TV9GujaratiNews");
    static final Card SANDESH = new Card("sandesh", "Sandesh News", "Live news", "Papa & Dada",
            "", "https://www.youtube.com/@SandeshNewsTV/live", 0, NONE, null, 0xFF2D6E8E).live("@SandeshNewsTV");

    // Brain gym: thoughtful talks in Gujarati, from the speakers' own channels.
    static final Card JV_SENIORS = new Card("jv-seniors", "Nivrutti Pachhini Niraant", "Jay Vasavada", "Papa, Mummy, Dada, Ba",
            "jay vasavada", "https://www.youtube.com/watch?v=-6oESgxTIMQ", 0, NONE, null, 0xFF2D6E8E);
    static final Card JV_ART = new Card("jv-art", "Art and the Mind", "Jay Vasavada", "Everyone",
            "jay vasavada", "https://www.youtube.com/watch?v=dLiY1e07pk4", 0, NONE, null, 0xFF2D6E8E);
    static final Card GITA = new Card("gita", "Bhagavad Gita in Gujarati", "Chapter 12 · Bhakti Yoga", "Everyone",
            "bhagavad gita gujarati", "https://www.youtube.com/watch?v=8YIN_Pw3svY", 0, NONE, null, 0xFF7A4E9C);

    // More of the best: sung and spoken classics, and clean Gujarati humour.
    static final Card GAYATRI = new Card("gayatri", "Gayatri Mantra · 108", "Anuradha Paudwal", "Everyone",
            "gayatri mantra 108", "https://www.youtube.com/watch?v=nwRoHC83wx0", 0, NONE, null, 0xFFC98A2B);
    static final Card VAISHNAV_JAN = new Card("vaishnavjan", "Vaishnav Jan To", "Lata Mangeshkar · Narsinh Mehta", "Everyone",
            "vaishnav jan to", "https://www.youtube.com/watch?v=2Nls0ObfCWE", 0, NONE, null, 0xFF7A4E9C);
    static final Card SHRINATHJI = new Card("shrinathji", "Shrinathji Dhun", "Shri Krishna Sharanam Mama", "Everyone",
            "shrinathji dhun", "https://www.youtube.com/watch?v=6ZctKVSkjAQ", 0, NONE, null, 0xFF2A2350);
    static final Card SHAHBUDDIN = new Card("shahbuddin", "Hasya Sammelan", "Shahbuddin Rathod", "Everyone",
            "shahbuddin rathod", "https://www.youtube.com/watch?v=IGIiuOXQo5Q", 0, NONE, null, 0xFF3C7A55);
    static final Card MAYABHAI = new Card("mayabhai", "Lok Dayro · Hasya Ras", "Mayabhai Ahir", "Everyone",
            "mayabhai ahir dayro", "https://www.youtube.com/watch?v=N6FPffM-Z24", 0, NONE, null, 0xFF3C7A55);
    /** For the young ones, on weekends. */
    static final Card NAVAL = new Card("naval", "How to Get Rich", "Naval Ravikant", "The young ones",
            "naval ravikant", "https://www.youtube.com/watch?v=1-TZqOsVCNM", 0, NONE, null, 0xFF22252B);

    static {
        for (Card c : new Card[]{HANUMAN_CHALISA, MORNING_AARTI, BHAJAN, ADHYASHAKTI, ASHAPURA, SUNDARKAND,
                GAYATRI, VAISHNAV_JAN, SHRINATHJI}) c.kind = 'P';
        for (Card c : new Card[]{KATHA, GITA, JV_SENIORS, JV_ART, NAVAL}) c.kind = 'T';
    }

    /** The YouTube video id in a card's link ("LUx8wlA_dk8"), or null. */
    static String videoId(Card card) {
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("[?&]v=([A-Za-z0-9_-]{11})").matcher(card.video);
        return m.find() ? m.group(1) : null;
    }

    /** The app whose own banner stands for a card that has no video thumbnail, or null. */
    static String appFor(Context c, Card card) {
        PackageManager pm = c.getPackageManager();
        for (String pkg : card.apps) if (installed(pm, pkg)) return pkg;
        if (card.apps.length == 0 && (!card.query.isEmpty() || !card.video.isEmpty())) return YOUTUBE;
        return null;
    }

    /** A part of the day and the cards that come first in it. Times are 24-hour, start inclusive. */
    private static final class Slot {
        final int from, to; // minutes after midnight
        final String name;
        final Card[] cards;

        Slot(int fromH, int fromM, int toH, int toM, String name, Card... cards) {
            this.from = fromH * 60 + fromM;
            this.to = toH * 60 + toM;
            this.name = name;
            this.cards = cards;
        }

        boolean has(int m) {
            int f = from, t = to;
            // The afternoon ends, and the evening aarti begins, 45 minutes before sunset; the
            // evening lasts until at least an hour after the aarti.
            int dusk = sunsetToday() - 45, after = sunsetToday() + AARTI_AFTER_SUNSET + 60;
            if (this == DAY[1]) t = dusk;
            if (this == DAY[2]) { f = dusk; t = Math.max(to, after); }
            if (this == DAY[3]) f = Math.max(from, after);
            return f <= t ? m >= f && m < t : m >= f || m < t; // wraps past midnight
        }
    }

    /**
     * Each part of the day has a pool of videos, best first. Home shows a handful of them: the
     * ones the family keeps coming back to at that time rise to the front (see {@link Stats}),
     * and one they haven't tried yet is offered each day.
     */
    private static final Slot[] DAY = {
            new Slot(4, 30, 11, 0, "Morning prayers", HANUMAN_CHALISA, GAYATRI, SUNDARKAND, ASHAPURA, VAISHNAV_JAN,
                    GITA, KATHA, MORNING_AARTI, SHRINATHJI, BHAJAN),
            new Slot(11, 0, 17, 30, "Think and learn", JV_SENIORS, GITA, KATHA, SHAHBUDDIN, JV_ART, MAYABHAI,
                    GUJARATI_FUN, VAISHNAV_JAN),
            new Slot(17, 30, 20, 15, "Evening aarti", ADHYASHAKTI, ASHAPURA, HANUMAN_CHALISA, MORNING_AARTI, SHRINATHJI,
                    SUNDARKAND, GAYATRI, BHAJAN),
            new Slot(20, 15, 4, 30, "Evening", NEWS, SHAHBUDDIN, GUJARATI_FUN, MAYABHAI, JV_SENIORS, GUJARATI_SONGS, KATHA),
    };
    /** How many videos Home shows at once (then Darshan). Few on purpose. */
    private static final int SHOWN = 5;

    /** The weekend / holiday row, when the young ones are home too. */
    static final Card[] WEEKEND = {AOT, SHORTS, NETFLIX, FAMILY_MOVIE};

    // ------------------------------------------------------------------ who's home

    /**
     * Holidays when everyone is home, besides Saturdays and Sundays, as "yyyy-MM-dd"
     * (e.g. "2027-03-22"). On the TV you can also turn on indiTV Settings > Home screen >
     * Holiday today; it switches itself off at midnight.
     */
    static final String[] HOLIDAYS = {};

    /**
     * Weekdays stay on the day's row, Favourites and Apps. Weekends and holidays open the other
     * rows. {@code preferenceOn} is indiTV Settings > Simple home.
     */
    static boolean simpleHome(boolean preferenceOn, boolean everyoneHome) {
        return preferenceOn && !everyoneHome;
    }

    /** Weekdays get the simple home (elders); weekends and holidays open the other rows. */
    static boolean everyoneHome(Context c) {
        Calendar now = Calendar.getInstance();
        int d = now.get(Calendar.DAY_OF_WEEK);
        if (d == Calendar.SATURDAY || d == Calendar.SUNDAY) return true;
        String today = today();
        for (String h : HOLIDAYS) if (h.equals(today)) return true;
        try {
            Panchang.Day p = Panchang.today();
            if (p.festival != null && p.festival.holiday) return true; // Diwali, New Year, Holi, Uttarayan...
        } catch (RuntimeException ignored) { }
        return today.equals(c.getSharedPreferences("haven", Context.MODE_PRIVATE).getString("holidayDate", ""));
    }

    static boolean holidayToday(Context c) {
        return today().equals(c.getSharedPreferences("haven", Context.MODE_PRIVATE).getString("holidayDate", ""));
    }

    static void setHolidayToday(Context c, boolean on) {
        c.getSharedPreferences("haven", Context.MODE_PRIVATE).edit().putString("holidayDate", on ? today() : "").apply();
    }

    static String today() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ROOT).format(new java.util.Date());
    }

    /** A greeting for the time of day, shown above the first row. */
    static String greeting() {
        try {
            Panchang.Day d = Panchang.today();
            if (d.festival != null && !d.festival.greeting.isEmpty()) return d.festival.greeting + ", " + FAMILY_NAME + " family";
        } catch (RuntimeException ignored) { }
        int h = minuteOfDay() / 60;
        if (h >= 4 && h < 12) return "Good morning" + ", " + FAMILY_NAME + " family";
        if (h >= 12 && h < 17) return "Good afternoon" + ", " + FAMILY_NAME + " family";
        if (h >= 17 && h < 22) return "Good evening" + ", " + FAMILY_NAME + " family";
        return "Good night" + ", " + FAMILY_NAME + " family";
    }

    /** Favourites: whichever are installed, in this order. Raise DOCK_VERSION to apply a new list. */
    static final int DOCK_VERSION = 2;
    /** Each group is one tile: the first of its apps that's installed. */
    static final String[][] DOCK = {
            {YOUTUBE},
            {"in.startv.hotstar", "in.startv.hotstar.dplus.tv", "com.jio.media.stb.ondemand", "com.jio.media.ondemand"}, // JioHotstar
            {"com.sonyliv", "com.sonyliv.tv"},                                                // SonyLIV
            {"com.apple.atve.androidtv.appletv"},                                             // Apple TV
            {"com.netflix.ninja"},                                                            // Netflix
    };

    // ------------------------------------------------------------------ automatic

    /** Things the TV does by itself at a set time, if it is switched on. */
    static final class Auto {
        final String id, label, detail;
        final int hour, minute;
        final boolean onByDefault;
        final Card card;
        /** FIXED: at hour:minute. SUNSET / SUNRISE: that many minutes after the sun ({@link #minute}). */
        final int by;

        Auto(String id, String label, String detail, int hour, int minute, boolean onByDefault, Card card) {
            this(id, label, detail, FIXED, hour, minute, onByDefault, card);
        }

        Auto(String id, String label, String detail, int by, int hour, int minute, boolean onByDefault, Card card) {
            this.id = id;
            this.label = label;
            this.detail = detail;
            this.by = by;
            this.hour = hour;
            this.minute = minute;
            this.onByDefault = onByDefault;
            this.card = card;
        }

        /** Minutes after midnight on that day (month 0-based); sun times go down to the 5 minutes. */
        int minuteOn(int y, int m, int d) {
            if (by == FIXED) return hour * 60 + minute;
            int sun = Panchang.sunMinutes(y, m, d, by == SUNRISE, lat, lon);
            return (sun + minute) / 5 * 5; // down to the 5 minutes: 5:58 PM sunset gives a 6:05 aarti
        }

        int minuteToday() {
            Calendar now = Calendar.getInstance();
            return minuteOn(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
        }

        /** "6:05 PM" today; for sun times, "sunset · 6:05 PM today". */
        String time() {
            int t = minuteToday(), h24 = t / 60 % 24, mm = t % 60;
            int h = h24 % 12 == 0 ? 12 : h24 % 12;
            String clock = h + ":" + (mm < 10 ? "0" : "") + mm + (h24 < 12 ? " AM" : " PM");
            if (by == SUNSET) return "sunset (" + clock + " today)";
            if (by == SUNRISE) return "sunrise (" + clock + " today)";
            return clock;
        }
    }

    static final int FIXED = 0, SUNSET = 1, SUNRISE = 2;

    /**
     * Where the family's sunset is worked out: Ahmedabad. (Not the TV's own guess of its place,
     * which comes from the internet provider and can be a city away.) For another town, put its
     * latitude and longitude here, e.g. Surat 21.17, 72.83; Rajkot 22.30, 70.80; Vadodara 22.31, 73.18.
     */
    static final String FAMILY_CITY = "Ahmedabad";
    static double lat = 23.03, lon = 72.58;

    static void usePlace(String latLon) {
        try {
            String[] p = latLon.split(",");
            double a = Double.parseDouble(p[0]), o = Double.parseDouble(p[1]);
            if (a > 6 && a < 37 && o > 68 && o < 98) { lat = a; lon = o; } // somewhere in India
        } catch (Exception ignored) { }
    }

    /** Today's sunset and sunrise, minutes after midnight. */
    static int sunsetToday() {
        Calendar now = Calendar.getInstance();
        return Panchang.sunMinutes(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH), false, lat, lon);
    }

    static int sunriseToday() {
        Calendar now = Calendar.getInstance();
        return Panchang.sunMinutes(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH), true, lat, lon);
    }

    /** Sandhya aarti: ten minutes after sunset (6:05 PM in November, about 7:35 PM in June). */
    static final int AARTI_AFTER_SUNSET = 10;

    static final Auto[] AUTO = {
            new Auto("auto.morning", "Morning Hanuman Chalisa", "Plays on YouTube at sunrise if the TV is on",
                    SUNRISE, 0, 0, false, HANUMAN_CHALISA),
            new Auto("auto.aarti", "Jay Adhyashakti Aarti", "Plays on YouTube 10 minutes after sunset if the TV is on",
                    SUNSET, 0, AARTI_AFTER_SUNSET, true, ADHYASHAKTI),
            new Auto("auto.news", "Switch to Tata Play", "Opens HDMI 1 for the news", 20, 30, true, NEWS),
    };

    static boolean autoOn(Context c, Auto a) {
        return c.getSharedPreferences("haven", Context.MODE_PRIVATE).getBoolean(a.id, a.onByDefault);
    }

    static void setAuto(Context c, Auto a, boolean on) {
        c.getSharedPreferences("haven", Context.MODE_PRIVATE).edit().putBoolean(a.id, on).apply();
    }

    // ------------------------------------------------------------------ helpers

    private Family() { }

    static int minuteOfDay() {
        Calendar now = Calendar.getInstance();
        return now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE);
    }

    /** What the first row's heading says after the greeting: the festival, or the part of the day. */
    static String headline() {
        try {
            Panchang.Day d = Panchang.today();
            if (d.festival != null) return d.festival.name;
        } catch (RuntimeException ignored) { }
        return ""; // a calm heading: just the greeting
    }

    /** The part of the day's pool. On a weekend or festival night the young ones' cards join it. */
    static List<Card> poolFor(int slot, boolean everyoneHome) {
        List<Card> pool = new ArrayList<>();
        if (slot < 0 || slot >= DAY.length) return pool;
        for (Card k : DAY[slot].cards) if (!pool.contains(k)) pool.add(k);
        if (slot == 3 && everyoneHome) {
            for (Card k : WEEKEND) if (!pool.contains(k)) pool.add(k);
            if (!pool.contains(NAVAL)) pool.add(NAVAL);
        }
        return pool;
    }

    /** The part of the day it is now ("Aarti time"). */
    static String slotName() {
        int m = minuteOfDay();
        for (Slot s : DAY) if (s.has(m)) return s.name;
        return "";
    }

    /** Cards for the row: this part of the day's first (marked as now), then the rest. */
    static List<Card> cardsNow(Context c) {
        int m = minuteOfDay();
        int at = slotIndex();
        List<Card> pool = poolFor(at, everyoneHome(c));
        Calendar now = Calendar.getInstance();

        List<Card> out = new ArrayList<>();
        // The set moments come first while they are on: the 7 PM aarti, the 8:30 PM news.
        int aarti = (sunsetToday() + AARTI_AFTER_SUNSET) / 5 * 5;
        if (pool.contains(ADHYASHAKTI) && m >= aarti - 30 && m < aarti + 75) out.add(ADHYASHAKTI);
        if (pool.contains(NEWS) && m >= 20 * 60 + 15 && m < 21 * 60 + 30) out.add(NEWS);
        // Then what the family comes back to at this time of day; the curated order breaks ties.
        List<Card> rest = new ArrayList<>(pool);
        rest.removeAll(out);
        final int slot = at;
        final double[] score = new double[rest.size()];
        Integer[] order = new Integer[rest.size()];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
            score[i] = Stats.score(c, rest.get(i), slot);
        }
        java.util.Arrays.sort(order, (a, b) -> score[a] != score[b] ? Double.compare(score[b], score[a]) : a - b);
        for (int i = 0; i < order.length && out.size() < SHOWN - 1; i++) out.add(rest.get(order[i]));
        // One more: something not tried yet (a different one each day), else the next favourite.
        discover = null;
        List<Card> untried = new ArrayList<>();
        for (Card k : rest) if (!out.contains(k) && Stats.plays(c, k) == 0) untried.add(k);
        if (!untried.isEmpty()) {
            discover = untried.get(now.get(Calendar.DAY_OF_YEAR) % untried.size());
            out.add(discover);
        } else {
            for (int i = 0; i < order.length && out.size() < SHOWN; i++) {
                if (!out.contains(rest.get(order[i]))) out.add(rest.get(order[i]));
            }
        }
        out.add(DARSHAN);
        return out;
    }

    /** The not-yet-tried video offered in the row just built, or null. */
    static Card discover;

    /** Which part of the day it is: 0 morning, 1 afternoon, 2 evening, 3 night. */
    static int slotIndex() {
        int m = minuteOfDay();
        for (int i = 0; i < DAY.length; i++) if (DAY[i].has(m)) return i;
        return -1;
    }

    /**
     * A kind word about the habit, when there is one to notice: "Prayers on 5 of the last 7 days".
     * Empty when there's nothing to say yet.
     */
    static String encouragement(Context c) {
        int at = slotIndex();
        boolean prayerTime = at == 0 || at == 2;
        int days = Stats.daysWith(c, prayerTime ? 'P' : 'T');
        if (days < 2) return "";
        if (days == 7) return prayerTime ? "Prayers every day this week" : "A talk every day this week";
        return (prayerTime ? "Prayers on " : "Talks on ") + days + " of the last 7 days";
    }

    /** Which wallpapers suit this time of day: "morning", "day" or "night". */
    static String wallpaperPeriod() {
        int h = minuteOfDay() / 60;
        if (h >= 4 && h < 11) return "morning";
        if (h >= 11 && h < 19) return "day";
        return "night";
    }

    /** What to start for a card. Null if nothing on this TV can open it. */
    static Intent intent(Context c, Card card) {
        PackageManager pm = c.getPackageManager();
        if (card.hdmi > 0) {
            String port = hdmiPort(c, card.hdmi);
            if (port != null) return Inputs.open(port);
            return new Intent("com.android.tv.action.VIEW_INPUTS").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        for (String pkg : card.apps) {
            boolean searchInstead = pkg.equals("com.netflix.ninja") && !card.query.isEmpty();
            boolean missing = pm.getLaunchIntentForPackage(pkg) == null
                    && pm.getLeanbackLaunchIntentForPackage(pkg) == null;
            if (searchInstead || missing) continue;
            Intent i = pm.getLeanbackLaunchIntentForPackage(pkg);
            if (i == null) i = pm.getLaunchIntentForPackage(pkg);
            return i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        if (card.apps.length > 0 && !card.query.isEmpty()) {
            // Google TV's search shows every app that has the show (Netflix, Crunchyroll, Prime...).
            return new Intent("android.search.action.GLOBAL_SEARCH")
                    .putExtra(android.app.SearchManager.QUERY, card.query).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        String url = !card.video.isEmpty() ? card.video
                : "https://www.youtube.com/results?search_query=" + Uri.encode(card.query);
        Intent yt = new Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        String ytPkg = installed(pm, YOUTUBE) ? YOUTUBE
                : installed(pm, "com.amazon.firetv.youtube") ? "com.amazon.firetv.youtube" : null;
        if (ytPkg != null) yt.setPackage(ytPkg);
        return yt;
    }

    private static boolean installed(PackageManager pm, String pkg) {
        try {
            pm.getPackageInfo(pkg, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    /** The input id of HDMI {@code n}: by its name ("HDMI 1"), else the n-th HDMI port, else the set-top box's. */
    static String hdmiPort(Context c, int n) {
        List<Inputs.Port> ports = Inputs.ports(c);
        for (Inputs.Port p : ports) {
            String l = p.label.toLowerCase(java.util.Locale.ROOT).replace(" ", "");
            if (l.equals("hdmi" + n) || l.startsWith("hdmi" + n + "(") || l.endsWith("hdmi" + n)) return p.id;
        }
        if (ports.size() >= n) return ports.get(n - 1).id;
        return Inputs.liveTvPort(c);
    }
}

public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Artist normal toString", a.toString().equals("Aru Nova (pop, since 2018)"));
        check("Artist active in 2026", a.isActiveIn(2026));

        Song s = new Song("Orbit", a, 185);
        s.play();
        check("Song duration 185 -> 3:05", s.duration().equals("3:05"));
        check("Song first like succeeds", s.like() && s.getLikes() == 1);
        check("Song likeRate 1.0", Math.abs(s.likeRate() - 1.0) < 1e-9);

        // Boundary cases
        Artist yearLow = new Artist("Old", "jazz", 1900);
        Artist yearHigh = new Artist("New", "rock", 2026);
        check("Debut year 1900 kept", yearLow.getDebutYear() == 1900);
        check("Debut year 2026 kept", yearHigh.getDebutYear() == 2026);

        Playlist capClamp = new Playlist("Cap", 500);
        check("Playlist capacity clamped to 100", capClamp.getCapacity() == 100);

        Playlist minCap = new Playlist("Min", -5);
        check("Playlist capacity clamped to 1", minCap.getCapacity() == 1);

        // Invalid cases
        Artist badArtist = new Artist(" ", "", 1899);
        check("Invalid artist defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song(null, null, 4000);
        check("Invalid song defaults & duration",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.duration().equals("-:--")
                        && badSong.likeRate() == 0.0);

        check("Second like without new play returns false", !s.like());

        Playlist p = new Playlist("Test", 3);
        Song s2 = new Song("Echo", a, 120);
        check("Add null rejected", !p.add(null));
        check("Add duplicate reference rejected", p.add(s) && !p.add(s));
        p.add(s2);
        check("moveUp boundary index 0 rejected", !p.moveUp(0));
        check("moveUp index 1 swaps", p.moveUp(1) && p.get(0) == s2);
        check("remove out of bounds returns null", p.remove(99) == null);

        // Copy check for getSongs()
        Song[] snapshot = p.getSongs();
        snapshot[0] = badSong;
        check("getSongs returns a defensive copy", p.get(0) == s2 && snapshot.length == p.getCount());

        System.out.println("Summary: passed=" + passed + ", failed=" + failed);
    }
}
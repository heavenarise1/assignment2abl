public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Night Echoes", "indie", 2021);

        Song s1 = new Song("Neon Sky", artist1, 185);
        Song s2 = new Song("Zhangir", artist1, 214); // two songs by the same artist object
        Song s3 = new Song("Glass Rain", artist2, 162);
        Song s4 = new Song("Midnight Bus", artist2, 240);

        Artist invalidArtist = new Artist("   ", null, 1800);
        Song invalidSong = new Song("", null, -10);

        System.out.println("=== Invalid objects ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);
        System.out.println();

        Playlist p1 = new Playlist("Morning Drive", 10);
        Playlist p2 = new Playlist("Shared Rotation", 10);

        p1.add(s1);
        p1.add(s2); // shared song object
        p1.add(s3);

        p2.add(s2); // shared song object
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s2.like();
        s1.like();
        s1.like(); // second like on same play should be false in LabTests, here just a sample

        System.out.println("=== Playlists before moveUp/remove ===");
        p1.printReport();
        p2.printReport();
        System.out.println();

        System.out.println("=== Proof: shared song plays in both playlists ===");
        System.out.println("p1 song[1] plays: " + p1.get(1).getPlays());
        System.out.println("p2 song[0] plays: " + p2.get(0).getPlays());
        System.out.println();

        System.out.println("=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(1) in p1: " + p1.moveUp(1));
        Song removed = p1.remove(2);
        System.out.println("removed from p1: " + (removed != null ? removed.getTitle() : "null"));
        Song top = p1.mostPlayed();
        System.out.println("mostPlayed in p1: " + (top != null ? top.getTitle() : "null"));
        p1.printReport();
        System.out.println();

        System.out.println("=== Proof: getSongs() returns a copy ===");
        Song[] copy = p1.getSongs();
        int countBefore = p1.getCount();
        copy[0] = s4;
        System.out.println("count before: " + countBefore + ", count after: " + p1.getCount());
        System.out.println("p1.get(0) still: " + p1.get(0).getTitle());
    }
}
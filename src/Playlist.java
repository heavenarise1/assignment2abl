import java.util.Arrays;

public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name.trim();
        int clampedCapacity = capacity;
        if (clampedCapacity < 1) {
            clampedCapacity = 1;
        } else if (clampedCapacity > 100) {
            clampedCapacity = 100;
        }
        this.songs = new Song[clampedCapacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song song) {
        if (song == null || count >= songs.length) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == song) {
                return false;
            }
        }
        songs[count] = song;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return songs[index];
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index < 1 || index >= count) {
            return false;
        }
        Song temp = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = temp;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += songs[i].getSeconds();
        }
        return total;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song best = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > best.getPlays()) {
                best = songs[i];
            }
        }
        return best;
    }

    public Song[] getSongs() {
        return Arrays.copyOf(songs, count);
    }

    @Override
    public String toString() {
        int total = totalSeconds();
        String formattedTime = String.format("%d:%02d", total / 60, total % 60);
        return String.format("%s (%d/%d, total %s)", name, count, songs.length, formattedTime);
    }

    public void printReport() {
        System.out.println(this);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + songs[i]);
        }
    }
}
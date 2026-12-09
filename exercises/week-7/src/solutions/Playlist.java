package solutions;

public class Playlist {

    private String name;
    private Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.songs = new Song[Math.max(0, capacity)];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getSongCount() {
        return count;
    }

    public boolean addSong(Song s) {
        if (s != null && count < songs.length) {
            songs[count] = s;
            count++;
            return true;
        }
        return false;
    }

    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += songs[i].getDurationSeconds();
        }
        return total;
    }

    public Song findLongestSong() {
        if (count == 0) {
            return null;
        }
        Song longest = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getDurationSeconds() > longest.getDurationSeconds()) {
                longest = songs[i];
            }
        }
        return longest;
    }
}

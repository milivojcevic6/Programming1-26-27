package tasks;

/*
 * Task 5: Playlist Class (Composition & Managing an Object Array)
 * Naloga 5: Razred Playlist
 *
 * Implement a Playlist that stores up to 'capacity' Song objects:
 * - Private fields: name (String), songs (Song[]), count (int)
 * - Constructor: Playlist(String name, int capacity) -> creates Song[capacity], count = 0
 * - getName(), getSongCount() (returns count)
 * - addSong(Song s): if s != null and count < songs.length, stores s at songs[count],
 *                    increments count, and returns true; otherwise returns false
 * - getTotalDuration(): returns the sum of durationSeconds of all added songs
 * - findLongestSong(): returns the Song with the highest durationSeconds (or null if empty)
 */
public class Playlist {

    private String name;
    private Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        // TODO
    }

    public String getName() {
        // TODO
        return "";
    }

    public int getSongCount() {
        // TODO
        return 0;
    }

    public boolean addSong(Song s) {
        // TODO
        return false;
    }

    public int getTotalDuration() {
        // TODO
        return 0;
    }

    public Song findLongestSong() {
        // TODO
        return null;
    }
}

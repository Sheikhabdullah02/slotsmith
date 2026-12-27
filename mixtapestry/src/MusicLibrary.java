import java.util.ArrayList;

public class MusicLibrary {
    private ArrayList<Song> songs;
    
    public MusicLibrary() {
        songs = new ArrayList<>();
    }
    
    public void addSong(String title, String artist, int runTime) {
        songs.add(new Song(title, artist, runTime));
    }
    
    public ArrayList<Song> searchByTitle(String searchTerm) {
        ArrayList<Song> results = new ArrayList<>();
        String lowerSearchTerm = searchTerm.toLowerCase();
        for (Song song : songs) {
            if (song.getTitle().toLowerCase().contains(lowerSearchTerm)) {
                results.add(song);
            }
        }
        return results;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Music Library (").append(songs.size()).append(" songs):\n");
        for (Song song : songs) {
            sb.append(song.toString()).append("\n");
        }
        return sb.toString();
    }
}

import java.util.ArrayList;

public class PlayList {
    private String name;
    private ArrayList<Song> songs;
    
    public PlayList(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void addSong(Song song) {
        songs.add(song);
    }
    
    public void removeSong(int index) {
        if (index >= 0 && index < songs.size()) {
            songs.remove(index);
        }
    }
    
    public void moveSong(int fromIndex, int toIndex) {
        if (fromIndex >= 0 && fromIndex < songs.size() && 
            toIndex >= 0 && toIndex < songs.size()) {
            Song song = songs.remove(fromIndex);
            songs.add(toIndex, song);
        }
    }
    
    public int getTotalRunTime() {
        int total = 0;
        for (Song song : songs) {
            total += song.getRunTime();
        }
        return total;
    }
    
    public ArrayList<Song> getSongs() {
        return songs;
    }
    
    @Override
    public String toString() {
        int totalSeconds = getTotalRunTime();
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (").append(minutes).append(":").append(String.format("%02d", seconds)).append(")\n");
        for (int i = 0; i < songs.size(); i++) {
            sb.append((i + 1)).append(". ").append(songs.get(i).toString()).append("\n");
        }
        return sb.toString();
    }
}

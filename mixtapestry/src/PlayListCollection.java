import java.util.ArrayList;

public class PlayListCollection {
    private ArrayList<PlayList> playLists;
    
    public PlayListCollection() {
        playLists = new ArrayList<>();
    }
    
    public void addPlayList(String name) {
        playLists.add(new PlayList(name));
    }
    
    public void duplicatePlayList(String name, int index) {
        if (index >= 0 && index < playLists.size()) {
            PlayList original = playLists.get(index);
            PlayList duplicate = new PlayList(name);
            for (Song song : original.getSongs()) {
                duplicate.addSong(song);
            }
            playLists.add(duplicate);
        }
    }
    
    public void deletePlayList(int index) {
        if (index >= 0 && index < playLists.size()) {
            playLists.remove(index);
        }
    }
    
    public PlayList getPlayList(int index) {
        if (index >= 0 && index < playLists.size()) {
            return playLists.get(index);
        }
        return null;
    }
    
    public ArrayList<PlayList> getPlayLists() {
        return playLists;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlayList Collection:\n");
        for (int i = 0; i < playLists.size(); i++) {
            PlayList pl = playLists.get(i);
            int totalSeconds = pl.getTotalRunTime();
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;
            sb.append((i + 1)).append(". ").append(pl.getName())
              .append(" (").append(minutes).append(":").append(String.format("%02d", seconds)).append(")\n");
        }
        return sb.toString();
    }
}

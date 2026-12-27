public class Song {
    private String title;
    private String artist;
    private int runTime;
    
    public Song(String title, String artist, int runTime) {
        this.title = title;
        this.artist = artist;
        this.runTime = runTime;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getArtist() {
        return artist;
    }
    
    public int getRunTime() {
        return runTime;
    }
    
    @Override
    public String toString() {
        int minutes = runTime / 60;
        int seconds = runTime % 60;
        return String.format("%s by %s (%d:%02d)", title, artist, minutes, seconds);
    }
}

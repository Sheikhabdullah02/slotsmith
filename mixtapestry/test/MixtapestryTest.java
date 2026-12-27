public class MixtapestryTest {
    private static void check(boolean ok, String what) {
        if (!ok) {
            throw new AssertionError(what);
        }
        System.out.println("ok  " + what);
    }

    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();
        library.addSong("Weekend", "Kane Brown", 226);
        library.addSong("Weekend Story", "Paragraph 270", 184);
        library.addSong("Gorgeous", "Property Prophets", 262);
        check(library.searchByTitle("wEEk").size() == 2, "search ignores capitals and finds part of a title");
        check(library.searchByTitle("jazz").isEmpty(), "search with no match is empty");

        PlayListCollection all = new PlayListCollection();
        all.addPlayList("Road trip");
        PlayList trip = all.getPlayList(0);
        for (Song song : library.searchByTitle("e")) {
            trip.addSong(song);
        }
        check(trip.getTotalRunTime() == 672, "running time adds up");
        check(trip.toString().startsWith("Road trip (11:12)"), "running time is shown as minutes and seconds");

        trip.moveSong(2, 0);
        check(trip.getSongs().get(0).getTitle().equals("Gorgeous"), "a song moves to its new place");
        trip.moveSong(0, 9);
        trip.removeSong(9);
        check(trip.getSongs().size() == 3, "a place that does not exist changes nothing");

        all.duplicatePlayList("Copy", 0);
        all.getPlayList(1).removeSong(0);
        check(trip.getSongs().size() == 3, "editing a copy leaves the original alone");
        all.deletePlayList(0);
        check(all.getPlayLists().size() == 1 && all.getPlayList(5) == null, "deleting removes one playlist");
    }
}

import java.util.Scanner;
import java.util.ArrayList;

public class Mixtapestry {
    
    private static Scanner scanner = new Scanner(System.in);
    private static MusicLibrary library = new MusicLibrary();
    private static PlayListCollection playlists = new PlayListCollection();
    
    public static void main(String[] args) {
        initializeMusicLibrary();
        
        boolean running = true;
        while (running) {
            running = showMainMenu();
        }
        
        System.out.println("Goodbye!");
        scanner.close();
    }
    
    private static void initializeMusicLibrary() {
        library.addSong("Decades (2007 Remaster)", "Joy Division", 374);
        library.addSong("Let's Stay Together", "Al Green", 199);
        library.addSong("Jump For Joy", "New York Trio", 286);
        library.addSong("Victims Of The Revolution", "Bad Religion", 197);
        library.addSong("Unstable Condition", "John Tejada", 348);
        library.addSong("Ocean Front Property", "George Strait", 197);
        library.addSong("Negai (Album-Mix)", "Perfume", 298);
        library.addSong("A Little Bit More", "Jamie Lidell", 186);
        library.addSong("Good Position", "Yin Yoga Academy", 219);
        library.addSong("Weekend", "Kane Brown", 226);
        library.addSong("Oh Industry", "Bette Midler", 244);
        library.addSong("Weekend Story", "Paragraph 270", 184);
        library.addSong("Love Strings", "Mask Of The Wolf", 254);
        library.addSong("Straight Lines", "Silverchair", 257);
        library.addSong("There's No Solution", "Sum 41", 198);
        library.addSong("Continent perdu", "Khunta & Sixko", 281);
        library.addSong("Rockall (Live)", "Molecule", 456);
        library.addSong("Position (Live)", "Hot Water Music", 269);
        library.addSong("Looking Blindly", "Lack Of Interest", 44);
        library.addSong("Gorgeous", "Property Prophets", 262);
    }
    
    private static boolean showMainMenu() {
        System.out.println("\n=== MIXTAPESTRY ===");
        System.out.println("1. List play-lists");
        System.out.println("2. Add play-list");
        System.out.println("3. Update play-list");
        System.out.println("4. Delete play-list");
        System.out.println("5. Exit");
        
        int choice = getIntInput("Enter option: ", 1, 5);
        
        switch (choice) {
            case 1:
                listPlayLists();
                break;
            case 2:
                addPlayList();
                break;
            case 3:
                updatePlayList();
                break;
            case 4:
                deletePlayList();
                break;
            case 5:
                return false;
        }
        
        return true;
    }
    
    private static void listPlayLists() {
        if (playlists.getPlayLists().isEmpty()) {
            System.out.println("No playlists available.");
        } else {
            System.out.println(playlists.toString());
        }
    }
    
    private static void addPlayList() {
        String name = readName("Enter name for new playlist: ");
        
        System.out.println("\n1. Create empty play-list");
        System.out.println("2. Copy existing play-list");
        
        int choice = getIntInput("Enter option: ", 1, 2);
        
        if (choice == 1) {
            playlists.addPlayList(name);
            System.out.println("Empty playlist created: " + name);
        } else {
            if (playlists.getPlayLists().isEmpty()) {
                System.out.println("No playlists available to copy.");
                return;
            }
            
            System.out.println("\nSelect playlist to copy:");
            System.out.println(playlists.toString());
            
            int index = getIntInput("Enter playlist number: ", 1, playlists.getPlayLists().size()) - 1;
            playlists.duplicatePlayList(name, index);
            System.out.println("Playlist copied: " + name);
        }
    }
    
    private static void updatePlayList() {
        if (playlists.getPlayLists().isEmpty()) {
            System.out.println("No playlists available to update.");
            return;
        }
        
        System.out.println("\nSelect playlist to update:");
        System.out.println(playlists.toString());
        
        int index = getIntInput("Enter playlist number (0 to cancel): ", 0, playlists.getPlayLists().size());
        
        if (index == 0) {
            return;
        }
        
        PlayList playlist = playlists.getPlayList(index - 1);
        
        boolean updating = true;
        while (updating) {
            System.out.println("\n=== Update Playlist: " + playlist.getName() + " ===");
            System.out.println("1. Rename play-list");
            System.out.println("2. Add a song");
            System.out.println("3. Remove a song");
            System.out.println("4. Reorder play-list");
            System.out.println("5. Return to main menu");
            
            int choice = getIntInput("Enter option: ", 1, 5);
            
            switch (choice) {
                case 1:
                    renamePlayList(playlist);
                    break;
                case 2:
                    addSongToPlayList(playlist);
                    break;
                case 3:
                    removeSongFromPlayList(playlist);
                    break;
                case 4:
                    reorderPlayList(playlist);
                    break;
                case 5:
                    updating = false;
                    break;
            }
        }
    }
    
    private static void renamePlayList(PlayList playlist) {
        String newName = readName("Enter new name: ");
        playlist.setName(newName);
        System.out.println("Playlist renamed to: " + newName);
    }
    
    private static void addSongToPlayList(PlayList playlist) {
        boolean searching = true;
        
        while (searching) {
            System.out.print("Enter search term (empty to return): ");
            String searchTerm = readLine();
            
            if (searchTerm.isEmpty()) {
                searching = false;
                continue;
            }
            
            ArrayList<Song> results = library.searchByTitle(searchTerm);
            
            if (results.isEmpty()) {
                System.out.println("No songs found matching '" + searchTerm + "'");
            } else {
                System.out.println("\nSearch Results:");
                for (int i = 0; i < results.size(); i++) {
                    System.out.println((i + 1) + ". " + results.get(i).toString());
                }
                
                int choice = getIntInput("Enter song number to add (0 to cancel): ", 0, results.size());
                
                if (choice > 0) {
                    playlist.addSong(results.get(choice - 1));
                    System.out.println("Song added to playlist.");
                }
            }
        }
    }
    
    private static void removeSongFromPlayList(PlayList playlist) {
        if (playlist.getSongs().isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        
        System.out.println("\nSongs in playlist:");
        System.out.println(playlist.toString());
        
        int choice = getIntInput("Enter song number to remove: ", 1, playlist.getSongs().size());
        playlist.removeSong(choice - 1);
        System.out.println("Song removed from playlist.");
    }
    
    private static void reorderPlayList(PlayList playlist) {
        if (playlist.getSongs().isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        
        System.out.println("\nSongs in playlist:");
        System.out.println(playlist.toString());
        
        int fromIndex = getIntInput("Enter song number to move: ", 1, playlist.getSongs().size()) - 1;
        int toIndex = getIntInput("Enter position to move to: ", 1, playlist.getSongs().size()) - 1;
        
        playlist.moveSong(fromIndex, toIndex);
        System.out.println("Song moved.");
    }
    
    private static void deletePlayList() {
        if (playlists.getPlayLists().isEmpty()) {
            System.out.println("No playlists available to delete.");
            return;
        }
        
        System.out.println("\nSelect playlist to delete:");
        System.out.println(playlists.toString());
        
        int choice = getIntInput("Enter playlist number (0 to cancel): ", 0, playlists.getPlayLists().size());
        
        if (choice > 0) {
            playlists.deletePlayList(choice - 1);
            System.out.println("Playlist deleted.");
        }
    }
    
    private static String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println("\nGoodbye!");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = readLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("A playlist needs a name.");
        }
    }

    private static int getIntInput(String prompt, int min, int max) {
        int value = -1;
        boolean valid = false;
        
        while (!valid) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(readLine());
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Invalid option. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        
        return value;
    }
}

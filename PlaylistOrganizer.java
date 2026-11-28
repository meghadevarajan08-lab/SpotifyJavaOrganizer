import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;



public class PlaylistOrganizer {
    public static void main(String[] args) {
        ArrayList<String> songs;
        try {
            songs = loadSongs();
            songs.sort(String.CASE_INSENSITIVE_ORDER);
        } catch (IOException e) {
            System.out.println("Could not open songs.csv. Run it from the project folder.");
            return;
        }
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("\nSpotify Playlist Organizer");
            System.out.println("1. Display songs");
            System.out.println("2. Exit");
            System.out.println("3. Search by title");
            System.out.print("Choose an option: ");

            if (!scan.hasNextLine()) {
                break;
            }
            String choice = scan.nextLine().trim();
            if (choice.equals("1")) {
                if (songs.isEmpty()) {
                    System.out.println("No songs to display.");
                }
                for (String song : songs) {
                    System.out.println(song);
                }
            } else if (choice.equals("2")) {
                System.out.println("Goodbye");
                break;
            } else if (choice.equals("3")) {
              if (!scan.hasNextLine()) {
                  break;
              }
              searchSongs(songs, scan.nextLine());
            } else {
                System.out.println("Please enter 1, 2, or 3");
            }
        }
        scan.close();
    }
    private static ArrayList<String> loadSongs() throws IOException {
        ArrayList<String> songs = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("songs.csv"))) {
            br.readLine();
            String line = br.readLine();

            while (line != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 2) {
                    String title = parts[0].trim();
                    String artist = parts[1].trim();
                    if (!title.isEmpty() && !artist.isEmpty()) {
                        songs.add(title + " - " + artist);
                    }
                }
                line = br.readLine();
            }
            return songs;
        }
    }
    private static void searchSongs(ArrayList<String> songs, String input) {
        String question = input.trim().toLowerCase(Locale.ROOT);
        if (question.isEmpty()) {
            System.out.println("Please enter a song title");
            return;
        }
        boolean found = false;

        for (String song : songs) {
            String title = song.substring(0, song.indexOf(" - "));
            if (title.toLowerCase(Locale.ROOT).contains(question)) {
                System.out.println(song);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No song was found.");
        }
    }
}

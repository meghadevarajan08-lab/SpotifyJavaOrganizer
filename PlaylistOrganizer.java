import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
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
            System.out.println("4. Add a new song");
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
            } else if (choice.equals("4")) {
                addSong(songs, scan);
            } else {
                System.out.println("Please enter 1, 2, 3, or 4");
            }
        }
        scan.close();
    }
    private static ArrayList<String> loadSongs() throws IOException {
        ArrayList<String> songs = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("songs.csv"))) {
            // Skip past the header so my initial column names aren't counted as songs
            br.readLine();
            String line = br.readLine();

            while (line != null) {
                //Has blank artist field at the end so the validation will check them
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
            // Only searching for title because each entry will also contain the artist name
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
    private static void addSong(ArrayList<String> songs, Scanner scan) {
        System.out.print("New Song Title: ");
        if (!scan.hasNextLine()) {
            return;
        }
        String title = scan.nextLine().trim();
        System.out.print("Singer: ");
        if (!scan.hasNextLine()) {
            return;
        }
        String artist = scan.nextLine().trim();

        if (title.isEmpty() || artist.isEmpty()) {
            System.out.println("You must enter a song title and an artist name to proceed.");
            return;
        }
        if (title.contains(",") || artist.contains(",") || title.contains(" - ")) {
            System.out.println("Do not add any commas in both responses and ' - ' in the song title");
            return;
        }

        try (BufferedWriter br = new BufferedWriter(new FileWriter("songs.csv", true))) {
            // begins with new row each time in case of csv that ends without a newLine
            br.newLine();
            br.write(title + "," + artist);
        } catch (IOException e) {
            System.out.println("Unable to save title to songs.csv");
            return;
        }
        // display list updates only after the song saves to the csv
        songs.add(title + " - " + artist);
        songs.sort(String.CASE_INSENSITIVE_ORDER);
        System.out.println("Song was added: " + title + " - " + artist);
    }
}

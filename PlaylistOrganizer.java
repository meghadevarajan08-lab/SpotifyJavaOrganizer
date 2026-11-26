import java.util.Scanner;

public class PlaylistOrganizer {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("\nSpotify Playlist Organizer");
            System.out.println("1. Display songs");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            if (!scan.hasNextLine()) {
                break;
            }
            String choice = scan.nextLine().trim();
            if (choice.equals("1")) {
                System.out.println("Song display is coming");
            } else if (choice.equals("2")) {
                System.out.println("Goodbye");
                break;
            } else {
                System.out.println("Please enter 1 or 2");
            }
        }
        scan.close();
    }
}


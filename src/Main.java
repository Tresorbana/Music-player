import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist("C:\\Users\\treso\\IdeaProjects\\Music player\\src\\songs"); // put your wav files inside "songs" folder
        MusicPlayer player = new MusicPlayer(playlist.getSongs());

        boolean running = true;
        while (running) {
            System.out.println("\n--- Music Player ---");
            System.out.println("1. List songs");
            System.out.println("2. Play song");
            System.out.println("3. Pause");
            System.out.println("4. Resume");
            System.out.println("5. Next");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    playlist.listSongs();
                    break;
                case 2:
                    playlist.listSongs();
                    System.out.print("Enter song number to play: ");
                    int index = sc.nextInt() - 1;
                    player.play(index);
                    break;
                case 3:
                    player.pause();
                    break;
                case 4:
                    player.resume();
                    break;
                case 5:
                    player.next();
                    break;
                case 6:
                    running = false;
                    player.stop();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

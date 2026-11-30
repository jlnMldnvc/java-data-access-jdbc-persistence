import console.AlbumMenu;
import console.ArtistMenu;
import console.ConsoleIO;
import console.Menu;
import dao.AlbumDao;
import dao.ArtistDao;
import model.Discography;
import service.DiscographyService;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;


public class Main {
    private final ArtistDao artistDao = new ArtistDao();
    private final AlbumDao albumDao = new AlbumDao();

    private static final Scanner scanner = new Scanner(System.in);
    private final ConsoleIO consoleIO = new ConsoleIO(scanner);

    private final ArtistMenu artistMenu = new ArtistMenu(artistDao,albumDao, consoleIO);
    private final AlbumMenu albumMenu = new AlbumMenu(albumDao, artistDao, consoleIO);

    private final DiscographyService discographyService = new DiscographyService(artistDao, albumDao);

    public static void main(String[] args) {
        new Main().run();
    }

    private void showDiscographyByArtistId() {
        int id = consoleIO.readPositiveInt("Enter artist ID:");
        Optional<Discography> optionalDiscography = discographyService.getDiscographyByArtistId(id);
        optionalDiscography.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No artist found with ID " + id + ".")
        );
    }
    //

    private void run() {
        /*boolean running = true;
        while (running) {
            System.out.println("""

                    1. Manage artists
                    2. Manage albums
                    3. Show discography
                    0. Exit
                    """);
            try {
                int choice = consoleIO.readIntInRange("Choose option 0-3:", 0, 3);
                switch (choice) {
                    case 1 -> artistActions.manageArtists();
                    case 2 -> albumActions.manageAlbums();
                    case 3 -> showDiscographyByArtistId();
                    case 0 -> running = false;
                }
            } catch (NoSuchElementException e) {
                running = false;
            } catch (RuntimeException e) {
                if (e.getCause() != null)
                    System.out.println("Database error: " + e.getMessage() + " (" + e.getCause().getMessage() + ")");
                else
                    System.out.println("Database error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }*/

        try {
            new Menu("Main menu:", "Exit", consoleIO,
                    Menu.item("Manage artists", artistMenu::manageArtists),
                    Menu.item("Manage albums", albumMenu::manageAlbums),
                    Menu.item("Show discography", this::showDiscographyByArtistId)
            ).run();
        } catch (NoSuchElementException e) {
            // unos je završen (Ctrl+D), tiho izlazimo
        } catch (RuntimeException e) {
            System.out.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
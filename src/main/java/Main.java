import console.AlbumMenu;
import console.ArtistMenu;
import console.ConsoleIO;
import console.Menu;
import dao.AlbumDao;
import dao.ArtistDao;
import console.InputClosedException;
import model.Discography;
import service.DiscographyService;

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
        int artistId = consoleIO.readPositiveInt("Enter artist ID:");
        Optional<Discography> result = discographyService.getDiscographyByArtistId(artistId);
        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No artist found with ID " + artistId + ".")
        );
    }

    private void run() {
        try {
            new Menu("Main menu:", "Exit", consoleIO,
                    Menu.item("Manage artists", artistMenu::manageArtists),
                    Menu.item("Manage albums", albumMenu::manageAlbums),
                    Menu.item("Show discography", this::showDiscographyByArtistId)
            ).run();

        //} catch (NoSuchElementException e) {
        } catch (InputClosedException e) {

            // input finished (Ctrl+D), quiet exit
        } catch (RuntimeException e) {
            System.out.println("Unexpected error: " + e.getMessage());
            //e.printStackTrace();
        }
    }
}
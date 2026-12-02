import console.*;
import dao.AlbumDao;
import dao.ArtistDao;
import model.Discography;
import service.DiscographyService;

import java.util.Optional;
import java.util.Scanner;

public class Main {
    private final ArtistDao artistDao = new ArtistDao();
    private final AlbumDao albumDao = new AlbumDao();
    private final ConsoleIO consoleIO = new ConsoleIO(new Scanner(System.in));

    public static void main(String[] args) {
        new Main().run();
    }

    private void showDiscographyByArtistId() {
        int artistId = consoleIO.readPositiveInt("Enter artist ID:");
        Optional<Discography> result = new DiscographyService(artistDao, albumDao).getDiscographyByArtistId(artistId);
        result.ifPresentOrElse(System.out::println, () -> System.out.println("No artist found with ID " + artistId + "."));
    }

    private void run() {
        try {
            new Menu("Main menu:", "Exit", consoleIO,
                    Menu.item("Manage artists", new ArtistMenu(artistDao, albumDao, consoleIO)::manageArtists),
                    Menu.item("Manage albums", new AlbumMenu(albumDao, artistDao, consoleIO)::manageAlbums),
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
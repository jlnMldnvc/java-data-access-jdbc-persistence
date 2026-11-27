package my;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.console.AlbumMenuActions;
import my.console.ArtistMenuActions;
import my.console.InputHelpers;
import my.service.DiscographyService;

import java.util.NoSuchElementException;
import java.util.Scanner;


public class Main {
    //
    private final ArtistDao artistDao = new ArtistDao();
    private final AlbumDao albumDao = new AlbumDao();

    private static final Scanner scanner = new Scanner(System.in);
    private final InputHelpers inputHelpers = new InputHelpers(scanner);

    private final ArtistMenuActions artistActions = new ArtistMenuActions(artistDao, inputHelpers);
    private final AlbumMenuActions albumActions = new AlbumMenuActions(albumDao, artistDao, inputHelpers);

    private final DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
    //

    public static void main(String[] args) {
        new Main().run();
    }

    private void showDiscographyByArtistId() {
        int id = inputHelpers.readPositiveInt("Enter artist ID:");

        discographyService
                .getDiscographyByArtistId(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No artist found with ID " + id + ".")
                );
    }
    //

    private void run() {
        boolean running = true;
        while (running) {
            System.out.println("""
                    
                    1. Manage artists
                    2. Manage albums
                    3. Show discography
                    0. Exit
                    """);
            try {
                //int choice = inputHelpers.readPositiveInt("Choose option 1-4:");
                int choice = inputHelpers.readIntInRange("Choose option 0-3:", 0, 3);
                //
                switch (choice) {
                    //case 1 -> manageArtists();
                    case 1 -> artistActions.manageArtists();
                    //
                    //case 2 -> manageAlbums();
                    case 2 -> albumActions.manageAlbums();
                    //
                    case 3 -> showDiscographyByArtistId();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option, choose 0-3.");
                }
            }
            //
            catch (NoSuchElementException e) {
                running = false;
            }
            //
            catch (RuntimeException e) {
                System.out.println("Database error: " + e.getMessage() + (e.getCause() != null ? " (" + e.getCause().getMessage() + ")" : ""));
            }
            //
        }
    }
}
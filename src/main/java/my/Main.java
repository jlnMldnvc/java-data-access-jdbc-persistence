package my;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.input_menu.AlbumMenuActions;
import my.input_menu.ArtistMenuActions;
import my.input_menu.InputHelpers;
import my.model.Discography;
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
        Discography discography = discographyService.getDiscographyByArtistId(id);
        System.out.println(discography != null ? discography : "No artist with ID " + id);
    }

    private void run() {
        boolean running = true;
        while (running) {
            System.out.println("""
                    
                    1. Manage artists
                    2. Manage albums
                    3. Show discography
                    4. Exit
                    """);
            try {
                int choice = inputHelpers.readPositiveInt("Choose option 1-4");
                switch (choice) {
                    //case 1 -> manageArtists();
                    case 1 -> artistActions.manageArtists();
                    //
                    //case 2 -> manageAlbums();
                    case 2 -> albumActions.manageAlbums();
                    //
                    case 3 -> showDiscographyByArtistId();
                    case 4 -> running = false;
                    default -> System.out.println("Invalid option, choose 1-4.");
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

    //

   /* private void manageArtists() {
        boolean managing = true;
        while (managing) {
            System.out.println("""                Artist operations:                1. Add artist                2. Show all artists                3. Show artist by ID                4. Edit artist                5. Delete artist                6. Filter by type                7. Filter by formation year                8. Back                """);
            int choice = inputHelpers.readPositiveInt("Choose option 1-8:");
            switch (choice) {
                case 1 -> artistActions.addArtist();
                case 2 -> artistActions.showAllArtists();
                case 3 -> artistActions.showArtistById();
                case 4 -> artistActions.editArtist();
                case 5 -> artistActions.deleteArtist();
                case 6 -> artistActions.filterArtistsByType();
                case 7 -> artistActions.filterArtistsByYear();
                case 8 -> managing = false;
                default -> System.out.println("Invalid option, choose 1-8.");
            }
        }
    }*/

    /*private void manageAlbums() {
        boolean managing = true;
        while (managing) {
            System.out.println("""                1. Choose artist and manage their albums                2. Show albums by publisher                3. Back                """);
            int choice = inputHelpers.readPositiveInt("Choose option 1-3:");
            switch (choice) {
                case 1 -> albumActions.manageAlbumsByArtist();
                case 2 -> albumActions.showAlbumsByPublisher();
                case 3 -> managing = false;
                default -> System.out.println("Invalid option, choose 1-3.");
            }
        }
    }*/
}
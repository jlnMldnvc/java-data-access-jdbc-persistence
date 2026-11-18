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
    //private final AlbumMenuActions albumActions = new AlbumMenuActions(albumDao, inputHelpers);
    private final AlbumMenuActions albumActions = new AlbumMenuActions(albumDao, artistDao, inputHelpers);

    private final DiscographyService discographyService = new DiscographyService(artistDao, albumDao);

    //
    public static void main(String[] args) {
        new Main().run();
    }

    private void showDiscographyByArtistId() {
        //int id = InputHelpers.readPositiveInt("Enter artist ID:");
        int id = inputHelpers.readPositiveInt("Enter artist ID:");
        //DiscographyService discographyService = new DiscographyService(artistDao, albumDao);
        Discography discography = discographyService.getDiscographyByArtistId(id);
        System.out.println(discography != null ? discography : "No artist with ID " + id);
    }

    private void run() {
        boolean running = true;
        while (running) {
            /*System.out.println("""
                    1. Add new artist
                    2. Show all artists
                    3. Show artist by ID
                    4. Delete artist
                    5. Edit artist
                    6. Show all albums
                    7. Filter artists by type
                    8. Filter artists by formation year
                    9. Show albums by artist ID
                    10. Show discography by artist ID
                    11. Show albums by publisher
                    12. Exit""");*/
            System.out.println("""
                    \n1. Add new artist
                    2. Show all artists
                    3. Show artist by ID
                    4. Delete artist
                    5. Edit artist
                    7. Filter artists by type
                    8. Filter artists by formation year
                    9. Manage albums of an artist
                    10. Show discography by artist ID
                    11. Show albums by publisher
                    12. Exit""");
            try {
                //int choice = InputHelpers.readPositiveInt("Choose option 1-12");
                int choice = inputHelpers.readPositiveInt("Choose option 1-12");
//
                /*System.out.println("Choose option 1-12");
                int choice = Integer.parseInt(scanner.nextLine());*/
//
                switch (choice) {
                    //case 1 -> ArtistMenuActions.addArtist();
                    case 1 -> artistActions.addArtist();
                    //case 2 -> ArtistMenuActions.showAllArtists();
                    case 2 -> artistActions.showAllArtists();
                    //case 3 -> ArtistMenuActions.showArtistById();
                    case 3 -> artistActions.showArtistById();
                    //case 4 -> ArtistMenuActions.deleteArtist();
                    case 4 -> artistActions.deleteArtist();
                    //case 5 -> ArtistMenuActions.editArtist();
                    case 5 -> artistActions.editArtist();
                    //case 6 -> AlbumMenuActions.showAllAlbums();
                    //case 6 -> albumActions.showAllAlbums();
                    //case 7 -> ArtistMenuActions.filterArtistsByType();
                    case 7 -> artistActions.filterArtistsByType();
                    //case 8 -> ArtistMenuActions.filterArtistsByYear();
                    case 8 -> artistActions.filterArtistsByYear();
                    //
                    //case 9 -> AlbumMenuActions.showAlbumsByArtistId();
                    //case 9 -> albumActions.showAlbumsByArtistId();
                    case 9 -> albumActions.manageAlbumsByArtist();
                    //
                    case 10 -> showDiscographyByArtistId();
                    //case 11 -> AlbumMenuActions.showAlbumsByPublisher();
                    case 11 -> albumActions.showAlbumsByPublisher();
                    case 12 -> running = false;
                    default -> System.out.println("Invalid option, choose 1-12");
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
package my;

import module java.base;
import my.inputMenu.AlbumMenuActions;
import my.inputMenu.ArtistMenuActions;
import my.inputMenu.InputHelpers;
import my.model.Discography;
import my.service.DiscographyService;


public class Main {
    public static void main(String[] args) {
        new Main().run();
    }

    private void showDiscographyByArtistId() {
        int id = InputHelpers.readPositiveInt("Enter artist ID:");
        DiscographyService discographyService = new DiscographyService(ArtistMenuActions.artistDao, AlbumMenuActions.albumDao);
        Discography discography = discographyService.getDiscographyByArtistId(id);
        IO.println(discography != null ? discography : "No artist with ID " + id);
    }

    private void run() {
        boolean running = true;
        while (running) {
            System.out.println("""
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
                    12. Exit""");
            try {
                int choice = InputHelpers.readPositiveInt("Choose option 1-12");
                switch (choice) {
                    case 1 -> ArtistMenuActions.addArtist();
                    case 2 -> ArtistMenuActions.showAllArtists();
                    case 3 -> ArtistMenuActions.showArtistById();
                    case 4 -> ArtistMenuActions.deleteArtist();
                    case 5 -> ArtistMenuActions.editArtist();
                    case 6 -> AlbumMenuActions.showAllAlbums();
                    case 7 -> ArtistMenuActions.filterArtistsByType();
                    case 8 -> ArtistMenuActions.filterArtistsByYear();
                    case 9 -> AlbumMenuActions.showAlbumsByArtistId();
                    case 10 -> showDiscographyByArtistId();
                    case 11 -> AlbumMenuActions.showAlbumsByPublisher();
                    case 12 -> running = false;
                    default -> IO.println("Invalid option, choose 1-12");
                }
            }
            //
            catch (NoSuchElementException e) {
                running = false;
            }
            //
            catch (RuntimeException e) {
                IO.println("Database error: " + e.getMessage() + (e.getCause() != null ? " (" + e.getCause().getMessage() + ")" : ""));
            }
            //
        }
    }
}
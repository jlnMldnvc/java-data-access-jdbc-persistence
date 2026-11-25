package my.input_menu;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;

import java.util.List;


public record AlbumMenuActions(AlbumDao albumDao, ArtistDao artistDao, InputHelpers inputHelpers) {

    public void showAlbumsByPublisher() {
        String publisher = inputHelpers.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        if (results.isEmpty()) {
            System.out.println("No albums found for publisher '" + publisher + "'.");
            return;
        }
        results.forEach(System.out::println);
    }

    //
    public void manageAlbums() {

        boolean managing = true;
        while (managing) {
            System.out.println("""
                
                1. Choose artist and manage their albums
                2. Show albums by publisher
                3. Back
                """);

            int choice = inputHelpers.readPositiveInt("Choose option 1-3:");

            switch (choice) {
                case 1 -> manageAlbumsByArtist();
                case 2 -> showAlbumsByPublisher();
                case 3 -> managing = false;
                default -> System.out.println("Invalid option, choose 1-3.");
            }
        }
    }
    //

    public void manageAlbumsByArtist() {
        int artistId = inputHelpers.readPositiveInt("Enter artist ID:");
        Artist artist = artistDao.getArtistById(artistId);
        if (artist == null) {
            System.out.println("No artist found with ID " + artistId + ".");
            return;
        }

        boolean managing = true;
        while (managing) {
            System.out.printf("""
                    %nAlbums of %s (ID %d):%n                    
                    1. Show all albums
                    2. Add new album
                    3. Edit album
                    4. Delete album
                    5. Back to main menu%n%n""", artist.getName(), artistId);

            int choice = inputHelpers.readPositiveInt("Choose option 1-5:");

            switch (choice) {
                case 1 -> showAlbumsForArtist(artistId);
                case 2 -> addAlbum(artistId);
                case 3 -> editAlbum(artistId);
                case 4 -> deleteAlbum(artistId);
                case 5 -> managing = false;
                default -> System.out.println("Invalid option. Choose 1-5.");
            }
        }
    }

    private void showAlbumsForArtist(int artistId) {
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }
        albums.forEach(System.out::println);
    }

    private void addAlbum(int artistId) {
        Album album = new Album();
        album.setArtistId(artistId);
        album.setTitle(inputHelpers.readRequiredText("Enter album title:"));
        album.setReleaseYear(inputHelpers.readPositiveInt("Enter release year:"));
        //
        if (album.getReleaseYear() < artistDao.getArtistById(artistId).getFormationYear()) {
            System.out.println("Album release year cannot be earlier than artist formation year.");
            return;
        }
        //
        album.setPublisher(inputHelpers.readRequiredText("Enter publisher:"));
        System.out.println(albumDao.insertAlbum(album) ? "Album added." : "Album was not added.");
    }

    private void editAlbum(int artistId) {
        showAlbumsForArtist(artistId);

        int albumId = inputHelpers.readPositiveInt("Enter the album ID to edit:");
        //
        Album album = findAlbumForArtist(artistId, albumId);
        if (album == null) {
            return;
        }
        //
        String title = inputHelpers.readOptionalText("New title (leave blank to keep '" + album.getTitle() + "'):");
        if (title != null) {
            album.setTitle(title);
        }

        Integer year = inputHelpers.readOptionalPositiveInt("New release year (leave blank to keep " + album.getReleaseYear() + "):");
        if (year != null) {
            album.setReleaseYear(year);
        }

        //
        if (album.getReleaseYear() < artistDao.getArtistById(artistId).getFormationYear()) {
            System.out.println("Album release year cannot be earlier than artist formation year.");
            return;
        }
        //

        String publisher = inputHelpers.readOptionalText("New publisher (leave blank to keep '" + album.getPublisher() + "'):");
        if (publisher != null) {
            album.setPublisher(publisher);
        }

        System.out.println(albumDao.updateAlbum(albumId, album) ? "Album updated." : "Album was not updated.");
    }

    private void deleteAlbum(int artistId) {
        showAlbumsForArtist(artistId);

        int albumId = inputHelpers.readPositiveInt("Enter the album ID to delete:");
        //
        Album album = findAlbumForArtist(artistId, albumId);
        if (album == null) {
            return;
        }
        //
        System.out.println(albumDao.deleteAlbum(albumId) ? "Album deleted." : "Album was not deleted.");
    }

    //

    private Album findAlbumForArtist(int artistId, int albumId) {
        Album album = albumDao.getAlbumById(albumId);
        if (album == null) {
            System.out.println("Album not found.");
            return null;
        }
        if (album.getArtistId() != artistId) {
            System.out.println("The album does not belong to this artist.");
            return null;
        }
        return album;
    }
}
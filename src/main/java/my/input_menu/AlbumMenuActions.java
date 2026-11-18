package my.input_menu;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;

import java.util.List;


public record AlbumMenuActions(AlbumDao albumDao, ArtistDao artistDao, InputHelpers inputHelpers) {

    //public static AlbumDao albumDao = new AlbumDao();

    /*public AlbumMenuActions(AlbumDao albumDao, InputHelpers inputHelpers) {
        this.albumDao = albumDao;
        this.inputHelpers = inputHelpers;
    }*/

    //

    /*public void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        if (albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        albums.forEach(System.out::println);
    }*/

    /*public void showAlbumsByArtistId() {
        int id = inputHelpers.readPositiveInt("Enter artist ID:");
        List<Album> albums = albumDao.getAlbumsByArtistId(id);
        if (albums.isEmpty()) {
            System.out.println("No albums found for ID '" + id + "'.");
            return;
        }
        albums.forEach(System.out::println);
    }*/

    //

    public void showAlbumsByPublisher() {
        String publisher = inputHelpers.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        if (results.isEmpty()) {
            System.out.println("No albums found for publisher '" + publisher + "'.");
            return;
        }
        results.forEach(System.out::println);
    }

    /// ///////////////////////////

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
                    Albums of %s (ID %d)
                    1. Show all albums
                    2. Add new album
                    3. Edit album
                    4. Delete album
                    5. Back to main menu
                    %n""", artist.getName(), artistId);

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
        album.setPublisher(inputHelpers.readRequiredText("Enter publisher:"));
        if (albumDao.insertAlbum(album)) {
            System.out.println("Album added.");
        } else {
            System.out.println("Album was not added.");
        }
    }

    private void editAlbum(int artistId) {
        showAlbumsForArtist(artistId);

        /*List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            return;
        }*/

        int albumId = inputHelpers.readPositiveInt("Enter the album ID to edit:");
        Album album = albumDao.getAlbumById(albumId);

        /*if (album == null || album.getArtistId() != artistId) {
            System.out.println("Album not found for this artist.");
            return;
        }*/
//
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }
        if (album.getArtistId() != artistId) {
            System.out.println("The album does not belong to this artist.");
            return;
        }
//
        String title = inputHelpers.readOptionalText("New title (leave blank to keep '" + album.getTitle() + "'):");
        if (title != null) {
            album.setTitle(title);
        }

        /*String yearText = inputHelpers.readOptionalText("New release year (leave blank to keep " + album.getReleaseYear() + "):");
        if (yearText != null) {
            try {
                int year = Integer.parseInt(yearText);
                if (year <= 0) {
                    System.out.println("Release year must be positive. Update cancelled.");
                    return;
                }
                album.setReleaseYear(year);
            } catch (NumberFormatException e) {
                System.out.println("Invalid release year. Update cancelled.");
                return;
            }
        }*/

        //
        Integer year = inputHelpers.readOptionalPositiveInt("New release year (leave blank to keep " + album.getReleaseYear() + "):");
        if (year != null) {
            album.setReleaseYear(year);
        }
        //

        String publisher = inputHelpers.readOptionalText("New publisher (leave blank to keep '" + album.getPublisher() + "'):");
        if (publisher != null) {
            album.setPublisher(publisher);
        }

        if (albumDao.updateAlbum(albumId, album)) {
            System.out.println("Album updated.");
        } else {
            System.out.println("Album was not updated.");
        }
    }

    private void deleteAlbum(int artistId) {
        showAlbumsForArtist(artistId);

        /*List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            return;
        }*/

        int albumId = inputHelpers.readPositiveInt("Enter the album ID to delete:");
        Album album = albumDao.getAlbumById(albumId);

        /*if (album == null || album.getArtistId() != artistId) {
            System.out.println("Album not found for this artist.");
            return;
        }*/
//
        if (album == null) {
            System.out.println("Album not found.");
            return;
        }
        if (album.getArtistId() != artistId) {
            System.out.println("The album does not belong to this artist.");
            return;
        }
//

        if (albumDao.deleteAlbum(albumId)) {
            System.out.println("Album deleted.");
        } else {
            System.out.println("Album was not deleted.");
        }
    }
}
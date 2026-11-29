package console;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Album;
import model.AlbumWithArtist;
import model.Artist;
import service.AlbumValidator;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;


public record AlbumMenu(AlbumDao albumDao, ArtistDao artistDao, ConsoleIO consoleIO) {

    public void showAlbumsByPublisher() {
        String publisher = consoleIO.readRequiredText("Enter publisher:");
        List<Album> albums = albumDao.getAlbumsByPublisher(publisher);
        //
        /*if (albums.isEmpty()) {            System.out.println("No albums found for publisher '" + publisher + "'.");            return;        }
        albums.forEach(System.out::println);*/
        //
        ConsoleIO.printAll(albums, "No albums found for publisher '" + publisher + "'.");
    }

    public void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        //
        /*if (albums.isEmpty()) {            System.out.println("No albums found.");            return;        }
        albums.forEach(System.out::println);*/
        //
        ConsoleIO.printAll(albums, "No albums found.");
    }

    public void showAlbumsWithArtistsByPublisher() {
        String publisher = consoleIO.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        //
        /*if (results.isEmpty()) {            System.out.println("No albums found for publisher '" + publisher + "'.");            return;        }
        results.forEach(System.out::println);*/
        //
        ConsoleIO.printAll(results, "No albums found for publisher '" + publisher + "'.");
    }

    public void manageAlbums() {
        boolean managing = true;
        while (managing) {

            System.out.println("""
                    
                    1. Choose artist and manage their albums
                    2. Show all albums
                    3. Show albums by publisher
                    4. Show albums by publisher with artists
                    0. Back
                    """);

            int choice = consoleIO.readIntInRange("Choose option 0-4:", 0, 4);

            switch (choice) {
                case 1 -> manageAlbumsByArtist();
                case 2 -> showAllAlbums();
                case 3 -> showAlbumsByPublisher();
                case 4 -> showAlbumsWithArtistsByPublisher();
                case 0 -> managing = false;
                //default -> System.out.println("Invalid option. Choose 0-4.");
            }
        }
    }
    //

    public void manageAlbumsByArtist() {
        int artistId = consoleIO.readPositiveInt("Enter artist ID:");

        /*Artist artist = artistDao.getArtistById(artistId);
        if (artist == null) {            return;        }*/

        Optional<Artist> artistResult = artistDao.getArtistById(artistId);
        if (artistResult.isEmpty()) {
            System.out.println("No artist found with ID " + artistId + ".");
            return;
        }
        Artist artist = artistResult.get();

        boolean managing = true;
        while (managing) {
            System.out.printf("""
                    %nAlbums of %s (ID %d):%n                   
                    1. Show all albums
                    2. Add new album
                    3. Edit album
                    4. Delete album
                    0. Back to album menu%n%n""", artist.getName(), artistId);

            int choice = consoleIO.readIntInRange("Choose option 0-4:", 0, 4);

            switch (choice) {
                case 1 -> showAlbumsForArtist(artistId);
                case 2 -> addAlbum(artist);
                case 3 -> editAlbum(artist);
                case 4 -> deleteAlbum(artist);
                case 0 -> managing = false;
                //default -> System.out.println("Invalid option. Choose 0-4.");
            }
        }
    }

    private void showAlbumsForArtist(int artistId) {
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        //
        /*if (albums.isEmpty()) {            System.out.println("This artist has no albums.");            return;        }
        albums.forEach(System.out::println);*/
        //
        ConsoleIO.printAll(albums, "This artist has no albums.");
    }

    private void addAlbum(Artist artist) {

        int artistId = artist.getId();

        Album album = new Album();
        album.setArtistId(artistId);
        album.setTitle(consoleIO.readRequiredText("Enter album title:"));
        album.setReleaseYear(consoleIO.readPositiveInt("Enter release year:"));
        album.setPublisher(consoleIO.readRequiredText("Enter publisher:"));

        /*Artist artist = artistDao.getArtistById(artistId);
        if (album.getReleaseYear() < artist.getFormationYear()) {            return;        }*/
        //
        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get());
            return;
        }
        //
        System.out.println("Album added with ID " + albumDao.insertAlbum(album) + ".");
    }

    private void editAlbum(Artist artist) {

        int artistId = artist.getId();
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }

        albums.forEach(System.out::println);

        int albumId = consoleIO.readPositiveInt("Enter the album ID to edit:");
        Album album = findAlbum(albums, albumId);
        if (album == null) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }

        String title = consoleIO.readOptionalText("New title (leave blank to keep '" + album.getTitle() + "'):");
        if (title != null) {
            album.setTitle(title);
        }

        Integer year = consoleIO.readOptionalPositiveInt("New release year (leave blank to keep " + album.getReleaseYear() + "):");
        if (year != null) {
            album.setReleaseYear(year);
        }

        String publisher = consoleIO.readOptionalText("New publisher (leave blank to keep '" + album.getPublisher() + "'):");
        if (publisher != null) {
            album.setPublisher(publisher);
        }

        /*if (album.getReleaseYear() < artistDao.getArtistById(artistId).getFormationYear()) {            return;        }*/

        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get());
            return;
        }

        System.out.println(albumDao.updateAlbum(albumId, album) ? "Album updated." : "Album was not updated.");
    }

    private void deleteAlbum(Artist artist) {

        int artistId = artist.getId();

        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }

        albums.forEach(System.out::println);

        int albumId = consoleIO.readPositiveInt("Enter the album ID to delete:");
        Album album = findAlbum(albums, albumId);
        if (album == null) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }
        System.out.println(albumDao.deleteAlbum(albumId) ? "Album deleted." : "Album was not deleted.");
    }

    /*private Album findAlbumForArtist(int artistId, int albumId) {

     *//*Album album = albumDao.getAlbumById(albumId);
        if (album == null) {                  return null;        }*//*

        Optional<Album> albumOptional = albumDao.getAlbumById(albumId);
        if (albumOptional.isEmpty()) {            return null;        }
        Album album = albumOptional.get();
        if (album.getArtistId() != artistId) {            return null;        }
        return album;
    }*/

    private Album findAlbum(List<Album> albums, int albumId) {
        Stream<Album> albumsStream = albums
                .stream()
                .filter(album -> album.getId() == albumId);
        Optional<Album> optionalAlbum = albumsStream.findFirst();
        return optionalAlbum.orElse(null);
    }
}
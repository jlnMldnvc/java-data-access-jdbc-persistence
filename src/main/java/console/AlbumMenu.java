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
        ConsoleIO.printAll(albums, "No albums found for publisher '" + publisher + "'.");
    }

    public void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        ConsoleIO.printAll(albums, "No albums found.");
    }

    public void showAlbumsWithArtistsByPublisher() {
        String publisher = consoleIO.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> results = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        ConsoleIO.printAll(results, "No albums found for publisher '" + publisher + "'.");
    }

    public void manageAlbums() {
        /*boolean managing = true;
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
            }
        }*/
        //
        new Menu("Album operations:", consoleIO,
                Menu.item("Choose artist and manage their albums", this::manageAlbumsByArtist),
                Menu.item("Show all albums", this::showAllAlbums),
                Menu.item("Show albums by publisher", this::showAlbumsByPublisher),
                Menu.item("Show albums by publisher with artists", this::showAlbumsWithArtistsByPublisher)
        ).run();
    }
    //

    public void manageAlbumsByArtist() {
        int artistId = consoleIO.readPositiveInt("Enter artist ID:");
        Optional<Artist> artistResult = artistDao.getArtistById(artistId);
        if (artistResult.isEmpty()) {
            System.out.println("No artist found with ID " + artistId + ".");
            return;
        }
        Artist artist = artistResult.get();
        //
        /*boolean managing = true;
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
            }
        }*/
        //
        new Menu("Albums of " + artist.getName() + " (ID " + artistId + "):", "Back to album menu", consoleIO,
                Menu.item("Show all albums", () -> showAlbumsForArtist(artistId)),
                Menu.item("Add new album", () -> addAlbum(artist)),
                Menu.item("Edit album", () -> editAlbum(artist)),
                Menu.item("Delete album", () -> deleteAlbum(artist))
        ).run();
        //
    }

    private void showAlbumsForArtist(int artistId) {
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        ConsoleIO.printAll(albums, "This artist has no albums.");
    }

    private void addAlbum(Artist artist) {
        int artistId = artist.getId();
        Album album = new Album();
        album.setArtistId(artistId);
        album.setTitle(consoleIO.readRequiredText("Enter album title:"));
        album.setReleaseYear(consoleIO.readPositiveInt("Enter release year:"));
        album.setPublisher(consoleIO.readRequiredText("Enter publisher:"));
        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get() + " Album was not added.");
            return;
        }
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

        //Album album = findAlbum(albums, albumId);
        Optional<Album> albumOptional = findAlbum(albums, albumId);
        /*if (album == null) {            return;        }*/
        if (albumOptional.isEmpty()) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }
        Album album = albumOptional.get();
        readAlbumChanges(album);

        /*if (album.getReleaseYear() < artistDao.getArtistById(artistId).getFormationYear()) {            return;        }*/

        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get() + " Update cancelled.");
            return;
        }

        System.out.println(albumDao.updateAlbum(albumId, album) ? "Album updated." : "Album was not updated.");
    }

    //
    /*private void readAlbumChanges(Album album) {
        String title = consoleIO.readOptionalText("New title (leave blank to keep '" + album.getTitle() + "'):");
        if (title != null) album.setTitle(title);
        Integer year = consoleIO.readOptionalPositiveInt("New release year (leave blank to keep " + album.getReleaseYear() + "):");
        if (year != null) album.setReleaseYear(year);
        String publisher = consoleIO.readOptionalText("New publisher (leave blank to keep '" + album.getPublisher() + "'):");
        if (publisher != null) album.setPublisher(publisher);
    }*/
    //
    private void readAlbumChanges(Album album) {
        album.setTitle(consoleIO.readTextOrKeep("New title", album.getTitle()));
        album.setReleaseYear(consoleIO.readPositiveIntOrKeep("New release year", album.getReleaseYear()));
        album.setPublisher(consoleIO.readTextOrKeep("New publisher", album.getPublisher()));
    }
    //

    private void deleteAlbum(Artist artist) {

        int artistId = artist.getId();

        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }

        albums.forEach(System.out::println);

        int albumId = consoleIO.readPositiveInt("Enter the album ID to delete:");

        //Album album = findAlbum(albums, albumId);
        Optional<Album> albumOptional = findAlbum(albums, albumId);
        /*if (album == null) {            return;        }*/
        if (albumOptional.isEmpty()) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }

        System.out.println(albumDao.deleteAlbum(albumId) ? "Album deleted." : "Album was not deleted.");
    }

    //private Album findAlbum(List<Album> albums, int albumId) {
    private Optional<Album> findAlbum(List<Album> albums, int albumId) {

        Stream<Album> albumsStream = albums
                .stream()
                .filter(album -> album.getId() == albumId);

        /*Optional<Album> optionalAlbum = albumsStream.findFirst();
        return optionalAlbum.orElse(null);*/

        return albumsStream.findFirst();
    }
}
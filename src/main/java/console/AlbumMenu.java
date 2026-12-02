package console;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Album;
import model.Artist;
import service.AlbumValidator;

import java.util.List;
import java.util.Optional;

public final class AlbumMenu {
    private final AlbumDao albumDao;
    private final ArtistDao artistDao;
    private final ConsoleIO consoleIO;

    public AlbumMenu(AlbumDao albumDao, ArtistDao artistDao, ConsoleIO consoleIO) {
        this.albumDao = albumDao;
        this.artistDao = artistDao;
        this.consoleIO = consoleIO;
    }

    /*public void showAlbumsByPublisher() {
        String publisher = consoleIO.readRequiredText("Enter publisher:");
        ConsoleIO.printAll(albumDao.getAlbumsByPublisher(publisher), "No albums found for publisher '" + publisher + "'.");
    }*/

    public void showAllAlbums() {
        ConsoleIO.printAll(albumDao.getAllAlbums(), "No albums found.");
    }

    public void showAlbumsWithArtistsByPublisher() {
        String publisher = consoleIO.readRequiredText("Enter publisher:");
        ConsoleIO.printAll(albumDao.getAlbumsWithArtistsByPublisher(publisher), "No albums found for publisher '" + publisher + "'.");
    }

    public void manageAlbums() {
        new Menu("Album operations:",
                consoleIO,
                Menu.item("Choose artist and manage their albums", this::manageAlbumsByArtist),
                Menu.item("Show all albums", this::showAllAlbums),
                //Menu.item("Show albums by publisher", this::showAlbumsByPublisher),
                Menu.item("Show albums by publisher with artists", this::showAlbumsWithArtistsByPublisher)
        ).run();
    }

    public void manageAlbumsByArtist() {
        int artistId = consoleIO.readPositiveInt("Enter artist ID:");

        Optional<Artist> artistResult = artistDao.getArtistById(artistId);
        if (artistResult.isEmpty()) {
            System.out.println("No artist found with ID " + artistId + ".");
            return;
        }

        Artist artist = artistResult.get();

        new Menu("Albums of " + artist.getName() + " (ID " + artistId + "):",
                "Back to album menu",
                consoleIO,
                Menu.item("Show all albums", () -> showAlbumsForArtist(artistId)),
                Menu.item("Add new album", () -> addAlbum(artist)),
                Menu.item("Edit album", () -> editAlbum(artist)),
                Menu.item("Delete album", () -> deleteAlbum(artist))
        ).run();
    }

    private void showAlbumsForArtist(int artistId) {
        ConsoleIO.printAll(albumDao.getAlbumsByArtistId(artistId), "This artist has no albums.");
    }

    private void addAlbum(Artist artist) {
        Album album = new Album();
        album.setArtistId(artist.getId());
        album.setTitle(consoleIO.readRequiredText("Enter album title:"));
        album.setReleaseYear(consoleIO.readPositiveInt("Enter release year:"));
        //
        Optional<String> yearError = AlbumValidator.validateReleaseYear(artist, album.getReleaseYear());
        if (yearError.isPresent()) {
            System.out.println(yearError.get() + " Album was not added.");
            return;
        }
        //
        album.setPublisher(consoleIO.readRequiredText("Enter publisher:"));

        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get() + " Album was not added.");
            return;
        }
        System.out.println("Album added with ID " + albumDao.insertAlbum(album) + ".");
    }

    private void editAlbum(Artist artist) {
        List<Album> albums = albumDao.getAlbumsByArtistId(artist.getId());
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }

        albums.forEach(System.out::println);

        int albumId = consoleIO.readPositiveInt("Enter the album ID to edit:");
        Optional<Album> albumOptional = findAlbum(albums, albumId);
        if (albumOptional.isEmpty()) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }
        Album album = albumOptional.get();
        readAlbumChanges(album);

        Optional<String> validationError = AlbumValidator.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get() + " Update cancelled.");
            return;
        }

        System.out.println(albumDao.updateAlbum(albumId, album) ? "Album updated." : "Album was not updated.");
    }

    private void readAlbumChanges(Album album) {
        album.setTitle(consoleIO.readTextOrKeep("New title", album.getTitle()));
        album.setReleaseYear(consoleIO.readPositiveIntOrKeep("New release year", album.getReleaseYear()));
        album.setPublisher(consoleIO.readTextOrKeep("New publisher", album.getPublisher()));
    }

    private void deleteAlbum(Artist artist) {
        List<Album> albums = albumDao.getAlbumsByArtistId(artist.getId());
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }
        albums.forEach(System.out::println);

        int albumId = consoleIO.readPositiveInt("Enter the album ID to delete:");
        Optional<Album> albumOptional = findAlbum(albums, albumId);
        if (albumOptional.isEmpty()) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }

        boolean confirmed = consoleIO.readConfirmation("Delete album '" + albumOptional.get().getTitle() + "'?");
        if (!confirmed) {
            System.out.println("Deletion cancelled.");
            return;
        }

        System.out.println(albumDao.deleteAlbum(albumId) ? "Album deleted." : "Album was not deleted.");
    }

    private Optional<Album> findAlbum(List<Album> albums, int albumId) {
        return albums.stream().filter(album -> album.getId() == albumId).findFirst();
    }
}
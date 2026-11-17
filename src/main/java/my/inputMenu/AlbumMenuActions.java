package my.inputMenu;

import my.dao.AlbumDao;
import my.model.Album;
import my.model.AlbumWithArtist;

import java.util.List;

public class AlbumMenuActions {
    public static AlbumDao albumDao = new AlbumDao();

    public static void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        if (albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        albums.forEach(System.out::println);
    }

    public static void showAlbumsByArtistId() {
        int id = InputHelpers.readPositiveInt("Enter artist ID:");
        List<Album> albums = albumDao.getAlbumsByArtistId(id);
        if (albums.isEmpty()) {
            System.out.println("No albums found for ID '" + id + "'.");
            return;
        }
        albums.forEach(System.out::println);
    }

    public static void showAlbumsByPublisher() {
        String publisher = InputHelpers.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> albumWithArtists = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        if (albumWithArtists.isEmpty()) {
            System.out.println("No album with artists found.");
            return;
        }
        albumWithArtists.forEach(IO::println);
    }
}
package my.input_menu;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;

import java.util.List;

public class AlbumMenuActions {
    //public static AlbumDao albumDao = new AlbumDao();
    //
    private final ArtistDao artistDao;
    private final AlbumDao albumDao;
    private final InputHelpers inputHelpers;

    public AlbumMenuActions(ArtistDao artistDao,
                             AlbumDao albumDao,
                             InputHelpers inputHelpers) {
        this.artistDao = artistDao;
        this.albumDao = albumDao;
        this.inputHelpers = inputHelpers;
    }

    //

    public /*static*/ void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        if (albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        albums.forEach(System.out::println);
    }

    public /*static*/ void showAlbumsByArtistId() {
        int id = inputHelpers.readPositiveInt("Enter artist ID:");
        List<Album> albums = albumDao.getAlbumsByArtistId(id);
        if (albums.isEmpty()) {
            System.out.println("No albums found for ID '" + id + "'.");
            return;
        }
        albums.forEach(System.out::println);
    }

    public /*static*/ void showAlbumsByPublisher() {
        String publisher = inputHelpers.readRequiredText("Enter publisher:");
        List<AlbumWithArtist> albumWithArtists = albumDao.getAlbumsWithArtistsByPublisher(publisher);
        if (albumWithArtists.isEmpty()) {
            System.out.println("No album with artists found.");
            return;
        }
        albumWithArtists.forEach(System.out::println);
    }
}
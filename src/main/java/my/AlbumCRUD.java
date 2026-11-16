package my;

import my.dao.AlbumDao;
import my.model.Album;

import java.util.List;

import static my.InputHelpers.readPositiveNumber;

public class AlbumCRUD {
    static AlbumDao albumDao = new AlbumDao();

    public static void showAllAlbums() {
        IO.println("All albums:");
        List<Album> allAlbums = albumDao.getAllAlbums();
        for (Album album : allAlbums) {
            IO.println(album);
        }
    }

    public static void showAllAlbumsOfArtist(/*int id*/) {
        //
        /*IO.println("Enter Artist ID, for example 1");
        int id = Integer.parseInt(scanner.nextLine());*/
        //
        int id = readPositiveNumber("Enter artist ID:");
        //
        List<Album> albumsOfArtist = albumDao.getAlbumsByArtistId(id);
        for (Album album : albumsOfArtist) {
            IO.println(album);
        }
    }
}
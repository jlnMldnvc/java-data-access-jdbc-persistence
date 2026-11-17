package my;

import my.dao.AlbumDao;

import static my.InputHelpers.readPositiveNumber;

public class AlbumCRUD {
    static AlbumDao albumDao = new AlbumDao();

    public static void showAllAlbums() {
        //List<Album> allAlbums = albumDao.getAllAlbums();
        /*for (Album album : allAlbums) {            IO.println(album);        }*/
        //allAlbums.forEach(IO::println);
        //
        albumDao.getAllAlbums().forEach(IO::println);
    }

    public static void showAllAlbumsOfArtist(/*int id*/) {
        //
        /*IO.println("Enter Artist ID, for example 1");
        int id = Integer.parseInt(scanner.nextLine());*/
        //
        //int id = readPositiveNumber("Enter artist ID:");
        //
        //List<Album> albumsOfArtist = albumDao.getAlbumsByArtistId(id);
        /*for (Album album : albumsOfArtist) {            IO.println(album);        }*/
        //albumsOfArtist.forEach(System.out::println);
        //
        albumDao.getAlbumsByArtistId(readPositiveNumber("Enter artist ID:")).forEach(IO::println);
    }

    public static void showAlbumWithArtist() {
        /*String publisher = InputHelpers.readRequiredText("Enter publisher, for example 'EMI'");
        albumDao.getAlbumsWithArtistsByPublisher(publisher).forEach(IO::println);*/
        albumDao.getAlbumsWithArtistsByPublisher(InputHelpers.readRequiredText("Enter publisher, for example 'EMI'")).forEach(IO::println);
    }
}
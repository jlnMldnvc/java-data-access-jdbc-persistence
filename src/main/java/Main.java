import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;
import my.model.Discography;
import my.service.DiscographyService;

void main() {
    ArtistDao artistDao = new ArtistDao();
    AlbumDao albumDao = new AlbumDao();

    Artist artist1 = new Artist();
    artist1.setName("Miley Cyrus");
    artist1.setType("solo");
    artist1.setFormationYear(2001);
    artist1.setDissolutionYear(null);
    artist1.setOfficialSite("https://www.mileycyrus.com");
    artistDao.insertArtist(artist1);

    IO.println("All artists:");
    List<Artist> allArtists = artistDao.getAllArtists();
    for (Artist artist : allArtists) {
        IO.println(artist);
    }

    //

    IO.println("All albums:");
    List<Album> allAlbums = albumDao.getAllAlbums();
    for (Album album : allAlbums) {
        IO.println(album);
    }

    //

    IO.println("\nArtist by ID:");
    Artist found = artistDao.getArtistById(6);
    IO.println(found);

    Artist updated = new Artist();
    updated.setName("Adele");
    updated.setType("solo");
    updated.setFormationYear(2006);
    updated.setDissolutionYear(null);
    updated.setOfficialSite("https://www.adele.com");
    artistDao.updateArtist(2, updated);

    artistDao.deleteArtist(6);

    //

    IO.println("\nSolo artists:");
    //List<Artist> soloArtists = artistDao.getArtistsByTypeSolo();
    List<Artist> soloArtists = artistDao.getArtistsByType("solo");
    for (Artist artist : soloArtists) {
        IO.println(artist);
    }

    IO.println("\nArtists formed after year 2000:");
    //List<Artist> formedAfter = artistDao.getArtistsFormedAfter2000();
    List<Artist> formedAfter = artistDao.getArtistsFormedAfter(2000);
    for (Artist artist : formedAfter) {
        IO.println(artist);
    }

    //

    List<Album> albumsOfArtist = albumDao.getAlbumsByArtistId(3);
    for (Album album : albumsOfArtist) {
        IO.println(album);
    }

    //

    DiscographyService discographyService = new DiscographyService();
    Discography discography = discographyService.getDiscographyByArtistId(1);
    System.out.println(discography);

    List<AlbumWithArtist> albumWithArtists = albumDao.getAlbumsWithArtistsByPublisher("EMI");
    for (AlbumWithArtist albumWithArtist : albumWithArtists) {
        IO.println(albumWithArtist);
    }
}
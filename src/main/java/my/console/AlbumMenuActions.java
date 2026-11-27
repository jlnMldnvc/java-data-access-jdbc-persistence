package my.console;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;
import my.service.AlbumService;

import java.util.List;
import java.util.Optional;


public record AlbumMenuActions(AlbumDao albumDao, ArtistDao artistDao, InputHelpers inputHelpers) {
    //
    public void showAlbumsByPublisher() {
        String publisher = inputHelpers.readRequiredText("Enter publisher:");
        List<Album> albums = albumDao.getAlbumsByPublisher(publisher);
        if (albums.isEmpty()) {
            System.out.println("No albums found for publisher '" + publisher + "'.");
            return;
        }
        albums.forEach(System.out::println);
    }

    //
    public void showAllAlbums() {
        List<Album> albums = albumDao.getAllAlbums();
        if (albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        albums.forEach(System.out::println);
    }

    //
    public void showAlbumsWithArtistsByPublisher() {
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
            /*System.out.println("""1. Choose artist and manage their albums   2. Show albums by publisher   3. Back""");*/
            System.out.println("""
                    
                    1. Choose artist and manage their albums
                    2. Show all albums
                    3. Show albums by publisher
                    4. Show albums by publisher with artists
                    0. Back
                    """);
            //
            //int choice = inputHelpers.readPositiveInt("Choose option 1-3:");
            int choice = inputHelpers.readIntInRange("Choose option 0-4:", 0, 4);
            //
            /*switch (choice) {
                case 1 -> manageAlbumsByArtist();
                case 2 -> showAlbumsByPublisher();
                case 3 -> managing = false;
                default -> System.out.println("Invalid option, choose 1-3.");
            }*/
            switch (choice) {
                case 1 -> manageAlbumsByArtist();
                case 2 -> showAllAlbums();
                case 3 -> showAlbumsByPublisher();
                case 4 -> showAlbumsWithArtistsByPublisher();
                case 0 -> managing = false;
                default -> System.out.println("Invalid option. Choose 0-4.");
            }
        }
    }
    //

    public void manageAlbumsByArtist() {
        int artistId = inputHelpers.readPositiveInt("Enter artist ID:");
        //
        /*Artist artist = artistDao.getArtistById(artistId);
        if (artist == null) {            return;        }*/
        //
        Optional<Artist> artistResult = artistDao.getArtistById(artistId);
        if (artistResult.isEmpty()) {
            System.out.println("No artist found with ID " + artistId + ".");
            return;
        }
        Artist artist = artistResult.get();
        //
        boolean managing = true;
        while (managing) {
            System.out.printf("""
                    %nAlbums of %s (ID %d):%n                   
                    1. Show all albums
                    2. Add new album
                    3. Edit album
                    4. Delete album
                    0. Back to album menu%n%n""", artist.getName(), artistId);
            //
            //int choice = inputHelpers.readPositiveInt("Choose option 1-5:");
            int choice = inputHelpers.readIntInRange("Choose option 0-4:", 0, 4);
            //
            switch (choice) {
                //
                //case 1 -> showAlbumsForArtist(artistId);
                case 1 -> showAlbumsForArtist(artist.getId());
                //
                //case 2 -> addAlbum(artistId);
                case 2 -> addAlbum(artist);
                //
                //case 3 -> editAlbum(artistId);
                case 3 -> editAlbum(artist);
                //
                //case 4 -> deleteAlbum(artistId);
                case 4 -> deleteAlbum(artist);
                //
                case 0 -> managing = false;
                default -> System.out.println("Invalid option. Choose 0-4.");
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

    //
    //private void addAlbum(int artistId) {
    private void addAlbum(Artist artist) {
        //
        int artistId = artist.getId();
        //
        Album album = new Album();
        album.setArtistId(artistId);
        album.setTitle(inputHelpers.readRequiredText("Enter album title:"));
        album.setReleaseYear(inputHelpers.readPositiveInt("Enter release year:"));
        //
        /*Artist artist = artistDao.getArtistById(artistId);
        if (album.getReleaseYear() < artist.getFormationYear()) {            return;        }*/
        //
        /*if (AlbumService.isYearInvalid(artist, album))
            return;*/
        //
        Optional<String> validationError = AlbumService.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get());
            return;
        }
        //
        album.setPublisher(inputHelpers.readRequiredText("Enter publisher:"));
        //
        int newAlbumId = albumDao.insertAlbum(album);
        System.out.println("Album added with ID " + newAlbumId + ".");
        //
    }

    //
    //private boolean isYearInvalid(int artistId, Album album) {
    /*private boolean isYearInvalid(Artist artist, Album album) {
        //
        *//*Optional<Artist> artistOptional = artistDao.getArtistById(artistId);
        if (artistOptional.isEmpty()) {            return true;        }*//*
        //
        *//*if (album.getReleaseYear() <= 0) {            return true;        }*//*
        //
        //Artist artist = artistOptional.get();
        //
        if (artist.getDissolutionYear() != null && album.getReleaseYear() > artist.getDissolutionYear()) {            return true;        }
        //
        if (album.getReleaseYear() < artist.getFormationYear()) {            return true;        }
        return false;
    }*/

    //
    //private void editAlbum(int artistId) {
    private void editAlbum(Artist artist) {
        //
        int artistId = artist.getId();
        //
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }
        //
        //showAlbumsForArtist(artistId);
        albums.forEach(System.out::println);
        //
        int albumId = inputHelpers.readPositiveInt("Enter the album ID to edit:");
        //
        //Album album = findAlbumForArtist(artistId, albumId);
        Album album = findAlbum(albums, albumId);
        //
        if (album == null) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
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
        /*if (album.getReleaseYear() < artistDao.getArtistById(artistId).getFormationYear()) {            return;        }*/
        //
        /*if (AlbumService.isYearInvalid(artist, album))
            return;*/
        //
        Optional<String> validationError = AlbumService.validate(artist, album);
        if (validationError.isPresent()) {
            System.out.println(validationError.get());
            return;
        }
        //
        String publisher = inputHelpers.readOptionalText("New publisher (leave blank to keep '" + album.getPublisher() + "'):");
        if (publisher != null) {
            album.setPublisher(publisher);
        }

        System.out.println(albumDao.updateAlbum(albumId, album) ? "Album updated." : "Album was not updated.");
    }

    //private void deleteAlbum(int artistId) {
    private void deleteAlbum(Artist artist) {
        //
        int artistId = artist.getId();
        //
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        if (albums.isEmpty()) {
            System.out.println("This artist has no albums.");
            return;
        }
        //
        //showAlbumsForArtist(artistId);
        albums.forEach(System.out::println);
        //
        int albumId = inputHelpers.readPositiveInt("Enter the album ID to delete:");
        //
        //Album album = findAlbumForArtist(artistId, albumId);
        Album album = findAlbum(albums, albumId);
        //
        if (album == null) {
            System.out.println("No album found with ID " + albumId + " for this artist.");
            return;
        }
        //
        System.out.println(albumDao.deleteAlbum(albumId) ? "Album deleted." : "Album was not deleted.");
    }

    //

    /*private Album findAlbumForArtist(int artistId, int albumId) {
        //
        *//*Album album = albumDao.getAlbumById(albumId);
        if (album == null) {                  return null;        }*//*
        //
        Optional<Album> albumOptional = albumDao.getAlbumById(albumId);
        if (albumOptional.isEmpty()) {            return null;        }
        Album album = albumOptional.get();
        //
        if (album.getArtistId() != artistId) {            return null;        }
        return album;
    }*/

    private Album findAlbum(List<Album> albums, int albumId) {
        return albums
                .stream()
                .filter(album -> album.getId() == albumId)
                .findFirst()
                .orElse(null);
    }
}
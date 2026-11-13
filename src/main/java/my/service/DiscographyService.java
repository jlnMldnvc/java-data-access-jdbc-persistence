package my.service;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.dao.DaoHelpers;
import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;
import my.model.Discography;

import java.util.List;


public class DiscographyService {
    public Discography getDiscographyByArtistId(int artistId) {
        ArtistDao artistDao = new ArtistDao();
        Artist artist = artistDao.getArtistById(artistId);
        if (artist != null) {
            AlbumDao albumDao = new AlbumDao();
            List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
            return new Discography(artist, albums);
        }
        return null;
    }
}
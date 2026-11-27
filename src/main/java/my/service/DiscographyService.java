package my.service;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Album;
import my.model.Artist;
import my.model.Discography;

import java.util.List;

public record DiscographyService(ArtistDao artistDao, AlbumDao albumDao) {

    public Discography getDiscographyByArtistId(int artistId) {
        Artist artist = artistDao.getArtistById(artistId);
        if (artist != null) {
            List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
            return new Discography(artist, albums);
        }
        return null;
    }
}
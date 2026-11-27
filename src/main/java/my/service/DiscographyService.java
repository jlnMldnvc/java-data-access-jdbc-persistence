package my.service;

import my.dao.AlbumDao;
import my.dao.ArtistDao;
import my.model.Discography;

import java.util.Optional;

public record DiscographyService(ArtistDao artistDao, AlbumDao albumDao) {

    /*public Discography getDiscographyByArtistId(int artistId) {
        Artist artist = artistDao.getArtistById(artistId);
        if (artist != null) {
            List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
            return new Discography(artist, albums);
        }
        return null;
    }*/

    public Optional<Discography> getDiscographyByArtistId(int artistId) {
        return artistDao
                .getArtistById(artistId)
                .map(artist -> new Discography(
                        artist,
                        albumDao.getAlbumsByArtistId(artistId)
                ));
    }
}
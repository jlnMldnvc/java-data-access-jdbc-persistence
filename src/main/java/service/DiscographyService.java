package service;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Artist;
import model.Discography;

import java.util.Optional;

public record DiscographyService(ArtistDao artistDao, AlbumDao albumDao) {

    public Optional<Discography> getDiscographyByArtistId(int artistId) {
        Optional<Artist> optionalArtist = artistDao.getArtistById(artistId);
        return optionalArtist.map(artist -> new Discography(artist, albumDao.getAlbumsByArtistId(artistId)));
    }
}
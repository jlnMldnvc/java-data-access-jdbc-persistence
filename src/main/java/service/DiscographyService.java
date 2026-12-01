package service;

import dao.AlbumDao;
import dao.ArtistDao;
import model.Album;
import model.Artist;
import model.Discography;

import java.util.List;
import java.util.Optional;

public record DiscographyService(ArtistDao artistDao, AlbumDao albumDao) {

    public Optional<Discography> getDiscographyByArtistId(int artistId) {
        Optional<Artist> optionalArtist = artistDao.getArtistById(artistId);
        List<Album> albums = albumDao.getAlbumsByArtistId(artistId);
        return optionalArtist.map(artist -> new Discography(artist, albums));
    }
}
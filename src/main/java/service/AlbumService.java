package service;

import model.Album;
import model.Artist;

import java.util.Optional;

public final class AlbumService {
    private AlbumService() {
    }

    public static Optional<String> validate(Artist artist, Album album) {
        if (artist == null || album == null)
            return Optional.of("Artist and album are required.");
        if (album.getReleaseYear() <= 0)
            return Optional.of("Release year must be positive.");
        if (album.getReleaseYear() < artist.getFormationYear())
            return Optional.of("Album release year cannot be earlier than artist formation year.");
        if (artist.getDissolutionYear() != null && album.getReleaseYear() > artist.getDissolutionYear())
            return Optional.of("Album release year cannot be later than artist dissolution year.");
        return Optional.empty();
    }
}
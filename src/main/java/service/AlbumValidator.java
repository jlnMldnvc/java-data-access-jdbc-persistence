package service;

import model.Album;
import model.Artist;

import java.time.Year;
import java.util.Optional;

public final class AlbumValidator {

    public static final int MAX_TITLE_LENGTH = 180;
    public static final int MAX_PUBLISHER_LENGTH = 150;

    private AlbumValidator() {
    }

    public static Optional<String> validate(Artist artist, Album album) {

        if (album.getTitle() == null || album.getTitle().isBlank())
            return Optional.of("Title is required.");

        if (album.getPublisher() == null || album.getPublisher().isBlank())
            return Optional.of("Publisher is required.");
        //
        if (album.getTitle().length() > MAX_TITLE_LENGTH)
            return Optional.of("Title must have at most " + MAX_TITLE_LENGTH + " characters.");

        if (album.getPublisher().length() > MAX_PUBLISHER_LENGTH)
            return Optional.of("Publisher must have at most " + MAX_PUBLISHER_LENGTH + " characters.");
        //
        /*int maxYear = Year.now().getValue() + 1;

        if (album.getReleaseYear() > maxYear)
            return Optional.of("Release year cannot be later than " + maxYear + ".");
        if (album.getReleaseYear() < artist.getFormationYear())
            return Optional.of("Album release year cannot be earlier than artist formation year.");
        if (artist.getDissolutionYear() != null && album.getReleaseYear() > artist.getDissolutionYear())
            return Optional.of("Album release year cannot be later than artist dissolution year.");

        return Optional.empty();*/
        //
        return validateReleaseYear(artist, album.getReleaseYear());
    }

    //
    public static Optional<String> validateReleaseYear(Artist artist, int releaseYear) {
        int maxYear = Year.now().getValue() + 1;

        if (releaseYear > maxYear) {
            return Optional.of("Release year cannot be later than " + maxYear + ".");
        }
        if (releaseYear < artist.getFormationYear()) {
            return Optional.of("Album release year cannot be earlier than artist formation year.");
        }
        if (artist.getDissolutionYear() != null && releaseYear > artist.getDissolutionYear()) {
            return Optional.of("Album release year cannot be later than artist dissolution year.");
        }

        return Optional.empty();
    }
    //
}
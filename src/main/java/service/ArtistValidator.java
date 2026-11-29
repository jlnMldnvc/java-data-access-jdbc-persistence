package service;

import model.Album;
import model.Artist;

import java.time.Year;
import java.util.List;
import java.util.Optional;

public final class ArtistValidator {
    public static final int MAX_NAME_LENGTH = 150;   // = VARCHAR(150)
    public static final int MAX_SITE_LENGTH = 255;   // = VARCHAR(255)
    public static final int MIN_YEAR = 1900;

    private ArtistValidator() {
    }

    public static Optional<String> validate(Artist artist) {
        String name = artist.getName();
        if (name == null || name.isBlank())
            return Optional.of("Name is required.");
        if (name.length() > MAX_NAME_LENGTH)
            return Optional.of("Name must have at most " + MAX_NAME_LENGTH + " characters.");
        if (artist.getType() == null)
            return Optional.of("Type is required.");

        int maxYear = Year.now().getValue();
        int formed = artist.getFormationYear();
        if (formed < MIN_YEAR || formed > maxYear)
            return Optional.of("Formation year must be between " + MIN_YEAR + " and " + maxYear + ".");

        Integer dissolved = artist.getDissolutionYear();
        if (dissolved != null) {
            if (dissolved < formed)
                return Optional.of("Dissolution year cannot be earlier than formation year.");
            if (dissolved > maxYear)
                return Optional.of("Dissolution year cannot be in the future.");
        }

        String site = artist.getOfficialSite();
        if (site != null && site.length() > MAX_SITE_LENGTH)
            return Optional.of("Website must have at most " + MAX_SITE_LENGTH + " characters.");

        return Optional.empty();
    }

    // Pravilo koje fali: nove godine umetnika ne smeju da naruše postojeće albume.
    public static Optional<String> validateAgainstAlbums(Artist artist, List<Album> albums) {
        for (Album album : albums) {
            Optional<String> error = AlbumValidator.validate(artist, album);
            if (error.isPresent())
                return Optional.of("Album '" + album.getTitle() + "': " + error.get());
        }
        return Optional.empty();
    }
}
package model;

import java.util.Optional;

public enum ArtistType {
    SOLO, BAND;

    public static Optional<ArtistType> parse(String text) {
        for (ArtistType t : values())
            if (t.name().equalsIgnoreCase(text))
                return Optional.of(t);
        return Optional.empty();
    }

    public String dbValue() { return name().toLowerCase(); }

    @Override
    public String toString() { return dbValue(); }
}
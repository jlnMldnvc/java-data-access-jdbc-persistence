package my.model;

import java.util.List;
import java.util.stream.Collectors;

public record Discography(Artist artist, List<Album> albums) {

    @Override
    public String toString() {
        String albumLines = albums.stream()
                .map(a -> "        " + a)
                .collect(Collectors.joining("\n"));

        return "Discography {\n    artist = " + artist + "\n    albums =\n" + albumLines + "\n}";
    }
}
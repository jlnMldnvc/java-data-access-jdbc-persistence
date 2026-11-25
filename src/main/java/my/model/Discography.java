package my.model;

import java.util.List;
import java.util.stream.Collectors;

public record Discography(Artist artist, List<Album> albums) {

    @Override
    public String toString() {
        String albumLines = albums
                .stream()
                .map(a -> "\t\t" + a)
                .collect(Collectors
                        .joining("\n"));

        return "Discography {\n\tartist = " + artist + "\n\talbums =\n" + albumLines + "\n}";
    }
}
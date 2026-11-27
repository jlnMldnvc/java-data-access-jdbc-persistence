package my.model;

import java.util.List;

public record Discography(Artist artist, List<Album> albums) {
    //
    public Discography {
        albums = List.copyOf(albums);
    }
    //

    @Override
    public String toString() {
        /*String albumLines = albums.stream().map(a -> "\t\t" + a).collect(Collectors.joining("\n"));
        return "Discography {\n\tartist = " + artist + "\n\talbums =\n" + albumLines + "\n}";*/
        //
        StringBuilder result = new StringBuilder("Discography {\n");
        result.append("\tartist = ").append(artist).append("\n");
        result.append("\talbums =\n");

        if (albums.isEmpty()) {
            result.append("\t\t(no albums)\n");
        } else {
            albums.forEach(album ->
                    result.append("\t\t").append(album).append("\n"));
        }

        result.append("}");
        return result.toString();
    }
}
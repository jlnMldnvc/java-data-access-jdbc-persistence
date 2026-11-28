package model;

import java.util.List;

public record Discography(Artist artist, List<Album> albums) {
    //
    public Discography {
        albums = List.copyOf(albums);
    }
    //

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Discography {\n");
        result.append("\tartist = ").append(artist).append("\n").append("\talbums =\n");
        if (albums.isEmpty())
            result.append("\t\t(no albums)\n");
        else
            albums.forEach(album -> result.append("\t\t").append(album).append("\n"));
        result.append("}");
        return result.toString();
    }
}
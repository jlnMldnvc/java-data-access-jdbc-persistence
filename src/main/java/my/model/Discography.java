package my.model;

import java.util.List;
import java.util.stream.Collectors;

public class Discography {
    private final Artist artist;
    private List<Album> albums;

    public void setAlbums(List<Album> albums) {
        this.albums = albums;
    }

    public Discography(Artist artist, List<Album> albums) {
        this.artist = artist;
        this.albums = albums;
    }

    @Override
    public String toString() {
        String albumLines = albums.stream()
                .map(a -> "        " + a)
                .collect(Collectors.joining("\n"));

        return "Discography {\n    artist = " + artist + "\n    albums =\n" + albumLines + "\n}";
    }
}
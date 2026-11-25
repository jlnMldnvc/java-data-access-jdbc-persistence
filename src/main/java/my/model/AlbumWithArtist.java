package my.model;

public record AlbumWithArtist(Artist artist, Album album) {

    @Override
    public String toString() {
        return "AlbumWithArtist  {\n\tartist = " + artist + "\n\talbum = " + album + "\n}";
    }
}
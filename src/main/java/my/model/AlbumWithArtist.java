package my.model;

public record AlbumWithArtist(Artist artist, Album album) {

    @Override
    public String toString() {
        return "AlbumWithArtist  {\n    artist = " + artist + "\n    album =\n        " + album + "\n}";
    }
}
package my.model;

public class AlbumWithArtist {
    private Artist artist;
    private Album album;

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public AlbumWithArtist(Artist artist, Album album) {
        this.artist = artist;
        this.album = album;
    }

    public AlbumWithArtist() {
    }

    @Override
    public String toString() {
        return "AlbumWithArtist  {\n    artist = " + artist + "\n    album =\n        " + album + "\n}";
    }
}
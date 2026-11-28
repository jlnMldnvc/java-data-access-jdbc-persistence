package model;

public final class Album {
    private int id;
    private int artistId;
    private String title;
    private int releaseYear;
    private String publisher;

    public Album() {
    }

    private Album(int id, int artistId, String title, int releaseYear, String publisher) {
        this.id = id;
        this.artistId = artistId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.publisher = publisher;
    }

    public static Album createAlbum(int id, int artistId, String title, int releaseYear, String publisher) {
        return new Album(id, artistId, title, releaseYear, publisher);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getArtistId() {
        return artistId;
    }

    public void setArtistId(int artistId) {
        this.artistId = artistId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Override
    public String toString() {
        return "Album { id = %d, artistId = %d, title = '%s', releaseYear = %d, publisher = '%s' }".formatted(id, artistId, title, releaseYear, publisher);
    }
}
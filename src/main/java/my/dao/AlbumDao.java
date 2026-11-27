package my.dao;

import my.model.Album;
import my.model.AlbumWithArtist;
import my.util.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class AlbumDao {
    public /*void*/ boolean insertAlbum(Album album) {
        String sql = """
                INSERT INTO album (artist_id, title, release_year, publisher) 
                VALUES (?, ?, ?, ?)""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            DaoHelpers.setAlbumFields(album, statement);
            //statement.executeUpdate();
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert album " + album, e);
        }
    }

    public boolean updateAlbum(int id, Album album) {
        String sql = """
                UPDATE album 
                SET artist_id = ?, title = ?, release_year = ?, publisher = ? 
                WHERE id = ?""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            DaoHelpers.setAlbumFields(album, statement);
            statement.setInt(5, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update album " + album, e);
        }
    }

    public boolean deleteAlbum(int id) {
        String sql = """
                DELETE FROM album 
                       WHERE id = ?""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete album with ID: " + id, e);
        }
    }

    public List<Album> getAllAlbums() {
        String sql = "SELECT * FROM album";
        //return DaoHelpers.executeAlbumQuery(sql);
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbum);
    }

    public Album getAlbumById(int id) {
        String sql = """
                SELECT * 
                FROM album 
                WHERE id = ?""";
        //List<Album> albums = DaoHelpers.executeAlbumQuery(sql, id);
        List<Album> albums = DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbum, id);
        //
        if (!albums.isEmpty()) {
            //
            return albums.get(0);
            //return albums.getFirst();
            //
        } else {
            return null;
        }
    }

    //

    public List<Album> getAlbumsByArtistId(int artistId) {
        String sql = """
                SELECT * 
                FROM album
                WHERE artist_id = ?""";
        /*List<Album> albums = DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbum, artistId);
        if (!albums.isEmpty()) {            return albums;        } else {            return null;        }*/
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbum, artistId);
    }

    //

    public List<Album> getAlbumsByPublisher(String publisher) {
        String sql = """
                SELECT *
                FROM album
                WHERE publisher = ?""";
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbum, publisher);
    }

    //
    public List<AlbumWithArtist> getAlbumsWithArtistsByPublisher(String publisher) {
        String sql = """
                SELECT
                    album.id AS album_id,
                    album.artist_id AS album_artist_id,
                    album.title AS album_title,
                    album.release_year,
                    album.publisher,
                    artist.id AS artist_id,
                    artist.name AS artist_name,
                    artist.type AS artist_type,
                    artist.formation_year,
                    artist.dissolution_year,
                    artist.official_site
                FROM
                    album
                        JOIN
                    artist ON artist.id = album.artist_id
                WHERE
                    album.publisher = ?
                    ORDER BY artist.name, album.title""";

        return DaoHelpers.executeQuery(sql, DaoHelpers::mapAlbumWithArtist, publisher);
    }
}
package my.dao;

import my.model.Album;
import my.model.AlbumWithArtist;
import my.model.Artist;
import my.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public final class DaoHelpers {
    private DaoHelpers() {
    }

    static void setArtistFields(Artist artist, PreparedStatement statement) throws SQLException {
        statement.setString(1, artist.getName());
        statement.setString(2, artist.getType());
        statement.setInt(3, artist.getFormationYear());
        if (artist.getDissolutionYear() != null) {
            statement.setInt(4, artist.getDissolutionYear());
        } else {
            statement.setNull(4, Types.INTEGER);
        }
        statement.setString(5, artist.getOfficialSite());
    }

    static void setAlbumFields(Album album, PreparedStatement statement) throws SQLException {
        statement.setInt(1, album.getArtistId());
        statement.setString(2, album.getTitle());
        statement.setInt(3, album.getReleaseYear());
        statement.setString(4, album.getPublisher());
    }

    /*static Artist mapResultSetToArtist(ResultSet resultSet) throws SQLException {
        Artist artist = new Artist();
        artist.setId(resultSet.getInt("id"));
        artist.setName(resultSet.getString("name"));
        artist.setType(resultSet.getString("type"));
        artist.setFormationYear(resultSet.getInt("formation_year"));
        int dissolutionYear = resultSet.getInt("dissolution_year");
        if (!resultSet.wasNull()) {            artist.setDissolutionYear(dissolutionYear);
        } else {            artist.setDissolutionYear(null);        }
        artist.setOfficialSite(resultSet.getString("official_site"));
        return artist;
    }*/

    /**
     * get row from DB and make Artist object
     */
    public static Artist mapArtist(ResultSet resultSet) throws SQLException {
        Artist artist = new Artist();
        artist.setId(resultSet.getInt("id"));
        artist.setName(resultSet.getString("name"));
        artist.setType(resultSet.getString("type"));
        artist.setFormationYear(resultSet.getInt("formation_year"));
        //
        int dissolutionYear = resultSet.getInt("dissolution_year");
        artist.setDissolutionYear(resultSet.wasNull() ? null : dissolutionYear);
        //
        artist.setOfficialSite(resultSet.getString("official_site"));
        return artist;
    }

    /*private static Album mapResultSetToAlbum(ResultSet resultSet) throws SQLException {
        Album album = new Album();
        album.setId(resultSet.getInt("id"));
        album.setArtistId(resultSet.getInt("artist_id"));
        album.setTitle(resultSet.getString("title"));
        album.setReleaseYear(resultSet.getInt("release_year"));
        album.setPublisher(resultSet.getString("publisher"));
        return album;
    }*/

    /**
     * get row from DB and make Album object
     */
    public static Album mapAlbum(ResultSet resultSet) throws SQLException {
        Album album = new Album();
        album.setId(resultSet.getInt("id"));
        album.setArtistId(resultSet.getInt("artist_id"));
        album.setTitle(resultSet.getString("title"));
        album.setReleaseYear(resultSet.getInt("release_year"));
        album.setPublisher(resultSet.getString("publisher"));
        return album;
    }

    /*static List<Artist> executeArtistQuery(String sql, Object... params) {
        List<Artist> artists = new ArrayList<>();
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {                statement.setObject(i + 1, params[i]);            }
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {                    artists.add(mapResultSetToArtist(resultSet));                }
            }
        } catch (SQLException e) {            e.printStackTrace();        }
        return artists;
    }*/

    /*static List<Album> executeAlbumQuery(String sql, Object... params) {
        List<Album> albums = new ArrayList<>();
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {                statement.setObject(i + 1, params[i]);            }
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {                    albums.add(mapResultSetToAlbum(resultSet));                }
            }
        } catch (SQLException e) {            e.printStackTrace();        }
        return albums;
    }*/

    /**
     * for every query - implement RowMapper interface rule (row from DB in object)
     */
    public static <T> List<T> executeQuery(String sql, RowMapper<T> mapper, Object... params) {
        List<T> list = new ArrayList<>();
        try (Connection connection = DatabaseUtil.getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                for (int i = 0; i < params.length; i++) {
                    statement.setObject(i + 1, params[i]);
                }
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        list.add(mapper.map(resultSet));    /* this row from DB is mapping in T object */
                    }
                }
            }
        } catch (SQLException e) {
            //e.printStackTrace();
            throw new RuntimeException("Query failed: " + sql, e);
        }
        return list;
    }

    //

    public static AlbumWithArtist mapAlbumWithArtist(ResultSet resultSet) throws SQLException {
        Album album = new Album();
        album.setId(resultSet.getInt("album_id"));
        album.setArtistId(resultSet.getInt("album_artist_id"));
        album.setTitle(resultSet.getString("album_title"));
        album.setReleaseYear(resultSet.getInt("release_year"));
        album.setPublisher(resultSet.getString("publisher"));
        //
        Artist artist = new Artist();
        artist.setId(resultSet.getInt("artist_id"));
        artist.setName(resultSet.getString("artist_name"));
        artist.setType(resultSet.getString("artist_type"));
        artist.setFormationYear(resultSet.getInt("formation_year"));
        int dissolutionYear = resultSet.getInt("dissolution_year");
        artist.setDissolutionYear(resultSet.wasNull() ? null : dissolutionYear);
        artist.setOfficialSite(resultSet.getString("official_site"));
        //
        return new AlbumWithArtist(artist, album);
    }
}
package my.dao;

import my.model.Artist;
import my.util.DatabaseUtil;

import java.sql.*;
import java.util.List;
import java.util.Optional;

public class ArtistDao {
    //
    //public boolean insertArtist(Artist artist) {
    public int insertArtist(Artist artist) {
        //
        String sql = """
                INSERT INTO artist (name, type, formation_year, dissolution_year, official_site) 
                VALUES (?, ?, ?, ?, ?)""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            DaoHelpers.setArtistFields(artist, statement);
            //
            //return statement.executeUpdate() > 0;
            statement.executeUpdate();
            //
            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }
            //
            throw new IllegalStateException("Insert succeeded, but no artist ID was returned.");
            //
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert artist: " + artist, e);
        }
    }

    public boolean updateArtist(int id, Artist artist) {
        String sql = """
                UPDATE artist 
                SET name = ?, type = ?, formation_year = ?, dissolution_year = ?, official_site = ? 
                WHERE id = ?""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            DaoHelpers.setArtistFields(artist, statement);
            statement.setInt(6, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update artist with ID " + id, e);
        }
    }

    public boolean deleteArtist(int id) {
        String sql = "DELETE FROM artist WHERE id = ?";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete artist with ID " + id, e);
        }
    }

    public List<Artist> getAllArtists() {
        //
        //String sql = "SELECT * FROM artist";
        String sql = """
                SELECT id, name, type, formation_year, dissolution_year, official_site
                FROM artist
                ORDER BY name""";
        //
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist);
    }

    //
    //public Artist getArtistById(int id) {
    public Optional<Artist> getArtistById(int id) {
        //
        //String sql = "SELECT * FROM artist WHERE id = ?";
        String sql = """
                SELECT id, name, type, formation_year, dissolution_year, official_site
                FROM artist
                WHERE id = ?""";
        //
        List<Artist> artists = DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, id);
        //
       /*if (!artists.isEmpty()) {            return artists.getFirst();
        } else {            return null;        }*/
        return artists.stream().findFirst();
    }

    public List<Artist> getArtistsByType(String type) {
        //String sql = "SELECT * FROM artist WHERE type = ?";
        String sql = """
                SELECT id, name, type, formation_year, dissolution_year, official_site
                FROM artist
                WHERE type = ?
                ORDER BY name""";
        //
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, type);
    }


    public List<Artist> getArtistsFormedAfter(int year) {
        //String sql = "SELECT * FROM artist WHERE formation_year > ?";
        String sql = """
                SELECT id, name, type, formation_year, dissolution_year, official_site
                FROM artist
                WHERE formation_year > ?
                ORDER BY formation_year, name""";
        //
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, year);
    }
}
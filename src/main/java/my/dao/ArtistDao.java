package my.dao;

import my.model.Artist;
import my.util.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ArtistDao {
    public /*void*/ boolean insertArtist(Artist artist) {
        String sql = """
                INSERT INTO artist (name, type, formation_year, dissolution_year, official_site) 
                VALUES (?, ?, ?, ?, ?)""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            DaoHelpers.setArtistFields(artist, statement);
            //statement.executeUpdate();
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            throw new RuntimeException("Failed to insert artist: " + artist, e);
        }
        //return false;
    }

    public /*void*/ boolean updateArtist(int id, Artist artist) {
        String sql = """
                UPDATE artist 
                SET name = ?, type = ?, formation_year = ?, dissolution_year = ?, official_site = ? 
                WHERE id = ?""";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            DaoHelpers.setArtistFields(artist, statement);
            statement.setInt(6, id);
            //statement.executeUpdate();
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            throw new RuntimeException("Failed to update artist with ID " + id, e);
            //return false;
        }
    }

    public boolean deleteArtist(int id) {
        String sql = "DELETE FROM artist WHERE id = ?";
        //int executed = -1;
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            /*executed = statement.executeUpdate();
            if (executed > 0) {
                //IO.println("Delete " + executed + " rows affected.");
                return true;
            }*/
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            //e.printStackTrace();
            throw new RuntimeException("Failed to delete artist with ID " + id, e);
        }
        //return false;
    }

    public List<Artist> getAllArtists() {
        String sql = "SELECT * FROM artist";
        //List<Artist> artists = new ArrayList<>();
        //return getArtists(artists, sql);
        //
        //return executeArtistQuery(sql);
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist);
    }

    public Artist getArtistById(int id) {
        String sql = "SELECT * FROM artist WHERE id = ?";
        //
        /*try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {                    return DaoHelpers.mapResultSetToArtist(resultSet);                }
            } catch (SQLException e) {                e.printStackTrace();            }
        } catch (SQLException e) {            e.printStackTrace();        }
        return null;*/
        //List<Artist> artists = executeArtistQuery(sql, id);
        //
        List<Artist> artists = DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, id);
        if (!artists.isEmpty()) {
            return artists.get(0);
            //return artists.getFirst();
        } else {
            return null;
        }
    }

    /*public List<Artist> getArtistsByTypeSolo() {
        List<Artist> artists = new ArrayList<>();
        String sql = "SELECT * FROM artist where type = 'solo'";
        return getArtists(artists, sql);
    }*/

    public List<Artist> getArtistsByType(String type) {
        String sql = "SELECT * FROM artist WHERE type = ?";
        //return executeArtistQuery(sql, type);
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, type);
    }

    /*private List<Artist> getArtists(List<Artist> artists, String sql) {
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {                artists.add(mapResultSetToArtist(resultSet));            }
        } catch (SQLException e) {            e.printStackTrace();        }
        return artists;
    }*/

   /* public List<Artist> getArtistsFormedAfter2000() {
        List<Artist> artists = new ArrayList<>();
        String sql = "SELECT * FROM artist where formation_year > 2000";
        return getArtists(artists, sql);
    }*/

    public List<Artist> getArtistsFormedAfter(int year) {
        String sql = "SELECT * FROM artist WHERE formation_year > ?";
        //return executeArtistQuery(sql, year);
        return DaoHelpers.executeQuery(sql, DaoHelpers::mapArtist, year);
    }
}
package my.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
I have 1 row from database
 Map this row in T class object
 where T is Artist or Album
 */

@FunctionalInterface
public interface RowMapper<T> {
    T map(ResultSet resultSet) throws SQLException;
}
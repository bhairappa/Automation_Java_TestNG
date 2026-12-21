package utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DBUtils {

    private static Connection getConnection() throws SQLException {
        String url = Configreader.getProperty("db.url");
        String user = Configreader.getProperty("db.username");
        String pass = Configreader.getProperty("db.password");
        return DriverManager.getConnection(url, user, pass);
    }

    public static List<Map<String,String>> executeQuery(String query, Object... params) {
    	List<Map<String,String>> results = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                while (rs.next()) {
                    Map<String, String> row = new LinkedHashMap<>();
                    for (int col = 1; col <= columnCount; col++) {
                        row.put(metaData.getColumnName(col), rs.getString(col));
                    }
                    results.add(row);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + query, e);
        }

        return results;
    }
}
package codex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnectionManager {
    public static Connection connectToDatabase(String url, String userName, String passWord) throws SQLException {
        return DriverManager.getConnection(url,userName, passWord);
    }
}

package codex;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class DataBaseManagerTest {

    @Test
    void testCannotConnectToDataBase(){
        try {
            final String userName = "root";
            final String passWord = "@Ololade02";
            final String url = "jdbc:mysql://localhost:3306/bigDawgz?createDatabaseIfNotExist=true";

            Connection connection = DataBaseConnectionManager.connectToDatabase(url, userName, passWord);
            assertNotNull(connection);
            assertTrue(connection.isValid(3));
        }catch (SQLException exception){
            assertNull(exception);
            exception.printStackTrace();
        }
    }
}

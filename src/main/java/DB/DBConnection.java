package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private Connection connection;
    private static DBConnection instanse;

    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/hotel_reservation", "root", "1234");
    }

    public static DBConnection getInstanse() throws SQLException {
        if (instanse == null) {
            instanse = new DBConnection();
        }
        return instanse;
    }


    public Connection getConnection() {
        return connection;
    }
}

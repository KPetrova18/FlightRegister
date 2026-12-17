import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static Connection connect() throws SQLException {
        String url = "jdbc:sqlserver://127.0.0.1:1435;"
                + "databaseName=airport_registry;"
                + "encrypt=true;trustServerCertificate=true;";

        String password = System.getenv("FLIGHT_SQL_PASSWORD");

        if (password == null || password.isEmpty()) {
            throw new SQLException("Паролата за SQL Server още не е зададена.");
        }

        return DriverManager.getConnection(url, "sa", password);
    }
}
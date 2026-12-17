import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class FlightRepository {
    public static void addFlight(String number, String destination,
                                 LocalDateTime departure, String gate,
                                 String status) throws SQLException {
        String sql = "INSERT INTO dbo.flights "
                + "(flight_number, destination, departure_at, gate, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setNString(1, number);
            statement.setNString(2, destination);
            statement.setTimestamp(3, Timestamp.valueOf(departure));
            statement.setNString(4, gate);
            statement.setNString(5, status);

            statement.executeUpdate();
        }
    }
        public static boolean deleteFlight(int id) throws SQLException {
        String sql = "DELETE FROM dbo.flights WHERE id = ?";

        try (Connection connection = Database.connect();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() == 1;
        }
    }
}
import java.sql.Connection;
import java.sql.SQLException;

public class TestDatabase {
    public static void main(String[] args) {
        try (Connection connection = Database.connect()) {
            System.out.println("Java се свърза с базата!");
        } catch (SQLException error) {
            System.out.println(error.getMessage());
        }
    }
}
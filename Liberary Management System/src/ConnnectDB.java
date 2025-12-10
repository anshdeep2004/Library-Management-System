import java.sql.Connection;
import java.sql.DriverManager;

class ConnectDB {
    public Connection connect() {
        try {
            String url = "jdbc:mysql://localhost:3306/liberarydb";
            String username = "root";
            String password = "#vedikaJ24";

            return DriverManager.getConnection(url, username, password);
        }
        catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
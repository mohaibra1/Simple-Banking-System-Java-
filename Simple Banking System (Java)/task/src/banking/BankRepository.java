package banking;

import org.sqlite.SQLiteDataSource;

import java.io.File;
import java.sql.*;

public class BankRepository {
    String f = "";
    SQLiteDataSource ds;

    public BankRepository(String filename) {
        String url = "jdbc:sqlite:" + filename;
        f = filename;

        ds = new SQLiteDataSource();
        ds.setUrl(url);
    }

    public void createDatabase() {
        try (Connection conn = ds.getConnection()) {
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS card (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "number TEXT NOT NULL," +
                        "pin TEXT NOT NULL," +
                        "balance INTEGER DEFAULT 0)");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addCard(String cardNumber, String pin, int balance) {
        try (Connection conn = ds.getConnection()) {
            try (Statement stmt = conn.createStatement()) {
                String sql = "INSERT INTO CARD(id, number, pin, balance) VALUES (?, ?, ?, ?)";

                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(2, cardNumber);
                pstmt.setString(3, pin);
                pstmt.setInt(4, balance);

                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public BankCard findCard(String cardNumber) {
        String sql = "SELECT * FROM CARD WHERE number = ?";

        try (Connection conn = ds.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cardNumber);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String number = rs.getString("number");
                String pin = rs.getString("pin");
                int balance = rs.getInt("balance");

                return new BankCard(number, pin, balance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void dropDatabase() {
//        File dbFile = new File(f);
//        if (dbFile.exists()) {
//            if (dbFile.delete()) {
//                System.out.println("Database file deleted successfully.");
//            } else {
//                System.err.println("Failed to delete database file. Is it still in use?");
//            }
//        }
    }
}

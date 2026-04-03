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

    public void addCard(BankCard card) {
        String cardNumber = card.getCardNumber();
        String pin = card.getPin();
        int balance = card.getBalance();
        try (Connection conn = ds.getConnection()) {
            String sql = "INSERT INTO CARD(id, number, pin, balance) VALUES (?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(2, cardNumber);
            pstmt.setString(3, pin);
            pstmt.setInt(4, balance);

                pstmt.executeUpdate();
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

    public void updateAmount(BankCard card, int amount) {
        String sql = "UPDATE CARD SET BALANCE = BALANCE + ? WHERE number = ?";

        try(Connection conn = ds.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, card.getCardNumber());

            pstmt.setInt(1, amount);
            pstmt.setString(2, card.getCardNumber());

            pstmt.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void transfer(String fromCard, String toCard, int amount){
        String withdrawsql = "UPDATE CARD SET balance = balance - ? WHERE number = ?";
        String depostsql = "UPDATE CARD SET balance = balance + ? WHERE number = ?";

        try(Connection conn = ds.getConnection()){
            conn.setAutoCommit(false);
            try (PreparedStatement withdraw = conn.prepareStatement(withdrawsql);
                PreparedStatement deposit = conn.prepareStatement(depostsql)){
                withdraw.setInt(1, amount);
                withdraw.setString(2, fromCard);
                withdraw.executeUpdate();

                deposit.setInt(1, amount);
                deposit.setString(2, toCard);
                deposit.executeUpdate();

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteCard(String cardNumber) {
        String sql = "DELETE FROM CARD WHERE number = ?";
        try(Connection conn = ds.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, cardNumber);
            pstmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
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
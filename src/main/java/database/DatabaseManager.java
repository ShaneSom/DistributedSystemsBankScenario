package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:bank.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        String usersTable =
            "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "username TEXT NOT NULL UNIQUE,"+
                "password_hash TEXT NOT NULL,"+
                "role TEXT NOT NULL" +
            ");";


        String accountsTable =
            "CREATE TABLE IF NOT EXISTS accounts ("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "user_id INTEGER NOT NULL," +
                "balance REAL NOT NULL DEFAULT 0," +
                "FOREIGN KEY(user_id) REFERENCES users(id)" +
            ");";

        String transactionsTable =
            "CREATE TABLE IF NOT EXISTS transactions ("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "account_id INTEGER NOT NULL,"+
                "type TEXT NOT NULL,"+
                "amount REAL NOT NULL,"+
                "timestamp TEXT NOT NULL,"+
                "FOREIGN KEY(account_id) REFERENCES accounts(id)" +
            ");"
        ;

        try (Connection conn = DatabaseManager.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(usersTable);
            stmt.execute(accountsTable);
            stmt.execute(transactionsTable);

            System.out.println("Database initialized.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

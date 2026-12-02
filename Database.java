import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement; //or preparedstatement ig
import java.util.Map;
import java.util.LinkedHashMap;
import org.mindrot.jbcrypt.BCrypt;

public class Database {

static Connection conn;  //connecting to the database

static {
    try {
        conn = DriverManager.getConnection("jdbc:sqlite:bank.db");
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS bank (username TEXT PRIMARY KEY, password_hash TEXT, name TEXT, surname TEXT, id_no TEXT, email TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS accounts (username TEXT, type TEXT, balance REAL, PRIMARY KEY (username, type))");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


//login
public static boolean get_db_password(){

    String getpasswordSQL = "SELECT password_hash FROM bank WHERE username = ?";

    try (PreparedStatement ps = conn.prepareStatement(getpasswordSQL)) {

        ps.setString(1, Controller.entered_use);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String storedHash = rs.getString("password_hash");
                return BCrypt.checkpw(Controller.entered_pass, storedHash);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;   //wrong password or user not found
}


//name of the logged in user (null if not found)
public static String get_db_name(){

    String sql = "SELECT name FROM bank WHERE username = ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, Controller.currentuser);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("name");
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}


//register
public static boolean register(String username, String password, String name, String surname, String idNo, String email){

    String sql = "INSERT INTO bank (username, password_hash, name, surname, id_no, email) VALUES (?, ?, ?, ?, ?, ?)";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, username);
        ps.setString(2, BCrypt.hashpw(password, BCrypt.gensalt()));
        ps.setString(3, name);
        ps.setString(4, surname);
        ps.setString(5, idNo);
        ps.setString(6, email);
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        return false;   //username already taken
    }
}


//accounts: type -> balance for the logged in user
public static Map<String, Double> get_db_balances(){

    Map<String, Double> balances = new LinkedHashMap<>();
    String sql = "SELECT type, balance FROM accounts WHERE username = ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, Controller.currentuser);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                balances.put(rs.getString("type"), rs.getDouble("balance"));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return balances;
}


public static double get_balance(String type){

    Double bal = get_db_balances().get(type);
    return bal == null ? 0 : bal;
}


public static boolean open_account(String type){

    String sql = "INSERT INTO accounts (username, type, balance) VALUES (?, ?, 0)";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, Controller.currentuser);
        ps.setString(2, type);
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        return false;
    }
}


//TRANSACTIONS deposit, withdrawal le transfer
public static boolean deposit(String type, double amt){

    if (!(amt > 0) || Double.isInfinite(amt)) return false;

    String sql = "UPDATE accounts SET balance = balance + ? WHERE username = ? AND type = ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setDouble(1, amt);
        ps.setString(2, Controller.currentuser);
        ps.setString(3, type);
        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


public static boolean withdraw(String type, double amt){

    if (!(amt > 0) || Double.isInfinite(amt)) return false;

    //only goes through if there is enough money
    String sql = "UPDATE accounts SET balance = balance - ? WHERE username = ? AND type = ? AND balance >= ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setDouble(1, amt);
        ps.setString(2, Controller.currentuser);
        ps.setString(3, type);
        ps.setDouble(4, amt);
        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


public static boolean transfer(String from, String to, double amt){

    if (from.equals(to)) return false;

    if (withdraw(from, amt)) {
        if (deposit(to, amt)) return true;
        deposit(from, amt);   //put it back if the deposit failed
    }
    return false;
}


//delete account, balance goes to "to" (null if the balance is 0)
public static boolean delete_account(String type, String to){

    if (to != null) {
        double bal = get_balance(type);
        if (!withdraw(type, bal) || !deposit(to, bal)) return false;
    }

    String sql = "DELETE FROM accounts WHERE username = ? AND type = ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, Controller.currentuser);
        ps.setString(2, type);
        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


}
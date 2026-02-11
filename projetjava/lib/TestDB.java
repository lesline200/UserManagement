import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/userdb",
                "root",
                ""  // mot de passe WAMP vide par défaut
            );
            System.out.println("Connexion réussie ! 🎉");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

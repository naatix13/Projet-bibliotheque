import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDeDonnees {
    private static final String URL = "jdbc:mysql://localhost:3306/bibliotheque";
    private static final String UTILISATEUR = "root";
    private static final String MOT_DE_PASSE = "";

public static Connection connexion() throws SQLException {
    return DriverManager.getConnection(URL, UTILISATEUR, MOT_DE_PASSE);
}

public static void ajouterExemplaire(Exemplaire exemplaire) {
    String sql = "INSERT IGNORE INTO exemplaire (id_exemplaire) VALUES (?)";
    try (Connection c = connexion(); PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, exemplaire.getIdExemplaire());
        ps.executeUpdate();
    } catch (SQLException e) {
        System.out.println("Erreur BDD : " + e.getMessage());
    }
}

public static void ajouterAdherent(Adherent adherent) {
    String sql = "INSERT IGNORE INTO adherent (id_adherent) VALUES (?)";
    try (Connection c = connexion(); PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, adherent.getIdAdherent());
        ps.executeUpdate();
    } catch (SQLException e) {
        System.out.println("Erreur BDD : " + e.getMessage());
    }
}

public static void ajouterEmprunt(Emprunt emprunt, Exemplaire exemplaire, Adherent adherent) {
    String sql = "INSERT INTO emprunt (date_debut, date_retour, id_exemplaire, id_adherent) VALUES (?, ?, ?, ?)";
    try (Connection c = connexion(); PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setInt(1, emprunt.getDateDebut());
        ps.setInt(2, emprunt.getDateRetour());
        ps.setString(3, exemplaire.getIdExemplaire());
        ps.setString(4, adherent.getIdAdherent());
        ps.executeUpdate();
    } catch (SQLException e) {
        System.out.println("Erreur BDD : " + e.getMessage());
    }
}

public static void afficherEmprunts() {
    String sql = "SELECT * FROM emprunt";
    try (Connection c = connexion(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            System.out.println("Emprunt " + rs.getInt("id_emprunt")
                    + " : " + rs.getString("id_adherent")
                    + " a emprunte " + rs.getString("id_exemplaire")
                    + " du jour " + rs.getInt("date_debut")
                    + " au jour " + rs.getInt("date_retour"));
        }
    } catch (SQLException e) {
        System.out.println("Erreur BDD : " + e.getMessage());
    }
}
}

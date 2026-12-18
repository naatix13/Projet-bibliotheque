import java.util.ArrayList;

public class Exemplaire {
    private String idExemplaire;
    private ArrayList<Emprunt> emprunts = new ArrayList<>();

    public Exemplaire(String idExemplaire) {
        this.idExemplaire = idExemplaire;
    }

    public void ajouterEmprunt(Emprunt e) {
        emprunts.add(e);
    }

    public String getIdExemplaire() {
        return idExemplaire;
    }
}

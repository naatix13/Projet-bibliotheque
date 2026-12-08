import java.util.ArrayList;

public class Exemplaire {
    private String idExemplaire;
    private ArrayList<Emprunt> emprunts;

public Exemplaire(String idExemplaire) {
    this.idExemplaire = idExemplaire;
    this.emprunts = new ArrayList<>();
}

public void setIdExemplaire(String idExemplaire) {
    this.idExemplaire = idExemplaire;
}

public String getIdExemplaire() {
    return idExemplaire;
}

public ArrayList<Emprunt> getEmprunts() {
    return emprunts;
}

public void ajouterEmprunt(Emprunt emprunt) {
    emprunts.add(emprunt);
}
}

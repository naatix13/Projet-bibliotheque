import java.util.ArrayList;

public class Adherent {
    private String idAdherent;
    private ArrayList<Emprunt> emprunts;

public Adherent(String idAdherent) {
    this.idAdherent = idAdherent;
    this.emprunts = new ArrayList<>();
}

public void setIdAdherent(String idAdherent) {
    this.idAdherent = idAdherent;
}

public String getIdAdherent() {
    return idAdherent;
}

public ArrayList<Emprunt> getEmprunts() {
    return emprunts;
}

public void effectuer(Emprunt emprunt) {
    if (emprunts.size() < 3) {
        emprunts.add(emprunt);
    } else {
        System.out.println(idAdherent + " a deja 3 emprunts");
    }
}
}

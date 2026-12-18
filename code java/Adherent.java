import java.util.ArrayList;

public class Adherent {
    private String idAdherent;
    private ArrayList<Emprunt> emprunts = new ArrayList<>();

    public Adherent(String idAdherent) {
        this.idAdherent = idAdherent;
    }

    public void effectuer(Emprunt e) {
        emprunts.add(e);
    }

    public String getIdAdherent() {
        return idAdherent;
    }

    public int getNombreEmprunts() {
        return emprunts.size();
    }
}

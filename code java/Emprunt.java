public class Emprunt {
    private int dateDebut;
    private int dateRetour;

    public Emprunt(int dateDebut, int dateRetour) {
        this.dateDebut = dateDebut;
        this.dateRetour = dateRetour;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDateRetour() {
        return dateRetour;
    }
}

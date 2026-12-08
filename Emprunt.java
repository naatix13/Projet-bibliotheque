public class Emprunt {
    private int dateDebut;
    private int dateRetour;
    private Exemplaire exemplaire;
    private Adherent adherent;

public Emprunt(int dateDebut, int dateRetour, Exemplaire exemplaire, Adherent adherent) {
    this.dateDebut = dateDebut;
    this.dateRetour = dateRetour;
    this.exemplaire = exemplaire;
    this.adherent = adherent;
}

public void setDateDebut(int dateDebut) {
    this.dateDebut = dateDebut;
}

public int getDateDebut() {
    return dateDebut;
}

public void setDateRetour(int dateRetour) {
    this.dateRetour = dateRetour;
}

public int getDateRetour() {
    return dateRetour;
}

public void setExemplaire(Exemplaire exemplaire) {
    this.exemplaire = exemplaire;
}

public Exemplaire getExemplaire() {
    return exemplaire;
}

public void setAdherent(Adherent adherent) {
    this.adherent = adherent;
}

public Adherent getAdherent() {
    return adherent;
}

public int joursDeRetard(int aujourdhui) {
    if (aujourdhui > dateRetour) {
        return aujourdhui - dateRetour;
    }
    return 0;
}
}

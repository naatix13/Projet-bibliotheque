public class Main {
    public static void main(String[] args) {
        Exemplaire exemplaire = new Exemplaire("EX-1");
        Adherent adherent = new Adherent("Alice");

        Emprunt emprunt = new Emprunt(1, 21, exemplaire, adherent);
        exemplaire.ajouterEmprunt(emprunt);
        adherent.effectuer(emprunt);

        System.out.println("Adherent : " + adherent.getIdAdherent());
        System.out.println("Exemplaire emprunte : " + emprunt.getExemplaire().getIdExemplaire());
        System.out.println("Du jour " + emprunt.getDateDebut() + " au jour " + emprunt.getDateRetour());
        System.out.println("Jours de retard au jour 25 : " + emprunt.joursDeRetard(25));
        System.out.println("Nombre d'emprunts de " + adherent.getIdAdherent() + " : " + adherent.getEmprunts().size());

        BaseDeDonnees.ajouterExemplaire(exemplaire);
        BaseDeDonnees.ajouterAdherent(adherent);
        BaseDeDonnees.ajouterEmprunt(emprunt);

        System.out.println("Emprunts enregistres dans la base :");
        BaseDeDonnees.afficherEmprunts();
    }
}

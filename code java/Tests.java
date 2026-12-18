import java.util.ArrayList;

public class Tests {
    private static int reussis = 0;
    private static int echoues = 0;

    private static void verifier(String nom, boolean condition) {
        if (condition) {
            System.out.println("OK     " + nom);
            reussis++;
        } else {
            System.out.println("ECHEC  " + nom);
            echoues++;
        }
    }

    public static void main(String[] args) {
        Emprunt emprunt = new Emprunt(1, 21);
        verifier("Un emprunt garde sa date de debut", emprunt.getDateDebut() == 1);
        verifier("Un emprunt garde sa date de retour", emprunt.getDateRetour() == 21);

        Exemplaire exemplaire = new Exemplaire("EX-1");
        verifier("Un nouvel exemplaire n'a aucun emprunt", exemplaire.getNombreEmprunts() == 0);
        exemplaire.ajouterEmprunt(emprunt);
        verifier("L'exemplaire compte son emprunt", exemplaire.getNombreEmprunts() == 1);

        Adherent alice = new Adherent("Alice");
        verifier("Un nouvel adherent n'a aucun emprunt", alice.getNombreEmprunts() == 0);
        alice.effectuer(emprunt);
        alice.effectuer(new Emprunt(5, 25));
        verifier("L'adherent compte ses 2 emprunts", alice.getNombreEmprunts() == 2);

        Consultable c1 = new Exemplaire("EX-2");
        Consultable c2 = new Ebook("Java facile");
        verifier("Polymorphisme : un exemplaire s'emprunte", c1.consulter().equals("Emprunt de l'exemplaire EX-2"));
        verifier("Polymorphisme : un ebook se telecharge", c2.consulter().equals("Telechargement de l'ebook Java facile"));

        ArrayList<Consultable> catalogue = new ArrayList<>();
        catalogue.add(c1);
        catalogue.add(c2);
        verifier("Une meme liste contient les deux types", catalogue.size() == 2);

        System.out.println();
        System.out.println(reussis + " tests reussis, " + echoues + " echoues");
    }
}

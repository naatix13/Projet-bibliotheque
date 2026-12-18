import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Exemplaire ex1 = new Exemplaire("EX-1");
        Adherent alice = new Adherent("Alice");

        Emprunt emp = new Emprunt(1, 21);
        ex1.ajouterEmprunt(emp);
        alice.effectuer(emp);

        System.out.println(alice.getIdAdherent() + " a emprunte " + ex1.getIdExemplaire());

        ArrayList<Consultable> catalogue = new ArrayList<>();
        catalogue.add(ex1);
        catalogue.add(new Ebook("Java facile"));
        for (Consultable c : catalogue) {
            System.out.println(c.consulter());
        }

        BaseDeDonnees.ajouterExemplaire(ex1);
        BaseDeDonnees.ajouterAdherent(alice);
        BaseDeDonnees.ajouterEmprunt(emp, ex1, alice);

        System.out.println("Emprunts enregistres dans la base :");
        BaseDeDonnees.afficherEmprunts();
    }
}

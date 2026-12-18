public class Ebook implements Consultable {
    private String titre;

    public Ebook(String titre) {
        this.titre = titre;
    }

    public String consulter() {
        return "Telechargement de l'ebook " + titre;
    }
}

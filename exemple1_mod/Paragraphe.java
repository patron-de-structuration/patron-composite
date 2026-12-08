package exemple1_mod;

public class Paragraphe extends Texte {
    public Paragraphe(String titre, String préambule, String auteur) {
        super(titre, préambule, auteur);
    }

    @Override
    public int longueur() {
        System.out.println("Calcul de la longueur du paragraphe : " + titre);
        return titre.length() + préambule.length();
    }
}
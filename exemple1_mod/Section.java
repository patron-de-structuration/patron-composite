package exemple1_mod;

public class Section extends Texte {
    public Section(String titre, String préambule, String auteur) {
        super(titre, préambule, auteur);
    }

    @Override
    public int longueur() {
        System.out.println("Calcul de la longueur de la section : " + titre);
        return titre.length() + préambule.length();
    }

    @Override
    public void ajout(Texte txt) {
        super.ajout(txt);
    }

    @Override
    public void retrait(int index) {
        super.retrait(index);
    }
}
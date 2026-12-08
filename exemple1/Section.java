package exemple1;

public class Section extends Texte {
    public Section(String titre, String préambule) {
        super(titre, préambule);
    }

    @Override
    public int longueur() {
        System.out.println("Calcul de la longueur de la section : " + titre);
        return 0;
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

package exemple1;

public class Paragraphe extends Texte {
    public Paragraphe(String titre, String préambule) {
        super(titre, préambule);
    }

    @Override
    public int longueur() {
        System.out.println("Calcul de la longueur du paragraphe : " + titre);
        return 0;
    }
} 
    


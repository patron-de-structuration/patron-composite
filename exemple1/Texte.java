package exemple1;

import java.util.ArrayList;
import java.util.List;

public abstract class Texte {
    protected String titre;
    protected String preambule;
    protected List<Texte> sousSection = new ArrayList<>();

    public Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    public abstract int longueur();

    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    public void retrait(int index) {
        sousSection.remove(index);
    }
}
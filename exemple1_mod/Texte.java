package exemple1_mod;

import java.util.ArrayList;
import java.util.List;

public abstract class Texte {
    protected String titre;
    protected String préambule;
    protected String auteur;
    protected List<Texte> sousSection = new ArrayList<>();

    public Texte(String titre, String préambule, String auteur) {
        this.titre = titre;
        this.préambule = préambule;
        this.auteur = auteur;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public abstract int longueur();

    public void ajout(Texte txt) {
        sousSection.add(txt);
    }

    public void retrait(int index) {
        sousSection.remove(index);
    }
}
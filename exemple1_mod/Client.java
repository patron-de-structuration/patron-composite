package exemple1_mod;

public class Client {
    public static void main(String[] args) {
        Paragraphe paragraphe = new Paragraphe(
                "Les principes SOLID",
                "Les principes de conception orientée objet.",
                "Monthe Valery");
        afficher(paragraphe);

        paragraphe.setAuteur("Nouvel auteur");
        System.out.println("Auteur après modification : " + paragraphe.getAuteur());

        Section section = new Section(
                "Open Closed Principle",
                "Une classe doit être ouverte à l'extension et fermée à la modification.",
                "Monthe Valery");
        Paragraphe sousParagraphe = new Paragraphe(
                "Liskov Substitution Principle",
                "LSP est un principe de conception orientée objet.",
                "Monthe Valery");
        Section sousSection = new Section(
                "Application",
                "Une sous-section peut également contenir des paragraphes.",
                "Monthe Valery");

        sousSection.ajout(sousParagraphe);
        section.ajout(paragraphe);
        section.ajout(sousSection);

        afficher(section);
        System.out.println("Longueur de la section après ajout : " + section.longueur());

        section.retrait(1);
        System.out.println("Longueur après retrait de la sous-section : " + section.longueur());
    }

    private static void afficher(Texte texte) {
        System.out.println("\n" + texte.getClass().getSimpleName());
        System.out.println("Titre : " + texte.titre);
        System.out.println("Préambule : " + texte.préambule);
        System.out.println("Auteur : " + texte.getAuteur());
        System.out.println("Longueur : " + texte.longueur());
    }
}

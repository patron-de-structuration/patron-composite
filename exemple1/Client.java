package exemple1;

public class Client {
    public static void main(String[] args){
        Texte parag = new Paragraphe("Les principes SOLID", "Nouvelle Preambule");
        parag.longueur();

        Texte sec = new Section("Open Closed Principle", "OCP");
        sec.longueur();
        sec.ajout(sec);
        sec.retrait(0);
    }
}

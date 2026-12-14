package Model;

public class FenetreSimple implements Fenetre {

    @Override
    public void dessiner() {
        System.out.println("Dessiner une fenêtre simple");
    }

    @Override
    public String decrire() {
        return "Fenêtre simple";
    }

    
}

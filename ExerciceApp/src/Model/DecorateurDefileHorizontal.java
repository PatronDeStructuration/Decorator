package Model;

public class DecorateurDefileHorizontal extends DecorateurFenetre {

    public DecorateurDefileHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        super.afficher();
        dessinerDefileHorizontal();
    }

    public void dessinerDefileHorizontal() {
        System.out.println("  -> Dessiner une barre de défilement horizontale");
    }

}

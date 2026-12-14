package Model;

public class DecorateurDefileVertical extends DecorateurFenetre {

    public DecorateurDefileVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        super.afficher();
        dessinerDefileVertical();
    }

    public void dessinerDefileVertical() {
        System.out.println("  -> Dessiner une barre de défilement verticale");
    }

}

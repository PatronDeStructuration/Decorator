package Model;

public class DecorateurAgLuminosite extends DecorateurFenetre {

    public DecorateurAgLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        super.afficher();
        augmenterLuminosite();
    }

    public void augmenterLuminosite() {
        System.out.println("  -> Augmenter la luminosité");
    }

}

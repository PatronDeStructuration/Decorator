package Model;

public class DecorateurDimLuminosite extends DecorateurFenetre {

    public DecorateurDimLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        super.afficher();
        diminuerLuminosite();
    }

    public void diminuerLuminosite() {
        System.out.println("  -> Diminuer la luminosité");
    }

}

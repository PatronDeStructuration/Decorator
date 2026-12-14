package Model;

public class DecorateurDimLuminosite extends DecorateurFenetre {

    public DecorateurDimLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    @Override
    public String decrire() {
        return super.decrire() + " avec luminosité diminuée";
    }

    public void diminuerLuminosite() {
        System.out.println("  -> Diminuer la luminosité");
    }

}

package Model;

public class DecorateurAgLuminosite extends DecorateurFenetre {

    public DecorateurAgLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        augmenterLuminosite();
    }

    @Override
    public String decrire() {
        return super.decrire() + " avec luminosité augmentée";
    }

    public void augmenterLuminosite() {
        System.out.println("  -> Augmenter la luminosité");
    }

}

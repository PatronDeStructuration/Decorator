package Model;

public class DecorateurCurseurVertical extends DecorateurFenetre {

    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    @Override
    public String decrire() {
        return super.decrire() + " avec curseur vertical";
    }

    public void dessinerCurseurVertical() {
        System.out.println("  -> Dessiner un curseur vertical");
    }

}

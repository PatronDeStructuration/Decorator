package Model;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {

    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurHorizontal();
    }

    @Override
    public String decrire() {
        return super.decrire() + " avec curseur horizontal";
    }

    public void dessinerCurseurHorizontal() {
        System.out.println("  -> Dessiner un curseur horizontal");
    }

}

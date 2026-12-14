package Model;

public abstract class DecorateurFenetre implements Fenetre {

    // #fenetreDecoree (protected) : la fenêtre enveloppée par le décorateur
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
    }

    @Override
    public void dessiner() {
        fenetreDecoree.dessiner();
    }

    @Override
    public String decrire() {
        return fenetreDecoree.decrire();
    }

}

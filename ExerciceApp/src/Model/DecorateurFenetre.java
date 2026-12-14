package Model;

public abstract class DecorateurFenetre extends Fenetre {

    // #fenetreDecoree (protected) : la fenêtre enveloppée par le décorateur
    protected Fenetre fenetreDecoree;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetreDecoree = fenetre;
    }

    @Override
    public void afficher() {
        fenetreDecoree.afficher();
    }

}

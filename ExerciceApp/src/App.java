import Model.DecorateurAgLuminosite;
import Model.DecorateurDefileHorizontal;
import Model.DecorateurDefileVertical;
import Model.DecorateurDimLuminosite;
import Model.Fenetre;
import Model.FenetreSimple;

// Le Client du diagramme : il ne manipule que la classe abstraite Fenetre
public class App {
    public static void main(String[] args) throws Exception {

        // 1. Fenêtre simple, sans décoration
        Fenetre fenetre = new FenetreSimple();
        afficher("1. Fenêtre simple", fenetre);

        // 2. Fenêtre avec une barre de défilement verticale
        Fenetre fenetreV = new DecorateurDefileVertical(new FenetreSimple());
        afficher("2. Un seul décorateur", fenetreV);

        // 3. Fenêtre avec barres de défilement verticale + horizontale
        Fenetre fenetreVH = new DecorateurDefileHorizontal(
                                new DecorateurDefileVertical(
                                    new FenetreSimple()));
        afficher("3. Deux décorateurs empilés", fenetreVH);

        // 4. Fenêtre avec les deux barres + luminosité augmentée
        Fenetre fenetreComplete = new DecorateurAgLuminosite(
                                      new DecorateurDefileHorizontal(
                                          new DecorateurDefileVertical(
                                              new FenetreSimple())));
        afficher("4. Trois décorateurs empilés", fenetreComplete);

        // 5. Ajout dynamique : on décore une fenêtre déjà existante
        Fenetre fenetreSombre = new DecorateurDimLuminosite(fenetreV);
        afficher("5. Décoration ajoutée à une fenêtre existante", fenetreSombre);
    }

    private static void afficher(String titre, Fenetre fenetre) {
        System.out.println("===== " + titre + " =====");
        fenetre.afficher();
        System.out.println();
    }
}

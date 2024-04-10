package ter_DragonMaster;

import java.util.ArrayList;

public class CopieurStrategie extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;
    private Joueur adversaire;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        // Assurez-vous que l'adversaire est initialisé avant d'utiliser cette stratégie
        // Exemple : adversaire = plateau.getAdversaire(joueur);
    }

    @Override
    public void jouerPremiereCarte() {
        // Copie la première carte jouée par l'adversaire
        Carte carteAdversaire = adversaire.getCartesJouees().get(0);
        plateau.placerPremiereCarte(this.joueur, carteAdversaire);
    }

    @Override
    public void jouerCarte() {
        // Copie la dernière carte jouée par l'adversaire (si possible)
        ArrayList<Carte> cartesAdversaire = adversaire.getCartesJouees();
        if (!cartesAdversaire.isEmpty()) {
            Carte derniereCarteAdversaire = cartesAdversaire.get(cartesAdversaire.size() - 1);
            plateau.placerCarte(this.joueur, derniereCarteAdversaire);
        } else {
            // Si l'adversaire n'a pas encore joué de carte, joue n'importe quelle carte disponible
            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0));
        }
    }
}

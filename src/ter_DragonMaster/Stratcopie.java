package ter_DragonMaster;

import java.util.ArrayList;

public class Stratcopie extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;
    private Joueur adversaire;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        this.adversaire = plateau.getAdversaire(joueur); // Initialisation de l'adversaire
    }

    @Override
    public void jouerPremiereCarte() {
        // Copie la première carte jouée par l'adversaire
        Carte carteAdversaire = adversaire.getCartesJouees().get(0);
        if (joueur.getJeu_du_joueur().contains(carteAdversaire)) { // Vérifie si le joueur a la carte en main
            plateau.placerPremiereCarte(this.joueur, carteAdversaire);
        } else {
            // Si le joueur n'a pas la carte, joue la première carte disponible
            plateau.placerPremiereCarte(this.joueur, joueur.getJeu_du_joueur().get(0));
        }
    }

    @Override
    public void jouerCarte() {
        // Copie la dernière carte jouée par l'adversaire (si possible)
        ArrayList<Carte> cartesAdversaire = adversaire.getCartesJouees();
        if (!cartesAdversaire.isEmpty()) {
            Carte derniereCarteAdversaire = cartesAdversaire.get(cartesAdversaire.size() - 1);
            if (joueur.getJeu_du_joueur().contains(derniereCarteAdversaire)) { // Vérifie si le joueur a la carte en main
                plateau.placerCarte(this.joueur, derniereCarteAdversaire);
            } else {
                // Si le joueur n'a pas la carte, joue la première carte disponible
                plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0));
            }
        } else {
            // Si l'adversaire n'a pas encore joué de carte, joue la première carte disponible
            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0));
        }
    }
}

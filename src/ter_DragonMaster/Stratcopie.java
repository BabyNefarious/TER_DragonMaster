package ter_DragonMaster;

import java.util.ArrayList;

public class Stratcopie extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;
    private Joueur adversaire;
    private ArrayList<Carte> cartesJouees; // Nouvel attribut pour garder une trace des cartes jouées

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur, Joueur adversaire) {
        this.plateau = plateau;
        this.joueur = joueur;
        this.adversaire = adversaire; // Initialisation de l'adversaire
        this.cartesJouees = new ArrayList<>(); // Initialisation de la liste des cartes jouées
    }

    @Override
    public void jouerPremiereCarte() {
        // Copie la première carte jouée par l'adversaire
        Carte carteAdversaire = cartesJouees.get(0); // Utilisez cartesJouees au lieu de getCartesJouees
        if (joueur.getJeu_du_joueur().contains(carteAdversaire)) { // Vérifie si le joueur a la carte en main
            plateau.placerPremiereCarte(this.joueur, carteAdversaire);
            cartesJouees.add(carteAdversaire); // Ajoutez la carte à la liste des cartes jouées
        } else {
            // Si le joueur n'a pas la carte, joue la première carte disponible
            Carte carte = joueur.getJeu_du_joueur().get(0);
            plateau.placerPremiereCarte(this.joueur, carte);
            cartesJouees.add(carte); // Ajoutez la carte à la liste des cartes jouées
        }
    }

    @Override
    public void jouerCarte() {
        // Copie la dernière carte jouée par l'adversaire (si possible)
        ArrayList<Carte> cartesAdversaire = cartesJouees; // Utilisez cartesJouees au lieu de getCartesJouees
        if (!cartesAdversaire.isEmpty()) {
            Carte derniereCarteAdversaire = cartesAdversaire.get(cartesAdversaire.size() - 1);
            if (joueur.getJeu_du_joueur().contains(derniereCarteAdversaire)) { // Vérifie si le joueur a la carte en main
                plateau.placerCarte(this.joueur, derniereCarteAdversaire);
                cartesJouees.add(derniereCarteAdversaire); // Ajoutez la carte à la liste des cartes jouées
            } else {
                // Si le joueur n'a pas la carte, joue la première carte disponible
                Carte carte = joueur.getJeu_du_joueur().get(0);
                plateau.placerCarte(this.joueur, carte);
                cartesJouees.add(carte); // Ajoutez la carte à la liste des cartes jouées
            }
        } else {
            // Si l'adversaire n'a pas encore joué de carte, joue la première carte disponible
            Carte carte = joueur.getJeu_du_joueur().get(0);
            plateau.placerCarte(this.joueur, carte);
            cartesJouees.add(carte); // Ajoutez la carte à la liste des cartes jouées
        }
    }
}

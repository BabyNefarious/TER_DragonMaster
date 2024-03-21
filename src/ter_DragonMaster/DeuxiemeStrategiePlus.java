package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DeuxiemeStrategiePlus extends Strategie {
    private PlateauDeJeu plateau;
    private Joueur joueur;
    private boolean[] colonnesOccupees;
    
    public DeuxiemeStrategiePlus() {
        // Constructeur (si nécessaire)
    }

    public void jouerPremiereCarte() {
    	plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0));
    }
    
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        this.colonnesOccupees = new boolean[plateau.getTaille()]; // Initialisation du tableau
    }

    public void jouerCarte() {
        // Trie les cartes par valeur décroissante
    	ArrayList<Carte> jeu_du_joueur = (ArrayList<Carte>) this.joueur.getJeu_du_joueur();
        Collections.sort(jeu_du_joueur, Comparator.comparingInt(Carte::getValeur).reversed());

        // Cherche une paire de cartes
        for (int i = 0; i < jeu_du_joueur.size(); i++) {
            for (int j = i + 1; j < jeu_du_joueur.size(); j++) {
                if (jeu_du_joueur.get(i).getValeur() == jeu_du_joueur.get(j).getValeur()) {
                    // Vérifie si la position est valide sur le plateau
                    for (int ligne = 0; ligne < plateau.getTaille(); ligne++) {
                        for (int col = 0; col < plateau.getTaille(); col++) {
                            if (!plateau.estLigneInterdite(ligne) && plateau.caseAdjacenteOccupee(ligne, col) &&
                                !plateau.caseOccupee(ligne, col) && !colonnesOccupees[col]) {
                                plateau.placerCarte(joueur, jeu_du_joueur.get(i), ligne, col);
                                plateau.placerCarte(joueur, jeu_du_joueur.get(j), ligne, col);
                                colonnesOccupees[col] = true; // Marque la colonne comme occupée
                                return;
                            }
                        }
                    }
                }
            }
        }

        // Si aucune paire trouvée, place la carte à valeur élevée dans une colonne non occupée
        for (int i = 0; i < jeu_du_joueur.size(); i++) {
            for (int col = 0; col < plateau.getTaille(); col++) {
                if (!colonnesOccupees[col]) { // Si la colonne n'est pas occupée
                    for (int ligne = 0; ligne < plateau.getTaille(); ligne++) {
                        if (!plateau.estLigneInterdite(ligne) && plateau.caseAdjacenteOccupee(ligne, col) &&
                            !plateau.caseOccupee(ligne, col)) {
                            plateau.placerCarte(joueur, jeu_du_joueur.get(i), ligne, col);
                            colonnesOccupees[col] = true; // Marque la colonne comme occupée
                            return;
                        }
                    }
                }
            }
        }
    }
}


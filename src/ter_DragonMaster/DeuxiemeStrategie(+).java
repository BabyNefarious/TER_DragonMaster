package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DeuxiemeStrategie extends Strategie {
    private ArrayList<Carte> jeu_du_joueur;
    private PlateauDeJeu plateau;
    private boolean[] colonnesOccupees; // Tableau pour mémoriser les colonnes occupées

    public DeuxiemeStrategie() {
        // Constructeur (si nécessaire)
    }

    public void initialiseStrategie(PlateauDeJeu plateau, ArrayList<Carte> jeu_du_joueur) {
        this.plateau = plateau;
        this.jeu_du_joueur = jeu_du_joueur;
        this.colonnesOccupees = new boolean[plateau.getTaille()]; // Initialisation du tableau
    }

    public boolean jouerCarteSurPremierePositionValide(Carte carte) {
        // Trie les cartes par valeur décroissante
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
                                plateau.placerCarte(jeu_du_joueur.get(i), ligne, col);
                                plateau.placerCarte(jeu_du_joueur.get(j), ligne, col);
                                colonnesOccupees[col] = true; // Marque la colonne comme occupée
                                return true;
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
                            plateau.placerCarte(jeu_du_joueur.get(i), ligne, col);
                            colonnesOccupees[col] = true; // Marque la colonne comme occupée
                            return true;
                        }
                    }
                }
            }
        }

        return false; // Aucun emplacement valide trouvé
    }
}


package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DeuxiemeStrategie extends Strategie {
    private PlateauDeJeu plateau;
    private Joueur joueur;

    public DeuxiemeStrategie() {
        // Constructeur (si nécessaire)
    }

    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        // Initialisation spécifique à la deuxième stratégie
    }

    public void jouerPremiereCarte() {
   	 plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0));
    }
    
    public void jouerCarte() {
        // Trie les cartes par valeur décroissante
    	ArrayList<Carte> jeu_du_joueur = (ArrayList<Carte>) joueur.getJeu_du_joueur();
        Collections.sort(jeu_du_joueur, Comparator.comparingInt(Carte::getValeur).reversed());

        // Cherche une paire de cartes
        for (int i = 0; i < jeu_du_joueur.size(); i++) {
            for (int j = i + 1; j < jeu_du_joueur.size(); j++) {
                if (jeu_du_joueur.get(i).getValeur() == jeu_du_joueur.get(j).getValeur()) {
                    // Vérifie si la position est valide sur le plateau
                    for (int ligne = 0; ligne < plateau.getTaille(); ligne++) {
                        for (int col = 0; col < plateau.getTaille(); col++) {
                            if (!plateau.estColonneInterdite(col) && !plateau.estLigneInterdite(ligne) &&
                                plateau.caseAdjacenteOccupee(ligne, col) && !plateau.caseOccupee(ligne, col)) {
                                plateau.placerCarte(this.joueur, jeu_du_joueur.get(i), ligne, col);
                                plateau.placerCarte(this.joueur, jeu_du_joueur.get(j), ligne, col);
                                return;
                            }
                        }
                    }
                }
            }
        }

        // Si aucune paire trouvée, place la carte à valeur élevée sur la première position valide
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if ((plateau.caseOccupee(i, j) == false) && (plateau.caseAdjacenteOccupee(i, j) == true) &&
                    (!plateau.estColonneInterdite(j)) && (!plateau.estLigneInterdite(i))) {
                    plateau.placerCarte(this.joueur, jeu_du_joueur.get(i), i, j);
                    return;
                }
            }
        }
    }
}




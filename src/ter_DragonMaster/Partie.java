package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Arrays;

// Cette classe permet de calculer et stocker le résultat d'une partie
public class Partie {
    // Attributs
    private ArrayList<Joueur> liste_joueurs;
    private PlateauDeJeu plateau;

    public Partie(ArrayList<Joueur> liste_joueurs, PlateauDeJeu plateau) {
        this.liste_joueurs = liste_joueurs;
        this.plateau = plateau;
        afficherResultats();
    }

    // Fonction pour déterminer la zone du terrain sur laquelle on calcule les points
    // car le terrain est un carré de 7 par 7 mais que l'on joue que sur une portion 4*4
    
    // Fonction pour calculer les points de chaque ligne du terrain
    public void afficherResultats() {
        afficherResultatsLignes();
        afficherResultatsColonnes();
    }

    private void afficherResultatsLignes() {
        int taille = plateau.getTerrain().length;
        for (int i = 0; i < taille; i++) {
            int somme_lignes = 0;
            ArrayList<Integer> resultat_par_ligne = new ArrayList<>();
            for (int j = 0; j < plateau.getTerrain()[i].length; j++) {
                if (plateau.getTerrain()[i][j] != null) {
                    int case_valide = plateau.getTerrain()[i][j].getValeur();
                    somme_lignes += case_valide;
                    resultat_par_ligne.add(case_valide);
                }
            }
            if (!resultat_par_ligne.isEmpty()) {
                somme_lignes = calculerPoints(resultat_par_ligne);
                System.out.println("Points obtenus sur la ligne " + i + " : " + somme_lignes);
            }
        }
        System.out.println();
    }

    private void afficherResultatsColonnes() {
        int taille = plateau.getTerrain().length;
        for (int j = 0; j < taille; j++) {
            int somme_colonnes = 0;
            ArrayList<Integer> resultat_par_colonne = new ArrayList<>();
            for (int i = 0; i < taille; i++) {
                if (plateau.getTerrain()[i][j] != null) {
                    int case_valide = plateau.getTerrain()[i][j].getValeur();
                    somme_colonnes += case_valide;
                    resultat_par_colonne.add(case_valide);
                }
            }
            if (!resultat_par_colonne.isEmpty()) {
                somme_colonnes = calculerPoints(resultat_par_colonne);
                System.out.println("Points obtenus sur la colonne " + j + " : " + somme_colonnes);
            }
        }
        System.out.println();
    }


    
    private int calculerPoints(ArrayList<Integer> valeurs) {
    	int points = 0;
        int[] occurences = new int[4]; // Tableau pour stocker les occurrences de chaque carte

        // Calcul des occurrences de chaque carte
        for (int valeur : valeurs) {
            occurences[valeur]++;
        }

        // Règle 4: Quatre exemplaires sur une ligne ou colonne donnent 0 points
        if (occurences[3] == 4 || occurences[2] == 4 || occurences[1] == 4 || occurences[0] == 4) {
            return 0;
        }

        // Règle 3: Trois exemplaires d'une carte sur une ligne ou colonne donnent 100 points
        for (int i = 1; i <= 3; i++) {
            if (occurences[i] == 3) {
                points += 100;
                // Marquer les occurrences utilisées pour éviter leur réutilisation
                occurences[i] = 0;
            }
        }

        // Règle 2: Deux exemplaires d'une carte dans une ligne (ou une colonne) comptent comme 10 pour la carte en doublon
        for (int i = 1; i <= 3; i++) {
            if (occurences[i] == 2) {
                points += 10 * i;
                // Marquer les occurrences utilisées pour éviter leur réutilisation
                occurences[i] = 0;
            }
        }

        // Règle 1: On effectue une somme normale le cas échéant
        for (int i = 1; i <= 3; i++) {
            points += occurences[i] * i;
        }

        return points;
    }
}

package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

// Cette classe permet de calculer et stocker le r�sultat d'une partie
public class Partie {
    // Attributs
    private ArrayList<Joueur> liste_joueurs;
    private PlateauDeJeu plateau;
    private Joueur vainqueur;
    private ArrayList<Integer> resultat_par_ligne = new ArrayList<>();
    private ArrayList<Integer> resultat_par_colonne = new ArrayList<>();

    public Partie(ArrayList<Joueur> liste_joueurs, PlateauDeJeu plateau) {
        this.liste_joueurs = liste_joueurs;
        this.plateau = plateau;
        afficherResultats();
    }

    // Fonction pour d�terminer la zone du terrain sur laquelle on calcule les points
    // car le terrain est un carr� de 7 par 7 mais que l'on joue que sur une portion 4*4
    
    // Fonction pour calculer les points de chaque ligne du terrain
    public void afficherResultats() {
        afficherResultatsLignes();
        afficherResultatsColonnes();
        comparerResultats();
    }

    private void afficherResultatsLignes() {
        int taille = plateau.getTerrain().length;
        for (int i = 0; i < taille; i++) {
            int somme_ligne = 0;
            ArrayList<Integer> valeurs_lignes_valides = new ArrayList<>();
            for (int j = 0; j < plateau.getTerrain()[i].length; j++) {
                if (plateau.getTerrain()[i][j] != null) {
                    int case_valide = plateau.getTerrain()[i][j].getValeur();
                    somme_ligne += case_valide;
                    valeurs_lignes_valides.add(case_valide);
                }
            }
            if (!valeurs_lignes_valides.isEmpty()) {
                somme_ligne = calculerPoints(valeurs_lignes_valides);
                resultat_par_ligne.add(somme_ligne);
                System.out.println("Points obtenus sur la ligne " + i + " : " + somme_ligne);
            }
        }
        System.out.println();
    }

    private void afficherResultatsColonnes() {
        int taille = plateau.getTerrain().length;
        for (int j = 0; j < taille; j++) {
            int somme_colonne = 0;
            ArrayList<Integer> valeurs_colonnes_valides = new ArrayList<>();
            for (int i = 0; i < taille; i++) {
                if (plateau.getTerrain()[i][j] != null) {
                    int case_valide = plateau.getTerrain()[i][j].getValeur();
                    somme_colonne += case_valide;
                    valeurs_colonnes_valides.add(case_valide);
                }
            }
            if (!valeurs_colonnes_valides.isEmpty()) {
                somme_colonne = calculerPoints(valeurs_colonnes_valides);
                resultat_par_colonne.add(somme_colonne);
                System.out.println("Points obtenus sur la colonne " + j + " : " + somme_colonne);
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

        // R�gle 4: Quatre exemplaires sur une ligne ou colonne donnent 0 points
        if (occurences[3] == 4 || occurences[2] == 4 || occurences[1] == 4 || occurences[0] == 4) {
            return 0;
        }

        // R�gle 3: Trois exemplaires d'une carte sur une ligne ou colonne donnent 100 points
        for (int i = 1; i <= 3; i++) {
            if (occurences[i] == 3) {
                points += 100;
                // Marquer les occurrences utilis�es pour �viter leur r�utilisation
                occurences[i] = 0;
            }
        }

        // R�gle 2: Deux exemplaires d'une carte dans une ligne (ou une colonne) comptent comme 10 pour la carte en doublon
        for (int i = 1; i <= 3; i++) {
            if (occurences[i] == 2) {
                points += 10 * i;
                // Marquer les occurrences utilis�es pour �viter leur r�utilisation
                occurences[i] = 0;
            }
        }

        // R�gle 1: On effectue une somme normale le cas �ch�ant
        for (int i = 1; i <= 3; i++) {
            points += occurences[i] * i;
        }

        return points;
    }
    
    // Fonction pour d�terminer le vainqueur en fonction des points fait sur chaque ligne et chaque colonne
    public void comparerResultats() {
    	/*for(int i = 0; i < 4; i++)
    	{
    		System.out.println("resultat_par_ligne: " + i + " " + resultat_par_ligne.get(i));
    	}*/
        // Trier les listes dans l'ordre croissant
        Collections.sort(resultat_par_ligne);
        Collections.sort(resultat_par_colonne);

        // Comparer les �l�ments en commen�ant par les plus petits
        for (int i = 0; i < Math.min(resultat_par_ligne.size(), resultat_par_colonne.size()); i++) {
            int resultatLigne = resultat_par_ligne.get(i);
            int resultatColonne = resultat_par_colonne.get(i);

            if (resultatLigne < resultatColonne) 
            {
            	this.vainqueur = liste_joueurs.get(0);
            	System.out.println("Vainqueur: " + vainqueur.getNom());
                return;
            }
            else if (resultatLigne > resultatColonne) 
            {
            	this.vainqueur = liste_joueurs.get(1);
            	System.out.println("Vainqueur: " + vainqueur.getNom());
                return;
            }
            // S'il y a �galit�, continuer avec les �l�ments suivants
        }

        // Si toutes les valeurs compar�es sont �gales, alors les listes sont �gales
        System.out.println("Les deux listes ont les m�mes �l�ments dans le m�me ordre.");
    }
}

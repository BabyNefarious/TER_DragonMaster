package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

// Cette classe permet de calculer et stocker le r�sultat d'une partie
public class PartieIAVSIA {
    // Attributs
    private ArrayList<Joueur> liste_joueurs;
    private PlateauDeJeu plateau;
    private Joueur vainqueur;
    private Strategie strat_joueur0;
    private Strategie strat_joueur1;
    private ArrayList<Integer> resultat_par_ligne = new ArrayList<>();
    private ArrayList<Integer> resultat_par_colonne = new ArrayList<>();

    public PartieIAVSIA(Strategie strat_joueur0, Strategie strat_joueur1, boolean distribution_aleatoire) {
    	// Cr�ation d'un plateau de jeu de taille 7x7
        PlateauDeJeu plateau = new PlateauDeJeu(7);
        this.plateau = plateau;
        // Cr�ation des 2 joueurs
        Joueur joueur0 = new Joueur("007");
        Joueur joueur1 = new Joueur("Betise1");
        this.liste_joueurs = new ArrayList<Joueur>();
        this.liste_joueurs.add(joueur0);
        this.liste_joueurs.add(joueur1);
        new Distribution(this.liste_joueurs, 16, distribution_aleatoire);
        this.strat_joueur0 = strat_joueur0;
        this.strat_joueur1 = strat_joueur1;
        this.strat_joueur0.initialiseStrategie(this.plateau, (ArrayList<Carte>) liste_joueurs.get(0).getJeu_du_joueur());
        this.strat_joueur1.initialiseStrategie(this.plateau, (ArrayList<Carte>) liste_joueurs.get(1).getJeu_du_joueur());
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
    
    public void jouerPartie() {
    	
    	for(int i = 0; i < 16; i++)
        {
        	plateau.afficherLesJeuxDesJoueurs((ArrayList<Carte>) liste_joueurs.get(0).getJeu_du_joueur(), (ArrayList<Carte>) liste_joueurs.get(1).getJeu_du_joueur());
            plateau.afficherPlateau();
            System.out.println("tour " + (i+1));
        	if(i%2 == 0)
        	{
        		System.out.println("au joueur 0 de jouer");
        		Carte carte_a_jouer = liste_joueurs.get(0).getJeu_du_joueur().get(0);
        		// Quelle que soit la premi�re carte s�lectionn�e par la strat�gie du joueur0,
        		// elle est toujours jou�e au centre du plateau
        		if(i == 0)
        		{
        			plateau.placerPremiereCarte(carte_a_jouer);
        			liste_joueurs.get(0).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        		else
        		{
	        		this.strat_joueur0.jouerCarteSurPremierePositionValide(carte_a_jouer);
	        		liste_joueurs.get(0).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        	}
        	else
        	{
        		Carte carte_a_jouer = liste_joueurs.get(1).getJeu_du_joueur().get(0);
        		System.out.println("au joueur 1 de jouer");
        		this.strat_joueur1.jouerCarteSurPremierePositionValide(carte_a_jouer);
        		liste_joueurs.get(1).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        	}
        	
        }

    	// Affichage du plateau de jeu
        plateau.afficherPlateau();
        this.afficherResultats();
    	
    }
    
    public String nomDuVainqueur() {
    	return this.vainqueur.getNom();
    }
    
}

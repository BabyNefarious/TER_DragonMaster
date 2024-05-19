package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

// Cette classe permet de cr�er le terrain de jeu
// et de v�rifier que les cartes sont jou�es � des emplacements valides
public class PlateauDeJeu {
	
	// Attributs
	private Carte[][] terrain;
	private static int taille = 7;
	private static int centre = 3;
	private Set<Integer> colonnes_interdites = new HashSet<Integer>(); // Pour stocker les colonnes exclues du jeu
	private Set<Integer> lignes_interdites = new HashSet<Integer>(); // Pour stocker les lignes exclues du jeu
	
	// Constructeur
    public PlateauDeJeu(int taille) 
    {
    	terrain = new Carte[taille][taille];
    }
    
    // Getters et setters
    public Carte[][] getTerrain() {
		return terrain;
	}

	public void setTerrain(Carte[][] terrain) {
		this.terrain = terrain;
	}

	public static int getTaille() {
		return taille;
	}

	public static void setTaille(int taille) {
		PlateauDeJeu.taille = taille;
	}

	public static int getCentre() {
		return centre;
	}

	public static void setCentre(int centre) {
		PlateauDeJeu.centre = centre;
	}

	public Set<Integer> getColonnes_interdites() {
		return colonnes_interdites;
	}

	public void setColonnes_interdites(Set<Integer> colonnes_interdites) {
		this.colonnes_interdites = colonnes_interdites;
	}

	public Set<Integer> getLignes_interdites() {
		return lignes_interdites;
	}

	public void setLignes_interdites(Set<Integer> lignes_interdites) {
		this.lignes_interdites = lignes_interdites;
	}

	// La premi�re carte est toujours plac�e au centre du terrain
    public void placerPremiereCarte(Joueur joueur, Carte carte) {
        terrain[this.centre][this.centre] = carte;
        joueur.supprimerCarteDuJeuDuJoueur(carte.getNom());
    }
    
    // M�thode pour placer une carte sur le terrain
    public boolean placerCarte(Joueur joueur, Carte carte, int ligne, int colonne) {
        if (ligne >= 0 && ligne < terrain.length && colonne >= 0 && colonne < terrain[0].length) 
        {
        	if(caseOccupee(ligne, colonne))
        	{
        		System.out.println("Position invalide car la case est d�j� occup�e par une carte !");
        		return false;
        	}
        	if(estColonneInterdite(colonne))
        	{
        		System.out.println("Position invalide car la colonne cible est d�sormais interdite !");
        		return false;
        	}
        	if(estLigneInterdite(ligne))
        	{
        		System.out.println("Position invalide car la ligne cible est d�sormais interdite !");
        		return false;
        	}
        	if (caseAdjacenteOccupee(ligne, colonne) == true)
        	{
        		terrain[ligne][colonne] = carte;
        		{
        			mettreAJourColonnesInterdites(colonne);
        			mettreAJourLignesInterdites(ligne);
        		}
        		joueur.supprimerCarteDuJeuDuJoueur(carte.getNom());
        		return true;
        		
        	}
        	else 
            {
                System.out.println("Position invalide car pas de carte d�j� jou�e adjacente !");
                return false;
            }
        } 
        else 
        {
            System.out.println("Position en dehors du terrain de jeu !");
            return false;
        }
    }
    
    //Enlève une carte du plateau
    public void enleverCarte(Joueur joueur, int ligne, int colonne) {
    	if (this.caseOccupee(ligne, colonne)) {
    		joueur.getJeu_du_joueur().add(this.terrain[ligne][colonne]);
    		this.terrain[ligne][colonne] = null;
    		if (cartes_colonne(colonne) == 0) {
        		enleverColonnesInterdites(colonne);
        	}
        	if (cartes_ligne(ligne) == 0) {
        		enleverLignesInterdites(ligne);
        	}
    	}
    }
    
    public boolean caseOccupee(int ligne, int colonne)
    {
    	if (terrain[ligne][colonne] == null)
    	{
    		return false;
    	}
    	return true;
    }
    
    // M�thode pour v�rifier si une case adjacente est occup�e par une carte
    // � la ligne et � la colonne indiqu�es
    public boolean caseAdjacenteOccupee(int ligne, int colonne) {
        if (ligne > 0 && terrain[ligne - 1][colonne] != null) {
            return true; // Case au-dessus
        }
        if (ligne < taille - 1 && terrain[ligne + 1][colonne] != null) {
            return true; // Case en-dessous
        }
        if (colonne > 0 && terrain[ligne][colonne - 1] != null) {
            return true; // Case � gauche
        }
        if (colonne < taille - 1 && terrain[ligne][colonne + 1] != null) {
            return true; // Case � droite
        }
        return false;
    }
    
    // M�thode pour mettre � jour les colonnes interdites
    private void mettreAJourColonnesInterdites(int colonne) {
        if (!colonnes_interdites.contains(colonne)) {
        	//colonnes_interdites.add(colonne); // Marquer la colonne comme jou�e
            if (colonne <= 2) {
                colonnes_interdites.add(colonne + 4); // Marquer la colonne � 4 cases de distance comme interdite
            } else if (colonne >= 4) {
            	colonnes_interdites.add(colonne - 4); // Marquer la colonne � 4 cases de distance comme interdite
            }
        }
    }
    
    private void enleverColonnesInterdites(int colonne) {
    	if (colonnes_interdites.contains(colonne)) {
            if (colonne <= 2) {
                colonnes_interdites.remove(colonne + 4); // Marquer la colonne � 4 cases de distance comme interdite
            } else if (colonne >= 4) {
            	colonnes_interdites.remove(colonne - 4); // Marquer la colonne � 4 cases de distance comme interdite
            }
        }
    }
    
    private void enleverLignesInterdites(int ligne) {
    	if (lignes_interdites.contains(ligne)) {
            if (ligne <= 2) {
            	lignes_interdites.remove(ligne + 4); // Marquer la ligne � 4 cases de distance comme interdite
            } else if (ligne >= 4) {
            	lignes_interdites.remove(ligne - 4); // Marquer la ligne � 4 cases de distance comme interdite
            }
        }
    }
    
    // Toujours v�rifier que colonnes_interdites n'est pas null
    public boolean estColonneInterdite(int colonne) {
        return colonnes_interdites.contains(colonne);
    }
    
    // Vérifie qu'on puisse poser une carte sur une case
    public boolean peutPlacerCarte(int ligne, int colonne) {
      	return ligne >= 0 
      			&& ligne < terrain.length 
      			&& colonne >= 0 
      			&& colonne < terrain[0].length 
      			&& !caseOccupee(ligne, colonne) 
      			&& !estColonneInterdite(colonne) 
      			&& !estLigneInterdite(ligne) 
      			&& caseAdjacenteOccupee(ligne, colonne); 
    }
    
    // M�thode pour mettre � jour les lignes interdites
    private void mettreAJourLignesInterdites(int ligne) {
        if (!lignes_interdites.contains(ligne)) {
            if (ligne <= 2) {
            	lignes_interdites.add(ligne + 4); // Marquer la ligne � 4 cases de distance comme interdite
            } else if (ligne >= 4) {
            	lignes_interdites.add(ligne - 4); // Marquer la ligne � 4 cases de distance comme interdite
            }
        }
    }
    
    // Toujours v�rifier que lignes_interdites n'est pas null
    public boolean estLigneInterdite(int ligne) {
        return lignes_interdites.contains(ligne);
    }
    
    // M�thode pour afficher le terrain de jeu
    public void afficherPlateau() {
    	for (int i = 0; i < terrain.length; i++) {
    		if ( (colonnes_interdites == null) || estColonneInterdite(i) == false) {
    			System.out.print("   " + (i+1));
            }
    	}
    	System.out.println();
        for (int i = 0; i < terrain.length; i++) {
        	if ( (lignes_interdites == null) || estLigneInterdite(i) == false ) {
        		System.out.print((i+1) + " ");
            }
            for (int j = 0; j < terrain[0].length; j++) {
                if (terrain[i][j] != null) {
                    System.out.print("[" + terrain[i][j].getValeur() + "] ");
                } else {
                	if ( (colonnes_interdites != null) && estColonneInterdite(j) == true ) {
                        System.out.print(" ");
                    }
                	else if( (lignes_interdites != null) && estLigneInterdite(i) == true )
                	{
                		System.out.print(" ");
                	}
                	else {
                        System.out.print("[ ] ");
                    }
                }
            }
            
            System.out.println();
        }
        System.out.println();
    }
    
    public void afficherLesJeuxDesJoueurs(ArrayList<Carte> jeu_du_joueur0, ArrayList<Carte> jeu_du_joueur1) {
        int tailleMax = Math.max(jeu_du_joueur0.size(), jeu_du_joueur1.size());

        System.out.println("Jeu du joueur 0                           Jeu du joueur 1  ");
        System.out.println("--------------------------------    --------------------------------");

        for (int i = 0; i < tailleMax; i++) {
            String carte0 = (i < jeu_du_joueur0.size()) ? jeu_du_joueur0.get(i).toString() : "   ";
            System.out.print(carte0);
            // Gestion de l'indentation dynamique (lorsqu'une carte de jeu_du_joueur0 est jou�e)
            int longueurCarte0 = carte0.length();
            for (int j = 0; j < 10 - longueurCarte0; j++) {
                System.out.print(" ");
            }
            String carte1 = (i < jeu_du_joueur1.size()) ? jeu_du_joueur1.get(i).toString() : "   ";
            System.out.println("                                " + carte1);
        }
        System.out.println();
    }
    
    public void afficherLeJeuDeUnSeulJoueur(ArrayList<Carte> jeu_du_joueur) {
    	System.out.println("Jeu du joueur:");
        System.out.println("--------------------------------");

        for (int i = 0; i < jeu_du_joueur.size(); i++) {
            String carte0 = jeu_du_joueur.get(i).toString();
            System.out.print("Carte numéro ");
            System.out.print(i+1);
            System.out.print(", ");
            System.out.println(carte0);
        }
        System.out.println();
    }

    public int calculer_points_ligne(int ligne) {
    	ArrayList<Integer> casesLigne = new ArrayList<Integer>();
    	for (int i = 0; i < this.taille; i++) {
    		if (this.caseOccupee(ligne, i)) {
    			casesLigne.add(this.terrain[ligne][i].getValeur());
    		}
    	}
    	return PartieIAVSIA.calculerPoints(casesLigne);
    }
    
    public int calculer_points_colonne(int colonne) {
    	ArrayList<Integer> casesColonne = new ArrayList<Integer>();
    	for (int i = 0; i < this.taille; i++) {
    		if (this.caseOccupee(i, colonne)) {
    			casesColonne.add(this.terrain[i][colonne].getValeur());
    		}
    	}
    	return PartieIAVSIA.calculerPoints(casesColonne);
    }
    
    // Retourne le nombre de cartes de même valeur sur une ligne
    public int cartes_de_meme_valeur_ligne(int valeur, int ligne) {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		if (this.caseOccupee(ligne, i) && this.terrain[ligne][i].getValeur() == valeur) {
    				resultat += 1;
    		}
    	}
    	return resultat;
    }
    
 // Retourne le nombre de cartes de même valeur sur une colonne
    public int cartes_de_meme_valeur_colonne(int valeur, int colonne) {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		if (this.caseOccupee(i, colonne) && this.terrain[i][colonne].getValeur() == valeur) {
    				resultat += 1;
    		}
    	}
    	return resultat;
    }
    
 // Retourne le nombre de cartes de même valeur sur le plateau
    public int cartes_de_meme_valeur_plateau(int valeur) {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		resultat += this.cartes_de_meme_valeur_ligne(valeur, i);
    	}
    	return resultat;
    }
    
 // Retourne le nombre de cartes sur une ligne
    public int cartes_ligne(int ligne) {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		if (this.caseOccupee(ligne, i)) {
    				resultat += 1;
    		}
    	}
    	return resultat;
    }
    
 // Retourne le nombre de cartes sur une colonne
    public int cartes_colonne(int colonne) {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		if (this.caseOccupee(i, colonne)) {
    			resultat += 1;
    		}
    	}
    	return resultat;
    }
    
 // Retourne le nombre de cartes sur le plateau
    public int nombre_cartes() {
    	int resultat = 0;
    	for (int i = 0; i < PlateauDeJeu.taille; i++) {
    		resultat += this.cartes_ligne(i);
    	}
    	return resultat;
    }
    
    // Retourne le nombre de cases jouables sur le plateau
    public int cases_jouables() {
    	int resultat = 0;
    	for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
    		for (int colonne = 0; colonne < PlateauDeJeu.getTaille(); colonne++) {
    			if (this.peutPlacerCarte(ligne, colonne)) {
    				resultat += 1;
    			}
    		}
    	}
    	return resultat;
    }
    
    //Retourne la ligne avec le moins de cartes de valeurs 'valeur' ayant une place libre sur la colonne 'col'
    public int ligne_moins_de_cartes(int valeur, int col) {
    	int ligne_choisie = -1;
		int min_cartes_ligne = 5;
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.peutPlacerCarte(ligne, col) && (this.cartes_de_meme_valeur_ligne(valeur, ligne) < min_cartes_ligne)) {
				ligne_choisie = ligne;
				min_cartes_ligne = this.cartes_de_meme_valeur_ligne(valeur, ligne);
			}
		}
		return ligne_choisie;
    }
    
  //Retourne la colonne avec le moins de cartes de valeurs 'valeur' ayant une place libre sur la ligne 'ligne'
    public int colonne_moins_de_cartes(int valeur, int ligne) {
    	int colonne_choisie = -1;
		int min_cartes_col = 5;
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.peutPlacerCarte(ligne, col) && (this.cartes_de_meme_valeur_colonne(valeur, col) < min_cartes_col)) {
				colonne_choisie = col;
				min_cartes_col = this.cartes_de_meme_valeur_colonne(valeur, col);
			}
		}
		return colonne_choisie;
    }
    
    //Retourne le numéro du joueur gagnant
    public int calculer_joueur_gagnant() {
    	if (cartes_plateau() != 16) {
    		System.out.println("zsdfghjhgbn");
    	}
    	ArrayList<Integer> scores_colonne = new ArrayList<Integer>();
        ArrayList<Integer> scores_ligne = new ArrayList<Integer>();
        for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
        	if (this.cartes_ligne(ligne) == 4) {
        		scores_ligne.add(calculer_points_ligne(ligne));
        	}
        }
        for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
        	if (this.cartes_colonne(col) == 4) {
        		scores_colonne.add(calculer_points_colonne(col));
        	}
        }
        Collections.sort(scores_ligne);
        Collections.sort(scores_colonne);
        int i = 0;
        while (i < 4) {
        	if (scores_ligne.get(i) < scores_colonne.get(i)) {
            	return 0;
            } else if (scores_ligne.get(i) > scores_colonne.get(i)) {
            	return 1;
            }
        	i += 1;
        }
        return -1;
    }
    
    //Permet de placer une carte sans joueur
    public void placer_carte_sans_joueur(Carte carte, int ligne, int colonne) {
    	this.terrain[ligne][colonne] = carte;
    	mettreAJourColonnesInterdites(colonne);
		mettreAJourLignesInterdites(ligne);
    }
    
    //Permet d'enlever une carte sans joueur
    public void enlever_carte_sans_joueur(int ligne, int colonne) {
    	this.terrain[ligne][colonne] = null;
    	if (cartes_colonne(colonne) == 0) {
    		enleverColonnesInterdites(colonne);
    	}
    	if (cartes_ligne(ligne) == 0) {
    		enleverLignesInterdites(ligne);
    	}
    }
    
    //Verifie si une colonne contient une case jouable
    public boolean peutJouerColonne(int col) {
    	for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
    		if (peutPlacerCarte(ligne, col)) {
    			return true;
    		}
    	}
    	return false;
    }
    
  //Verifie si une ligne contient une case jouable
    public boolean peutJouerLigne(int ligne) {
    	for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
    		if (peutPlacerCarte(ligne, col)) {
    			return true;
    		}
    	}
    	return false;
    }
    
    //Nombre de cartes
    public int cartes_plateau() {
    	int resultat = 0;
    	for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
    		resultat += cartes_ligne(ligne);
    	}
    	return resultat;
    }
}

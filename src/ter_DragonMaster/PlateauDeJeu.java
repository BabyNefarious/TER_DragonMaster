package ter_DragonMaster;

import java.util.HashSet;
import java.util.Set;

// Cette classe permet de créer le plateau de jeu
// et de vérifier que les cartes sont jouées à des emplacements valides
public class PlateauDeJeu {
	
	// Attributs
	private Carte[][] plateau;
	private static int taille = 7;
	private static int centre = 3;
	private Set<Integer> colonnes_interdites = new HashSet<Integer>(); // Pour stocker les colonnes exclues du jeu
	private Set<Integer> lignes_interdites = new HashSet<Integer>(); // Pour stocker les lignes exclues du jeu
	
	// Constructeur
    public PlateauDeJeu(int taille) 
    {
        plateau = new Carte[taille][taille];
    }
    
    // Getters et setters
    public Carte[][] getPlateau() {
		return plateau;
	}

	public void setPlateau(Carte[][] plateau) {
		this.plateau = plateau;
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

	// La première carte est toujours placée au centre du plateau
    public void placerPremiereCarte(Carte carte) {
        plateau[this.centre][this.centre] = carte;
    }
    
    // Méthode pour placer une carte sur le plateau
    public void placerCarte(Carte carte, int ligne, int colonne) {
        if (ligne >= 0 && ligne < plateau.length && colonne >= 0 && colonne < plateau[0].length) 
        {
        	if(caseOccupee(ligne, colonne))
        	{
        		System.out.println("Position invalide car la case est déjà occupée par une carte !");
        		return;
        	}
        	if(estColonneInterdite(colonne))
        	{
        		System.out.println("Position invalide car la colonne cible est désormais interdite !");
        		return;
        	}
        	if(estLigneInterdite(ligne))
        	{
        		System.out.println("Position invalide car la ligne cible est désormais interdite !");
        		return;
        	}
        	if (caseAdjacenteOccupee(ligne, colonne) == true)
        	{
        		plateau[ligne][colonne] = carte;
        		{
        			mettreAJourColonnesInterdites(colonne);
        			mettreAJourLignesInterdites(ligne);
        		}
        		
        	}
        	else 
            {
                System.out.println("Position invalide car pas de carte déjà jouée adjacente !");
            }
        } 
        else 
        {
            System.out.println("Position en dehors du plateau de jeu !");
        }
    }
    
    public boolean caseOccupee(int ligne, int colonne)
    {
    	if (plateau[ligne][colonne] == null)
    	{
    		return false;
    	}
    	return true;
    }
    
    // Méthode pour vérifier si une case adjacente est occupée par une carte
    // à la ligne et à la colonne indiquées
    public boolean caseAdjacenteOccupee(int ligne, int colonne) {
        if (ligne > 0 && plateau[ligne - 1][colonne] != null) {
            return true; // Case au-dessus
        }
        if (ligne < taille - 1 && plateau[ligne + 1][colonne] != null) {
            return true; // Case en-dessous
        }
        if (colonne > 0 && plateau[ligne][colonne - 1] != null) {
            return true; // Case à gauche
        }
        if (colonne < taille - 1 && plateau[ligne][colonne + 1] != null) {
            return true; // Case à droite
        }
        return false;
    }
    
    // Méthode pour mettre à jour les colonnes interdites
    private void mettreAJourColonnesInterdites(int colonne) {
        if (!colonnes_interdites.contains(colonne)) {
        	//colonnes_interdites.add(colonne); // Marquer la colonne comme jouée
            if (colonne <= 2) {
                colonnes_interdites.add(colonne + 4); // Marquer la colonne à 4 cases de distance comme interdite
            } else if (colonne >= 4) {
            	colonnes_interdites.add(colonne - 4); // Marquer la colonne à 4 cases de distance comme interdite
            }
        }
    }
    
    // Toujours vérifier que colonnes_interdites n'est pas null
    public boolean estColonneInterdite(int colonne) {
        return colonnes_interdites.contains(colonne);
    }
    
    // Méthode pour mettre à jour les lignes interdites
    private void mettreAJourLignesInterdites(int ligne) {
        if (!lignes_interdites.contains(ligne)) {
            if (ligne <= 2) {
            	lignes_interdites.add(ligne + 4); // Marquer la ligne à 4 cases de distance comme interdite
            } else if (ligne >= 4) {
            	lignes_interdites.add(ligne - 4); // Marquer la ligne à 4 cases de distance comme interdite
            }
        }
    }
    
    // Toujours vérifier que lignes_interdites n'est pas null
    public boolean estLigneInterdite(int ligne) {
        return lignes_interdites.contains(ligne);
    }
    
    // Méthode pour afficher le plateau de jeu
    public void afficherPlateau() {
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[0].length; j++) {
                if (plateau[i][j] != null) {
                    System.out.print("[" + plateau[i][j].getValeur() + "] ");
                } else {
                	if ( (colonnes_interdites != null) && estColonneInterdite(j) == true ) {
                        System.out.print("[/] ");
                    }
                	else if( (lignes_interdites != null) && estLigneInterdite(i) == true )
                	{
                		System.out.print("[/] ");
                	}
                	else {
                        System.out.print("[ ] ");
                    }
                }
            }
            System.out.println();
        }
    }
    
}

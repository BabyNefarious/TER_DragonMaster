package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

// Cette classe permet de calculer et stocker le r�sultat d'une partie
public class PartieHumainVSIA {
    // Attributs
    private ArrayList<Joueur> liste_joueurs;
    private PlateauDeJeu plateau;
    private Joueur vainqueur;
    private Strategie strat_joueur1;
    private ArrayList<Integer> resultat_par_ligne = new ArrayList<>();
    private ArrayList<Integer> resultat_par_colonne = new ArrayList<>();

    public PartieHumainVSIA(Strategie strat_joueur1, boolean distribution_aleatoire) {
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
        this.strat_joueur1 = strat_joueur1;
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
    	
    	boolean choix_correct = false;
    	Scanner choix = new Scanner(System.in);
    	
    	// Les joueurs """jouent""" une partie de 16 tours, le joueur0 commence toujours
        for(int i = 0; i < 16; i++)
        {
        	plateau.afficherPlateau();
            System.out.println("tour " + (i+1));
        	if(i%2 == 0)
        	{
        		System.out.println("au joueur 0 de jouer");
        		Carte carte_a_jouer;
        		plateau.afficherLeJeuDeUnSeulJoueur((ArrayList<Carte>) this.liste_joueurs.get(0).getJeu_du_joueur());
        		choix_correct = false;
        		int numero_carte_int = -1;
        		while(!choix_correct) {
        			System.out.print("Entrez le numéro de carte que vous voulez jouer: ");
        			String numero_carte = choix.nextLine();
        			try { // On vérifie que le texte entré est bien un numéro et qu'il est bien un numéro de carte
        				numero_carte_int = Integer.parseInt(numero_carte)-1;
        				if (numero_carte_int >= 0 && numero_carte_int < this.liste_joueurs.get(0).getJeu_du_joueur().size()) {
        					choix_correct = true;
        				} else {
        					throw new NumberFormatException();
        				}
        			} catch (NumberFormatException e) {
        				System.out.println("Entrez un numéro de carte valide");
        			}
        		}
        		carte_a_jouer = liste_joueurs.get(0).getJeu_du_joueur().get(numero_carte_int);      		
        		
        		// Quelle que soit la premi�re carte s�lectionn�e par la strat�gie du joueur0,
        		// elle est toujours jou�e au centre du plateau
        		if(i == 0)
        		{
        			this.plateau.placerPremiereCarte(carte_a_jouer);
        			liste_joueurs.get(0).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        		else
        		{
        			
        			this.plateau.afficherPlateau();
        			choix_correct = false;
        			int ligne = -1;
        			int colonne = -1;
        			while(!choix_correct) {
        				try { // On vérifie que les coordonnées entrées correspondent bien à une case libre du plateau
	        				System.out.print("Entrez le numéro de ligne où placer la carte: ");
	        				ligne = Integer.parseInt(choix.nextLine())-1;
	        				System.out.print("Entrez le numéro de colonne où placer la carte: ");
	        				colonne = Integer.parseInt(choix.nextLine())-1;
	        				if (plateau.placerCarte(carte_a_jouer, ligne, colonne) == false) {
	        					throw new NumberFormatException();
	        				} else {
	        					choix_correct = true;
	        				}
        				} catch (NumberFormatException e) {
        					System.out.println("Entrez des coordonnées valides");
        				}
        			}
        			this.liste_joueurs.get(0).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        	}
        	else
        	{
        		Carte carte_a_jouer = liste_joueurs.get(1).getJeu_du_joueur().get(0);
        		System.out.println("au joueur 1 de jouer");
        		this.strat_joueur1.jouerCarteSurPremierePositionValide(carte_a_jouer);
        		this.liste_joueurs.get(1).supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        	}
        }
        
    	choix.close();
    	
    	// Affichage du plateau de jeu
        plateau.afficherPlateau();
        this.afficherResultats();
    	
        
    }
    
    public String nomDuVainqueur() {
    	return this.vainqueur.getNom();
    }
    
}

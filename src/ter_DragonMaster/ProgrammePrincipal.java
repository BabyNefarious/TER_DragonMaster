package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Scanner;

public class ProgrammePrincipal {

	public static void main(String[] args) {
		

        Scanner choix = new Scanner(System.in); // Récupère le texte entré
        boolean choix_correct = false; // Utilisé pour vérifier que le texte entré est correct
		
        // Cr�ation d'un plateau de jeu de taille 7x7
        PlateauDeJeu plateau = new PlateauDeJeu(7);
        
        
        // Cr�ation des 2 joueurs
        Joueur joueur0 = new Joueur("007");
        Joueur joueur1 = new Joueur("Betise1");
        ArrayList<Joueur> liste_joueurs = new ArrayList<Joueur>();
        liste_joueurs.add(joueur0);
        liste_joueurs.add(joueur1);
        ArrayList<Carte> jeu_du_joueur0 = (ArrayList<Carte>) liste_joueurs.get(0).getJeu_du_joueur();
        ArrayList<Carte> jeu_du_joueur1 = (ArrayList<Carte>) liste_joueurs.get(1).getJeu_du_joueur();

        // Vérifie si l'on veut jouer ou laisser l'IA jouer
        boolean joueur_IA = false; // Utilisé pour vérifier si l'IA ou un humain joue
        choix_correct = false;
        while (!choix_correct) {
        	System.out.print("Entrez 1 pour jouer manuellement, 2 pour laisser l'IA jouer: ");
        	switch(choix.nextLine()) {
        
        	case "1":
        		choix_correct = true;
        		joueur_IA = false;
        		break;
        	
        	case "2":
        		choix_correct = true;
        		joueur_IA = true;
        		break;
        
        	default:
	        	System.out.println("Entrez une valeur valide");
	        	break;
        	}
        
        }
        System.out.println();
        

        // Cr�ation de quelques cartes
        // Attention la distribution ne supporte que 2 joueurs et 16 cartes pour l'instant
        // On choisit d'abord si la distribution est aléatoire ou prédeterminée par le fichier dist.txt
        choix_correct = false;
        while (!choix_correct) {
        	System.out.print("Entrez 1 pour distribuer les cartes aléatoirement, 2 pour utiliser le fichier dist.txt: ");
        	switch(choix.nextLine()) {
        
        	case "1":
        		choix_correct = true;
        		new Distribution(liste_joueurs, 16, true);
        		break;
        	
        	case "2":
        		choix_correct = true;
        		new Distribution(liste_joueurs, 16, false);
        		break;
        
        	default:
	        	System.out.println("Entrez une valeur valide");
	        	break;
        	}
        
        }
        System.out.println();       
        
        
        // Les joueurs """jouent""" une partie de 16 tours, le joueur0 commence toujours
        for(int i = 0; i < 16; i++)
        {
        	if (joueur_IA) {
        		plateau.afficherLesJeuxDesJoueurs(jeu_du_joueur0, jeu_du_joueur1); // On affiche les deux jeux que si l'IA joue
        	}
            plateau.afficherPlateau();
            System.out.println("tour " + (i+1));
        	if(i%2 == 0)
        	{
        		System.out.println("au joueur 0 de jouer");
        		Carte carte_a_jouer;
        		if (joueur_IA) {
        			carte_a_jouer = liste_joueurs.get(0).getJeu_du_joueur().get(0);
        		} else {
        			plateau.afficherLeJeuDeUnSeulJoueur(jeu_du_joueur0);
        			choix_correct = false;
        			int numero_carte_int = -1;
        			while(!choix_correct) {
        				System.out.print("Entrez le numéro de carte que vous voulez jouer: ");
        				String numero_carte = choix.nextLine();
        				try { // On vérifie que le texte entré est bien un numéro et qu'il est bien un numéro de carte
        					numero_carte_int = Integer.parseInt(numero_carte)-1;
        					if (numero_carte_int >= 0 && numero_carte_int < liste_joueurs.get(0).getJeu_du_joueur().size()) {
        						choix_correct = true;
        					} else {
        						throw new NumberFormatException();
        					}
        				} catch (NumberFormatException e) {
        					System.out.println("Entrez un numéro de carte valide");
        				}
        			}
        			carte_a_jouer = liste_joueurs.get(0).getJeu_du_joueur().get(numero_carte_int);
        		}
        		
        		
        		// Quelle que soit la premi�re carte s�lectionn�e par la strat�gie du joueur0,
        		// elle est toujours jou�e au centre du plateau
        		if(i == 0)
        		{
        			plateau.placerPremiereCarte(carte_a_jouer);
        			joueur0.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        		else
        		{
        			if (joueur_IA) {
	        			Strategie super_bonne_strat_0 = new Strategie(plateau, jeu_du_joueur0);
	        			super_bonne_strat_0.jouerCarteSurPremierePositionValide(carte_a_jouer);
	        			joueur0.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        			} else {
        				plateau.afficherPlateau();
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
        				joueur0.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        			}
        		}
        	}
        	else
        	{
        		Carte carte_a_jouer = liste_joueurs.get(1).getJeu_du_joueur().get(0);
        		System.out.println("au joueur 1 de jouer");
        		
        		Strategie super_bonne_strat_1 = new Strategie(plateau, jeu_du_joueur1);
        		super_bonne_strat_1.jouerCarteSurPremierePositionValide(carte_a_jouer);
        		joueur1.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        	}
        	
    	    
        	
        }
        
        //Fermer le scanner
        choix.close();
        // Affichage du plateau de jeu
        plateau.afficherPlateau();
        // Calcul des points de la partie qui a eu lieu
        Partie partie_en_cours = new Partie(liste_joueurs, plateau);
    }

}

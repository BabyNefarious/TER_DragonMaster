package ter_DragonMaster;

import java.util.ArrayList;

public class ProgrammePrincipal {

	public static void main(String[] args) {
        // Création d'un plateau de jeu de taille 7x7
        PlateauDeJeu plateau = new PlateauDeJeu(7);
        
        // Création des 2 joueurs
        Joueur joueur0 = new Joueur("007");
        Joueur joueur1 = new Joueur("Betise1");
        ArrayList<Joueur> liste_joueurs = new ArrayList<Joueur>();
        liste_joueurs.add(joueur0);
        liste_joueurs.add(joueur1);

        // Création de quelques cartes
        // Attention la distribution ne supporte que 2 joueurs et 16 cartes pour l'instant
        Distribution distribution_du_jeu = new Distribution(liste_joueurs, 16);
        
        // Les joueurs """jouent"""
        for(int i = 0; i < 16; i++)
        {
        	if(i%2 == 0)
        	{
        		Carte carte_a_jouer = liste_joueurs.get(0).getJeu_du_joueur().get(i/2);
        		ArrayList<Carte> jeu_du_joueur0 = (ArrayList<Carte>) liste_joueurs.get(0).getJeu_du_joueur();
        		if(i == 0)
        		{
        			plateau.placerPremiereCarte(carte_a_jouer);
        		}
        		else
        		{
        			System.out.println("tour joueur 0");
        			Strategie super_bonne_strat_0 = new Strategie(plateau, jeu_du_joueur0);
        			super_bonne_strat_0.jouerCarteSurPremierePositionValide(carte_a_jouer);
        		}
        	}
        	else
        	{
        		Carte carte_a_jouer = liste_joueurs.get(1).getJeu_du_joueur().get((i-1)/2);
        		System.out.println("tour joueur 1");
        		ArrayList<Carte> jeu_du_joueur1 = (ArrayList<Carte>) liste_joueurs.get(1).getJeu_du_joueur();
        		Strategie super_bonne_strat_1 = new Strategie(plateau, jeu_du_joueur1);
        		super_bonne_strat_1.jouerCarteSurPremierePositionValide(carte_a_jouer);
        	}
        }
        
        // Entre les commentaires de zone se trouve mon test de base
        // pour vérifier le bon fonctionnement du plateau de jeu
        /*
        Carte carte0 = new Carte(0);
        Carte carte1 = new Carte(1);
        Carte carte2 = new Carte(2);
        Carte carte3 = new Carte(3);
        Carte carte4 = new Carte(0);

        // Placement des cartes sur le plateau
        plateau.placerPremiereCarte(carte0);	// La première carte est toujours placée au centre du plateau
        plateau.placerCarte(carte1, 2, 3);
        plateau.placerCarte(carte2, 4, 5);
        plateau.placerCarte(carte3, 0, 1);
        plateau.placerCarte(carte4, 3, 4);
        plateau.placerCarte(carte4, 3, 5);
        plateau.placerCarte(carte4, 3, 6);
        plateau.placerCarte(carte4, 3, 2);
        plateau.placerCarte(carte1, 1, 3);
        plateau.placerCarte(carte1, 0, 3);
        plateau.placerCarte(carte1, 4, 3);
        plateau.placerCarte(carte2, 3, 3);
        */

        // Affichage du plateau de jeu
        plateau.afficherPlateau();
    }

}

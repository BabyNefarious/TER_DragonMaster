package ter_DragonMaster;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ProgrammePrincipal {

	public static void main(String[] args) {
		//Fenêtre de jeu
		JFrame frame = new JFrame("FrameDemo");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JButton b1 = new JButton();
	    frame.setSize(500,500);     
	    b1.setSize(1,1);
	    b1.setVisible(true);
	    b1.setText("HelloWorld");
	    b1.addActionListener(new ActionListener() {
	         @Override
	         public void actionPerformed(ActionEvent evt) {
	            b1.setText("aaaaaa");
	         }
	    });
	    frame.setLayout(new FlowLayout());
	    frame.add(b1);
	    frame.setVisible(true);
		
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

        // Cr�ation de quelques cartes
        // Attention la distribution ne supporte que 2 joueurs et 16 cartes pour l'instant
        Distribution distribution_du_jeu = new Distribution(liste_joueurs, 16);
        
        // Les joueurs """jouent""" une partie de 16 tours, le joueur0 commence toujours
        for(int i = 0; i < 16; i++)
        {
        	plateau.afficherLesJeuxDesJoueurs(jeu_du_joueur0, jeu_du_joueur1);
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
        			joueur0.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
        		}
        		else
        		{
        			
        			Strategie super_bonne_strat_0 = new Strategie(plateau, jeu_du_joueur0);
        			super_bonne_strat_0.jouerCarteSurPremierePositionValide(carte_a_jouer);
        			joueur0.supprimerCarteDuJeuDuJoueur(carte_a_jouer.getNom());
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

        // Affichage du plateau de jeu
        plateau.afficherPlateau();
        // Calcul des points de la partie qui a eu lieu
        Partie partie_en_cours = new Partie(liste_joueurs, plateau);
    }

}

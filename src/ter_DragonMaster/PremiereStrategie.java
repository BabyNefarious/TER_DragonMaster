package ter_DragonMaster;

import java.util.ArrayList;

// Cette classe sert � impl�menter les strat�gies qui seront utilis�es par les joueurs
public class PremiereStrategie extends Strategie {
	// Attributs
	private ArrayList<Carte> jeu_du_joueur = new ArrayList<Carte>();
	private PlateauDeJeu plateau;
	private String nom_de_la_strategie;

 // Constructeur
 public PremiereStrategie() { 
 }

 // Initialise les attributs de la stratégie
 public void initialiseStrategie(PlateauDeJeu plateau, ArrayList<Carte> jeu_du_joueur) {
	 this.plateau = plateau;
     this.jeu_du_joueur = jeu_du_joueur;
 }
 
 // Fonction pour jouer une carte sur toutes les positions jusqu'� ce qu'elle trouve un emplacement valide
 public boolean jouerCarteSurPremierePositionValide(Carte carte) {
     for (int i = 0; i < plateau.getTaille(); i++) {
         for (int j = 0; j < plateau.getTaille(); j++) {
             if ( (plateau.caseOccupee(i, j) == false) && (plateau.caseAdjacenteOccupee(i, j) == true) && 
            		 (!plateau.estColonneInterdite(j) ) && (!plateau.estLigneInterdite(i)) ) 
             {
                 plateau.placerCarte(carte, i, j);
                 return true;
             }
         }
     }
     return false; // Aucun emplacement valide trouv�
 }
}


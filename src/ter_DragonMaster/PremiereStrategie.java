package ter_DragonMaster;

import java.util.ArrayList;

// Cette classe sert � impl�menter les strat�gies qui seront utilis�es par les joueurs
public class PremiereStrategie extends Strategie {
	// Attributs
	private PlateauDeJeu plateau;
	private Joueur joueur;

 // Constructeur
 public PremiereStrategie() { 
 }

 // Initialise les attributs de la stratégie
 public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
	 this.plateau = plateau;
	 this.joueur = joueur;
 }
 
 public void jouerPremiereCarte() {
	 plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0));
 }
 
 // Fonction pour jouer une carte sur toutes les positions jusqu'� ce qu'elle trouve un emplacement valide
 public void jouerCarte() {
     for (int i = 0; i < plateau.getTaille(); i++) {
         for (int j = 0; j < plateau.getTaille(); j++) {
             if ( (plateau.caseOccupee(i, j) == false) && (plateau.caseAdjacenteOccupee(i, j) == true) && 
            		 (!plateau.estColonneInterdite(j) ) && (!plateau.estLigneInterdite(i)) ) 
             {
                 plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0), i, j);
                 return;
             }
         }
     }
 }
}


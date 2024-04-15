package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Random;

public class Sabotage extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
    }

    public void jouerPremiereCarte() {
		// On place une carte de valeur 2 si on a plus que de valeur 3 et 3 sinon.
		// Si on n'a ni de 2 ou de 3, on place une carte de valeur 1
		 if (this.joueur.cartes_de_meme_valeur(2) > this.joueur.cartes_de_meme_valeur(3)) {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(2));
		 } else if (this.joueur.cartes_de_meme_valeur(3) > 0) {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(3));
		 } else {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(1));
		 }
	 }

    @Override
    public void jouerCarte() {
        // Dans cette stratégie, on essaye de menacer voire détruire 
        // les colonnes de  l'adversaire lorsque cela est possible. 
        // Sinon, on applique la stratégie aléatoire
        
        // On cherche si il y a une colonne de l'adversaire
        // ayant le potentiel de devenir mauvaise
        // Une colonne est adverse devient une cible si:
        // -> elle contient 3 cartes, toutes différentes
        // -> elle contient 2 Cartes de valeurs 0 ou 1, pas de doublons d'autres cartes
        // -> si la colonne est toujours vide à partir du tour 5
        // Les colonnes de l'adversaire sont nos lignes
        for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++)
        {
            // Si l'adversaire a une colonne avec 3 cartes, toutes différentes
            // et qu'on a un 0 assassin ou une carte différente de celles posées,
            // on joue la carte assassine sur la case restante dans la ligne
            if (this.plateau.cartes_ligne(ligne) == 3 && ( (this.plateau.cartes_de_meme_valeur_ligne(0, ligne) <= 1 ) && (this.plateau.cartes_de_meme_valeur_ligne(1, ligne) <= 1 )
            && (this.plateau.cartes_de_meme_valeur_ligne(2, ligne) <= 1 ) && (this.plateau.cartes_de_meme_valeur_ligne(3, ligne) <= 1 )) )
            {
                int colonne_choisie = -1;
                for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
					if(!plateau.caseOccupee(ligne, colonne_choisie))
                    {
                        this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(0), ligne, colonne_choisie);
                    }
				} 
            }
        }
        ArrayList<Carte> jeu_du_joueur = (ArrayList<Carte>) this.joueur.getJeu_du_joueur();
		Random rand = new Random();
		int cases_libres = 0;
		for (int i = 0; i < plateau.getTaille(); i++) {
	         for (int j = 0; j < plateau.getTaille(); j++) {
	             if (plateau.peutPlacerCarte(i, j)) {
	            	 cases_libres += 1;
	             }
	         }
	     }
		int case_a_choisir = rand.nextInt(cases_libres);
		for (int i = 0; i < plateau.getTaille(); i++) {
	         for (int j = 0; j < plateau.getTaille(); j++) {
	             if (plateau.peutPlacerCarte(i, j)) {
	            	 if (case_a_choisir == 0) {
	            		 plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(rand.nextInt(jeu_du_joueur.size())), i, j);
	            		 return;
	            	 } else {
	            		 case_a_choisir -= 1;
	            	 }
	             }
	         }
	     }
    }   
}

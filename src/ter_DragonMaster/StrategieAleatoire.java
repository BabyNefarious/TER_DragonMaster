package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Random;

public class StrategieAleatoire extends Strategie {

	private PlateauDeJeu plateau;
	private Joueur joueur;
	
	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		 this.plateau = plateau;
		 this.joueur = joueur;
	}
	
	public void jouerPremiereCarte() {
		 Random rand = new Random();
		 plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(rand.nextInt(this.joueur.getJeu_du_joueur().size())));
	 }

	@Override
	public void jouerCarte() {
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

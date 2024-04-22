package ter_DragonMaster;

import java.util.Random;

//Cette stratégie place une carte dans la case donnant le plus haut score
//La fonction calculerScoreCase sert à calculer le score associé à une case et une carte
public class StrategieScoreJoueur0 extends Strategie {
	
	private PlateauDeJeu plateau;
	private Joueur joueur;

	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		this.plateau = plateau;
		this.joueur = joueur;
	}

	@Override
	public void jouerPremiereCarte() {
		int meilleur_score = -1;
		int meilleur_carte = -1;
		for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
			int score_case = this.calculerScoreCase(PlateauDeJeu.getCentre(), PlateauDeJeu.getCentre(), this.joueur.getJeu_du_joueur().get(k));
			if (score_case > meilleur_score) {
				meilleur_score = score_case;
				meilleur_carte = k;
			}
		}
		this.plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(meilleur_carte));
	}

	@Override
	public void jouerCarte() {
		//Cherche toutes les cases disponibles et place une carte sur la case ayant le score le plus élevé
		int meilleur_case_i = -1;
		int meilleur_case_j = -1;
		int meilleur_carte = -1;
		int meilleur_score = -1;
		for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
			for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
				if (this.plateau.peutPlacerCarte(i, j)) {
					for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
						int score_case = this.calculerScoreCase(i, j, this.joueur.getJeu_du_joueur().get(k));
						if (score_case > meilleur_score) {
							meilleur_score = score_case;
							meilleur_case_i = i;
							meilleur_case_j = j;
							meilleur_carte = k;
						}
					}
				}
			}
		}
		this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(meilleur_carte), meilleur_case_i, meilleur_case_j);
	}
	
	//Retourne une valeur supèrieure ou égale à 0
	private int calculerScoreCase(int ligne, int colonne, Carte carte) {
		boolean mauvaise_ligne = this.plateau.calculer_points_ligne(ligne) < 10
									&& this.plateau.cartes_ligne(ligne) == 3
									&& this.plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), ligne) == 1;
		boolean mauvaise_colonne = this.plateau.calculer_points_colonne(colonne) < 10
									&& this.plateau.cartes_de_meme_valeur_colonne(carte.getValeur(), colonne) == 1;
		return 40*(mauvaise_ligne ? 1 : 0) + 60*(mauvaise_colonne ? 1 : 0);
	}
	
}

package ter_DragonMaster;

//Cette stratégie cherche la décision avec la plus grande probabilité de victoire
public class StrategieDerniersToursJoueur1 extends Strategie {

	private PlateauDeJeu plateau;
    private Joueur joueur;

    int NOMBRE_DE_TOURS_POUR_ENDGAME = 3;
    Strategie STRATEGIE_INITIALE = new TroisiemeStrategie20Joueur1();
    
	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		this.plateau = plateau;
		this.joueur = joueur;
	}
	
	@Override
	public void jouerPremiereCarte() {
		Strategie premierTour = STRATEGIE_INITIALE;
		this.joueur.trierMain();
		premierTour.initialiseStrategie(this.plateau, this.joueur);
		premierTour.jouerPremiereCarte();
	}
	
	@Override
	public void jouerCarte() {
		//Si on n'est pas encore dans l'endgame on utilise la stratégie initiale
		if (this.joueur.getJeu_du_joueur().size() > NOMBRE_DE_TOURS_POUR_ENDGAME) {
			Strategie premierTour = STRATEGIE_INITIALE;
			premierTour.initialiseStrategie(this.plateau, this.joueur);
			premierTour.jouerCarte();
		} else {
			double meilleur_proba_victoire = -1;
			int meilleur_place_ligne = -1;
			int meilleur_place_colonne = -1;
			int meilleur_carte = -1;
			for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
				for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
					if (this.plateau.peutPlacerCarte(i, j)) {
						this.joueur.trierMain();
						for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
							//On cherche la possibilité avec la meilleur probabilité de victoire
							this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(k), i, j);
							double proba_victoire = proba_victoire_tour_joueur_0();
							//On voit si cette possibilité est meilleure que celle en mémoire
							if (proba_victoire > meilleur_proba_victoire) {
								meilleur_proba_victoire = proba_victoire;
								meilleur_place_ligne = i;
								meilleur_place_colonne = j;
								meilleur_carte = k;
							}
							this.plateau.enleverCarte(this.joueur, i, j);
							this.joueur.trierMain();
						}
					}
				}
			}
			this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(meilleur_carte), meilleur_place_ligne, meilleur_place_colonne);
		}
	}
	
	//Calcule la probabilité de victoire au tour du joueur 0
	//Puisque le joueur 0 est le joueur qui décide, la probabibilité de victoire correspond à la probabibilité de victoire de la meilleure décision
	private double proba_victoire_tour_joueur_1() {
		double meilleur_proba_victoire = 0;
		for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
			for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
				if (this.plateau.peutPlacerCarte(i, j)) {
					this.joueur.trierMain();
					for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
						this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(k), i, j);
						double proba_victoire = proba_victoire_tour_joueur_0();
						if (proba_victoire > meilleur_proba_victoire) {
							meilleur_proba_victoire = proba_victoire;
						}
						this.plateau.enleverCarte(this.joueur, i, j);
						this.joueur.trierMain();
					}
				}
			}
		}
		return meilleur_proba_victoire;
	}
	
	//Retourne la proba de victoire aprés avoir observé toutes les décisions du joueur 1
	//La probabilité de victoire est la somme de toutes les probabibilités de victoire pour chaque décision possible du joueur 1
	private double proba_victoire_tour_joueur_0() {
		if (this.joueur.getJeu_du_joueur().size() == 0) {
			return (this.plateau.calculer_joueur_gagnant() == 1) ? 1 : 0;
		}
		double proba_victoire = 0;
		for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
			for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
				if (this.plateau.peutPlacerCarte(i, j)) {
					for (int k = 0; k < 4; k++) {
						this.plateau.placer_carte_sans_joueur(new Carte(k), i, j);
						if (proba_carte(k) > 0) {
							proba_victoire += proba_carte(k)*proba_victoire_tour_joueur_1();
						}
						this.plateau.enlever_carte_sans_joueur(i, j);
					}
				}
			}
		}
		return proba_victoire;
	}
	
	//Retourne la probabilité que l'adversaire joue une carte de valeur 'valeur' (ne marche que si elle est appelée aprés que le joueur courant ait placé sa carte
		private double proba_carte(int valeur) {
			double cartes_restantes = this.joueur.getJeu_du_joueur().size() + 4; //Le nombre de cartes restantes (adversaire + chien)
			double cartes_de_meme_valeur = this.joueur.cartes_de_meme_valeur(valeur) + this.plateau.cartes_de_meme_valeur_plateau(valeur); //Le nombre de cartes restantes de valeur 'valeur' (adversaire + chien)
			return (5-cartes_de_meme_valeur)/cartes_restantes; //Retourne la probabibilité que l'adversaire joue une carte de valeur 'valeur'
		}

}

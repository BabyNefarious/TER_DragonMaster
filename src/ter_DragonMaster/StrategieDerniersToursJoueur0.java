package ter_DragonMaster;

public class StrategieDerniersToursJoueur0 extends Strategie {

	private PlateauDeJeu plateau;
    private Joueur joueur;
    private Joueur adversaire;

    int NOMBRE_DE_TOURS_POUR_ENDGAME = 3;
    Strategie STRATEGIE_INITIALE = new StrategieAleatoire();
    
	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		this.plateau = plateau;
		this.joueur = joueur;
	}

	public void initialiseAdversaire(Joueur adversaire) {
		this.adversaire = adversaire;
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
		if (this.joueur.getJeu_du_joueur().size() > NOMBRE_DE_TOURS_POUR_ENDGAME) {
			Strategie premierTour = STRATEGIE_INITIALE;
			premierTour.initialiseStrategie(this.plateau, this.joueur);
			premierTour.jouerCarte();
		} else {
			int meilleur_nombre_victoires = -1;
			int meilleur_place_ligne = -1;
			int meilleur_place_colonne = -1;
			int meilleur_carte = -1;
			for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
				for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
					if (this.plateau.peutPlacerCarte(i, j)) {
						this.joueur.trierMain();
						for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
							this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(k), i, j);
							int nombre_victoires = nombre_victoires_tour_joueur_1();
							if (nombre_victoires > meilleur_nombre_victoires) {
								meilleur_nombre_victoires = nombre_victoires;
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
	
	private int nombre_victoires_tour_joueur_0() {
		if (this.joueur.getJeu_du_joueur().size() == 0) {
			return (this.plateau.calculer_joueur_gagnant() == 0) ? 1 : 0;
		}
		int nombre_victoires = 0;
		for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
			for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
				if (this.plateau.peutPlacerCarte(i, j)) {
					this.joueur.trierMain();
					for (int k = 0; k < this.joueur.getJeu_du_joueur().size(); k++) {
						this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(k), i, j);
						nombre_victoires += nombre_victoires_tour_joueur_1();
						this.plateau.enleverCarte(this.joueur, i, j);
						this.joueur.trierMain();
					}
				}
			}
		}
		return nombre_victoires;
	}
	
	private int nombre_victoires_tour_joueur_1() {
		int nombre_victoires = 0;
		for (int i = 0; i < PlateauDeJeu.getTaille(); i++) {
			for (int j = 0; j < PlateauDeJeu.getTaille(); j++) {
				if (this.plateau.peutPlacerCarte(i, j)) {
					this.adversaire.trierMain();
					for (int k = 0; k < this.adversaire.getJeu_du_joueur().size(); k++) {
						this.plateau.placerCarte(this.adversaire, this.adversaire.getJeu_du_joueur().get(k), i, j);
						nombre_victoires += nombre_victoires_tour_joueur_0();
						this.plateau.enleverCarte(this.adversaire, i, j);
						this.adversaire.trierMain();
					}
				}
			}
		}
		return nombre_victoires;
	}

}

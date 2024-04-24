package ter_DragonMaster;

import java.util.Random;

public class TroisiemeStrategie10Joueur1 extends Strategie {

	private PlateauDeJeu plateau;
    private Joueur joueur;

	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		this.plateau = plateau;
		this.joueur = joueur;
	}
	
	public void jouerPremiereCarte() {
		// On place une carte de valeur 1
		// Si on n'a pas de 1, on place une carte de valeur 2 ou 3 (celle dont on a le plus)
		 if (this.joueur.cartes_de_meme_valeur(1) > 0) {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(1));
		 } else if (this.joueur.cartes_de_meme_valeur(3) > this.joueur.cartes_de_meme_valeur(2)) {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(3));
		 } else {
			 this.plateau.placerPremiereCarte(this.joueur, this.joueur.carte_valeur(2));
		 }
	 }

	@Override
	public void jouerCarte() {
		// On essaye de placer une carte de valeur 0 ou 1 sur une ligne n'ayant qu'une seule carte de même valeur si on en a déjà 2
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.plateau.cartes_ligne(ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(0, ligne) == 1 && this.joueur.cartes_de_meme_valeur(0) >= 2) {
				//On essaye de trouver la colonne avec le moins de 0 possibles sur cette colonne
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(0, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(0), ligne, colonne_choisie);
					return;
				}
			} else if (this.plateau.cartes_ligne(ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && this.joueur.cartes_de_meme_valeur(1) >= 2) {
				//On essaye de trouver la colonne avec le moins de 1 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(1, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 1 là où il y en a déjà une
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(1) >= 1 && this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(2, ligne) <= 1 && this.plateau.cartes_de_meme_valeur_ligne(3, ligne) <= 1) {
				//On essaye de trouver la colonne avec le moins de 1 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(1, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 1 sur une nouvelle ligne
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(1) >= 1 && this.plateau.cartes_ligne(ligne) == 0) {
				//On essaye de trouver la colonne avec le moins de 1 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(1, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 0 sur une ligne en ayant déjà deux
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(0, ligne) == 2 && this.joueur.cartes_de_meme_valeur(0) >= 1) {
				//On essaye de trouver la colonne avec le moins de 0 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(0, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(0), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 dans une ligne n'en ayant qu'une seule
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(2, ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(3, ligne) <= 1 && this.joueur.cartes_de_meme_valeur(2) >= 1) {
				//On essaye de trouver la colonne avec le moins de 2 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(2, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(2), ligne, colonne_choisie);
					return;
				}
			} else if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(3, ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(2, ligne) <= 1 && this.joueur.cartes_de_meme_valeur(3) >= 1) {
				//On essaye de trouver la colonne avec le moins de 3 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(3, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(3), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 1 sur une ligne n'ayant qu'une seule carte
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(1) >= 1 && this.plateau.cartes_ligne(ligne) == 1) {
				//On essaye de trouver la colonne avec le moins de 1 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(1, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne, colonne_choisie);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 sur une ligne n'ayant qu'une seule carte
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(2) >= 1 && this.plateau.cartes_ligne(ligne) == 1) {
				//On essaye de trouver la colonne avec le moins de 2 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(2, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(2), ligne, colonne_choisie);
					return;
				}
			} else if (this.joueur.cartes_de_meme_valeur(3) >= 1 && this.plateau.cartes_ligne(ligne) == 1) {
				//On essaye de trouver la colonne avec le moins de 3 possibles
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(3, ligne);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(3), ligne, colonne_choisie);
					return;
				}
			}
		}
			
		// Si ça ne marche pas, one essaye de trouver une paire de cartes de même valeur et de les placer dans la même ligne, la plus vide de préférence (on en place une et la stratégie la verra au prochain tour)
		for (int i = 3; i >= 1; i--) {
			if (this.joueur.cartes_de_meme_valeur(i) >= 2) {
				int ligne_plus_vide = -1;
				int taille_ligne_plus_vide = 4;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					boolean ligne_jouable = false;
					for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
						if (this.plateau.peutPlacerCarte(ligne, col)) {
							ligne_jouable = true;
						}
					}
					if (this.plateau.cartes_ligne(ligne) < taille_ligne_plus_vide && ligne_jouable) {
						ligne_plus_vide = ligne;
						taille_ligne_plus_vide = this.plateau.cartes_colonne(ligne);
					}
				}
				int colonne_choisie = this.plateau.colonne_moins_de_cartes(i, ligne_plus_vide);
				if (colonne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(i), ligne_plus_vide, colonne_choisie);
					return;
				}
			}
		}
		//Si ça ne marche pas, on essaye de placer une carte n'importe où
		Random rand = new Random();
		int case_choisie = rand.nextInt(this.plateau.cases_jouables());
		int carte_choisie = rand.nextInt(this.joueur.getJeu_du_joueur().size());
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (this.plateau.peutPlacerCarte(ligne, col)) {
					if (case_choisie == 0) {
						this.plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(carte_choisie), ligne, col);
						return;
					} else {
						case_choisie -= 1;
					}
				}
			}
		}
	}

}

package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;

//Cette stratégie essaie de mettre toutes les colonnes à une valeur supérieure à 20 (Cette stratégie ne marche que pour le joueur 0)
public class TroisiemeStrategieJoueur0 extends Strategie {
	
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
		// On essaye de placer une carte de valeur 0 ou 1 sur une colonne n'ayant qu'une seule carte de même valeur si on en a déjà 2
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.plateau.cartes_colonne(col) == 1 && this.plateau.cartes_de_meme_valeur_colonne(0, col) == 1 && this.joueur.cartes_de_meme_valeur(0) >= 2) {
				//On essaye de trouver la ligne avec le moins de 0 possibles
				int ligne_choisie = -1;
				int min_cartes_0_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(0, ligne) < min_cartes_0_ligne)) {
						ligne_choisie = ligne;
						min_cartes_0_ligne = this.plateau.cartes_de_meme_valeur_ligne(0, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(0), ligne_choisie, col);
					return;
				}
			} else if (this.plateau.cartes_colonne(col) == 1 && this.plateau.cartes_de_meme_valeur_colonne(1, col) == 1 && this.joueur.cartes_de_meme_valeur(1) >= 2) {
				//On essaye de trouver la ligne avec le moins de 1 possibles
				int ligne_choisie = -1;
				int min_cartes_1_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(1, ligne) < min_cartes_1_ligne)) {
						ligne_choisie = ligne;
						min_cartes_1_ligne = this.plateau.cartes_de_meme_valeur_ligne(1, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne_choisie, col);
					return;
				}
			}
		}
		// On essaye de placer une carte de valeur 2 ou 3 sur une colonne en ayant déjà une ou on essaye de placer une carte de valeur 0 ou 1 sur une colonne en ayant déjà deux
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.plateau.cartes_colonne(col) < 4 && this.plateau.cartes_de_meme_valeur_colonne(2, col) == 1 && this.plateau.cartes_de_meme_valeur_colonne(3, col) <= 1 && this.joueur.cartes_de_meme_valeur(2) >= 1) {
				//On essaye de trouver la ligne avec le moins de 2 possibles
				int ligne_choisie = -1;
				int min_cartes_2_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(2, ligne) < min_cartes_2_ligne)) {
						ligne_choisie = ligne;
						min_cartes_2_ligne = this.plateau.cartes_de_meme_valeur_ligne(2, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(2), ligne_choisie, col);
					return;
				}
			} else if (this.plateau.cartes_colonne(col) < 4 && this.plateau.cartes_de_meme_valeur_colonne(3, col) == 1 && this.plateau.cartes_de_meme_valeur_colonne(2, col) <= 1 && this.joueur.cartes_de_meme_valeur(3) >= 1) {
				//On essaye de trouver la ligne avec le moins de 3 possibles
				int ligne_choisie = -1;
				int min_cartes_3_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(3, ligne) < min_cartes_3_ligne)) {
						ligne_choisie = ligne;
						min_cartes_3_ligne = this.plateau.cartes_de_meme_valeur_ligne(3, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(3), ligne_choisie, col);
					return;
				}
			} else if (this.plateau.cartes_colonne(col) < 4 && this.plateau.cartes_de_meme_valeur_colonne(0, col) == 2 && this.joueur.cartes_de_meme_valeur(0) >= 1) {
				//On essaye de trouver la ligne avec le moins de 0 possibles
				int ligne_choisie = -1;
				int min_cartes_0_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(0, ligne) < min_cartes_0_ligne)) {
						ligne_choisie = ligne;
						min_cartes_0_ligne = this.plateau.cartes_de_meme_valeur_ligne(0, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(0), ligne_choisie, col);
					return;
				}
			} else if (this.plateau.cartes_colonne(col) < 4 && this.plateau.cartes_de_meme_valeur_colonne(1, col) == 2 && this.joueur.cartes_de_meme_valeur(1) >= 1) {
				//On essaye de trouver la ligne avec le moins de 1 possibles
				int ligne_choisie = -1;
				int min_cartes_1_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(1, ligne) < min_cartes_1_ligne)) {
						ligne_choisie = ligne;
						min_cartes_1_ligne = this.plateau.cartes_de_meme_valeur_ligne(1, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne_choisie, col);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 sur une nouvelle colonne
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.joueur.cartes_de_meme_valeur(2) >= 1 && this.plateau.cartes_colonne(col) == 0) {
				//On essaye de trouver la ligne avec le moins de 2 possibles
				int ligne_choisie = -1;
				int min_cartes_2_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(2, ligne) < min_cartes_2_ligne)) {
						ligne_choisie = ligne;
						min_cartes_2_ligne = this.plateau.cartes_de_meme_valeur_ligne(2, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible (c'est-à-dire que la colonne a une place jouable)
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(2), ligne_choisie, col);
					return;
				}
			} else if (this.joueur.cartes_de_meme_valeur(3) >= 1 && this.plateau.cartes_colonne(col) == 0) {
				//On essaye de trouver la ligne avec le moins de 3 possibles
				int ligne_choisie = -1;
				int min_cartes_3_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(3, ligne) < min_cartes_3_ligne)) {
						ligne_choisie = ligne;
						min_cartes_3_ligne = this.plateau.cartes_de_meme_valeur_ligne(3, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(3), ligne_choisie, col);
					return;
				}
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 sur une colonne n'ayant qu'une seule carte
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.joueur.cartes_de_meme_valeur(2) >= 1 && this.plateau.cartes_colonne(col) == 1) {
				//On essaye de trouver la ligne avec le moins de 2 possibles
				int ligne_choisie = -1;
				int min_cartes_2_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(2, ligne) < min_cartes_2_ligne)) {
						ligne_choisie = ligne;
						min_cartes_2_ligne = this.plateau.cartes_de_meme_valeur_ligne(2, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(2), ligne_choisie, col);
					return;
				}
			} else if (this.joueur.cartes_de_meme_valeur(3) >= 1 && this.plateau.cartes_colonne(col) == 1) {
				//On essaye de trouver la ligne avec le moins de 3 possibles
				int ligne_choisie = -1;
				int min_cartes_3_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(3, ligne) < min_cartes_3_ligne)) {
						ligne_choisie = ligne;
						min_cartes_3_ligne = this.plateau.cartes_de_meme_valeur_ligne(3, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(3), ligne_choisie, col);
					return;
				}
			}
		}
		//Si ça ne marche pas, on essaye de placer une carte de valeur 1 là où il y en a déjà une
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (this.joueur.cartes_de_meme_valeur(1) >= 1 && this.plateau.cartes_colonne(col) < 4 && this.plateau.cartes_de_meme_valeur_colonne(1, col) == 1 && this.plateau.cartes_de_meme_valeur_colonne(2, col) <= 1 && this.plateau.cartes_de_meme_valeur_colonne(3, col) <= 1) {
				//On essaye de trouver la ligne avec le moins de 1 possibles
				int ligne_choisie = -1;
				int min_cartes_1_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, col) && (this.plateau.cartes_de_meme_valeur_ligne(1, ligne) < min_cartes_1_ligne)) {
						ligne_choisie = ligne;
						min_cartes_1_ligne = this.plateau.cartes_de_meme_valeur_ligne(1, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(1), ligne_choisie, col);
					return;
				}
			}
		}	
		// Si ça ne marche pas, one essaye de trouver une paire de cartes de même valeur et de les placer dans la même colonne, la plus vide de préférence (on en place une et la stratégie la verra au prochain tour)
		for (int i = 3; i >= 1; i--) {
			if (this.joueur.cartes_de_meme_valeur(i) >= 2) {
				int colonne_plus_vide = -1;
				int taille_colonne_plus_vide = 4;
				for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
					boolean colonne_jouable = false;
					for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
						if (this.plateau.peutPlacerCarte(ligne, col)) {
							colonne_jouable = true;
						}
					}
					if (this.plateau.cartes_colonne(col) < taille_colonne_plus_vide && colonne_jouable) {
						colonne_plus_vide = col;
						taille_colonne_plus_vide = this.plateau.cartes_colonne(col);
					}
				}
				// On essaye de trouver la ligne avec le moins de cartes de valeur i possible
				int ligne_choisie = -1;
				int min_cartes_i_ligne = 5;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.peutPlacerCarte(ligne, colonne_plus_vide) && (this.plateau.cartes_de_meme_valeur_ligne(i, ligne) < min_cartes_i_ligne)) {
						ligne_choisie = ligne;
						min_cartes_i_ligne = this.plateau.cartes_de_meme_valeur_ligne(i, ligne);
					}
				}
				// On ne place la carte que si on a bien trouvé une place possible
				if (ligne_choisie > -1) {
					this.plateau.placerCarte(this.joueur, this.joueur.carte_valeur(i), ligne_choisie, colonne_plus_vide);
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

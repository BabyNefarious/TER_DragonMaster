package ter_DragonMaster;

public class ValeurMinV2Joueur1 extends Strategie {
	
	private Joueur joueur;
	private PlateauDeJeu plateau;
	
	int SAUVEE = 15; //Score à partir duquel on considère une colonne comme sauvée

	@Override
	public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
		this.plateau = plateau;
		this.joueur = joueur;
	}
	
	@Override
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
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne ++) {
			if (plateau.calculer_points_ligne(ligne) < SAUVEE && plateau.cartes_ligne(ligne) == 3) {
				jouerDefensif();
				return;
			}
		}
		for (int col = 0; col < PlateauDeJeu.getTaille(); col ++) {
			if (plateau.calculer_points_colonne(col) < SAUVEE && plateau.cartes_colonne(col) == 3) {
				if (jouerOffensif()) {
					return;
				}
			}
		}
		jouerDefensif();
	}
	
	//Augmenter les points de ses lignes
	private void jouerDefensif() {
		// On essaye de placer une carte de valeur 0 ou 1 sur une ligne n'ayant qu'une seule carte de même valeur si on en a déjà 2
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.plateau.cartes_ligne(ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(0, ligne) == 1 && this.joueur.cartes_de_meme_valeur(0) >= 2) {
				choisir_meilleure_colonne(ligne, 0);
				return;
			} else if (this.plateau.cartes_ligne(ligne) == 1 && this.plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && this.joueur.cartes_de_meme_valeur(1) >= 2) {
				choisir_meilleure_colonne(ligne, 1);
				return;
			}
		}
		// On essaye de placer une carte de valeur 2 ou 3 sur une ligne en ayant déjà une ou on essaye de placer une carte de valeur 0 ou 1 sur une ligne en ayant déjà deux
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(2, ligne) == 1 && plateau.calculer_points_ligne(ligne) < SAUVEE && this.joueur.cartes_de_meme_valeur(2) >= 1) {
				choisir_meilleure_colonne(ligne, 2);
				return;
			} else if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(3, ligne) == 1 && plateau.calculer_points_ligne(ligne) < SAUVEE && this.joueur.cartes_de_meme_valeur(3) >= 1) {
				choisir_meilleure_colonne(ligne, 3);
				return;
			} else if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(0, ligne) == 2 && this.joueur.cartes_de_meme_valeur(0) >= 1) {
				choisir_meilleure_colonne(ligne, 0);
				return;
			} else if (this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(1, ligne) == 2 && this.joueur.cartes_de_meme_valeur(1) >= 1) {
				choisir_meilleure_colonne(ligne, 1);
				return;
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 sur une nouvelle ligne
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(2) >= 1 && this.plateau.cartes_ligne(ligne) == 0 && plateau.peutJouerLigne(ligne)) {
				choisir_meilleure_colonne(ligne, 2);
				return;
			} else if (this.joueur.cartes_de_meme_valeur(3) >= 1 && this.plateau.cartes_ligne(ligne) == 0 && plateau.peutJouerLigne(ligne)) {
				choisir_meilleure_colonne(ligne, 3);
				return;
			}
		}
		//Si ça ne marche pas, on essaye de placer une carte de valeur 1 là où il y en a déjà une
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(1) >= 1 && this.plateau.cartes_ligne(ligne) < 4 && this.plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
				choisir_meilleure_colonne(ligne, 1);
				return;
			}
		}
		// Si ça ne marche pas, on essaye de placer une carte de valeur 2 ou 3 sur une ligne n'ayant qu'une seule carte
		for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
			if (this.joueur.cartes_de_meme_valeur(2) >= 1 && this.plateau.cartes_ligne(ligne) == 1) {
				choisir_meilleure_colonne(ligne, 2);
				return;
			} else if (this.joueur.cartes_de_meme_valeur(3) >= 1 && this.plateau.cartes_ligne(ligne) == 1) {
				choisir_meilleure_colonne(ligne, 3);
				return;
			}
		}
		// Si ça ne marche pas, one essaye de trouver une paire de cartes de même valeur et de les placer dans la même ligne, la plus vide de préférence (on en place une et la stratégie la verra au prochain tour)
		for (int i = 3; i >= 1; i--) {
			if (this.joueur.cartes_de_meme_valeur(i) >= 2) {
				int ligne_plus_vide = -1;
				int taille_ligne_plus_vide = 4;
				for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
					if (this.plateau.cartes_ligne(ligne) < taille_ligne_plus_vide && plateau.peutJouerLigne(ligne) && plateau.calculer_points_ligne(ligne) < SAUVEE) {
						ligne_plus_vide = ligne;
						taille_ligne_plus_vide = this.plateau.cartes_ligne(ligne);
					}
				}
				if (ligne_plus_vide > -1) {
					choisir_meilleure_colonne(ligne_plus_vide, i);
					return;
				}
			}
		}
		//Si ça ne marche pas, on essaye de placer une carte n'importe où
		Strategie aleatoire = new Aleatoire();
		aleatoire.initialiseStrategie(plateau, joueur);
		aleatoire.jouerCarte();
		return;
	}
	
	//Sabotage
	private boolean jouerOffensif() {
		// On cherche si il y a une colonne que l'on peut saboter avec un 0
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (plateau.cartes_colonne(col) == 3 && joueur.cartes_de_meme_valeur(0) >= 1 && plateau.cartes_de_meme_valeur_colonne(0, col) <= 1 && plateau.calculer_points_colonne(col) < SAUVEE) {
				choisir_meilleure_ligne(col, 0);
				return true;
			}
		}
		//On cherche si il y a une colonne que l'on peut saboter avec un 1
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (plateau.cartes_colonne(col) == 3 && joueur.cartes_de_meme_valeur(1) >= 1 && plateau.cartes_de_meme_valeur_colonne(1, col) == 0 && plateau.calculer_points_colonne(col) < SAUVEE) {
				choisir_meilleure_ligne(col, 1);
				return true;
			}
		}
		//On cherche si il y a une colonne que l'on peut saboter avec un 2
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (plateau.cartes_colonne(col) == 3 && joueur.cartes_de_meme_valeur(2) >= 1 && plateau.cartes_de_meme_valeur_colonne(2, col) == 0 && plateau.calculer_points_colonne(col) < SAUVEE) {
				choisir_meilleure_ligne(col, 2);
				return true;
			}
		}
		//On cherche si il y a une colonne que l'on peut saboter avec un 3
		for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
			if (plateau.cartes_colonne(col) == 3 && joueur.cartes_de_meme_valeur(3) >= 1 && plateau.cartes_de_meme_valeur_colonne(3, col) == 0 && plateau.calculer_points_colonne(col) < SAUVEE) {
				choisir_meilleure_ligne(col, 3);
				return true;
			}
		}
		return false;
	}
	
	private void choisir_meilleure_colonne(int ligne, int valeur) {
		switch(valeur) {
		
		case 0:
			//On cherche d'abord une colonne qui n'a qu'une seule place de libre et qui ne donne pas de triple
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(0, col) <= 1 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a deux places de libre et qui n'a pas de 0
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(0, col) == 0 && plateau.cartes_colonne(col) == 2 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a trois places de libre et qui n'a pas de 0
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(0, col) == 0 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a deux places de libre et qui n'a qu'un seul 0 et uniquement si l'adversaire n'a aucune chance d'avoir un zéro
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(0, col) == 1 && plateau.cartes_colonne(col) == 2 && joueur.cartes_de_meme_valeur(0) + plateau.cartes_de_meme_valeur_plateau(0) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a trois places de libre et qui n'a qu'un seul 0 et uniquement si l'adversaire n'a aucune chance d'avoir un zéro
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(0, col) == 1 && plateau.cartes_colonne(col) == 1 && joueur.cartes_de_meme_valeur(0) + plateau.cartes_de_meme_valeur_plateau(0) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on place sur une colonne déjà sauvée
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_colonne(col) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//Sinon on place sur la première colonne disponible
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			break;
		
		case 1:
			//On cherche d'abord une colonne qui n'a qu'une seule place de libre et qui n'a pas de 1
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(1, col) == 0 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a deux places de libre et qui n'a pas de 1, uniquement si l'adversaire n'a forcément pas de 1
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(1, col) == 0 && plateau.cartes_colonne(col) == 2 && plateau.cartes_de_meme_valeur_plateau(1) + joueur.cartes_de_meme_valeur(1) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a trois places de libre et qui n'a pas de 1, uniquement si l'adversaire n'a forcément pas de 1
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(1, col) == 0 && plateau.cartes_colonne(col) == 1 && plateau.cartes_de_meme_valeur_plateau(1) + joueur.cartes_de_meme_valeur(1) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui est déjà sauvée
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_colonne(col) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui n'a qu'une seule place de libre et n'a qu'un seul 1
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(1, col) == 1 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on place sur la première colonne disponible
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			break;
			
		case 2:
			//On cherche d'abord une colonne qui n'a qu'une seule place de libre et qui n'a pas de 2
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(2, col) == 0 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a deux places de libre et qui n'a pas de 2, uniquement si l'adversaire n'a forcément pas de 2
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(2, col) == 0 && plateau.cartes_colonne(col) == 2 && plateau.cartes_de_meme_valeur_plateau(2) + joueur.cartes_de_meme_valeur(2) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a trois places de libre et qui n'a pas de 2, uniquement si l'adversaire n'a forcément pas de 2
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(2, col) == 0 && plateau.cartes_colonne(col) == 1 && plateau.cartes_de_meme_valeur_plateau(2) + joueur.cartes_de_meme_valeur(2) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui est déjà sauvée
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_colonne(col) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on place sur la première colonne disponible
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			break;
			
		case 3:
			//On cherche d'abord une colonne qui n'a qu'une seule place de libre et qui n'a pas de 3
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(3, col) == 0 && plateau.cartes_colonne(col) == 3 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a deux places de libre et qui n'a pas de 3, uniquement si l'adversaire n'a forcément pas de 3
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(3, col) == 0 && plateau.cartes_colonne(col) == 2 && plateau.cartes_de_meme_valeur_plateau(3) + joueur.cartes_de_meme_valeur(3) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui a trois places de libre et qui n'a pas de 3, uniquement si l'adversaire n'a forcément pas de 3
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_colonne(3, col) == 0 && plateau.cartes_colonne(col) == 1 && plateau.cartes_de_meme_valeur_plateau(3) + joueur.cartes_de_meme_valeur(3) == 5 && plateau.calculer_points_colonne(col) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on cherche une colonne qui est déjà sauvée
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_colonne(col) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on place sur la première colonne disponible
			for (int col = 0; col < PlateauDeJeu.getTaille(); col++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			break;	
		}
	}
	
	private void choisir_meilleure_ligne(int col, int valeur) {
		switch(valeur) {
		
		case 0:
			//On cherche d'abord une ligne qui a deux zéros
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(0, ligne) == 2) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//sinon on cherche une ligne qui n'a qu'un seul zéro si il reste deux places de libre et que l'on a un zéro en réserve
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(0, ligne) == 1 && joueur.cartes_de_meme_valeur(0) >= 2) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//sinon on cherche une ligne qui est déjà sauvée
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_ligne(ligne) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			//sinon on prend la première ligne disponible
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(0), ligne, col);
					return;
				}
			}
			break;
		
		case 1:
			//On cherche d'abord une ligne qui a deux 1
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(1, ligne) == 2 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui a un seul 1 si il reste deux places de libre et on a un 1 en réserve
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && joueur.cartes_de_meme_valeur(1) >= 2 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui a un seul 1 et qui a une seule place de libre
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(1, ligne) == 1 && plateau.cartes_ligne(ligne) == 3 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui est déjà sauvée
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_ligne(ligne) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			//sinon on prend la première ligne disponible
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(1), ligne, col);
					return;
				}
			}
			break;
			
		case 2:
			//On cherche d'abord une ligne qui a un 2 et une place de libre
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(2, ligne) == 1 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui a  deux places de libre et pas de 2 si l'on a deux 2 en réserve
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(2, ligne) == 0 && joueur.cartes_de_meme_valeur(2) >= 2 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui est déjà sauvée
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_ligne(ligne) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			//sinon on prend la première ligne disponible
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(2), ligne, col);
					return;
				}
			}
			break;
		case 3:
			//On cherche d'abord une ligne qui a un 3 et une place de libre
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(3, ligne) == 1 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui a  deux places de libre et pas de 3 si l'on a deux 3 en réserve
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.cartes_de_meme_valeur_ligne(3, ligne) == 0 && joueur.cartes_de_meme_valeur(3) >= 2 && plateau.calculer_points_ligne(ligne) < SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//Sinon on cherche une ligne qui est déjà sauvée
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col) && plateau.calculer_points_ligne(ligne) >= SAUVEE) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			//sinon on prend la première ligne disponible
			for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
				if (plateau.peutPlacerCarte(ligne, col)) {
					plateau.placerCarte(joueur, joueur.carte_valeur(3), ligne, col);
					return;
				}
			}
			break;	
		}
	}
	
}

package ter_DragonMaster;

import java.util.ArrayList;

public class SabotageJoueur1 extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    Strategie STRATEGIE_DE_BASE = new ValeurMinV2Joueur1();
    int SEUIL_SABOTAGE = 20;
    int PRIORITE_MIN = 3;
    
    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        STRATEGIE_DE_BASE.initialiseStrategie(plateau, joueur);
    }

    private int calculerPriorite(int valeurColonne, int nbCartes) {
        int priorite = 0;
        if (valeurColonne == 0 && nbCartes == 1) priorite += 2;
        if (valeurColonne == 1 && nbCartes == 1) priorite += 1;
        if (valeurColonne <= 10 && nbCartes == 2) priorite += 2;
        if (valeurColonne < 10 && nbCartes == 2) priorite += 1;
        if (valeurColonne <= 20 && nbCartes == 3) priorite += 3;
        if (valeurColonne < 10 && nbCartes == 3) priorite += 4;
        return priorite;
    }

    @Override
    public void jouerCarte() {

        //On associe les niveaux de priorité à chaque colonne
    	int[] priorites = new int[PlateauDeJeu.getTaille()];
        for (int colonne = 0; colonne < PlateauDeJeu.getTaille(); colonne++) {
            int valeurColonne = plateau.calculer_points_colonne(colonne);
            int nbCartes = plateau.cartes_colonne(colonne);
            priorites[colonne] = calculerPriorite(valeurColonne, nbCartes);
        }
        
        //On trie les colonnes par ordre décroissant de priorité et on enlève celles qui ne sont pas jouables
        ArrayList<Integer> colonnesDecroissant = new ArrayList<Integer>();
        for (int i = 0; i < priorites.length; i++) {
        	int max_p = -1;
        	int colonne_max_p = -1;
        	for (int j = 0; j < priorites.length; j++) {
        		if (priorites[j] > max_p) {
        			max_p = priorites[j];
        			colonne_max_p = j;
        		}
        	}
        	if (plateau.peutJouerColonne(colonne_max_p) && priorites[colonne_max_p] > PRIORITE_MIN) {
        		colonnesDecroissant.add(colonne_max_p);
        	}
        	priorites[colonne_max_p] = -1;
        }

        //On parcours les colonnes dans l'ordre décroissant de priorité et on cherche comment la saboter
        for (int col : colonnesDecroissant) {
        	Carte pire_carte = null;
            int pire_ligne = -1;
            int pire_col = -1;
            int pire_score = 30000;
        	for (int ligne = 0; ligne < PlateauDeJeu.getTaille(); ligne++) {
        		if (plateau.peutPlacerCarte(ligne, col)) {
        			ArrayList<Carte> cartesDuJoueur = new ArrayList<Carte>(joueur.getJeu_du_joueur());
        			for (Carte c : cartesDuJoueur) {
                		plateau.placerCarte(joueur, c, ligne, col);
                		if (plateau.calculer_points_colonne(col) < pire_score) {
                			pire_score = plateau.calculer_points_colonne(col);
                			pire_ligne = ligne;
                			pire_col = col;
                			pire_carte = c;
                		}
                		plateau.enleverCarte(joueur, ligne, col);
                	}
        		}
        	}
        	//On vérifie si on peut faire beaucoup de dégâts à la ligne de l'adversaire
        	if (pire_score < SEUIL_SABOTAGE) {
        		plateau.placerCarte(joueur, pire_carte, pire_ligne, pire_col);
        		return;
        	}
        }

        // Si aucune action n'a été prise, jouer avec la stratégie de base
        STRATEGIE_DE_BASE.jouerCarte();
    }

	@Override
	public void jouerPremiereCarte() {
		STRATEGIE_DE_BASE.jouerPremiereCarte();
	}
}

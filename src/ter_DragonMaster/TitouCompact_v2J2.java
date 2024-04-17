package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;

public class TitouCompact_v2J2 extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
        // Ajoutez ici toute autre initialisation nécessaire
    }

    @Override
    public void jouerPremiereCarte() {
        for (Carte carte : joueur.getJeu_du_joueur()) {
            if ((carte.getValeur() == 2 || carte.getValeur() == 3) &&
                joueur.cartes_de_meme_valeur(carte.getValeur()) >= 2) {
                plateau.placerPremiereCarte(this.joueur, carte);
                return;
            }
        }
        plateau.placerPremiereCarte(this.joueur, joueur.getJeu_du_joueur().get(0));
    }

    @Override
    public void jouerCarte() {
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if (!plateau.caseOccupee(i, j) &&
                    plateau.caseAdjacenteOccupee(i, j) &&
                    !plateau.estLigneInterdite(j) &&
                    !plateau.estColonneInterdite(i)) {

                    for (Carte carte : joueur.getJeu_du_joueur()) {
                        if (plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), i) >= 1) {
                            if (plateau.cartes_de_meme_valeur_colonne(carte.getValeur(), j) <= 0) {
                                plateau.placerCarte(this.joueur, carte, i, j);
                                return;
                            }
                        }
                    }

                    if (joueur.cartes_de_meme_valeur(0) > 0) {
                        if (plateau.cartes_de_meme_valeur_ligne(0, i) == 1 && joueur.cartes_de_meme_valeur(0) >= 2) {
                            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                            return;
                        }
                        else if (plateau.cartes_de_meme_valeur_ligne(0, i) == 2 && !plateau.caseOccupee(i, j) && joueur.cartes_de_meme_valeur(0) >= 1) {
                            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                            return;
                        }
                    }

                    if (plateau.cartes_de_meme_valeur_ligne(2, i) >= 2 || plateau.cartes_de_meme_valeur_ligne(3, i) >= 2) {
                        for (int k = 0; k < plateau.getTaille(); k++) {
                            if (!plateau.estLigneInterdite(k) && k != i) {
                                plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), k, j);
                                return;
                            }
                        }
                    }

                    plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                    return;
                }
            }
        }
    }
}

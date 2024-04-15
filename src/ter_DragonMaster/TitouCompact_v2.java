package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;

public class TitouCompact_v2 extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
    }

    @Override
    public void jouerPremiereCarte() {
        // Cherche une carte de valeur 2 ou 3 en double (ou plus) dans le jeu
        for (Carte carte : joueur.getJeu_du_joueur()) {
            if ((carte.getValeur() == 2 || carte.getValeur() == 3) &&
                joueur.compteCartesDeMemeValeur(carte.getValeur()) >= 2) {
                plateau.placerPremiereCarte(this.joueur, carte);
                return;
            }
        }
        // Si aucune carte de valeur 2 ou 3 en double n'est trouvée, utilise la méthode actuelle
        super.jouerPremiereCarte();
    }

    @Override
    public void jouerCarte() {
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if (!plateau.caseOccupee(i, j) &&
                    plateau.caseAdjacenteOccupee(i, j) &&
                    !plateau.estColonneInterdite(j) &&
                    !plateau.estLigneInterdite(i)) {

                    // Cherche une carte avec la même valeur dans la colonne
                    for (Carte carte : joueur.getJeu_du_joueur()) {
                        if (plateau.cartes_de_meme_valeur_colonne(carte.getValeur(), j) >= 1) {
                            // Si possible, joue sur la même colonne mais sur une autre ligne
                            if (!plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), i) > 0) {
                                plateau.placerCarte(this.joueur, carte, i, j);
                                return;
                            }
                        }
                    }

                    // Traitement particulier des cartes de valeur zéro
                    if (joueur.compteCartesDeMemeValeur(0) > 0) {
                        // Si une seule carte de valeur zéro est dans la colonne et qu'il y a deux ou plus dans le jeu
                        if (plateau.cartes_de_meme_valeur_colonne(0, j) == 1 && joueur.compteCartesDeMemeValeur(0) >= 2) {
                            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                            return;
                        }
                        // Si deux cartes de valeur zéro sont dans une colonne avec une case libre et qu'il y a une ou plus en main
                        else if (plateau.cartes_de_meme_valeur_colonne(0, j) == 2 && plateau.caseLibre(i, j) && joueur.compteCartesDeMemeValeur(0) >= 1) {
                            plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                            return;
                        }
                    }

                    // Si déjà une paire de cartes de valeur 2 ou 3 dans une colonne, joue sur une autre colonne si possible
                    if (plateau.cartes_de_meme_valeur_colonne(2, j) >= 2 || plateau.cartes_de_meme_valeur_colonne(3, j) >= 2) {
                        for (int k = 0; k < plateau.getTaille(); k++) {
                            if (!plateau.estColonneInterdite(k) && k != j) {
                                plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, k);
                                return;
                            }
                        }
                    }

                    // Si aucune carte avec la même valeur n'est trouvée, joue n'importe quelle carte disponible
                    plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), i, j);
                    return;
                }
            }
        }
    }
}

package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;

public class TitouanDispersse extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
    }

    @Override
    public void jouerPremiereCarte() {
        plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0));
    }

    @Override
    public void jouerCarte() {
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if (!plateau.caseOccupee(i, j) &&
                    plateau.caseAdjacenteOccupee(i, j) &&
                    !plateau.estColonneInterdite(j) &&
                    !plateau.estLigneInterdite(i)) {

                    // Cherche une carte avec une valeur différente de celles déjà présentes sur la ligne
                    for (Carte carte : joueur.getJeu_du_joueur()) {
                        if (plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), j) == 0) {
                            plateau.placerCarte(joueur, carte, i, j);
                            return;
                        }
                    }

                    // Si aucune carte avec une valeur différente n'est trouvée, joue une carte avec la même valeur
                    for (Carte carte : joueur.getJeu_du_joueur()) {
                        if (plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), j) >= 1) {
                            plateau.placerCarte(joueur, carte, i, j);
                            return;
                        }
                    }
                }
            }
        }
    }
}

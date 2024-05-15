package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;

public class TitouCompact extends Strategie {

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


     //Elle parcourt chaque case du plateau et si la case n’est pas occupée, qu’elle est adjacente à une case occupée, et qu’elle n’est pas dans une ligne ou une colonne interdite, elle tente de placer une carte. Elle cherche d’abord une carte avec la même valeur dans la colonne. Si une telle carte est trouvée, elle est placée. Si aucune carte avec la même valeur n’est trouvée, elle place n’importe quelle carte disponible.//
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
                            plateau.placerCarte(this.joueur, carte, i, j);
                            return;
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

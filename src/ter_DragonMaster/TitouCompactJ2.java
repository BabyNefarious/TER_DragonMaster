package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;

public class TitouCompactJ2 extends Strategie {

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
                    !plateau.estLigneInterdite(i) &&
                    !plateau.estColonneInterdite(j)) {

                    // Cherche une carte avec la même valeur dans la ligne
                    for (Carte carte : joueur.getJeu_du_joueur()) {
                        if (plateau.cartes_de_meme_valeur_ligne(carte.getValeur(), i) >= 1) {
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

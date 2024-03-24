package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class TitouanDecroissant extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
    }

    @Override
    public void jouerPremiereCarte() {
        // Trie le jeu_du_joueur en ordre décroissant de valeur
        this.joueur.getJeu_du_joueur().sort(Comparator.comparingInt(Carte::getValeur).reversed());
        plateau.placerPremiereCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0));
    }

    @Override
    public void jouerCarte() {
    	Random rand = new Random();
        ArrayList<Carte> jeu_du_joueur = (ArrayList<Carte>) this.joueur.getJeu_du_joueur();
        int cases_libres = 0;
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if (plateau.peutPlacerCarte(i, j)) {
                    cases_libres += 1;
                }
            }
        }
        int case_a_choisir = rand.nextInt(cases_libres);
        for (int i = 0; i < plateau.getTaille(); i++) {
            for (int j = 0; j < plateau.getTaille(); j++) {
                if (plateau.peutPlacerCarte(i, j)) {
                    if (case_a_choisir == 0) {
                        // Place la carte avec la plus grande valeur disponible
                        plateau.placerCarte(this.joueur, this.joueur.getJeu_du_joueur().get(0), i, j);
                        return;
                    } else {
                        case_a_choisir -= 1;
                    }
                }
            }
        }
    }
}

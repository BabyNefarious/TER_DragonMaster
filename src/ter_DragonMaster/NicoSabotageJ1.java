public class NicoSabotageJ1 extends Strategie {

    private PlateauDeJeu plateau;
    private Joueur joueur;

    @Override
    public void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur) {
        this.plateau = plateau;
        this.joueur = joueur;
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
        int maxPrioriteOffensive = 0;
        int maxPrioriteDefensive = 0;
        int colonneCibleOffensive = -1;
        int colonneCibleDefensive = -1;

        // Recherche de la colonne cible offensive
        for (int j = 0; j < plateau.getTaille(); j++) {
            int valeurColonne = plateau.calculer_points_colonne(j);
            int nbCartes = plateau.cartes_colonne(j);
            int priorite = calculerPriorite(valeurColonne, nbCartes);

            if (priorite > maxPrioriteOffensive) {
                maxPrioriteOffensive = priorite;
                colonneCibleOffensive = j;
            }
        }

        // Recherche de la colonne cible défensive
        for (int j = 0; j < plateau.getTaille(); j++) {
            int valeurColonne = plateau.calculer_points_colonne(j);
            int nbCartes = plateau.cartes_colonne(j);
            int priorite = calculerPriorite(valeurColonne, nbCartes);

            if (priorite > maxPrioriteDefensive) {
                maxPrioriteDefensive = priorite;
                colonneCibleDefensive = j;
            }
        }

        // Détermination de l'action à prendre
        int maxPriorite = Math.max(maxPrioriteOffensive, maxPrioriteDefensive);
        int colonneCible = (maxPriorite == maxPrioriteDefensive) ? colonneCibleDefensive : colonneCibleOffensive;

        // Attaque ou défense de la colonne la plus prioritaire
        if (maxPriorite >= 3) {
            for (Carte carte : joueur.getJeu_du_joueur()) {
                int pireScore = plateau.pireScore(carte, colonneCible);
                if (pireScore < 20) {
                    plateau.placerCarte(this.joueur, carte, colonneCible);
                    return;
                }
            }
        }

        // Si aucune action n'a été prise, jouer la première carte disponible
        plateau.placerCarte(this.joueur, joueur.getJeu_du_joueur().get(0), colonneCible);
    }
}

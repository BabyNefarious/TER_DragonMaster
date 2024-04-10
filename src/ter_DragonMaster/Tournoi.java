package ter_DragonMaster;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Tournoi {
	
	public Tournoi(Strategie s1, Strategie s2, int iterations, boolean distribution_aleatoire, int nb_cartes_par_valeur, boolean afficherResultats) {
		try {
			BufferedWriter bf = new BufferedWriter(new FileWriter("data\\resultats.csv"));
			bf.append("Partie,Vainqueur,Ligne la plus faible,Colonne la plus faible,Main du joueur gagnant, Main du joueur perdant\n");
			for (int i = 0; i < iterations; i++) {
				PartieIAVSIA partie = new PartieIAVSIA(s1, s2, distribution_aleatoire, nb_cartes_par_valeur);
				partie.jouerPartie(afficherResultats);
				bf.append(Integer.toString(i));
				bf.append(",");
				bf.append(partie.nomDuVainqueur());
				bf.append(",");
				bf.append(Integer.toString(partie.valeurPlusFaibleLigne()));
				bf.append(",");
				bf.append(Integer.toString(partie.valeurPlusFaibleColonne()));
				bf.append(",");
				bf.append(partie.getMainVainqueur());
				bf.append(",");
				bf.append(partie.getMainPerdant());
				bf.append("\n");
			}
			bf.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	

	
}

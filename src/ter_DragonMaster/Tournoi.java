package ter_DragonMaster;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Tournoi {
	
	public Tournoi(Strategie s1, Strategie s2, int iterations, boolean distribution_aleatoire, int nb_cartes_par_valeur) {
		try {
			BufferedWriter bf = new BufferedWriter(new FileWriter("data\\resultats.csv"));
			bf.append("Partie,Vainqueur\n");
			for (int i = 0; i < iterations; i++) {
				PartieIAVSIA partie = new PartieIAVSIA(s1, s2, distribution_aleatoire, nb_cartes_par_valeur);
				partie.jouerPartie();
				bf.append(Integer.toString(i));
				bf.append(",");
				bf.append(partie.nomDuVainqueur());
				bf.append("\n");
			}
			bf.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}

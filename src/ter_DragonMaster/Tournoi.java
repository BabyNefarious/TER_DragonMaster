package ter_DragonMaster;

public class Tournoi {
	
	public Tournoi(Strategie s1, Strategie s2, int iterations, boolean distribution_aleatoire) {
		String[] vainqueurs = new String[iterations];
		for (int i = 0; i < iterations; i++) {
			PartieIAVSIA partie = new PartieIAVSIA(s1, s2, distribution_aleatoire);
			partie.jouerPartie();
			vainqueurs[i] = partie.nomDuVainqueur();
		}
		// TODO
		// Ecrire les noms des vainqueurs dans un fichier excel
	}

}

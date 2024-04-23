package ter_DragonMaster;

public class ProgrammeTournoi {

	static public void main (String[] args) {
		
		Strategie s1 = new TroisiemeStrategie10Joueur0();
		Strategie s2 = new TroisiemeStrategie20Joueur1();
		int iterations = 1000;
		boolean distribution_aleatoire = true;
		int nb_cartes_par_valeur = 5;
		boolean afficherResultats = false;
		new Tournoi(s1, s2, iterations, distribution_aleatoire, nb_cartes_par_valeur, afficherResultats);
		System.out.println("Le programme a terminé.");
		
	}
	
}

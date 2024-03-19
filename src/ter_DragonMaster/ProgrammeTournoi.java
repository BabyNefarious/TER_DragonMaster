package ter_DragonMaster;

public class ProgrammeTournoi {

	static public void main (String[] args) {
		
		Strategie s1 = new PremiereStrategie();
		Strategie s2 = new PremiereStrategie();
		int iterations = 100;
		boolean distribution_aleatoire = true;
		int nb_cartes_par_valeur = 4;
		new Tournoi(s1, s2, iterations, distribution_aleatoire, nb_cartes_par_valeur);
		
	}
	
}

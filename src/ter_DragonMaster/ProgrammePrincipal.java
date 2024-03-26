package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Scanner;

public class ProgrammePrincipal {

	public static void main(String[] args) {
		

        Scanner choix = new Scanner(System.in); // Récupère le texte entré
        boolean choix_correct = false; // Utilisé pour vérifier que le texte entré est correct

        // Vérifie si l'on veut jouer ou laisser l'IA jouer
        boolean joueur_IA = false; // Utilisé pour vérifier si l'IA ou un humain joue
        choix_correct = false;
        while (!choix_correct) {
        	System.out.print("Entrez 1 pour jouer manuellement, 2 pour laisser l'IA jouer: ");
        	switch(choix.nextLine()) {
        
        	case "1":
        		choix_correct = true;
        		joueur_IA = false;
        		break;
        	
        	case "2":
        		choix_correct = true;
        		joueur_IA = true;
        		break;
        
        	default:
	        	System.out.println("Entrez une valeur valide");
	        	break;
        	}
        
        }
        System.out.println();
        

        // Cr�ation de quelques cartes
        // Attention la distribution ne supporte que 2 joueurs et 16 cartes pour l'instant
        // On choisit d'abord si la distribution est aléatoire ou prédeterminée par le fichier dist.txt
        boolean distribution_aleatoire = false;
        choix_correct = false;
        while (!choix_correct) {
        	System.out.print("Entrez 1 pour distribuer les cartes aléatoirement, 2 pour utiliser le fichier dist.txt: ");
        	switch(choix.nextLine()) {
        
        	case "1":
        		choix_correct = true;
        		distribution_aleatoire = true;
        		break;
        	
        	case "2":
        		choix_correct = true;
        		distribution_aleatoire = false;
        		break;
        
        	default:
	        	System.out.println("Entrez une valeur valide");
	        	break;
        	}
        
        }
        System.out.println();
        
        if (joueur_IA) {
        	PremiereStrategie super_bonne_strat_0 = new PremiereStrategie();
        	PremiereStrategie super_bonne_strat_1 = new PremiereStrategie();
        	PartieIAVSIA partieIA = new PartieIAVSIA(super_bonne_strat_0, super_bonne_strat_1, distribution_aleatoire, 4);
        	partieIA.jouerPartie(true);
        } else {
        	PremiereStrategie super_bonne_strat_1 = new PremiereStrategie();
        	PartieHumainVSIA partieHumain = new PartieHumainVSIA(super_bonne_strat_1, distribution_aleatoire);
        	partieHumain.jouerPartie();
        }
        
      //Fermer le scanner
        choix.close();
    }

}

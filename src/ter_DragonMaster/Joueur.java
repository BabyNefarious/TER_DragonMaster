package ter_DragonMaster;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Cette classe permet de créer un joueur et de mettre à jour ou consulter les informations le concernant
public class Joueur {
	// Attributs
	private String nom;
	private int score;
	private List<Carte> jeu_du_joueur;

	// Constructeur
	public Joueur(String nom)
	{
		this.nom = nom;
		this.jeu_du_joueur = new ArrayList<Carte>(8);
	}
	
	// Getters et setters
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public List<Carte> getJeu_du_joueur() {
		return jeu_du_joueur;
	}

	public void setJeu_du_joueur(List<Carte> jeu_du_joueur) {
		this.jeu_du_joueur = jeu_du_joueur;
	}

	public Carte selectionnerCarteAleatoire() {
        if (jeu_du_joueur.isEmpty()) {
            return null; // Retourner null si la main est vide
        }

        Random rand = new Random();
        int indice = rand.nextInt(jeu_du_joueur.size()); // Générer un indice aléatoire
        jeu_du_joueur.get(indice).setA_ete_jouee(true);
        if(jeu_du_joueur.get(indice).getA_ete_jouee() == false)
        {
        	 return jeu_du_joueur.get(indice); // Retourner la carte correspondant à l'indice aléatoire
        }
        return null;
       
    }
	
}

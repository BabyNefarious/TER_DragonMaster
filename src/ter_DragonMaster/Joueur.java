package ter_DragonMaster;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
import java.util.Random;

// Cette classe permet de cr�er un joueur et de mettre � jour ou consulter les informations le concernant
public class Joueur {
	// Attributs
	private String nom;
	private int score;
	private ArrayList<Carte> jeu_du_joueur;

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

	public void setJeu_du_joueur(ArrayList<Carte> jeu_du_joueur) {
		this.jeu_du_joueur = jeu_du_joueur;
	}
	
	public void retirerCarte(int i) {
		this.jeu_du_joueur.remove(i);
	}
	
	public Carte humainJoueUneCarte()
	{
		Scanner scanner = new Scanner(System.in);
		int ligne = scanner.nextInt();
        int colonne = scanner.nextInt();
		return null;
	}
	
	// Fonction pour afficher les cartes pr�sentes dans la main du joueur
    public void afficherJeuDuJoueur() {
        System.out.println("Cartes du joueur " + nom + ":");
        for (Carte carte : jeu_du_joueur) 
        {
        	System.out.print(carte);
        }
        System.out.println();
    }
	
    public void supprimerCarteDuJeuDuJoueur(String nom_carte) {
        for (int i = 0; i < jeu_du_joueur.size(); i++) {
            if (jeu_du_joueur.get(i).getNom().equals(nom_carte)) {
                jeu_du_joueur.remove(i);
                return; // Sortir de la boucle une fois que la carte est supprim�e
            }
        }
        System.out.println("la carte " + nom_carte + " n'a pas �t� retrouv� dans le jeu du joueur");
    }
    
}

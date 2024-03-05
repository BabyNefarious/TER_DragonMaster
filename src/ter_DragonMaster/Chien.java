package ter_DragonMaster;

import java.util.ArrayList;

// Cette classe sert à stocker toutes les cartes qui n'auront pas été distribuées à l'un des deux joueurs
public class Chien {
	// Attributs
	private ArrayList<Carte> cartes_hors_jeu;

	// Constructeur
	public Chien(ArrayList<Carte> cartes_hors_jeu) {
		this.cartes_hors_jeu = cartes_hors_jeu;
	}
	
	// Getters et setters
	public ArrayList<Carte> getCartes_hors_jeu() {
		return cartes_hors_jeu;
	}

	public void setCartes_hors_jeu(ArrayList<Carte> cartes_hors_jeu) {
		this.cartes_hors_jeu = cartes_hors_jeu;
	}
}

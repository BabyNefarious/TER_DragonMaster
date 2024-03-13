package ter_DragonMaster;

import java.util.ArrayList;

//Cette classe sert � impl�menter les strat�gies qui seront utilis�es par les joueurs
public abstract class Strategie {
	
	public abstract void initialiseStrategie(PlateauDeJeu plateau, ArrayList<Carte> jeu_du_joueur);
	public abstract boolean jouerCarteSurPremierePositionValide(Carte carte);
	
}

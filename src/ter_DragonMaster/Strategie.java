package ter_DragonMaster;

import java.util.ArrayList;

//Cette classe sert � impl�menter les strat�gies qui seront utilis�es par les joueurs
public abstract class Strategie {
	
    private PlateauDeJeu plateau;
    private Joueur joueur;
	
	public abstract void initialiseStrategie(PlateauDeJeu plateau, Joueur joueur);
	public abstract void jouerCarte();
	public abstract void jouerPremiereCarte();
	
}

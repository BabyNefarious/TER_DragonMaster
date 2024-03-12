package ter_DragonMaster;

import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;

// Cette classe cr�er, m�lange et distribue les cartes aux deux joueurs
public class Distribution implements InterfaceDistribution
{
	// Attributs
	private ArrayList<Joueur> liste_joueurs;
	private ArrayList<Carte> liste_cartes = new ArrayList<Carte>();
	private int nombre_de_cartes = 16;
	
	// Constructeur
	public Distribution(ArrayList<Joueur> liste_joueurs, int nombre_de_cartes, boolean aleatoire)
	{
		this.liste_joueurs = liste_joueurs;
		this.nombre_de_cartes = nombre_de_cartes;
		
		//(comme j'utilise modulo, il y aura en g�n�ral un peu plus de 0 et de 1 que de 2 ou de 3)
		if (aleatoire) {
			creationDesCartes();
			melanger();
			distribuer();
		} else {
			distribuerDepuisFichier();
		}
		
		// Distribution des cartes
	}
	
	// M�thodes de l'interface InterfaceDistribution
	@Override
	public List<Carte> getCartes() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void creationDesCartes() {
		for(int i = 0; i < nombre_de_cartes; i++)
		{
			if(i % 4 == 0)
			{
				Carte nouvelle_carte = new Carte(0);
				nouvelle_carte.setNom("Carte_" + i);
				liste_cartes.add(nouvelle_carte);
			}
			if(i % 4 == 1)
			{
				Carte nouvelle_carte = new Carte(1);
				nouvelle_carte.setNom("Carte_" + i);
				liste_cartes.add(nouvelle_carte);
			}
			if(i % 4 == 2)
			{
				Carte nouvelle_carte = new Carte(2);
				nouvelle_carte.setNom("Carte_" + i);
				liste_cartes.add(nouvelle_carte);
			}
			if(i % 4 == 3)
			{
				Carte nouvelle_carte = new Carte(3);
				nouvelle_carte.setNom("Carte_" + i);
				liste_cartes.add(nouvelle_carte);
			}			
		}
	}
	
	@Override
	public void melanger() {
		Collections.shuffle(liste_cartes);
	}
	
	@Override
	public void distribuer() {
		for(int i = 0; i < nombre_de_cartes; i++)
		{
			// On distribue une carte sur 2 � chaque joueur
			// Le jeu doit avoir �t� m�lang� sinon il n'y a pas de "random"
			if(i%2 == 0)
			{
				liste_joueurs.get(0).getJeu_du_joueur().add(liste_cartes.get(i));
			}
			else
			{
				liste_joueurs.get(1).getJeu_du_joueur().add(liste_cartes.get(i));
			}
		}
		
	}
	
	public void distribuerDepuisFichier() {
		int i = 0;
		try {
		      File fichierDist = new File("./data/dist.txt");
		      Scanner scanDist = new Scanner(fichierDist);
		      scanDist.nextLine();
		      while (scanDist.hasNextLine()) {
		    	  String[] ligne = scanDist.nextLine().split(":"); // On récupère le numéro de joueur et la valeur de la carte
		    	  Carte nouvelle_carte = new Carte(Integer.parseInt(ligne[1]));
		    	  nouvelle_carte.setNom("Carte_" + i);
		    	  liste_cartes.add(nouvelle_carte);
		    	  liste_joueurs.get(Integer.parseInt(ligne[0])).getJeu_du_joueur().add(liste_cartes.get(i));
		    	  i += 1;
		      }
		      scanDist.close();
		} catch (FileNotFoundException e) {
		      e.printStackTrace();
		}
	}

}

package ter_DragonMaster;

// Cette classe permet de créer une carte et de mettre à jour ou consulter les informations la concernant
public class Carte implements InterfaceCarte
{
	// Attributs
	private String nom;
	private int valeur;
	//private boolean a_ete_jouee;
	
	// Constructeur
	public Carte(int entier) {
        this.valeur = entier;
    }
	
	// Getters et setters
	public String getNom()
	{
		return this.nom;
	}
	
	public void setNom(String nom)
	{
		this.nom = nom;
	}
	
	public int getValeur() {
		return valeur;
	}

	public void setValeur(int valeur) {
		this.valeur = valeur;
	}
	
	public String toString()
	{
		return ("valeur: " +  valeur);
	}
	
}

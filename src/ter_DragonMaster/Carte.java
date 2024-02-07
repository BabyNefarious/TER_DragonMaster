package ter_DragonMaster;

// Cette classe permet de créer une carte et de mettre à jour ou consulter les informations la concernant
public class Carte implements InterfaceCarte
{
	// Attributs
	private String nom;
	private int valeur;
	private boolean a_ete_jouee;
	
	// Constructeur
	public Carte(int entier) {
        this.valeur = entier;
        this.a_ete_jouee = false;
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
	
	public boolean getA_ete_jouee()
	{
		return a_ete_jouee;
	}
	
	public void setA_ete_jouee(boolean a_ete_jouee)
	{
		this.a_ete_jouee = a_ete_jouee;
	}
	
	public String toString()
	{
		return ("valeur: " +  valeur + "\n");
	}
	
}

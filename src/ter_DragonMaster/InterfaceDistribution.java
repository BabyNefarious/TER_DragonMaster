package ter_DragonMaster;

import java.util.List;

// Cette interface pour la distribution liste ce qui doit être implémenté par la classe Distribution
// ou toute autre classe qui appelerait cette interface
public interface InterfaceDistribution 
{
	public List<Carte> getCartes();
	public void creationDesCartes();
	public void melanger();
	public void distribuer(); // random;
	
}

package metier;

import java.util.ArrayList;
import java.util.List;

public class Client
{	
	private final static List<Client> TOUS_LES_CLIENTS = new ArrayList<>();
	private static int indexNumClient;
	private final List<Facture> factures = new ArrayList<>();
	private int numclient; 
	private String nom;
	private int numFactureOfClient;


	/** 
	 * Crée un client.
	 * @param nom le nom du client. 
	 */
	
	public Client(String nom)
	{
		this.numclient = ++indexNumClient;
		this.nom = nom;
		TOUS_LES_CLIENTS.add(this);     		
	}

	/**
	 * Retourne le nom du client.
	 * @return le nom du client.
	 */
	
	public String getNom()
	{
		return nom;
	}
	
	/**
	 * Modifie le nom du client.
	 * @param nom le nom du client.
	 */
	
	public void setNom(String nom)
	{
		this.nom = nom;
		
		
	}
	
	/**
	 * Créé une facture.
	 * @param montant Le montant de la facture.
	 * @return la facture créée.
	 */
	
	public Facture createFacture(int montant)
	{
		if (montant <= 0)
			{
				throw new IllegalArgumentException("Le montant d'une facture ne peut pas être négatif.");
			}
		Facture f = new Facture(this, ++numFactureOfClient, montant);
		factures.add(f);
		return f;
	}

	/**
	 * Créé une facture en précisant si elle est reglée.
	 * @param montant Le montant de la facture.
	 * @param reglée Vrai si la facture est reglée.
	 * @return la facture créée.
	 */
	
	public Facture createFacture(int montant, boolean reglee)
	{
		
		Facture f = createFacture(montant);
		f.setReglee(reglee) ;
		return f ;
	}	
	
	
	/**
	 * Retourne une copie de la liste des factures du client. 
	 * @return une copie de la liste des factures du client.
	 */

	public List<Facture> getFactures()
	{	
		return new ArrayList<>(factures); 
	}
	
	/**
	 * Retourne la somme des montants des factures.
	 * @return la somme des montants des factures.
	 */
	
	public int sommeMontants()
	{
		int total = 0;
		for (Facture f : factures)
		{
			total += f.getMontant();
		}
		return total;
	}
	
	/**
	 * Retourne la liste des factures reglées. 
	 * @return la liste des factures reglées.
	 */

	public List<Facture> facturesReglees()
	{
		List<Facture> tempFactures = new ArrayList<>();
		for(Facture f : factures)
		{
			if (f.estReglee())
			{
				tempFactures.add(f);
			}
		}
		return tempFactures;
	}
	

	/**
	 * Retourne tous les clients créés.
	 * @return une copie de la liste de tous les clients.
	 */
	public static List<Client> tous()
	{
		return new ArrayList<>(TOUS_LES_CLIENTS);
	}
	
	/**
	 * Supprime le client.
	 */
	
	public void delete()
	{
		factures.clear();
		TOUS_LES_CLIENTS.remove(this);
	}

	/**
	 * Supprime la facture du client.
	 */

	public void supprimerFacture(Facture f)
	{
		factures.remove(f);
	}

	/**
	 * copie la facture du client.
	 */

	Facture copier(Facture exemple)
	{
		Facture f = new Facture(this, ++numFactureOfClient, exemple.getMontant(),
			exemple.getDate(), exemple.estReglee());
		factures.add(f);
		return f;
	}
}

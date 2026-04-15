package Tp4;

public class Compte {
      
	 protected String numero;
	 protected String titulaire; 
	 protected double solde;
	 
	 public Compte (String numero, String titulaire , double solde) {
			
	        this.numero = numero;
	        this.titulaire = titulaire;
	        this.solde = solde;
			
		}
	 
	 
	 
	 	public String getNumero() { return numero; }
	    public String getTitulaire() { return titulaire; }
	    public double getSolde() { return solde; }
	    public void setNumero(String numero) { this.numero = numero; }
	    public void setTitulaire(String titulaire) { this.titulaire = titulaire; }
	    public void setSolde(double solde) { this.solde = solde; }

	    
	    
	    
	    public void afficher() {
		 System.out.println("numero du Compte #" + numero +
	                " Titulaire: " + titulaire +
	                " Solde: " + solde 
	               );
		 }
	
	    public  void deposer(double montant) {
			  if (montant > 0) {
				  solde += montant ; 
				}
			  else {                            
		        System.out.println("Montant de dépôt invalide.");
		    }
		 }
	    
	    public  void retirer(double montant) {
			  if (montant > 0 && solde - montant >= 0) {
				  solde -= montant ; 
				}
			  else { 
				System.out.println("Retrait refusé.");
				}
		 }
	
	    
	    
	
	
}

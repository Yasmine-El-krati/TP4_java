package Tp4;

public class CompteEpargne extends Compte  {

	private double tauxInteret ;
	
	public CompteEpargne(String numero, String titulaire, double solde,double tauxInteret) {
		super(numero, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

	public void calculerInteret() {
	    double Interet = solde * tauxInteret /100 ;   
        solde += Interet ; 
        System.out.println("solde avec taux Interet : " + Interet );
    }
	
	
	@Override
	public  void retirer(double montant) {
		 if (solde >= montant ) {
	            solde -= montant ;
	            System.out.println("Retrait de montant  " + montant + " a bien effectué" );
	        } else {
	        	System.out.println("Retrait refusé de montant  " + montant );
	        }

	 }

	
	
	
	
	
	
}

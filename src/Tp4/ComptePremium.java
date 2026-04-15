package Tp4;

public class ComptePremium extends Compte {
	
	
	 private double plafondRetrait ;
	 
	 public ComptePremium(String numero, String titulaire, double solde,double plafondRetrait) {
			super(numero, titulaire, solde);
	        this.plafondRetrait = plafondRetrait;
	    }
	 
	 @Override
		public  void retirer(double montant) {
		 if (montant > plafondRetrait) {
	            System.out.println("Retrait refusé : montant dépasse le plafond de " + plafondRetrait);
	        } else if (montant <= solde) {
	            solde -= montant;
	            System.out.println("Retrait de " + montant + " effectué.");
	        } else {
	            System.out.println("Solde insuffisant.");
	        }

		 }

	 
	 
	 
	 
	 
	 
}

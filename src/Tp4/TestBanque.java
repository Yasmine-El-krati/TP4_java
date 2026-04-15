package Tp4;


public class TestBanque {

	public static void main(String[] args) {
	
		 Compte[] comptes = new Compte[4];
		 
		 	comptes[0] = new CompteCourant("01", "YASMINE",   100000, 500);
	        comptes[1] = new CompteEpargne("02", "AYA",     20000, 3.5);
	        comptes[2] = new ComptePremium("03", "AMINE", 50000, 1000);
	        comptes[3] = new CompteCourant("04", "ILHAM",   30000,  2000);
		
	        System.out.println("Opérations sur tous les comptes : ");

	        for (Compte c : comptes) {
	            c.deposer(100);
	            c.retirer(200);
	            c.afficher();
	            System.out.println("    ");
	        }
	        
	        
	        System.out.println("Comptes Épargne uniquement : ");
	        for (Compte c : comptes) {
	            if (c instanceof CompteEpargne) {
	                c.afficher();
	            }
	        }
	    }

		
		
	}



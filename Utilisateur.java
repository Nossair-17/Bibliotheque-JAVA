package Bibliotheque;

public abstract class Utilisateur {
	
	    protected String nom;
	    protected String prenom;
	    protected String numeroId;
	    protected Livre[] livresEmpruntes;
	    protected int nombreEmprunts;
	    private static final int MAX_EMPRUNTS = 20; 

	    
	    public Utilisateur(String nom, String prenom, String numeroId) {
	        this.nom = nom;
	        this.prenom = prenom;
	        this.numeroId = numeroId;
	        this.livresEmpruntes = new Livre[MAX_EMPRUNTS];
	        this.nombreEmprunts = 0;
	    }

	    
	    public String getNom() { 
	    	return nom;
	    	}
	    
	    
	    public void setNom(String nom) { 
	    	this.nom = nom; 
	    	}

	    
	    public String getPrenom() { 
	    	return prenom; 
	    	}
	    
	    
	    public void setPrenom(String prenom) { 
	    	this.prenom = prenom; 
	    	}
	    

	    public String getNumeroId() { 
	    	return numeroId; 
	    	}
	    
	    
	    public void setNumeroId(String numeroId) { 
	    	this.numeroId = numeroId; 
	    	}

	    
	    public int getNombreEmprunts() { 
	    	return nombreEmprunts; 
	    	}

	    
	    public Livre[] getLivresEmpruntes() { 
	    	return livresEmpruntes; 
	    	}

	    
	    
	    public abstract boolean peutEmprunter();
	    
	    public abstract int getLimiteEmprunt();

	    
	    public boolean emprunterLivre(Livre livre) {
	        if (!peutEmprunter()) {
	            System.out.println("⚠️ " + prenom + " " + nom + " a atteint la limite d’emprunt !");
	            return false;
	        }
	        if (!livre.disponible == true) {
	            System.out.println("❌ Le livre '" + livre.getTitre() + "' n’est pas disponible.");
	            return false;
	        }
	        livresEmpruntes[nombreEmprunts] = livre;
	        nombreEmprunts++;
	        livre.setDisponible(false);
	        System.out.println("✅ " + prenom + " " + nom + " a emprunté '" + livre.getTitre() + "'");
	        return true;
	    }
	}



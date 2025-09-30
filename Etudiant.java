package Bibliotheque;

public class Etudiant extends Utilisateur {
	    private String niveauEtude;

	    public Etudiant(String nom, String prenom, String numeroId, String niveauEtude) {
	        super(nom, prenom, numeroId);
	        this.niveauEtude = niveauEtude;
	    }

	    public String getNiveauEtude() { return niveauEtude; }
	    public void setNiveauEtude(String niveauEtude) { this.niveauEtude = niveauEtude; }

	   
	    public boolean peutEmprunter() {
	    
	        return nombreEmprunts < 3;
	    }

	   
	    public int getLimiteEmprunt() {
	        return 3;
	    }

	   
	    public String toString() {
	        return " Etudiant : " + prenom + " " + nom + " (" + niveauEtude + "), ID: " + numeroId + ", Livres empruntés: " + nombreEmprunts + "/" + getLimiteEmprunt();
	    }
}

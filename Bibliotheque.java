package Bibliotheque;

public class Bibliotheque {
	private Catalogue catalogue;
    private Utilisateur[] utilisateurs;
    private int nombreUtilisateurs;
    private static final int MAX_UTILISATEURS = 50;
    
    
    
    public Bibliotheque() {
        this.catalogue = new Catalogue();
        this.utilisateurs = new Utilisateur[MAX_UTILISATEURS];
        this.nombreUtilisateurs = 0;
    }

    public Catalogue getCatalogue() {
        return catalogue;
    }

   
    public boolean inscrireUtilisateur(Utilisateur utilisateur) {
        if (nombreUtilisateurs < MAX_UTILISATEURS) {
            utilisateurs[nombreUtilisateurs] = utilisateur;
            nombreUtilisateurs++;
            System.out.println(" Utilisateur inscrit : " + utilisateur.getPrenom() + " " + utilisateur.getNom());
            return true;
        }
        System.out.println(" Impossible d'inscrire plus d'utilisateurs (limite atteinte).");
        return false;
    }

    
    public boolean effectuerEmprunt(String numeroId, String titreLivre) {
        Utilisateur utilisateur = null;
        for (int i = 0; i < nombreUtilisateurs; i++) {
            if (utilisateurs[i].getNumeroId().equals(numeroId)) {
                utilisateur = utilisateurs[i];
                break;
            }
        }
        if (utilisateur == null) {
            System.out.println("⚠️ Utilisateur non trouvé (ID: " + numeroId + ")");
            return false;
        }

       
        Livre livre = catalogue.rechercher(titreLivre);
        if (livre == null) {
            System.out.println("⚠️ Livre non trouvé : " + titreLivre);
            return false;
        }

       
        return utilisateur.emprunterLivre(livre);
    }

    
    public void afficherStatistiquesEmprunts() {
        int empruntsEtudiants = 0;
        int empruntsProfesseurs = 0;

        for (int i = 0; i < nombreUtilisateurs; i++) {
            Utilisateur user = utilisateurs[i];
            if (user instanceof Etudiant) {
                empruntsEtudiants += user.getNombreEmprunts();
            } else if (user instanceof Professeur) {
                empruntsProfesseurs += user.getNombreEmprunts();
            }
        }

        System.out.println("📊 Statistiques des emprunts :");
        System.out.println("Étudiants : " + empruntsEtudiants + " emprunts");
        System.out.println("Professeurs : " + empruntsProfesseurs + " emprunts");
    }

    
    public void afficherTousLesUtilisateurs() {
        System.out.println("📋 Liste des utilisateurs inscrits :");
        for (int i = 0; i < nombreUtilisateurs; i++) {
            System.out.println(utilisateurs[i].toString()); 
        }
    }
}

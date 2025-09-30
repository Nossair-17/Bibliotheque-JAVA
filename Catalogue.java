package Bibliotheque;

public class Catalogue {
	private Livre[] livres; 
	private int nombreLivres; 
	private static final int TAILLE_MAX = 100;
	
	public Catalogue() {
        livres = new Livre[TAILLE_MAX];
        nombreLivres = 0;
	}
        
        public boolean ajouterLivre(Livre livre) {
            if (nombreLivres < TAILLE_MAX) {
                livres[nombreLivres] = livre;
                nombreLivres++;
                return true;
            }
            return false;
        }
        
        public Livre rechercher(String titre) {
            for (int i = 0; i < nombreLivres; i++) {
                if (livres[i].getTitre().equalsIgnoreCase(titre)) {
                    return livres[i];
                }
            }
            return null;
        }
        
        public Livre rechercher(String titre, String auteur) {
            for (int i = 0; i < nombreLivres; i++) {
                if (livres[i].getTitre().equalsIgnoreCase(titre) &&
                    livres[i].getAuteur().equalsIgnoreCase(auteur)) {
                    return livres[i];
                }
            }
            return null;
        }
        
        
        public Livre[] rechercher(int anneePublication) {
            int count = 0;
            for (int i = 0; i < nombreLivres; i++) {
                if (livres[i].getAnneePublication() == anneePublication) {
                    count++;
                }
            }
            
            Livre[] resultats = new Livre[count];
            int index = 0;

            for (int i = 0; i < nombreLivres; i++) {
                if (livres[i].getAnneePublication() == anneePublication) {
                    resultats[index++] = livres[i];
                }
            }

            return resultats;
        }
        
        public void afficherLivresDisponibles() {
            for (Livre livre : livres) {
                if (livre != null && livre.disponible == true) {
                    System.out.println(livre);
                }
            }
        }
        
        //TODO 2.7 : Méthode pour compter les livres par genre    XXXX
        
        
}

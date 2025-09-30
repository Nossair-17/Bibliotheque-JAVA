package Bibliotheque;

public class Livre {

	private String titre;
	private String auteur;
	private String isbn;
	private String genre;
	boolean disponible;
	private int anneePublication;

	// Constructeur


	public Livre( String titre, String auteur, String isbn, String genre, int anneePublication ) {
		this.titre = titre ;
		this.auteur = auteur ;
		this.isbn = isbn ;
		this.genre = genre ;
		this.disponible = true ;
		this.anneePublication = anneePublication ;
	}

    // Getter & Setter du titre
	public String getTitre() {
		return titre;
	}


	public void setTitre(String titre) {
		this.titre = titre;
	}

	//Getter & Setter d'auteur
	public String getAuteur() {
		return auteur;
	}

	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}


	//Getter & Setter d'isbn
		public String getIsbn() {
			return isbn;
		}

		public void setIsbn(String isbn) {
			this.isbn = isbn;
		}


		//Getter & Setter du genre
		public String getGenre() {
			return genre;
		}

		public void setGenre(String genre) {
			this.genre = genre;
		}

		//Getter & Setter de disponibilité
		public boolean getDisponible() {
			return disponible;
		}

		public void setDisponible(boolean disponible) {
			this.disponible = disponible;
		}

		//Getter & Setter d'annee de publication
		public int getAnneePublication() {
			return anneePublication;
		}

		public void setAnneePublication(int anneePublication) {
			this.anneePublication = anneePublication;
		}

		@Override
		public String toString() {
			return "Titre : " + titre + " , Auteur :  " + auteur + " , ISBN : " + isbn + " , Genre : " + genre + " , Disponibilité : " + ((disponible)?"Disponible":"Non disponible") + " , Annee de publication : " + anneePublication ;
		}

		public void emprunter() {
			setDisponible(false);
		}

		public void retourner() {
			setDisponible(true);
		}
}

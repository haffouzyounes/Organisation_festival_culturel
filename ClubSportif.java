package GestClub;

public class ClubSportif {
	private String nom;
	private int duree;
	private int nb_place;
	public ClubSportif(String nom,int duree,int nb_place) {
		this.duree=duree;
		this.nb_place=nb_place;
		this.nom=nom;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getDuree() {
		return duree;
	}
	public void setDuree(int duree) {
		this.duree = duree;
	}
	public int getNb_place() {
		return nb_place;
	}
	public void setNb_place(int nb_place) {
		this.nb_place = nb_place;
	}
	
}

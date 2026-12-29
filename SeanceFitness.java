package GestClub;

public class SeanceFitness extends ClubSportif{
	private String type_ent;
	public SeanceFitness(String type_ent,String nom,int duree,int nb_place) {
		super(nom,duree,nb_place);
		this.type_ent=type_ent;
	}
	public String getType_ent() {
		return type_ent;
	}
	public void setType_ent(String type_ent) {
		this.type_ent = type_ent;
	}
	
}

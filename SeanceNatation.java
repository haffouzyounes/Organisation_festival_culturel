package GestClub;

public class SeanceNatation extends ClubSportif {
	private String niv_req;
	public SeanceNatation(String niv_req,String nom,int duree,int nb_place) {
		super(nom,duree,nb_place);
		this.niv_req=niv_req;
	}
	public String getNiv_req() {
		return niv_req;
	}
	public void setNiv_req(String niv_req) {
		this.niv_req = niv_req;
	}
	
}

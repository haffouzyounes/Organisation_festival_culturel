package GestClub;

public class TestClubSportif {

    public static void main(String[] args) {
        System.out.println("=== Test 1 : Club Sportif ===");
        ClubSportif club = new ClubSportif("Club Monastir", 60, 30);
        System.out.println("Nom : " + club.getNom());
        System.out.println("Duree : " + club.getDuree());
        System.out.println("Places : " + club.getNb_place());
        System.out.println("\n=== Test 2 : Fitness ===");
        SeanceFitness fitness =new SeanceFitness("Musculation", "Fitness Matin", 45, 20);
        System.out.println("Nom : " + fitness.getNom());
        System.out.println("Duree : " + fitness.getDuree());
        System.out.println("Places : " + fitness.getNb_place());
        System.out.println("Type : " + fitness.getType_ent());
        System.out.println("\n=== Test 3 : Natation ===");
        SeanceNatation natation =new SeanceNatation("Debutant", "Natation Soir", 60, 15);
        System.out.println("Nom : " + natation.getNom());
        System.out.println("Duree : " + natation.getDuree());
        System.out.println("Places : " + natation.getNb_place());
        System.out.println("Niveau : " + natation.getNiv_req());

        System.out.println("\n=== Test 4 : Modification Fitness ===");

        fitness.setDuree(90);
        fitness.setType_ent("Cardio");

        System.out.println("Nouvelle duree : " + fitness.getDuree());
        System.out.println("Nouveau type : " + fitness.getType_ent());
        System.out.println("\n=== Test 5 : Modification Natation ===");

        natation.setNb_place(10);
        natation.setNiv_req("Intermediaire");

        System.out.println("Nouvelles places : " + natation.getNb_place());
        System.out.println("Nouveau niveau : " + natation.getNiv_req());

    }
}
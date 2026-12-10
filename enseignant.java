package Ecole;

public class enseignant extends personne {
	 private String specialite;
	    private int nbHeures;

	    public enseignant(String nom, String prenom, String email,
	                      String specialite, int nbHeures) {

	        super(nom, prenom, email);
	        this.specialite = specialite;
	        this.nbHeures = nbHeures;
	    }

	    @Override
	    public String getRole() {
	        return "enseignant";
	    }

	    @Override
	    public void afficherInfos() {
	        super.afficherInfos();
	        System.out.println("Specialite : " + specialite);
	        System.out.println("Nombre d'heures : " + nbHeures);
	    }

}

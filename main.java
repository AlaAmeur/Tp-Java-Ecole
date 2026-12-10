package Ecole;

public class main {

    public static void main(String[] args) {

        // Creation de deux etudiants
        Etudiant e1 = new Etudiant(
            "Ala", "Ameur", "ala@gmail.com", "E001");

        Etudiant e2 = new Etudiant(
            "Iyed", "Soussi", "Iyed@gmail.com", "E002");

        // Ajout des notes
        e1.ajouterNote(15);
        e1.ajouterNote(17);

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        // Creation de deux enseignants
        enseignant ens1 = new enseignant(
            "Adel", "Dridi", "Adel@gmail.com",
            "Informatique", 20);

        enseignant ens2 = new enseignant(
            "Nadia", "Dridi", "nadia@gmail.com",
            "Gestion", 15);

        // Tableau polymorphise
        personne[] personnes = {e1, e2, ens1, ens2};

        // Affichage
        for (personne p : personnes) {
            System.out.println("--------------------");
            p.afficherInfos();
        }
    }

}

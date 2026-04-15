import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Etudiant> etudiants = FichierUtils.lireCSV("etudiants.csv");

        GestionEtudiants.trierParMoyenne(etudiants);

        for (Etudiant e : etudiants) {
            System.out.println(e.getNom() + " : " + e.calculerMoyenne());
        }

        FichierUtils.sauvegarderResultats("resultats.csv", etudiants);
    }
}

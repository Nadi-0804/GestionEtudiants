import java.util.*; // Importation des collections Java

public class Main {
    // Point d'entrée principal du programme
    public static void main(String[] args) {
        // Lecture des données depuis le fichier CSV
        // La méthode retourne une liste d'objets Etudiant
        List<Etudiant> etudiants = FichierUtils.lireCSV("etudiants.csv");

        GestionEtudiants.trierParMoyenne(etudiants); // Tri des étudiants par moyenne décroissante

        for (Etudiant e : etudiants) {
            System.out.println(e.getNom() + " : " + e.calculerMoyenne());
        } // Affichage des résultats dans la console

        FichierUtils.sauvegarderResultats("resultats.csv", etudiants); // Sauvegarde des résultats
        // dans un nouveau fichier CSV
    }
}

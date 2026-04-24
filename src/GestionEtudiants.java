import java.util.*; // Importation des collections Java

public class GestionEtudiants {
    // Méthode permettant de trier les étudiants
    // par ordre décroissant de moyenne
    public static void trierParMoyenne(List<Etudiant> etudiants) {
        // Compare les moyennes de deux étudiants
        // e2 avant e1 pour obtenir un ordre décroissant
        etudiants.sort((e1, e2) -> Double.compare(e2.calculerMoyenne(), e1.calculerMoyenne()));
    }
}

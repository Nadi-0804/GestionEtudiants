import java.util.*;

public class GestionEtudiants {

    public static void trierParMoyenne(List<Etudiant> etudiants) {
        etudiants.sort((e1, e2) -> Double.compare(e2.calculerMoyenne(), e1.calculerMoyenne()));
    }
}

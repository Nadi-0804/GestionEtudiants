
    import java.util.List;

    public class Etudiant {
        private String nom;
        private List<Double> notes;

        public Etudiant(String nom, List<Double> notes) {
            this.nom = nom;
            this.notes = notes;
        }

        public String getNom() {
            return nom;
        }

        public double calculerMoyenne() {
            double somme = 0;
            for (double note : notes) {
                somme += note;
            }
            return somme / notes.size();
        }
    }


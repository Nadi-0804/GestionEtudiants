import java.io.*;
import java.util.*;

    public class FichierUtils {

        public static List<Etudiant> lireCSV(String fichier) {
            List<Etudiant> etudiants = new ArrayList<>();

            try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
                String ligne;

                br.readLine(); //  ICI tu ajoutes ça (ignore les labels)

                while ((ligne = br.readLine()) != null) {  //Lit chaque ligne tant qu’on n’arrive pas à la fin.
                    String[] parties = ligne.split(",");
                    String nom = parties[0];

                    List<Double> notes = new ArrayList<>(); //Crée une liste vide pour les notes.
                    for (int i = 1; i < parties.length; i++) {
                        notes.add(Double.parseDouble(parties[i]));
                    }

                    etudiants.add(new Etudiant(nom, notes));
                }

            } catch (IOException e) {
                System.out.println("Erreur: " + e.getMessage());

            }

            return etudiants;
        }

        public static void sauvegarderResultats(String fichier, List<Etudiant> etudiants) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichier))) {
                for (Etudiant e : etudiants) {
                    bw.write(e.getNom() + "," + e.calculerMoyenne());
                    bw.newLine();
                }
            } catch (Exception e) {
                System.out.println("Erreur écriture fichier");
            }
        }
    }


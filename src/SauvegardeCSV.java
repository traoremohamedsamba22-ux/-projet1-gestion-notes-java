import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class SauvegardeCSV {

    public void sauvegarderResultats(String nomFichier, ArrayList<Etudiant> etudiants) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomFichier))) {
            bw.write("rang,nom,moyenne");
            bw.newLine();

            int rang = 1;
            for (Etudiant etudiant : etudiants) {
                bw.write(rang + "," + etudiant.getNom() + "," + etudiant.calculerMoyenne());
                bw.newLine();
                rang++;
            }

            System.out.println("Résultats sauvegardés dans : " + nomFichier);

        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture du fichier : " + e.getMessage());
        }
    }
}
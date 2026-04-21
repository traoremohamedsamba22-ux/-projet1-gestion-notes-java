import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class LectureCSV {

    public ArrayList<Etudiant> lireEtudiants(String nomFichier) {
        Map<String, Etudiant> mapEtudiants = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligne;
            boolean premiereLigne = true;

            while ((ligne = br.readLine()) != null) {
                if (premiereLigne) {
                    premiereLigne = false;
                    continue;
                }

                String[] parties = ligne.split(",");

                if (parties.length == 3) {
                    String nom = parties[0].trim();
                    String cours = parties[1].trim();

                    try {
                        double note = Double.parseDouble(parties[2].trim());

                        if (!mapEtudiants.containsKey(nom)) {
                            mapEtudiants.put(nom, new Etudiant(nom));
                        }

                        mapEtudiants.get(nom).ajouterResultat(cours, note);

                    } catch (NumberFormatException e) {
                        System.out.println("Note invalide dans la ligne : " + ligne);
                    }
                } else {
                    System.out.println("Ligne invalide : " + ligne);
                }
            }

        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }

        return new ArrayList<>(mapEtudiants.values());
    }
}
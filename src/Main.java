import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        ArrayList<Etudiant> etudiants = new ArrayList<>();
        GestionNotes gestion = new GestionNotes(etudiants);
        LectureCSV lecteur = new LectureCSV();
        SauvegardeCSV sauvegarde = new SauvegardeCSV();

        int choix;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Charger le fichier CSV");
            System.out.println("2. Afficher les étudiants");
            System.out.println("3. Trier les étudiants par moyenne");
            System.out.println("4. Sauvegarder les résultats");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            choix = clavier.nextInt();
            clavier.nextLine(); // vider la ligne

            switch (choix) {
                case 1:
                    etudiants = lecteur.lireEtudiants("notes.csv");
                    gestion = new GestionNotes(etudiants);
                    System.out.println("Fichier chargé avec succès.");
                    break;

                case 2:
                    if (gestion.getEtudiants().isEmpty()) {
                        System.out.println("Aucun étudiant chargé. Veuillez d'abord charger le fichier.");
                    } else {
                        System.out.println("\nListe des étudiants :");
                        gestion.afficherEtudiants();
                    }
                    break;

                case 3:
                    if (gestion.getEtudiants().isEmpty()) {
                        System.out.println("Aucun étudiant chargé. Veuillez d'abord charger le fichier.");
                    } else {
                        gestion.trierParMoyenne();
                        System.out.println("\nÉtudiants après tri :");
                        gestion.afficherEtudiants();
                    }
                    break;

                case 4:
                    if (gestion.getEtudiants().isEmpty()) {
                        System.out.println("Aucun étudiant chargé. Veuillez d'abord charger le fichier.");
                    } else {
                        sauvegarde.sauvegarderResultats("resultats.csv", gestion.getEtudiants());
                    }
                    break;

                case 5:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez recommencer.");
            }

        } while (choix != 5);

        clavier.close();
    }
}
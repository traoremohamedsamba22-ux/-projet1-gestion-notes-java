import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionNotes {
    private ArrayList<Etudiant> etudiants;

    public GestionNotes(ArrayList<Etudiant> etudiants) {
        this.etudiants = etudiants;
    }

    public ArrayList<Etudiant> getEtudiants() {
        return etudiants;
    }

    public void trierParMoyenne() {
        Collections.sort(etudiants, new Comparator<Etudiant>() {
            @Override
            public int compare(Etudiant e1, Etudiant e2) {
                return Double.compare(e2.calculerMoyenne(), e1.calculerMoyenne());
            }
        });
    }

    public void afficherEtudiants() {
        int rang = 1;
        for (Etudiant etudiant : etudiants) {
            System.out.println(rang + ". " + etudiant);
            rang++;
        }
    }
}
import java.util.ArrayList;

public class Etudiant {
    private String nom;
    private ArrayList<String> cours;
    private ArrayList<Double> notes;

    public Etudiant(String nom) {
        this.nom = nom;
        this.cours = new ArrayList<>();
        this.notes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<String> getCours() {
        return cours;
    }

    public ArrayList<Double> getNotes() {
        return notes;
    }

    public void ajouterResultat(String cours, double note) {
        if (note >= 0 && note <= 20) {
            this.cours.add(cours);
            this.notes.add(note);
        } else {
            System.out.println("Note invalide pour " + nom + " dans " + cours + " : " + note);
        }
    }

    public double calculerMoyenne() {
        if (notes.isEmpty()) {
            return 0;
        }

        double somme = 0;
        for (double note : notes) {
            somme += note;
        }

        return Math.round((somme / notes.size()) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return nom + " - Moyenne : " + calculerMoyenne();
    }
}
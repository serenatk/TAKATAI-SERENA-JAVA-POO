import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private String nom;
    private int id_partie;
    private Redacteur redacteur;
    private Categorie categorie;
    private List<Questions> questions;
    
    public Quiz(String nom, int id_partie, Redacteur redacteur, Categorie categorie) {
        this.nom = nom;
        this.id_partie = id_partie;
        this.auteur = auteur;
        this.categorie = categorie;
        this.questions = new ArrayList<>();
    }

    public void ajouterQuestion(Question quest) {
        questions.add(quest);
    }


    @Override
    public String toString() {
        return "Quiz{nom='" + nom + "', partie=" + id_partie + ", redacteur=" + redacteur + ", categorie=" + categorie + "}";
    }
}
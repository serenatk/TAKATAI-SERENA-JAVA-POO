public class Partie {
    private int score;
    private Joueur joueur;
    private Quiz quiz;

    public Partie(Joueur joueur, Quiz quiz, int score) {
        this.joueur = joueur;
        this.quiz = quiz;
        this.score = score;
    }

    public int ajout_point(Joueur joueur, Quiz quiz, int score){
        return 0;
        //ajout des points si reponses juste
    }
    

    @Override
    public String toString() {
        return joueur + " a joué au quiz \"" + quiz + "\" avec score de : " + score;
    }
}
public class Reponses {
    private String texte;
    private boolean bonne_reponse;
    private Position position;

    public Reponses(String texte, boolean bonne_reponse, Position position) {
        this.texte = texte;
        this.bonne_reponse = bonne_reponse;
        this.position = position;
    }

    public boolean est_bonne_reponse() {
        return bonne_reponse;
    }

    @Override
    public String toString() {
        return position + " : " + texte + (bonne_reponse ? " bonne réponse !" : "");
    }
}
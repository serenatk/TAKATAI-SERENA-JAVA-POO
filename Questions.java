import java.util.ArrayList;
import java.util.List;

public class Questions {
    private String titre;
    private List<Reponses> reponses;

    public Questions(String titre) {
        this.titre = titre;
        this.reponses = new ArrayList<>();
    }

    public void ajouterReponse(Reponses rep) {
        if (reponses.size() < 4) {
            reponses.add(rep);
        } else {
            System.out.println("Il y déjà 4 choix de réponses !");
        }
    }

    @Override
    public String toString() {
        String res = titre + "\n";
        for (Reponse rep : reponses) {
            res += rep + "\n";
        }
        return res;
    }
}
public class Main {
    public static void main(String[] args) {

        // CREATION DES REDACTEURS
        Redacteur redacteur = new Redacteur("dam", "so");

        // CREATION DES QUIZ
        Quiz quiz_a = new Quiz("Quiz Culture G", Categorie.CULTURE_GENERALE, redacteur);

        // CREATION DES QUESTIONS
        Question q1 = new Questions("Quelle est la capitale de la France ?");
        Question q2 = new Questions("Quelles sont les dates de la 1ère Guerre Mondiale ?");
        Question q3 = new Questions("Combien y'a t-il de continents ?");
        Question q4 = new Qestions("Qui a peint la Joconde ?");
        Question q5 = new Questions("Dans quelle pays se trouve Tokyo ?");
        

        // CREATION  ET AJOUT DES REPONSES AUX QUESTIONS
        q1.ajouterReponse(new Reponses("Paris", true, Position.A));
        q1.ajouterReponse(new Reponses("Londres", false, Position.B));
        q1.ajouterReponse(new Reponses("Berlin", false, Position.C));
        q1.ajouterReponse(new Reponses("Madrid", false, Position.D));

        q2.ajouterReponse(new Reponses("1714-1718", false, Position.A));
        q2.ajouterReponse(new Reponses("1914-1918", true, Position.B));
        q2.ajouterReponse(new Reponses("1739-1745", false, Position.C));
        q2.ajouterReponse(new Reponses("1939-1945", false, Position.D));

        q3.ajouterReponse(new Reponses("10", false, Position.A));
        q3.ajouterReponse(new Reponses("5", false, Position.B));
        q3.ajouterReponse(new Reponses("6", false, Position.C));
        q3.ajouterReponse(new Reponses("7", true, Position.D));

        q4.ajouterReponse(new Reponses("Picasso", false, Position.A));
        q4.ajouterReponse(new Reponses("Macron", false, Position.B));
        q4.ajouterReponse(new Reponses("Léonard de Vinci", true, Position.C));
        q4.ajouterReponse(new Reponses("Van Ghog", false, Position.D));

        q5.ajouterReponse(new Reponses("Chine", true, Position.A));
        q5.ajouterReponse(new Reponses("Japon", false, Position.B));
        q5.ajouterReponse(new Reponses("Corée du Sud", false, Position.C));
        q5.ajouterReponse(new Reponses("Australie", false, Position.D));

        quiz_a.ajouterQuestion(q1);
        quiz_a.ajouterQuestion(q2);
        quiz_a.ajouterQuestion(q3);
        quiz_a.ajouterQuestion(q4);
        quiz_a.ajouterQuestion(q5);

        // CREATION DES JOUEURS
        Joueur joueur1 = new Joueur("Tanjiro", "Kamado");
        Joueur joueur2 = new Joueur("Tengen", "Uzui");

        // CREATIONS DES PARTIES
        Partie p1 = new Partie(j1, quiz_a, 0);
        Partie p2 = new Partie(j2, quiz_a, 0);

        // AFFICHAGE
        System.out.println(quiz_a);
        System.out.println(q1);
        System.out.println(p1);
        System.out.println(p2);
    }
}
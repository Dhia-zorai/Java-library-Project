package tp3.biblio;

public class Test{
    public static void main(String[] args) {
        Bibliotheque library = new Bibliotheque();

        Livre l1 = new Livre("jamila", "al wa7ch");
        Livre l2 = new Livre("1984", "george orwell");
        Magasine m1 = new Magasine("floyd", "may");
        Magasine m2 = new Magasine("kirkinator", "janvier");


        library.ajouterInfo(l1);
        library.ajouterInfo(l2);
        library.ajouterInfo(m1);
        library.ajouterInfo(m2);

        // infos
        System.out.println("Affichage Info:");
        library.afficher();
    }
}

package tp3.biblio;

public class Livre implements Info {
    String titre,auteur;

    Livre(String titre,String auteur){
        this.titre=titre;
        this.auteur=auteur;
    }

    public void afficherDetails(){
        System.out.println("Nom livre: "+this.titre);
        System.out.println("Auteur: "+this.auteur);
    }
}

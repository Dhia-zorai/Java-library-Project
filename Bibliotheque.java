package tp3.biblio;

public class Bibliotheque {
    Info[] stock;
    int nbStock;
    Bibliotheque(){
        this.stock=new Info[50];
        this.nbStock=0;
    }

    public void ajouterInfo(Info i){
        this.stock[nbStock++]=i;
    }

    public void afficher(){
        for(int i=0;i<nbStock;i++){
            System.out.println("Info n°: "+i);
            stock[i].afficherDetails();
        }
    }
}

package tp3.biblio;

class Magasine implements Info {
    String nom,mois;

    Magasine(String nom, String mois){
        this.nom=nom;
        this.mois=mois;
    }

    public void afficherDetails(){
        System.out.println("Nom Magasine: "+this.nom);
        System.out.println("Mois du Magasine: "+this.mois);
    }

}

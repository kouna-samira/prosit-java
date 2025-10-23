import java.time.LocalDate;


public class Produit {
    int id;
    String lib;
    String mrq;
    double prix;
    LocalDate expiration;boolean modf=false;
    // constructeur vide
    public Produit( ) {}
   // constructeur avec 3 parametres
    public Produit(int id,String lib,String mrq) {
        this.id = id;
        this.lib = lib;
        this.mrq=mrq;
    }
    // avec 4 parametres
    public  Produit(int id,String lib,String mrq,double prix)
    {
        this.id=id;
        this.lib=lib;
        this.mrq=mrq;
        this.prix=prix;
    }


    @Override
    public String toString() {
        return "produit{" +
                "id=" + id +
                ", lib='" + lib + '\'' +
                ", mrq='" + mrq + '\'' +
                ", prix=" + prix +
                ", expiration=" + expiration +
                ", modf=" + modf +
                '}';
    }
    public void affichage()
    {
        System.out.println(" -----PRODUIT----- ");
        System.out.println("ID : "+this.id);
        System.out.println("libelle : "+this.lib);
        System.out.println("marque : "+this.mrq);
        System.out.println("prix : "+this.prix);
        if(expiration!=null){
            System.out.println("date d'expiration : "+expiration);
            System.out.println("--------------------");
        }else{
            System.out.println("date d'expiration : non definie");
            System.out.println("---------------------");
        }
    }
    public void modifier(double nouvPrix){
        this.prix=nouvPrix;
        this.modf=true;
    }

    }





package com.logonedigital.gestionmagasin;

public class Magasin {
       private int identifiant;
        private String adresse;
        private int capacite=5;
        private Produit[] eP;
        private int count=0;
        //constructeur vide de la classe
        public Magasin (){

        }
        //constructeur parametre
        public Magasin(int identifiant,String adresse)
        {
            this.identifiant=identifiant;
            this.adresse=adresse;
            this.eP=new Produit[capacite];
        }

        public  boolean ajouter(Produit p)
        {
            if(rechercher(p))
            {
                System.out.println("le produit existe deja !");
                return  false;
            }
           if (count<capacite){
               eP[count]=p;
               count++;
               System.out.println("profuit ajoute avec succes! ");
               return true;
           }else{
               System.out.println("capacite max atteinte");
               return false;
           }
        }
        public void afficher()
        {
            System.out.println("identifiant :"+identifiant);
            System.out.println("adresse :"+adresse);
            System.out.println("capacite du magasin :"+capacite);
            for(int i=0;i<count;i++){
                eP[i].affichage();
            }
        }

        public void setIdentifiant(int identifiant) {
            this.identifiant = identifiant;
        }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getCapacite() {
        return capacite;
    }

    public boolean rechercher(Produit produit){
            for(int i=0;i<count;i++){
                if(eP[i].comparer(produit)){
                    return true;
                }
            }
            return false;
    }
    public boolean supprimer(Produit produit){
            for(int i=0;i<count;i++){
                if(eP[i].comparer(produit)){
                    for (int j=0;j<count-1;j++){
                        eP[j]= eP[j+1];
                    }
                    eP[count-1]=null;
                    count--;
                    System.out.println("produit supprime avec succes !");
                    return  true;
                }
            }
            System.out.println("PRODUIT TROUVER ");
            return false;
    }
}

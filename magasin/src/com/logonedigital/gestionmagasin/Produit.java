package com.logonedigital.gestionmagasin;

import java.time.LocalDate;


public class Produit {
    private int id;
   private String lib;
   private String mrq;
   private double prix;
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
    //setters


    public void setId(int id) {
        this.id = id;
    }

    public void setLib(String lib) {
        this.lib = lib;
    }

    public String getMrq() {
        return mrq;
    }

    public void setPrix(double prix) {
        if(prix<=0){
            System.out.println("vous ne pouvez pas enregistrer");
        }else{
            this.prix = prix;
        }
    }
    //getters


    public int getId() {
        return id;
    }

    public String getLib() {
        return lib;
    }

    public void setMrq(String mrq) {
        this.mrq = mrq;
    }

    public double getPrix() {
        return prix;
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
    //pour le prosit3

   // avec un  parametre
    public boolean comparer(Produit p1) {
        if(this.id == p1.id && this.lib.equals(p1.lib) && this.prix == p1.prix){
            return true;
        }
        return false;
    }

  // avec 2 parametres
    public  boolean comparer(Produit p1, Produit p2) {
        if(p1.id == p2.id && p1.lib.equals(p2.lib) && p1.prix == p2.prix){
            return true;
        }else{
            System.out.println("pas de produit identique");
        }
        return false;
    }






    }





package com.logonedigital.gestionmagasin;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        Produit Produit1=new Produit(1021,"lait","delice");
        Produit1.expiration=java.time.LocalDate.of(2025,12,15);

        Produit produit2 = new Produit(2510,"yaourt","vitalait");
        Produit produit3 = new Produit(3250,"tomate","sicam",1.200);

        Produit1.affichage();
        produit2.affichage();
        produit3.affichage();

        Produit1.setPrix(0.700);
        System.out.println("les nouveau infos sont: ");
        Produit1.affichage();

        Scanner sc =new Scanner(System.in);
        System.out.println(" entrer le nouveau prix : ");
        double nouvPrix = sc.nextDouble();
        produit2.setPrix(nouvPrix);
        produit2.affichage();
        Magasin magasin1 =new Magasin(101,"soa");
        magasin1.ajouter(Produit1);





    }
}
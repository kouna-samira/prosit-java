import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {

        Produit Produit1 = new Produit();
        Produit1.id=1021;
        Produit1.lib="lait";
        Produit1.mrq="delice";
        Produit1.expiration=java.time.LocalDate.of(2025,12,15);

        Produit produit2 = new Produit(2510,"yaourt","vitalait");
        Produit produit3 = new Produit(3250,"tomate","sicam",1.200);

        Produit1.affichage();
        produit2.affichage();
        produit3.affichage();

        Produit1.prix=0.700;
        System.out.println("les nouveau infos sont: ");
        Produit1.affichage();

        Scanner sc =new Scanner(System.in);
        System.out.println(" entrer le nouveau prix : ");
        double nouvPrix = sc.nextDouble();
        produit2.prix=nouvPrix;
        produit2.affichage();



    }
}
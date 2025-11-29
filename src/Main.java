

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Personne> lst = new ArrayList<>();
        Scanner clavier = new Scanner(System.in);
        String v = clavier.nextLine();
        Langage lang = Langage.findLangage(v);
        System.out.println(lang.name());
        System.out.println(lang.getCode());

        Employe e = new Employe("Diop","Alpha");

       /*
        lst.add(new Etudiant("Diop","Alpha","M0001"));
        lst.add(new Professeur("Ba","Adama",1234567));
        for(Personne p: lst){
          switch (p){
              case Etudiant e -> System.out.println(e.getMatricule());
              case Professeur pro -> System.out.println(pro.getSalaire());
              case null -> System.out.println("L objet est null");
              default -> System.out.println("Le type inconnu");
          }
        }*/
        //Personne p2 = new Professeur("Ba","Adama",1234567);
        //System.out.println(p1.getNom());
        //System.out.println(p2.getNom());
    }


}
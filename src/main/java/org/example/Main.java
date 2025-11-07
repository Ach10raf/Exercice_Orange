package org.example;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        try {
            Scanner scanner = new Scanner(new File("input.txt"));
            int nbr_safe= 0;

            while (scanner.hasNextLine()) {
                String rapport = scanner.nextLine().trim();

                    if (rapport.isEmpty()) {
                     continue;
                    }
                    if (isSafe(rapport)) {
                        nbr_safe++;
                    }
            }
            System.out.println(nbr_safe) ;
            scanner.close();

        } catch (FileNotFoundException e) {
            System.err.println(" fichier (rapports) introuvable");
        }
    }

    public static boolean isSafe(String rapport) {
//        String[] cellulesRapp = rapport.split(" ") ;
        String[] cellulesRapp  = rapport.split("\\s+");
        int taille = cellulesRapp.length;
        int[] niveaux = new int[taille];

        for (int i= 0; i < taille; i++){
             niveaux[i] = Integer.parseInt(cellulesRapp[i]) ;
        }

          boolean croissant = false;
          boolean decroissant = false;

          for (int  i= 1; i < taille; i++){
              int diff= niveaux[i] - niveaux[i - 1];

              if (Math.abs(diff) < 1 || Math.abs(diff) > 3)
                  return false ;

              if (diff > 0) croissant  = true;
              if (diff < 0) decroissant  = true;
              if (croissant  && decroissant )
                  return false;

          }
       return true;
    }
}

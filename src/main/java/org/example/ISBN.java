package org.example;

import java.util.Scanner;

public class ISBN {
    static void main() {
        Scanner cervantes = new Scanner(System.in);
        String isbn = "";
        do {System.out.println("Introduce un ISBN: ");
        isbn = cervantes.nextLine();
        if (isbn.length() != 10){
            System.out.println("El ISBN tiene que tener 10 cifras");
        }
        }while (isbn.length() != 10);
        int multiplier = 10;
        int total = 0;
        for (int i = 0; i <= 9; i++) {
            int n = Integer.parseInt(String.valueOf((isbn.charAt(i))));
            total = total + n*multiplier;
            multiplier = multiplier - 1;
        }
        if ((total % 11) != 0){
            System.out.println("El ISBN no es correcto");
        }else{
            System.out.println("El ISBN es correcto");
        }
    }
}


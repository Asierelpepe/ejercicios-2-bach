package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Bateria_10 {
    static void main() {
        Scanner netan = new Scanner(System.in);
        System.out.println("Introduce el tamaño del vector: ");
        int size = netan.nextInt();
        String v[] = new String[size];
        netan.nextLine();
        for (int i = 0; i < v.length; i++) {
            System.out.println("Introduce la palabra de la posición "+i+": ");
            v[i] = netan.nextLine().toLowerCase();
        }
        System.out.println("Elige una letra: ");
        char letrita = netan.nextLine().toLowerCase().charAt(0);

    }
}

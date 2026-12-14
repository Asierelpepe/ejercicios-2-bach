package org.example;

import java.util.Scanner;

public class Bateria_3 {
    static void main() {
        int v[] = {1,5,5,6,4,6,5,4,5,1};
        Scanner array = new Scanner(System.in);
        System.out.println("Introduce un número del 1 al 10: ");
        int n = array.nextInt();
        int repeat = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] == n){
               repeat = repeat+1;
            }
        }
        System.out.println("El número elegido aparece un total de "+repeat+" veces");
    }
}

package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Suma_Arrays {
    static void main() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] v = new int[5];
        int total = 0;
        for (int i = 0; i < v.length; i++) {

               System.out.println("Introduce un número: ");
               v[i] = br.read();





           total = total + v[i];
        }
        System.out.println("La suma de todos los números es: "+total);



    }
}
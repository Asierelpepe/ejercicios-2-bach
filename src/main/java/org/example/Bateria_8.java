package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Bateria_8 {
    static void main() {
        int v[] = {2,6,3,9};
        System.out.println("Vector original : "+Arrays.toString(v));
        Scanner netan = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        int n = netan.nextInt();
        System.out.println("Introduce una posición(0-4): ");
        int posicion = netan.nextInt();
        System.out.println("Insertar número "+n+" en la posición "+posicion);
        int l[] = new int[v.length + 1];
        int count = 0;
        for (int i = 0; i < l.length; i++) {
            if (i == posicion){
                l[i] = n;
                count = count + 1;
            } else if (count != 0) {
                l[i] = v[i-1];
            }else {
                l[i] = v[i];
            }

        }System.out.println(Arrays.toString(l));
    }
}

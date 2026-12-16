package org.example;

import java.util.Arrays;

public class Bateria_9 {
    static void main() {
        String frase= "Maricarmen bajame 50 € que tengo la máquina calentita";
        System.out.println("Frase: "+frase);
        String[] v = frase.split(" ");
        String palabra_best = "";
        for (int i = 0; i < v.length; i++) {
            if (v[i].length() > palabra_best.length()){
                palabra_best = v[i];
            }
        }
        System.out.println("La palabra mas larga de la frase es "+palabra_best);





    }
}

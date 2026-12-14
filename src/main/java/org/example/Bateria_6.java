package org.example;

import java.util.Arrays;

public class Bateria_6 {
    static void main() {
        int v[]= {1,2,3,4,3,2,1};
        int check = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] == v[v.length-i-1]){
                check = check + 1;
            }else {break;}


        }
        System.out.println(check);
        if (check != v.length){
            System.out.println("No es simétrico");
        }
        else {
            System.out.println("Es simétrico");
        }
    }
}

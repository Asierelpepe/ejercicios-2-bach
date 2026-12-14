package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Bateria_5 {
    static void main() {
        int v[] = {1,2,3,4,5};
        int l[] = new int[v.length];
        for (int i = 0; i < v.length; i++) {
           if (i == 0){
               l[0] = v[v.length - 1];

           }else {
               l[i] = v[i -1];
           }
            System.out.println(Arrays.toString(l));
        }
        System.out.println(Arrays.toString(l));

    }
}


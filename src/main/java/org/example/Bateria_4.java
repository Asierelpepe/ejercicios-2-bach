package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Bateria_4 {
    static void main() {
        int v[] = {1,2,3,4,5};
        Scanner netan = new Scanner(System.in);
        System.out.println("Posición a eliminar (entre el 0 y el 4): ");
        int posicion = netan.nextInt();
        int l[] = new int[v.length - 1];
        int contador = 0;
        for (int i = 0; i < v.length; i++) {

            if (i == posicion){

            }else{
                l[contador] = v[i];
                contador  = contador + 1;
            }


        } System.out.print(Arrays.toString(l));
    }
}

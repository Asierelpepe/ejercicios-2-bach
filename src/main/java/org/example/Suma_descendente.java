package org.example;

import java.util.Scanner;

public class Suma_descendente {
    static void main() {
        Scanner roufini = new Scanner(System.in);
        Integer n = 0;
        do {
            System.out.println("Introduce un numero entre 500 y 100000: ");
            n = roufini.nextInt();
            if (n < 500 || n > 100000){
                System.out.println("ERROR el valor introducido es incorrecto");
            }
        }while (n < 500 || n > 100000);
        String numero = n.toString();
        int largo = numero.length();
        String suma = "";
        int total = 0;
        for (int i = 0; i < largo; i++) {
            String n1 = numero.substring(i,largo);
            Integer n2 = Integer.parseInt(n1);
            total = total + n2;
            suma = suma + n1 + " + ";


        }
        int length = suma.length();
        suma = suma.substring(0,(length-2));

        System.out.println("Suma descendente del número generado : "+n);
        System.out.println(suma+" = "+total);


    }
}



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Saludo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] v = br.readLine().split(" ");
        int n = Integer.parseInt(v[0]);
        int k = Integer.parseInt(v[1]);

        for (int i = n; i > 0; i--) {
            if (k == 0){
                System.out.println("Hola OICV");
            }else {
                String nombre = br.readLine();
                System.out.println("Hola "+nombre);
            }
        }

    }
}

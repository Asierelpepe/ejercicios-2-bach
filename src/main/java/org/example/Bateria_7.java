package org.example;

import java.util.Arrays;

public class Bateria_7 {
    static void main() {
        int v[] = {5,7,4,5,6};
        int l[] = {4,5,6};
        int n[] = new int[v.length + l.length];
        for (int i = 0; i < n.length; i++) {
            if (i >= n.length - l.length ){
                n[i] = l[i-v.length];
            }else {
                n[i] = v[i];
            }

            System.out.println(Arrays.toString(n));
        }
        System.out.println(Arrays.toString(n));
    }
}

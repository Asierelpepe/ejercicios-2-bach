package org.example;

import java.util.Arrays;

public class Batteria_2 {
    static void main() {
        int v[] = {6,8,3,4,6};
        int n[] = new int[v.length];
        for (int i = 0; i < v.length; i++) {
            n[n.length - i-1] = v[i];

        }
        System.out.println(Arrays.toString(n));
    }
}

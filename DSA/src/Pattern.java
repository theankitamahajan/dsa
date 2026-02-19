 /*
  * * *
  * * * * *
  * * * * * *
  */

import java.util.*;



public class Pattern {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n=scn.nextInt();

        for (int i = 1; i <= n; i++) {       // Outer loop uses 'i'
            for (int j = 1; j <= i; j++) {   // Inner loop uses 'j'
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
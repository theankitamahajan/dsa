import java.util.Scanner;

public class Diamond {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();

        int sp = n / 2;
        int st = 1;

        for (int i = 1; i <= n; i++) {

            // print spaces
            for (int j = 1; j <= sp; j++) {
                System.out.print("\t");
            }

            // print stars
            for (int j = 1; j <= st; j++) {
                System.out.print("*\t");
            }

            // adjust spaces and stars
            if (i <= n / 2) {
                sp--;
                st += 2;
            } else {
                sp++;
                st -= 2;
            }

            System.out.println();
        }
    }
}

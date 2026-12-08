package org.java_tutorials.tuition.shahir;

import java.util.Scanner;

public class RayyanQuestion {
    public static void main(String[] args) {
        int sp = 0, prs = 0, spprs = 0;
        Scanner in = new Scanner(System.in);
        int R1, R2;
        R1 = in.nextInt();
        R2 = in.nextInt();
        for (int i = R1; i <= R2; i++) {
            if (prime(i))
                sp += i;
            if (palendrome(i))
                prs += i;
            if (prime_palendrome(i))
                spprs += i;
        }
        System.out.println(sp);
        System.out.println(prs);
        System.out.println(spprs);

    }

    public static boolean palendrome(int n) {
        int t = n, s = 0;
        while (n > 0) {
            int r = n % 10;
            s = s * 10 + r;
            n = n / 10;
        }
        return s == t;
    }

    public static boolean prime(int n) {
        int c = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0)
                c++;
        }
        return c == 2;
    }

    public static boolean prime_palendrome(int n) {
        return palendrome(n) && prime(n);
    }
}

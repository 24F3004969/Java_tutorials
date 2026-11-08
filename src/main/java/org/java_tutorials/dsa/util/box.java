package org.java_tutorials.dsa.util;

import java.util.Scanner;

class Loops {
    public static void main(String[] args) {
        try {
            run();
        }catch (Exception e){
            System.out.println("Opp's there was error.Sorry! :( ");
            run();
        }
    }

    private static void run() {
        Scanner in = new Scanner(System.in);
        int n;
        System.out.println("Enter a number : ");
        n = in.nextInt();
        int c = 0, flag = 0;
        for (int i = n; i > 0; i = i / 10) {
            c++;
        }
        while (c > 0) {
            int l = n % 10;
            int x = (int) (Math.pow(10, c - 1));
            int f = n / x;
            n = (n % x) / 10;
            if (f != l) {
                flag = 1;
                break;
            }
            c = c - 2;
        }
        if (flag == 0) {
            System.out.println("parendrome");
        } else
            System.out.println("not parendrome");
    }
}

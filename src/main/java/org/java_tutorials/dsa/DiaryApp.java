package org.java_tutorials.dsa;

import java.io.*;
import java.util.*;

public class DiaryApp {
    static void main(String[] args) throws IOException {
        File file = new File("ziya.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        System.out.println("Welcome to your diary app");
        System.out.println("Enter w to go to edit mode");
        System.out.println("Enter r to go to edit mode");
        Scanner input = new Scanner(System.in);
        while (true) {
            String str = input.nextLine();
            if (str.equals("r")) {
                FileInputStream isr = new FileInputStream("ziya.txt");
                Scanner sc = new Scanner(isr);
                while (sc.hasNextLine()) {
                    System.out.println(sc.nextLine());
                }
                isr.close();
            } else if (str.equals("w")) {
                FileOutputStream osr = new FileOutputStream("ziya.txt", true);
                PrintWriter pw = new PrintWriter(osr);
                System.out.println("enter your thoughts:================>");
                String text = input.nextLine();
                pw.println(text);
                pw.close();
                osr.close();
            } else if (str.equals("e")) {
                break;
            } else {
                System.out.println("Invalid input");
            }
        }
    }
}

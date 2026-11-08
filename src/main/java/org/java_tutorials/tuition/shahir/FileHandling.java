package org.java_tutorials.tuition.shahir;

import java.io.*;
import java.util.Scanner;


public class FileHandling {
    static void main(String[] args) throws IOException {
        File file = new File("ziya.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileInputStream isr = new FileInputStream("ziya.txt");
        Scanner sc = new Scanner(isr);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        isr.close();
        FileOutputStream osr = new FileOutputStream("ziya.txt", true);
        PrintWriter pw = new PrintWriter(osr);
        pw.print("I like to do coding");
        pw.close();
    }
}

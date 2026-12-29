package org.java_tutorials.tuition.part_1.tutorials_1;

import java.util.Scanner;

/*
16. Write a program to input a word and count the number of org.java_tutorials.tutorials_1.vowels.
 */
public class vowels {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String word;
        System.out.println("Enter a word");
        word = in.nextLine();
        word = word.toLowerCase();
        int c = 0;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                c++;

        }
        System.out.println("Vowel count = " + c);
    }
}

package org.java_tutorials.tuition.shahir;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

class Remove {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a paragraph");
        String s = """
                the conversations, and the feelings I describe were all a part of my
                 life. It is my personal story, and yet it happened within the larger
                context of world events that have shaped our history, have brought
                us to where we are today, and form the foundation of our children’s
                futures. I have made every effort to present these experiences, people,
                and conversations accurately? Whenever I discuss historical events
                or re-create conversations with other people, I do so with the help of
                """;
        String[] sen = s.replace("\n", "").
                replace("\r", "").split("[.?]");
        for (int i = 0; i < sen.length; i++) {
            String[] word = sen[i].split(" ");
            System.out.println(sen[i]);
            for (int j = 0; j < word.length; j++) {
                String st=word[j];
                if (countVowel(st)<2)
                    System.out.print(st+" ");
            }
            System.out.println();
        }

    }
    static int countVowel(String word){
        int count=0;
        word=word.toLowerCase();
        for (int i = 0; i <word.length() ; i++) {
            char ch=word.charAt(i);
            if (ch=='a'||ch=='e'||ch=='i'||ch=='u'||ch=='o')
                count++;
        }
        return count;
    }
}
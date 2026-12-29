package org.java_tutorials.tuition;

public class Reversed {
    public static void main(String[] args) {
        String s = "ABB";
        String rev = new StringBuilder(s).reverse().toString();//ZZZAX
        int i;
        char ch = rev.charAt(0);
        for (i = 0; i < rev.length(); ) {
            if (ch == s.charAt(s.length() - 1 - i))
                i++;
            else
                break;

        }
        System.out.println(s + rev.substring(i ));

    }
}

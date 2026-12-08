package org.java_tutorials.tuition.shahir;

import java.util.Arrays;

public class StringType {
    public static void main(String[] args) {
        char[] ar = {'R', 'A', 'Y', 'Y', 'A', 'N'};
        String s = "RAYYAN Raza";
        System.out.println(s.replace("R", "S"));
        System.out.println(s);
        System.out.println(ar);
        ar[0]='S';
        System.out.println(ar);
        StringBuilder st=new StringBuilder("Rayyan");
        System.out.println(st.length());
        System.out.println(st.charAt(0));
        st.append(" Raza");
        System.out.println(st);
        String words[]=s.split(" ");
        System.out.println(words.length);
        st.delete(6,st.length());
        System.out.println(st);
        String n=st.toString();
    }
}

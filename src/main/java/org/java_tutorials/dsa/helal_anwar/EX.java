package org.java_tutorials.dsa.helal_anwar;

public class EX
{
    public static void main(String[] args) {
        Pattern p = new Pattern("Shezaa","*",5);
        p.print();
        System.out.println();
        p.setStr("Blu");
        p.setChar("X");
        p.print();
    }
}

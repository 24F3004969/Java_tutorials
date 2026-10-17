package org.java_tutorials.tuition.shahir.class12;

import static java.lang.IO.*;

public class Fun {
    public static void main(String[] args) {
        for (int i = 0; i < 1000; i++) {
            Point pr=new Point(i,i);
        }
        Point p1 = new Point(1, 1);
        Point p2 = new Point(2, 2);
        int a = 10, b = 20;
        a = b;
        p1 = new Point(p2.x, p2.y);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(a);
        System.out.println(b);
        a = 30;
        println(a);
        println(b);
        p1.x = 40;
        println(p1);
        println(p2);

    }
}

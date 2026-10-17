package org.java_tutorials.tuition.shahir;

import java.util.*;

class OverloadShape {

    void calculate(int n, char ch) {
        if (ch == 's' || ch == 'S') {
            int area = n * n;
            System.out.println("Area of Square: " + area);
        } else if (ch == 'c' || ch == 'C') {
            int perimeter = 4 * n;
            System.out.println("Perimeter of Square: " + perimeter);
        } else {
            System.out.println("Invalid Choice");
        }
    }

    double calculate(double a, double b, double c) {
        double s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Area of Scalene Triangle: " + area);
        return area;
    }

   public static void main(String[] args) {
        OverloadShape shape = new OverloadShape();
        shape.calculate(3, 'p');
        double ar=shape.calculate(4, 5, 6);
    }
}

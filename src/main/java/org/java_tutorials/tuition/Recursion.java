package org.java_tutorials.tuition;

class Recursion {
    void message(int i) {
        System.out.println("I am inside recursive call " + i);
        if (i > 1)
            message(i - 1);
    }

    int fac(int i) {
        System.out.println(i);
        return i > 0 ? i * fac(i - 1) : 1;
    }

    void main() {
        message(5);
        IO.println(fac(20));
    }
}



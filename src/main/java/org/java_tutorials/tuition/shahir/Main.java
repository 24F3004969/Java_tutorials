package org.java_tutorials.tuition.shahir;

class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Rayyan", "X", 17);
        Student s = new Student("Rayyan", "X", 17);
        Student s2 = new Student("Farhan", "X", 15);
        Student s3 = new Student("Noman", "X", 16);
        System.out.println(s.isequal(s));
        if (s1.age > s2.age && s1.age > s3.age) {
            System.out.println("Student " + s1.name + " has max age");
        } else if (s2.age > s3.age && s2.age > s1.age) {
            System.out.println("Student " + s2.name + " has max age");
        } else
            System.out.println("Student " + s3.name + " has max age");
        s1.name="Rayyan Akhter";
        System.out.println("Student " + s1.name + " has max age");
    }
}


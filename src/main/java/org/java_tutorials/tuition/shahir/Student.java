package org.java_tutorials.tuition.shahir;

public class Student {
    String name;
    String grade;
    int age;

    public Student(String n, String g, int a) {
        name = n;
        grade = g;
        age = a;
    }
    public boolean isequal(Student s){
      if (name.equals(s.name) && grade.equals(s.grade) && age == s.age) {
          return true;
      }
      else  return false;
    }
}

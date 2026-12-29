package org.java_tutorials.tuition;

public class Matrix {
    public static boolean isIdentityMatrix(int[][] m) {
        if (m.length >= 3 && m.length <= 9) {
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[0].length; j++) {
                      if (i != j && m[i][j] != 0) {
                        return false;
                    }
                }
            }
            return true;
        } else {
            System.out.println("Wrong input");
        }
        return false;
    }

    static void main() {
        System.out.println(isIdentityMatrix(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
    }
}

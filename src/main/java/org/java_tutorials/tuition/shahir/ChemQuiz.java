package org.java_tutorials.tuition.shahir;

import java.util.*;

class ChemQuiz {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        System.out.println(" WELCOME TO CHEMISTRY QUIZ ");
        System.out.println(" EACH QUESTION WILL CONTAIN ONE POINT ");
        System.out.println(" WRITE THE OPTION NUMBER ONLY ");
        System.out.println(" ");
        System.out.println(" (i) The correct atomic symbols for carbon, calcium, copper");
        System.out.println("and cadium respectively are : ");
        System.out.println(" 1. Ca, C, Cu, Cd ");
        System.out.println(" 2. Ca, C, CO, Cd ");
        System.out.println(" 3. C, Ca, Cu, Cd ");
        System.out.println(" 4. Ca, Cl, Co, Cd ");
        int a = in.nextInt();
        int p = 0;
        if (a == 3) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 3. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (ii) In compound magnesium nitride : ");
        System.out.println(" P- Mg is trivalent, nitride is divalent ");
        System.out.println(" Q- Mg is divalent, nitride is trivalent ");
        System.out.println(" R- Mg is divalent, nitride is divalent ");
        System.out.println(" 1. Only P ");
        System.out.println(" 2. Only Q ");
        System.out.println(" 3. Only R ");
        System.out.println(" 4. Both P and R ");
        int b = in.nextInt();
        if (b == 2) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 2. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (iii) Formation of white precipitate on mixing sodium chloride ");
        System.out.println("solution and silver nitrate solution is an example of _____ reaction :");
        System.out.println(" 1. Combinaton ");
        System.out.println(" 2. Decomposition ");
        System.out.println(" 3. Displacement ");
        System.out.println(" 4. Double decomposition ");
        int c = in.nextInt();
        if (c == 4) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 4. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println("  ");
        System.out.println(" (iv) Permanent hardness of water is removed by : ");
        System.out.println(" 1. Adding calcium sulphate ");
        System.out.println(" 2. Boiling with potassium chloride ");
        System.out.println(" 3. Boiling ");
        System.out.println(" 4. Adding sodium chloride ");
        int d = in.nextInt();
        if (d == 4) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 4. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (v) Temporary hardness of water can be removed by ");
        System.out.println(" 1. Adding sodium chloride ");
        System.out.println(" 2. Boiling ");
        System.out.println(" 3. Adding calcium carbonate ");
        System.out.println(" 4. Leaving it for a few hours ");
        int e = in.nextInt();
        if (e == 2) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 2. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" (vi) An atom having 3 protons and 4 neutrons will have a valency ");
        System.out.println(" of : ");
        System.out.println(" 1. 3 ");
        System.out.println(" 2. 7 ");
        System.out.println(" 3. 1 ");
        System.out.println(" 4. 4 ");
        int f = in.nextInt();
        if (f == 1) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 1. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (vii) The most ionic compound : ");
        System.out.println(" 1. Nacl ");
        System.out.println(" 2. KBr ");
        System.out.println(" 3. CsF ");
        System.out.println(" 4. MgCl ");
        int g = in.nextInt();
        if (g == 3) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 3. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println("(viii) When an metal atom becomes an ion : ");
        System.out.println(" 1. It loses electrons and is oxidised ");
        System.out.println(" 2. It gains electons and is reduced ");
        System.out.println(" 3. It gains electros and is oxidised ");
        System.out.println(" 4. IT loses electons and is reduced ");
        int h = in.nextInt();
        if (h == 1) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 1. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (ix) In periodic table, the elements of a same group have the ");
        System.out.println(" same : ");
        System.out.println(" 1. Number of valence electrons ");
        System.out.println(" 2. Mass number ");
        System.out.println(" 3. Atomic Number ");
        System.out.println(" 4. Number of electrons ");
        int i = in.nextInt();
        if (i == 1) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 1. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (x) Which of the following groups of modern periodic table ");
        System.out.println(" has elements in all the three states i.e. solid, liquid, gas? ");
        System.out.println(" P- Group 18 ");
        System.out.println(" Q- Group 17 ");
        System.out.println(" R- Group 16 ");
        System.out.println(" 1. Only P ");
        System.out.println(" 2. Only Q ");
        System.out.println(" 3. Only R ");
        System.out.println(" 4. Both Q and R ");
        int j = in.nextInt();
        if (j == 2) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 2. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (xi) Which of the following metals gives hydrogen with all ");
        System.out.println(" of the following : water, acids, alkalis ? ");
        System.out.println(" 1. Fe ");
        System.out.println(" 2. Zn ");
        System.out.println(" 3. Mg ");
        System.out.println(" 4. Pb ");
        int k = in.nextInt();
        if (k == 3) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 3. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (xii) If pressure is doubled for a gas, its volume will become : ");
        System.out.println(" 1. 4 times ");
        System.out.println(" 2. 1/2 times ");
        System.out.println(" 3. 2 times ");
        System.out.println(" 4. No change ");
        int l = in.nextInt();
        if (l == 2) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 2. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" (xiii) Excessive release of carbon dioxide in the atmosphere ");
        System.out.println(" is the cause of : ");
        System.out.println(" 1. Depletion of ozone ");
        System.out.println(" 2. Formation of polar vortex ");
        System.out.println(" 3. Global warming ");
        System.out.println(" 4. Formation of smog ");
        int m = in.nextInt();
        if (m == 3) {
            System.out.println(" Correct answer ");
            p = p + 1;
            System.out.println(" POINT : " + p);

        } else {
            System.out.println(" Wrong answer ");
            System.out.println(" The correct answer is 3. ");
            System.out.println(" POINT : " + p);
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" RESULTS :");
        System.out.println(" TOTAL POINTS : " + p);
        System.out.println(" MAXIMUM POINTS : 13 ");
        if (p == 13)
            System.out.println(" STATUS : CHEMISTRY MASTER ");
        if ((p == 12) || (p == 11))
            System.out.println(" STATUS : EXCELLENT ");
        if ((p == 10) || (p == 9))
            System.out.println(" STATUS : VERY GOOD ");
        if ((p == 8) || (p == 7))
            System.out.println(" STATUS : GOOD ");
        if ((p == 6) || (p == 5))
            System.out.println(" STATUS : FAIR ");
        if ((p == 4) || (p == 3))
            System.out.println(" STATUS : SATISFACTORY ");
        if (p == 1 || p == 2 || p == 0)
            System.out.println(" STATUS : NEEDS TO IMPROVE ");
        System.out.println(" ");
        System.out.println(" THANKYOU FOR ANSWERING THE QUIZ ");
    }
}
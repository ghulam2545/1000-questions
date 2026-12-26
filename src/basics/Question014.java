package basics;

/*
Write a Java program to print an American flag on the screen.
Expected Output

* * * * * * ==================================
 * * * * *  ==================================
* * * * * * ==================================
 * * * * *  ==================================
* * * * * * ==================================
 * * * * *  ==================================
* * * * * * ==================================
 * * * * *  ==================================
* * * * * * ==================================
==============================================
==============================================
==============================================
==============================================
==============================================
==============================================
*/

public class Question014 {
    public static void main(String[] args) {
        int starCols = 6;
        int dash = 34;
        int partA = 9;
        int partB = 6;

        StringBuilder sb = new StringBuilder();

        // Part A: 9 rows (alternating 6-star and 5-star rows)
        for (int row = 1; row <= partA; row++) {
            if (row % 2 != 0) {
                sb.repeat("* ", starCols);
            } else {
                sb.append(" ");
                for (int i = 0; i < starCols - 1; i++) {
                    sb.append("* ");
                }
                sb.append(" ");
            }

            sb.repeat("=", dash);
            sb.append('\n');
        }

        // Part B: 6 rows of 46 '=' signs
        int totalWidth = (starCols * 2) + dash;
        for (int row = 0; row < partB; row++) {
            sb.repeat("=", Math.max(0, totalWidth));
            sb.append('\n');
        }

        System.out.print(sb);
    }
}

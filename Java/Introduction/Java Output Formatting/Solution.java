import java.io.*;
import java.util.*;

/**
 * Problem: Java Output Formatting
 * Platform: HackerRank (Java - Introduction)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/java-output-formatting/problem
 *
 * Approach: Format each (String, int) pair using System.out.printf with
 *           left-justified 15-character width (%-15s) and 3-digit zero-padded integer (%03d).
 * Time Complexity: O(n), where n is the number of input lines
 * Space Complexity: O(1)
 */
public class Solution {

    private static final String BORDER = "================================";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(BORDER);
        while (sc.hasNext()) {
            String s = sc.next();
            int x = sc.nextInt();
            System.out.printf("%-15s%03d%n", s, x);
        }
        System.out.println(BORDER);
        sc.close();
    }
}
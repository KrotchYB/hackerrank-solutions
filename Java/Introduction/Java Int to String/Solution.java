import java.io.*;
import java.util.*;

/**
 * Problem: Java Int to String
 * Platform: HackerRank (Java - Introduction)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/java-int-to-string/problem
 *
 * Approach: Convert the integer to a String using Integer.toString(n)
 *           and verify round-trip parsing back to int.
 * Time Complexity: O(1) (fixed-width 32-bit int has at most 11 characters)
 * Space Complexity: O(1)
 */
public class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();

        String s = Integer.toString(n);

        if (n == Integer.parseInt(s)) {
            System.out.println("Good job");
        } else {
            System.out.println("Wrong answer");
        }
    }
}
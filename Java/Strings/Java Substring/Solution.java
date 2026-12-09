import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

/**
 * Problem: Java Substring
 * Platform: HackerRank (Java - Strings)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/java-substring/problem
 *
 * Approach: Extract the [start, end) range using String#substring.
 * Time Complexity: O(k), where k = end - start
 * Space Complexity: O(k), where k = end - start
 */
public class Solution{

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String S = in.next();
        int start = in.nextInt();
        int end = in.nextInt();
        in.close();

        System.out.println(S.substring(start, end));
    }
}
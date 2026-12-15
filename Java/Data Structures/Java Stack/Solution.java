import java.io.*;
import java.util.*;

/**
 * Problem: Java Stack
 * Platform: HackerRank (Java - Data Structures)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/java-stack/problem
 *
 * Approach: Use ArrayDeque as a LIFO stack, pushing the expected closing bracket
 *           for each opening bracket and matching on closing brackets.
 * Time Complexity: O(n) per test string
 * Space Complexity: O(n) per test string
 */
public class Solution {

    private static boolean isBalanced(String s) {
        if ((s.length() & 1) == 1) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '(':
                    stack.push(')');
                    break;
                case '{':
                    stack.push('}');
                    break;
                case '[':
                    stack.push(']');
                    break;
                default:
                    if (stack.isEmpty() || stack.pop() != c) {
                        return false;
                    }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNext()) {
            String input = sc.next();
            System.out.println(isBalanced(input));
        }
        sc.close();
    }
}
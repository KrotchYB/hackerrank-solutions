
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Problem: Can You Access?
 * Platform: HackerRank (Java - Advanced)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/can-you-access/problem
 *
 * Approach: Nested private inner class instantiation & bitwise power-of-2 check.
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class Solution {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine().trim());

        Object o = new Inner().new Private();
        System.out.println(num + " is " + ((Solution.Inner.Private) o).powerof2(num));
        System.out.println("An instance of class: " + o.getClass().getCanonicalName() + " has been created");
    }

    static class Inner {
        private class Private {
            private String powerof2(int num) {
                return (num > 0 && (num & (num - 1)) == 0)
                        ? "power of 2"
                        : "not a power of 2";
            }
        }
    }
}
import java.io.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * Problem: Java BigDecimal
 * Platform: HackerRank (Java - BigNumber)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/java-bigdecimal/problem
 *
 * Approach: Pre-parse each string once into a BigDecimal wrapper to avoid repeated
 *           parsing during comparisons, then sort descending using Java's stable TimSort.
 * Time Complexity: O(d * n log n), where n is the count of numbers and d is max digit length
 * Space Complexity: O(n * d)
 */
public class Solution {

    private static final class NumberEntry {
        final String raw;
        final BigDecimal value;

        NumberEntry(String raw) {
            this.raw = raw;
            this.value = new BigDecimal(raw);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        NumberEntry[] entries = new NumberEntry[n];
        for (int i = 0; i < n; i++) {
            entries[i] = new NumberEntry(sc.next());
        }
        sc.close();

        Arrays.sort(entries, (a, b) -> b.value.compareTo(a.value));

        StringBuilder out = new StringBuilder();
        for (NumberEntry entry : entries) {
            out.append(entry.raw).append('\n');
        }
        System.out.print(out);
    }
}
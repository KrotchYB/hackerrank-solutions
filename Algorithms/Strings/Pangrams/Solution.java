import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

/**
 * Problem: Pangrams
 * Platform: HackerRank (Algorithms - Strings)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/pangrams/problem
 *
 * Approach: Track seen English letters (case-insensitive) using a 26-bit integer bitmask
 *           with early exit once all 26 bits are set.
 * Time Complexity: O(n), where n is the length of the input string
 * Space Complexity: O(1)
 */
class Result {

    private static final int ALL_LETTERS_MASK = (1 << 26) - 1;

    public static String pangrams(String s) {
        if (s == null || s.length() < 26) {
            return "not pangram";
        }

        int seenMask = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                seenMask |= 1 << (c - 'a');
            } else if (c >= 'A' && c <= 'Z') {
                seenMask |= 1 << (c - 'A');
            }

            if (seenMask == ALL_LETTERS_MASK) {
                return "pangram";
            }
        }

        return "not pangram";
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter = new BufferedWriter(
                outputPath != null ? new FileWriter(outputPath) : new OutputStreamWriter(System.out)
        );

        String s = bufferedReader.readLine();

        String result = Result.pangrams(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
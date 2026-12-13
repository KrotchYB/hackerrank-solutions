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
 * Problem: Arrays - DS
 * Platform: HackerRank (Data Structures - Arrays)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/arrays-ds/problem
 *
 * Approach: In-place two-pointer swap from both ends toward the center.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
class Result {

    public static List<Integer> reverseArray(List<Integer> a) {
        int left = 0;
        int right = a.size() - 1;

        while (left < right) {
            int temp = a.get(left);
            a.set(left, a.get(right));
            a.set(right, temp);
            left++;
            right--;
        }

        return a;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter = new BufferedWriter(
                outputPath != null ? new FileWriter(outputPath) : new OutputStreamWriter(System.out)
        );

        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> res = Result.reverseArray(arr);

        bufferedWriter.write(
                res.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
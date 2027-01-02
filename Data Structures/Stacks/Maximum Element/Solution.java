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
 * Problem: Maximum Element
 * Platform: HackerRank (Data Structures - Stacks)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/maximum-element/problem
 *
 * Approach: Maintain a single ArrayDeque storing the running maximum at each stack depth,
 *           allowing push, pop, and max queries to execute in O(1) time.
 * Time Complexity: O(n), where n is the number of operations
 * Space Complexity: O(n)
 */
class Result {

    public static List<Integer> getMax(List<String> operations) {
        Deque<Integer> maxStack = new ArrayDeque<>();
        List<Integer> results = new ArrayList<>();

        for (String op : operations) {
            String trimmed = op.trim();
            char type = trimmed.charAt(0);

            if (type == '1') {
                int value = Integer.parseInt(trimmed.substring(1).trim());
                int currentMax = maxStack.isEmpty() ? value : Math.max(value, maxStack.peek());
                maxStack.push(currentMax);
            } else if (type == '2') {
                if (!maxStack.isEmpty()) {
                    maxStack.pop();
                }
            } else if (type == '3') {
                if (!maxStack.isEmpty()) {
                    results.add(maxStack.peek());
                }
            }
        }

        return results;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter = new BufferedWriter(
                outputPath != null ? new FileWriter(outputPath) : new OutputStreamWriter(System.out)
        );

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<String> ops = IntStream.range(0, n).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .collect(toList());

        List<Integer> res = Result.getMax(ops);

        bufferedWriter.write(
                res.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
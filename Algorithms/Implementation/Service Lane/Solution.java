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
 * Problem: Service Lane
 * Platform: HackerRank (Algorithms - Implementation)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/service-lane/problem
 *
 * Approach: For each [entry, exit] range, find the minimum width in the segment
 *           with early exit as soon as width 1 (the minimum possible) is encountered.
 * Time Complexity: O(t * k), where t is the number of test cases and k is max segment length (worst-case O(t * n))
 * Space Complexity: O(t) for the result list (O(1) auxiliary space)
 */
class Result {

    public static List<Integer> serviceLane(int n, List<Integer> width, List<List<Integer>> cases) {
        List<Integer> results = new ArrayList<>(cases.size());

        for (List<Integer> segment : cases) {
            int start = segment.get(0);
            int end = segment.get(1);
            int minWidth = Integer.MAX_VALUE;

            for (int i = start; i <= end; i++) {
                int current = width.get(i);
                if (current < minWidth) {
                    minWidth = current;
                    if (minWidth == 1) {
                        break;
                    }
                }
            }

            results.add(minWidth);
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

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int t = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> width = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<List<Integer>> cases = new ArrayList<>();

        IntStream.range(0, t).forEach(i -> {
            try {
                cases.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        List<Integer> result = Result.serviceLane(n, width, cases);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
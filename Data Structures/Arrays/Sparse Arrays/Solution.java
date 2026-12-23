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
 * Problem: Sparse Arrays
 * Platform: HackerRank (Data Structures - Arrays)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/sparse-arrays/problem
 *
 * Approach: Count occurrences of each input string in a HashMap in a single pass,
 *           then answer each query in O(1) average time via getOrDefault.
 * Time Complexity: O((n + q) * L), where n = stringList size, q = queries size, L = max string length (O(n + q) for bounded L)
 * Space Complexity: O(n + q)
 */
class Result {

    public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String s : stringList) {
            frequencyMap.merge(s, 1, Integer::sum);
        }

        List<Integer> results = new ArrayList<>(queries.size());
        for (String query : queries) {
            results.add(frequencyMap.getOrDefault(query, 0));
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

        int stringListCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<String> stringList = IntStream.range(0, stringListCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .collect(toList());

        int queriesCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<String> queries = IntStream.range(0, queriesCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .collect(toList());

        List<Integer> res = Result.matchingStrings(stringList, queries);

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
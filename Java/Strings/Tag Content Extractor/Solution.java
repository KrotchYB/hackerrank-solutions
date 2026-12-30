import java.io.*;
import java.util.*;
import java.util.regex.*;

/**
 * Problem: Tag Content Extractor
 * Platform: HackerRank (Java - Strings)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/tag-content-extractor/problem
 *
 * Approach: Use a precompiled regex with a backreference (<([^<>]+)>([^<]+)</\1>)
 *           to extract innermost non-empty text enclosed by matching start/end tags.
 * Time Complexity: O(N), where N is the total number of characters across all lines
 * Space Complexity: O(L), where L is the maximum length of a single line
 */
public class Solution {

    private static final Pattern TAG_PATTERN = Pattern.compile("<([^<>]+)>([^<]+)</\\1>");

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String firstLine = br.readLine();
        if (firstLine == null) {
            return;
        }

        int testCases = Integer.parseInt(firstLine.trim());
        while (testCases-- > 0) {
            String line = br.readLine();
            if (line == null) {
                break;
            }

            Matcher matcher = TAG_PATTERN.matcher(line);
            boolean found = false;

            while (matcher.find()) {
                bw.write(matcher.group(2));
                bw.newLine();
                found = true;
            }

            if (!found) {
                bw.write("None");
                bw.newLine();
            }
        }

        bw.flush();
    }
}
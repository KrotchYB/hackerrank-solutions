import java.io.*;
import java.util.*;

/**
 * Problem: Java BitSet
 * Platform: HackerRank (Java - Data Structures)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/java-bitset/problem
 *
 * Approach: Maintain a 1-indexed BitSet array to apply bitwise and single-bit
 *           operations directly, printing set-bit counts via cardinality().
 * Time Complexity: O(M * N) (more precisely O(M * ceil(N / 64)) due to 64-bit word ops)
 * Space Complexity: O(N)
 */
public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        BitSet[] bitSets = {null, new BitSet(n), new BitSet(n)};

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            String op = st.nextToken();
            int first = Integer.parseInt(st.nextToken());
            int second = Integer.parseInt(st.nextToken());

            switch (op) {
                case "AND":
                    bitSets[first].and(bitSets[second]);
                    break;
                case "OR":
                    bitSets[first].or(bitSets[second]);
                    break;
                case "XOR":
                    bitSets[first].xor(bitSets[second]);
                    break;
                case "FLIP":
                    bitSets[first].flip(second);
                    break;
                case "SET":
                    bitSets[first].set(second);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operation: " + op);
            }

            bw.write(bitSets[1].cardinality() + " " + bitSets[2].cardinality());
            bw.newLine();
        }

        bw.flush();
    }
}
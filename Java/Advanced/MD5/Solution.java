import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * Problem: Java MD5
 * Platform: HackerRank (Java - Advanced)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/java-md5/problem
 *
 * Approach: Compute 128-bit MD5 digest via java.security.MessageDigest and format as 32-char lowercase hex.
 * Time Complexity: O(n), where n is the length of the input string
 * Space Complexity: O(n) for the UTF-8 byte array (fixed 16-byte / 32-char digest output)
 */
public class Solution {

    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        in.close();

        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(s.getBytes(StandardCharsets.UTF_8));

        StringBuilder hex = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            hex.append(String.format("%02x", b & 0xff));
        }

        System.out.println(hex);
    }
}
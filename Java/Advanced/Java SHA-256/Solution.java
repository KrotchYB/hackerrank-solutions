import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * Problem: Java SHA-256
 * Platform: HackerRank (Java - Advanced)
 * Difficulty: Medium
 * Link: https://www.hackerrank.com/challenges/sha-256/problem
 *
 * Approach: Compute 256-bit SHA-256 digest via java.security.MessageDigest and format
 *           the resulting 32 bytes as a 64-character lowercase hexadecimal string.
 * Time Complexity: O(n), where n is the length of the input string
 * Space Complexity: O(n) for the UTF-8 byte array (fixed 32-byte / 64-char digest output)
 */
public class Solution {

    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        in.close();

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(s.getBytes(StandardCharsets.UTF_8));

        StringBuilder hex = new StringBuilder(digest.length * 2);
        for (byte b : digest) {
            hex.append(String.format("%02x", b & 0xff));
        }

        System.out.println(hex);
    }
}
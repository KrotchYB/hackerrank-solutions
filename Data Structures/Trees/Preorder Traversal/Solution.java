import java.io.*;
import java.util.*;

/**
 * Problem: Tree: Preorder Traversal
 * Platform: HackerRank (Data Structures - Trees)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/tree-preorder-traversal/problem
 *
 * Approach: Iterative preorder traversal (Root -> Left -> Right) using ArrayDeque
 *           to avoid recursion stack overflow on skewed trees.
 * Time Complexity: O(n) for preOrder traversal, where n is the number of nodes
 * Space Complexity: O(h) for preOrder stack, where h is tree height (worst-case O(n))
 */
public class Solution {

    private static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        StringBuilder out = new StringBuilder();

        while (!stack.isEmpty()) {
            Node current = stack.pop();
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(current.data);

            // Right is pushed first so Left is processed first (LIFO)
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }

        System.out.println(out);
    }

    private static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data <= root.data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) {
            scan.close();
            return;
        }

        int t = scan.nextInt();
        Node root = null;
        while (t-- > 0) {
            int data = scan.nextInt();
            root = insert(root, data);
        }
        scan.close();

        preOrder(root);
    }
}
import java.io.*;
import java.util.*;

/**
 * Problem: Tree: Postorder Traversal
 * Platform: HackerRank (Data Structures - Trees)
 * Difficulty: Easy
 * Link: https://www.hackerrank.com/challenges/tree-postorder-traversal/problem
 *
 * Approach: Iterative postorder traversal (Left -> Right -> Root) using a single
 *           ArrayDeque stack and a lastVisited pointer to avoid recursion overhead.
 * Time Complexity: O(n) for postOrder traversal, where n is the number of nodes
 * Space Complexity: O(h) for postOrder stack, where h is tree height (worst-case O(n))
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

    public static void postOrder(Node root) {
        if (root == null) {
            return;
        }

        Deque<Node> stack = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();
        Node current = root;
        Node lastVisited = null;

        while (current != null || !stack.isEmpty()) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                Node peekNode = stack.peek();
                if (peekNode.right != null && lastVisited != peekNode.right) {
                    current = peekNode.right;
                } else {
                    if (out.length() > 0) {
                        out.append(' ');
                    }
                    out.append(peekNode.data);
                    lastVisited = stack.pop();
                }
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

        postOrder(root);
    }
}
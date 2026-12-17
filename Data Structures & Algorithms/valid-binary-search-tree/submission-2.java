/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;

        return dfs(root.left, Integer.MIN_VALUE, root.val) && dfs(root.right, root.val, Integer.MAX_VALUE);
    }

    private boolean dfs(TreeNode root, int min, int max) {
        if (root == null) return true;
        if (root.val >= max) return false;
        if (root.val <= min) return false;

        return dfs(root.left, min, root.val) && dfs(root.right, root.val, max);
    }
}

// DFS approach
// Pass down root as max value to left subtree
// Pass down root as min value to right subtree

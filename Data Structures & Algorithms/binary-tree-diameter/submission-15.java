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
    int longestPath;
    public int diameterOfBinaryTree(TreeNode root) {
        longestPath = 1;
        dfs(root);
        return longestPath - 1;
    }

    private int dfs(TreeNode root) {
        if (root == null) return 0;
        int val = dfs(root.left);
        int val2 = dfs(root.right);
        
        longestPath = Math.max(longestPath, 1 + val + val2);

        return 1 + Math.max(val, val2);
    }

}

// Go through tree using DFS
// AT each node, 
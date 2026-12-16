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
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    private int dfs(TreeNode root, int currMax) {
        if (root == null) return 0;
        currMax = Math.max(root.val, currMax);
        int valToAdd = root.val >= currMax ? 1 : 0;

        return valToAdd + dfs(root.left, currMax) + dfs(root.right, currMax);
    }
}

// DFS O(N ) or O(V + E)
// Start at root of tree, keep track of max integer along current path
// Update that max every DFS pass
// DFS returns number of good nodes
// For each DFS pass, if current node is leaf, return 0 if val of node is less than current max of the path, otherwise return 1
// Else if curr node is parent, then return (0 if val less than curr max, 1 if val >= curr max) + dfs(left child) + dfs(right child)

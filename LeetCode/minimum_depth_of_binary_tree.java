// Minimum Depth of Binary Tree [Easy]
// https://leetcode.com/problems/minimum-depth-of-binary-tree/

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
    public int minDepth(TreeNode root) {
        if(root==null) return 0;
        if(root.left == null && root.right==null) return 1;
        if(root.left == null) return 1+minDepth(root.right);
        if(root.right== null) return 1+minDepth(root.left);

        int lh = minDepth(root.left);
        int rh = minDepth(root.right);

        return 1+Math.min(lh,rh);
    }
}
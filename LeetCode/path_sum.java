// Path Sum [Easy]
// https://leetcode.com/problems/path-sum/

class Solution {

    public boolean help(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        return help(root.left, targetSum - root.val)
            || help(root.right, targetSum - root.val);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return help(root, targetSum);
    }
}
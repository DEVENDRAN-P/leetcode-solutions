// Path Sum II [Medium]
// https://leetcode.com/problems/path-sum-ii/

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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> curr = new ArrayList<>();
         List<List<Integer>> ls = new ArrayList<>();

        dfs(root,targetSum,curr,ls);
        return ls;
    }

    public static void dfs(TreeNode root , int tar , List<Integer> curr,List<List<Integer>> ls){
        if(root== null) return;

        curr.add(root.val);

        if(root.left == null && root.right == null && tar == root.val){
            ls.add(new ArrayList<>(curr));
        }

        dfs(root.left , tar-root.val,curr,ls);
        dfs(root.right , tar-root.val,curr,ls);

        curr.remove(curr.size()-1);
    }
}
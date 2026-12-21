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
        int currentSum=0;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return check(root,targetSum,currentSum);

    }
    public boolean check(TreeNode root,int targetSum,int currentSum){
        if(root==null)
        {
            return false;
        }
        currentSum+=root.val;
        if(root.left==null && root.right==null)
        {
            if(currentSum==targetSum)
            {
                return true;
            }
            else{
                return false;
            }
        }
        return check(root.left,targetSum,currentSum) || check(root.right,targetSum,currentSum);

    }

}
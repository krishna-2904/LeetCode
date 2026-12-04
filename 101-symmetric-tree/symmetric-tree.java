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
    public boolean isSymmetric(TreeNode root) {
        return f(root.left,root.right);
    }
    public boolean f(TreeNode l,TreeNode r){
        if(l==null && r==null)
            return true;
        if(l==null || r==null)
            return false;
        if(l.val != r.val)
            return false;
        if(!f(l.left,r.right))
            return false;
        if(!f(l.right,r.left))
            return false;
        return true;
    }
}
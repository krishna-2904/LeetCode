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
    public boolean findTarget(TreeNode root, int k) {
        return f2(root,root,k);
    }
    public boolean f2(TreeNode top,TreeNode root,int k){
        if(root==null)
            return false;
        else{
            if(root.val*2==k)
                return f2(top,root.left,k) || f2(top,root.right,k);
            return f(top,k-root.val) || (f2(top,root.left,k) || f2(top,root.right,k));
        }
    }
    public boolean f(TreeNode root,int k){
        if(root==null)
            return false;
        if(root.val==k)
            return true;
        if(root.val>k)
            return f(root.left,k);
        else
            return f(root.right,k);
    }
}
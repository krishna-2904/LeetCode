/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root.val==p.val || root.val==q.val)
            return root;
        int l = 0;
        if(bst(root.left,p.val))
            l++;
        if(bst(root.left,q.val))
            l++;
        if(l==1)
            return root;
        if(l==0)
            return lowestCommonAncestor(root.right,p,q);
        else
            return lowestCommonAncestor(root.left,p,q);
    }
    public boolean bst(TreeNode root,int x){
        if(root==null)
            return false;
        if(root.val==x)
            return true;
        return bst(root.left,x) || bst(root.right,x);
    }
}
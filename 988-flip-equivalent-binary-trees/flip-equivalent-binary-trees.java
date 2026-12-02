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
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        if(root1==null && root2==null)
            return true;
        if(root1==null||root2==null)
            return false;
        if(root1.val!=root2.val)
            return false;
        int n1 = 0;
        int n2 = 0;
        if(root1.left==null)
            n1++;
        if(root1.right==null)
            n1++;
        if(root2.left==null)
            n2++;
        if(root2.right==null)
            n2++;
        if(n1!=n2)
            return false;
        if(n1==2)
            return true;
        if(n1==1){
            if(root1.left==null){
                if(root2.left==null){
                    return flipEquiv(root1.right,root2.right);
                }
                else{
                    return flipEquiv(root1.right,root2.left);
                }
            }
            else{
                if(root2.left==null){
                    return flipEquiv(root1.left,root2.right);
                }
                else{
                    return flipEquiv(root1.left,root2.left);
                }
            }
        }
        if(root1.left.val==root2.left.val){
            return flipEquiv(root1.left,root2.left) && flipEquiv(root1.right,root2.right);
        }
        else{
            return flipEquiv(root1.left,root2.right) && flipEquiv(root1.right,root2.left);
        }
    }
}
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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        ArrayList<TreeNode> arr = new ArrayList<>();
        bst(arr,root,subRoot.val);
        for(TreeNode r1:arr){
            if(f(r1,subRoot))
                return true;
        }
        return false;
    }
    public boolean f(TreeNode r1,TreeNode r2){
        if(r1==null && r2==null)
            return true;
        if(r1==null || r2==null)
            return false;
        if(r1.val!=r2.val)
            return false;
        return f(r1.left,r2.left) && f(r1.right,r2.right);
    }
    public void bst(ArrayList<TreeNode> arr,TreeNode root,int x){
        if(root==null)
            return;
        if(root.val==x)
            arr.add(root);
        bst(arr,root.right,x);
        bst(arr,root.left,x);
    }
}
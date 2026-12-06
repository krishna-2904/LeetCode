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
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        TreeNode r = new TreeNode();
        r.val = 1;
        f(root,r);
        int max = max(r);
        HashSet<Integer> arr = new HashSet<>();
        f1(root,r,max,arr);
        return f2(root,arr);
    }
    public TreeNode f2(TreeNode root,HashSet<Integer> arr){
        if(root==null)
            return null;
        if(arr.contains(root.val))
            return root;
        TreeNode l = f2(root.left,arr);
        TreeNode r = f2(root.right,arr);
        if(l==null)
            return f2(root.right,arr);
        else if(r==null)
            return f2(root.left,arr);
        return root;
    }
    public void f1(TreeNode root,TreeNode r,int m,HashSet<Integer> arr){
        if(r==null){
            return;
        }
        if(r.val==m)
            arr.add(root.val);
        f1(root.left,r.left,m,arr);
        f1(root.right,r.right,m,arr);
    }
    public int max(TreeNode r){
        if(r==null)
            return 0;
        return Math.max(r.val,Math.max(max(r.left),max(r.right)));
    }
    public void f(TreeNode root,TreeNode r){
        if(root==null)
            return;
        if(root.left!=null){
            r.left = new TreeNode();
            r.left.val = r.val+1;
        }
        f(root.left,r.left);
        if(root.right!=null){
            r.right = new TreeNode();
            r.right.val = r.val+1;
        }
        f(root.right,r.right);
    }
}
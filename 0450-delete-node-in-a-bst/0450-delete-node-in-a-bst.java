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
        public TreeNode deleteNode(TreeNode root,int val){
        if(root==null) return null;
        if(root.val>val){
            root.left=deleteNode(root.left,val);
            return root;
        }
        else if(root.val<val){
            root.right=deleteNode(root.right,val);
            return root;
        }
        else{
            // we got the node to be deleted
            // leaf node
            if(root.left==null && root.right==null) return null;
            // single child node
            if(root.left==null) return root.right;
            if(root.right==null) return root.left;
            // two children node
            TreeNode pred=root;
            pred=root.left;
            while(pred.right!=null) pred=pred.right;
            TreeNode newRoot=pred;
            root.left=deleteNode(root.left,pred.val);
            newRoot.left=root.left;
            newRoot.right=root.right;
            return newRoot;
        }
    }
}
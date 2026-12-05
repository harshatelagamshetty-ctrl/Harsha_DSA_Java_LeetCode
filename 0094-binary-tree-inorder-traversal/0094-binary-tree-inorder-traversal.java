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
    static List<Integer>list;
    public List<Integer> inorderTraversal(TreeNode root) {
        list=new ArrayList<>();
        morrisTraversal(root);
        return list;
    }
    public void morrisTraversal(TreeNode root){
        TreeNode curr=root;
        while(curr!=null){
            if(curr.left!=null){
                TreeNode pred=curr;
                pred=pred.left;
                while(pred.right!=null && pred.right!=curr) pred=pred.right;
                if(pred.right==null){
                    pred.right=curr;
                    curr=curr.left;
                }
                else if(pred.right==curr){
                    list.add(curr.val);
                    pred.right=null;
                    curr=curr.right;
                }
            }
            else{
                list.add(curr.val);
                curr=curr.right;
            }
        }
    }
}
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
    static class Quad{
        int max;
        int min;
        int sum;
        boolean isBST;
        Quad(int max,int min,boolean isBST,int sum){
            this.max=max;
            this.min=min;
            this.isBST=isBST;
            this.sum=sum;
        }
    }
    public int maxSumBST(TreeNode root) {
        list=new ArrayList<>();
        Quad sample=maxMinPair(root);
        List<Integer> ans=new ArrayList<>();
         return list.isEmpty() ? 0 : Math.max(0, Collections.max(list));
    }
    public Quad maxMinPair(TreeNode root){
        if(root==null) return new Quad(Integer.MIN_VALUE,Integer.MAX_VALUE,true,0);
        Quad lst=maxMinPair(root.left);
        Quad rst=maxMinPair(root.right);
        int max=Math.max(root.val,Math.max(lst.max,rst.max));
        int min=Math.min(root.val,Math.min(lst.min,rst.min));
        int sum=root.val+lst.sum+ rst.sum;
        boolean isBST=root.val>lst.max && root.val<rst.min && lst.isBST && rst.isBST;
        if(isBST) list.add(sum);
        
        return new Quad(max,min,isBST,sum);
    }
    public int sum(TreeNode root){
        if(root==null) return 0;
        int leftSum=sum(root.left);
        int rightSum=sum(root.right);
        return root.val+leftSum+rightSum;
    }
}
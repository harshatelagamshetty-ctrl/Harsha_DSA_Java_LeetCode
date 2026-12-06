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
        public static List<TreeNode>list;
    public int findTilt(TreeNode root) {
        list=new ArrayList<>();
        dfs(root);
        int sum=0;
        for(int i=0;i<list.size();i++){
            sum+=Math.abs(sum(list.get(i).left)-sum(list.get(i).right));
        }
        return sum;
    }
    public void dfs(TreeNode root){
        if(root==null) return;
        list.add(root);
        dfs(root.left);
        dfs(root.right);
    }
    public int sum(TreeNode root){
        if(root==null) return 0;
        int left=sum(root.left);
        int right=sum(root.right);
        return root.val+left+right;
    }
}
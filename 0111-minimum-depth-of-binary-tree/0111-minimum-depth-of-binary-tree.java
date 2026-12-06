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
        public void dfs(List<List<TreeNode>>ans ,List<TreeNode>arr, TreeNode root){
        if(root==null) return;
        if(root.left==null && root.right==null){
            arr.add(root);
            ans.add(new ArrayList<>(arr));
            arr.remove(arr.getLast());
            return;
        }
        arr.add(root);
        dfs(ans,arr,root.left);
        dfs(ans,arr,root.right);
        arr.remove(arr.getLast()); // backtracking part
        return;
    }
    public int minDepth(TreeNode root){
        if(root==null) return 0;
        List<List<TreeNode>> ans=new ArrayList<>();
        List<TreeNode> arr=new ArrayList<>();
        dfs(ans,arr,root);
        int min=Integer.MAX_VALUE;
        for(int i=0;i<ans.size();i++){
            List<TreeNode>l=ans.get(i);
            int size=l.size();
            min=Math.min(min,size);
        }
        return min;
    }
}
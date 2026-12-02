public class Solution {
    public static int res;
    public static class Info{
        int min;
        int max;
        boolean isBST;
        int sum;
        public Info(int min, int max, boolean isBST, int sum) {
            this.min = min;
            this.max = max;
            this.isBST = isBST;
            this.sum = sum;
        }
    }
    public int maxSumBST(TreeNode root){
        res=0;
        Info sample=dfs(root);
        return res;
    }
    public Info dfs(TreeNode root){
        if(root==null) return new Info(Integer.MAX_VALUE,Integer.MIN_VALUE,true,0);
        Info lst=dfs(root.left);
        Info rst=dfs(root.right);
        int min=Math.min(root.val,Math.min(lst.min,rst.min));
        int max=Math.max(root.val,Math.max(lst.max,rst.max));
        boolean isBST=root.val>lst.max && root.val<rst.min && lst.isBST && rst.isBST;
        int sum=root.val+lst.sum+rst.sum;
        if(isBST) res=Math.max(res,sum);
        return new Info(min,max,isBST,sum);
    }
}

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
    int n=0;
    int ans=0;
    public int kthSmallest(TreeNode root, int k) {
        
        ksmall(root,k);
        return ans;
    }
    public void ksmall(TreeNode root,int k)
    {
        
        if(root==null)
        {
            return ;
        }
        ksmall(root.left,k);
        n++;
        if(k==n)
        {
            ans= root.val;
            return;
        }
        ksmall(root.right, k);
        
    }

}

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
    int maxdt=0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return maxdt;
    }
    public int height(TreeNode root){
        if(root==null)return 0;
        int lt=height(root.left);
        int rt=height(root.right);
        maxdt=Math.max(maxdt,lt+rt);
        return Math.max(lt,rt)+1;
    }
}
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> li = new ArrayList<>();
        if (root == null) return li;
        Queue<TreeNode> qu=new LinkedList<>();
        qu.add(root);
        int itr=0;
        while(!qu.isEmpty()){
            int size=qu.size();
            List<Integer> l1=new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode temp=qu.poll();
                if(temp.left!=null)qu.add(temp.left);
                if(temp.right!=null)qu.add(temp.right);
                l1.add(temp.val);
            }
            if(itr%2!=0){
                l1=l1.reversed();
            }
            li.add(l1);
            itr++;
        }
        return li;
    }
}
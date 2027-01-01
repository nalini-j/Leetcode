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
    void traversal(TreeNode root,List<List<Integer>> ans){
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            List<Integer> subAns=new ArrayList<>();
            int size=q.size();
            while(size>0){
                TreeNode c=q.remove();
                subAns.add(c.val);
                if(c.left!=null){
                    q.add(c.left);
                }
                if(c.right!=null){
                    q.add(c.right);
                }
                size--;
            }
            ans.add(new ArrayList<>(subAns));
        }
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root==null){
            return new ArrayList<>();
        }
        List<List<Integer>> ans=new ArrayList<>();
        traversal(root,ans);
        return ans;
    }
}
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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        helper(root,0,targetSum,ans,list);
        return ans;
    }
    public static void  helper(TreeNode root, int sum,int target, List<List<Integer>> ans,List<Integer> list){
        if(root==null){
            return ;
        }
        list.add(root.val);
        sum+=root.val;
        if(root.left==null && root.right==null){
            if(sum==target){
                ans.add(new ArrayList<>(list));
            }
            else{
                list.remove(list.size()-1);
                return;
            }
        }
        helper(root.left,sum,target,ans,list);
        helper(root.right,sum,target,ans,list);
        list.remove(list.size()-1);
    }
}
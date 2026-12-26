/*
Problem: 102. Binary Tree Level Order Traversal
Platform: LeetCode
Category: Trees - BFS
Approach: Use a queue to traverse the tree level by level.
Time: O(n) | Space: O(n)
*/
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> arr = new ArrayList<>();
        if(root==null){
            return arr;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> arr1 = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode curr=q.remove();
                arr1.add(curr.val);
                if(curr.left!= null){
                    q.add(curr.left);
                }
                if(curr.right!= null){
                    q.add(curr.right);
                }
            }
            arr.add(arr1);
        }
        return arr;
    }
}
/*
Problem: 215. Kth Largest Element in an Array
Platform: LeetCode
Category: Heap / Priority Queue
Approach: Use a min-heap and remove the smallest elements until the kth largest remains.
Time: O(n log n) | Space: O(n)
*/
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(int n:nums){
            q.add(n);
        }
        int n=q.size();
        for(int i=0;i<n-k;i++){
            q.remove();
        }
        return q.peek();
    }
}
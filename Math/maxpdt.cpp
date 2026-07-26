/*
Problem No : 628
Problem    : Maximum Product of Three Numbers
Platform   : LeetCode
Approach   : Sort the array and compare:
             1) Product of the three largest numbers.
             2) Product of the two smallest and the largest number.
Time       : O(n log n)
Space      : O(1)
*/
class Solution {
public:
    int maximumProduct(vector<int>& nums) {
        sort(nums.begin(),nums.end());
        int temp=nums.size();
        int result1=nums[temp-1]*nums[temp-2]*nums[temp-3];
        int result2=nums[0]*nums[1]*nums[temp-1];
        return (result1>result2)?result1:result2;
    }
};
class Solution {
    int missingNum(int arr[]) {
        // code here
        int org_sum=0,arr_sum=0,i;
        for(i=0;i<arr.length;i++){
            org_sum+=i+1;
            arr_sum+=arr[i];
        }
        org_sum+=i+1;
        return org_sum-arr_sum;
    }
}
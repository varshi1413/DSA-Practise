class Solution {
    public void sort012(int[] arr) {
        // code here
        int zeros=0,ones=0,twos=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zeros++;
            }
            else if(arr[i]==1){
                ones++;
            }
            else{
                twos++;
            }
        }
        int k=0;
        for(int i=0;i<zeros;i++){
            arr[k++]=0;
        }
        for(int i=0;i<ones;i++){
            arr[k++]=1;
        }
        for(int i=0;i<twos;i++){
            arr[k++]=2;
        }
    }
}
class Solution {
    public int thirdLargest(List<Integer> arr) {
        // code here
        if(arr.size()<3){
            return -1;
        }
        int first=-1,second=-1,third=-1;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)>first){
                third=second;
                second=first;
                first=arr.get(i);
            }
            else if(arr.get(i)>second){
                third=second;
                second=arr.get(i);
            }
            else if(arr.get(i)>third){
                third=arr.get(i);
            }
        }
        return third;
    }
}
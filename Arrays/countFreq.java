class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        // code here
        int n=arr.length;
        ArrayList<Integer> result=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            result.add(map.getOrDefault(i+1,0));
        }
        return result;
    }
}

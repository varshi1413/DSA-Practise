//Check perumation checks if two arrays have equal elements in an equal count if an elements repeats.
//This is using hash map but this can also be done with sorting arrays that take O(n log n) complexity.
class Solution {
    public boolean checkPermutation(int[] a, int[] b) {
        // code here
        if(a.length!=b.length){
            return false;
        }
        Map<Integer,Integer> res=new HashMap<>();
        Map<Integer,Integer> res2=new HashMap<>();
        for(int i=0;i<a.length;i++){
            res.put(a[i],res.getOrDefault(a[i],0)+1);
            res2.put(b[i],res2.getOrDefault(b[i],0)+1);
        }
        for (Map.Entry<Integer, Integer> r : res.entrySet()) {
            int num1=r.getKey();
            int val1=r.getValue();
            int val2=res2.getOrDefault(num1,-1);
            if(val1!=val2){
                return false;
            }
        }
        return true;
    }
}
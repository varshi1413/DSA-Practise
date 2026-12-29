class MinMax {
    public ArrayList<Integer> getMinMax(int[] arr) {
        ArrayList<Integer> result=new ArrayList<>();
        if(arr.length==0){
            return result;
        }
        int min=arr[0],max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
        result.add(min);
        result.add(max);
        return result;
    }
}

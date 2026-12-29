// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void countFreq(List<Integer> arr) {
        // code here
        Map<Integer,Integer> result=new HashMap<>();
        List<Integer> arr1=new ArrayList<>();
        for(int i=0;i<arr.size();i++){
            int num=result.getOrDefault(arr.get(i),0);
            if(num==0){
                result.put(arr.get(i),1);
                arr1.add(arr.get(i));
            }
            else{
                result.put(arr.get(i),num+1);
            }
        }
        System.out.println(result);
        System.out.println(arr1);
    }
    public static void main(String[] args) {
        List<Integer> arr=new ArrayList<>(Arrays.asList(10,10,20,30,40,40));
        countFreq(arr);
    }
}
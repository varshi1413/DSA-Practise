class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        int num=n;
        int result=0;
        String s=String.valueOf(n);
        int len=s.length();
        while(n>0){
            int digit=n%10;
            result+=(int)Math.pow(digit,len);
            n/=10;
        }
        if(result==num){
            return true;
        }
        return false;
    }
}
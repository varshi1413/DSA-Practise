//Mistake:Forgot to add the partner when optimzing the loop to O(root n)
class Factors {
    static boolean isPerfect(int n) {
        // code here
        int sum=0;
        if(n==1){
            return false;
        }
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                sum+=i;
                int partner=n/i;
                if(partner!=i && partner!=n){
                    sum+=partner;
                }
            }
        }
        return sum==n;
    }
};
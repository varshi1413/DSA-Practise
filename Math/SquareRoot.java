class SquareRoot {
    int floorSqrt(int n) {
        // code here
        int prev=1,current=1,sq_num=1;
        while(sq_num<n){
            prev=current;
            current++;
            sq_num=current*current;
        }
        if(sq_num==n){
            return current;
        }
        else{
            return prev;
        }
    }
}
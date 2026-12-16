class Solution {

    int digSum(int n){

        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }

        return sum;
    }
    public int largestInteger(int n, int s) {
        if(n==1 && s<=9) return s;

        int base=10;
        for(int i=1;i<n;i++){
            base*=10;
        }

        int max=base-1;

        for(int i=max;i>=0;i--){
            if(digSum(i)==s){
                return i;
            }
        }
        return -1;
    }
}
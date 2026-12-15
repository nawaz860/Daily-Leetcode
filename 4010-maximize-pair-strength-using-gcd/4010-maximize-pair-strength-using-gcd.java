class Solution {
        int gcd(int a, int b){

            while(b!=0){
                int temp=a%b;
                a=b;
                b=temp;
            }
            return a;
        }
    public long maxPairStrength(int[] nums) {

        long result=0;
        

        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){

                int gcdd=gcd(nums[i],nums[j]);
                result=Math.max(result,((long) nums[i]*nums[j])/((long) gcdd*gcdd));
            }
        }
        return result;
    }
}
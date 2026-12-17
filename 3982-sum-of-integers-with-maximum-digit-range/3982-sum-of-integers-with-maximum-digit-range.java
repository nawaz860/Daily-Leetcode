class Solution {

    int max(int n){
        int max1=Integer.MIN_VALUE;
        int min1=Integer.MAX_VALUE;

        while(n>0){
            int dig=n%10;
            max1=Math.max(max1,dig);
            min1=Math.min(min1,dig);
            n/=10;
        }

        return max1-min1;
    }
    public int maxDigitRange(int[] nums) {

        int result=0;

        int [] range= new int[nums.length];
        
        int maxRange=0;

        for(int i=0;i<nums.length;i++){
            maxRange=Math.max(maxRange,max(nums[i]));

            range[i]=max(nums[i]);
        }

        for(int i=0;i<nums.length;i++) if(range[i]==maxRange) result+=nums[i];

        return result;
    }
}
class Solution {
    public long maxProduct(int[] nums) {

        int  max1=0;
        int  max2=1;

        if (Math.abs(nums[max2]) > Math.abs(nums[max1])){
        max1=1;
        max2=0;
    }
        
        for(int i=2;i<nums.length;i++){
            if(Math.abs(nums[i])>Math.abs(nums[max1])){
                max2=max1;
                max1=i;
            } else if(Math.abs(nums[i])>Math.abs(nums[max2])){
                max2=i;
            }
        }

        long res=(long) nums[max1]*nums[max2];

        if(res<0) return res*100000L*-1;

        return res*100000;
    }
}
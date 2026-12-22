class Solution {
    public int minimumSwaps(int[] nums) {
        
        int countZeros=0;

        for(int i=0;i<nums.length;i++) if(nums[i]==0) countZeros++;

        for(int i=nums.length-countZeros;i<nums.length;i++) if(nums[i]==0) countZeros--;

        return countZeros;
    }
}
class Solution {
        int reverse(int n){
            int ans=0;

            while(n>0){
                ans=ans*10+(n%10);
                n/=10;
            }

            return ans;
        }
    public int findMirrorException(int[] nums) {
        
        HashSet<Integer> set= new HashSet<>();

        for(int n:nums) set.add(n);

        for(int n:nums){
            int rev=reverse(n);

            if(!set.contains(rev)) return n;
        }

        return -1;
    }
}
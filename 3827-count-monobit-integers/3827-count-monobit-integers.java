class Solution {
    public int countMonobit(int n) {
        
        int count=0;

        for(int i=0;i<=n;i++){

            String binary=Integer.toBinaryString(i);

            if(!binary.contains("0") || i==0) count++;
        }

        return count;
    }
}
class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {

        int result=-1;
        int val=Integer.MAX_VALUE;
        for(int i=0;i<capacity.length;i++){
            if(capacity[i]>=itemSize){
                if(capacity[i]<val){
                    val=capacity[i];
                    result=i;
                }
            }
        }

        return result;
    }
}
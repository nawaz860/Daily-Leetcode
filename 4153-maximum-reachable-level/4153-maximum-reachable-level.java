class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        int p=x;

        while(t>0 && p<100){

            if(p<70 && t>=fastRate){
                p++;
                t-=fastRate;
            }
            else if(p>=70 && t>=slowRate){
                p++;
                t-=slowRate;
            } 
            else break;
        }
        return p;
    }
}
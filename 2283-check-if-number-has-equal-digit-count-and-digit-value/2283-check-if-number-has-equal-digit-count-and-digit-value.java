class Solution {
    public boolean digitCount(String num) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<num.length();i++){
            
            int dig=num.charAt(i)-'0';

            map.put(dig,map.getOrDefault(dig,0)+1);
        }

        for(int i=0;i<num.length();i++){

            int dig=num.charAt(i)-'0';

            if(map.getOrDefault(i,0)!=dig) return false;

        }

        return true;
    }
}
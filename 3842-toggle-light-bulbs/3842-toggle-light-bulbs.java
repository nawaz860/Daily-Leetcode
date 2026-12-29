class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        HashMap<Integer,Integer> map= new HashMap<>();

        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }

        List<Integer> result= new ArrayList<>();

        for(int bulb:bulbs){
            if(!result.contains(bulb) && map.get(bulb)%2!=0) result.add(bulb);
        }
        
        Collections.sort(result);
        return result;
    }
}
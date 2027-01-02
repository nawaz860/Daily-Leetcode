class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) {
                int digit = s.charAt(i) - '0';

                if(!list.contains(digit)) {
                    list.add(digit);
                }
            }
        }

        if(list.size() < 2) return -1;

        int greatest = list.get(0);

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) > greatest) {
                greatest = list.get(i);
            }
        }

        list.remove(Integer.valueOf(greatest));

        int result = list.get(0);

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) > result) {
                result = list.get(i);
            }
        }

        return result;
    }
}
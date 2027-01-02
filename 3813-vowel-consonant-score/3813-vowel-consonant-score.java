class Solution {
    public int vowelConsonantScore(String s) {
        
        int v=0;
        int c=0;

        for(char ch:s.toCharArray()){
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                v++;
            } else if(ch!=' ' && !Character.isDigit(ch)) c++;
        }

        return c>0 ? v/c :0;
    }
}
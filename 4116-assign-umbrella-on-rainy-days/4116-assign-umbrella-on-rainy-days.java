class Solution {
    public String[] assignUmbrella(int[] rain) {

        String[] result = new String[rain.length];

        int alice = 0;
        int bob = 0;

        for (int i = 0; i < rain.length; i++) {
            if (rain[i] == 1) {
                if (i != rain.length - 1 && rain[i + 1] == 1) {
                    if (alice < bob) {
                        alice++;
                        result[i] = "Alice";
                    }
                    else if (bob < alice) {
                        bob++;
                        result[i] = "Bob";
                    }
                    else if (alice == bob) {
                        alice++;
                        result[i] = "Alice";
                    }
                } else {
                    bob++;
                    result[i] = "Bob";
                }
            } else result[i] = "None";
        }

        return result;
    }
}
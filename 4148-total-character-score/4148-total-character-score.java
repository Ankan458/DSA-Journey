class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int hash[] = new int[26];

        for(char ch : word.toCharArray()) {
            int a = ch - 'a';

            hash[a]++;
        }

        int ans = 0;

        for(int i = 0; i < limits.length; i++) {
            int a = chars.charAt(i) - 'a';

            ans += Math.min(hash[a], limits[i]);
        }

        return ans;
    }
}
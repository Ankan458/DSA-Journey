class Solution {
    public int maxDepth(String s) {
        int maxCount = 0, count = 0;

        for(char ch : s.toCharArray()) {
            if(ch == '(') {
                count++;
            }

            if(ch == ')') {
                count--;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}
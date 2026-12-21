class Solution {
    public String shortestPalindrome(String s) {
        if(s == null || s.length() == 0) {
            return s;
        }

        StringBuilder str = new StringBuilder();

        for(int i = s.length() - 1; i >= 0; i--) {
            str.append(s.charAt(i));
        }

        String rev = str.toString();

        for(int i = 0; i <= rev.length(); i++) {
            if(s.startsWith(rev.substring(i))) {
                return rev.substring(0, i) + s;
            }
        }

        return rev + s;
    }
}
class Solution {
    public boolean validPalindrome(String s) {
        int st = 0, end = s.length() - 1;

        while(st < end) {
            char sc = s.charAt(st);
            char ec = s.charAt(end);

            if(sc != ec) {
                return isPalin(s, st + 1, end) || isPalin(s, st, end - 1);
            } else {
                st++;
                end--;
            }
        }

        return true;
    }

    private boolean isPalin(String s, int st, int end) {
        while(st < end) {
            if(s.charAt(st) != s.charAt(end)) return false;

            st++;
            end--;
        }

        return true;
    }
}
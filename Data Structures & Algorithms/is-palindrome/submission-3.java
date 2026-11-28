class Solution {
    public boolean isPalindrome(String s) {
        int len = s.length();
        int l = 0;
        int r = len - 1;

        while (l < r) {
            char left = s.charAt(l);
            char right = s.charAt(r);
            while (l < r
                && !((left >= 'a' && left <= 'z') || (left >= 'A' && left <= 'Z')
                    || (left >= '0' && left <= '9'))) {
                l++;
                left = s.charAt(l);
            }
            while (l < r
                && !((right >= 'a' && right <= 'z') || (right >= 'A' && right <= 'Z')
                    || (right >= '0' && right <= '9'))) {
                r--;
                right = s.charAt(r);
            }

            if (Character.toLowerCase(left) != Character.toLowerCase(right))
                return false;
            l++;
            r--;
        }
        return true;
    }
}

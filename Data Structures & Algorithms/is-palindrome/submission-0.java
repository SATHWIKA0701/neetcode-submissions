class Solution {
    public boolean checkPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        String str = "";
        int n = s.length();
        int i = 0;
        while (i < n) {
            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
                char temp = (char)(s.charAt(i) + ('a' - 'A'));
                str += temp;
            }
            else if ((s.charAt(i) >= 'a' && s.charAt(i) <= 'z') ||
                     (s.charAt(i) >= '0' && s.charAt(i) <= '9')) {
                str += s.charAt(i);
            }

            i++;
        }
        return checkPalindrome(str);
    }
}

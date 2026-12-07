class Solution {
    public boolean validPalindrome(String s) {
        StringBuffer ans = new StringBuffer(s);
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (ans.charAt(i) != ans.charAt(j)) {

                ans.deleteCharAt(j);
                if (palindrome(ans.toString())) {
                    return true;
                }

                ans = new StringBuffer(s);
                ans.deleteCharAt(i);

                return palindrome(ans.toString());
            }

            i++;
            j--;
        }

        return true;
    }

    public boolean palindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}
class Solution {
    public String longestPalindrome(String s) {

        StringBuffer ans = new StringBuffer();

        for (int i = 0; i < s.length(); i++) {

            // Odd length
            int front = i;
            int back = i;

            while (front >= 0 && back < s.length()
                    && s.charAt(front) == s.charAt(back)) {

                if (back - front + 1 > ans.length()) {
                    ans = new StringBuffer(s.substring(front, back + 1));
                }

                front--;
                back++;
            }

            // Even length
            front = i;
            back = i + 1;

            while (front >= 0 && back < s.length()
                    && s.charAt(front) == s.charAt(back)) {

                if (back - front + 1 > ans.length()) {
                    ans = new StringBuffer(s.substring(front, back + 1));
                }

                front--;
                back++;
            }
        }

        return ans.toString();
    }
}
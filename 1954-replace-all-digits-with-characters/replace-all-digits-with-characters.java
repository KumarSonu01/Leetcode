class Solution {
    public String replaceDigits(String s) {
        StringBuilder result=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = s.charAt(i) - '0';
                char ch = (char)(s.charAt(i - 1) + digit);
                result.append(ch);
            }
            else{
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }
}
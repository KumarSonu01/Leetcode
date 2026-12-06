class Solution {
    public String resultingString(String s) {
        
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            ans.append(s.charAt(i));
            int n=ans.length();
            if(n>=2){
                int diff=Math.abs(ans.charAt(n-1)-ans.charAt(n-2));
                if(diff==1 || diff==25){
                    ans.delete(n-2,n);
                }
            }
        }
        return ans.toString();

    }
}
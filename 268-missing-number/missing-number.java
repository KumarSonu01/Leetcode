class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int actual_sum=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        for(int i=0;i<=nums.length;i++){
            actual_sum+=i;
        }
        
        int result=Math.abs(actual_sum-sum);
        return result;
    }
}
class Solution {
    public int missingNumber(int[] nums) {
        int max = (nums.length*(nums.length+1))/2;
        int sum=0;
        for (int n:nums)
        {
            sum+=n;
        }
        return max-sum;
        
    }
}
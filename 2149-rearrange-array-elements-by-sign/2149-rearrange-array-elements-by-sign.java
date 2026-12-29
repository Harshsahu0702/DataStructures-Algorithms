class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] positive = new int[nums.length];
        int[] negative = new int[nums.length];
        int p = 0, n = 0;

        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i]>0)
            {
                positive[p++]=nums[i];
            }
            else
            {
                negative[n++]=nums[i];
            }
        }
        int a=0;
        int b=0;

        for(int i = 0 ;i<nums.length;i++)
        {
            if(i%2==0)
            {
            nums[i]=positive[a];
            a++;
            }
            else{
            nums[i]=negative[b];
            b++;
            }
        }
        return nums;
    }
}
class Solution {
    public int longestOnes(int[] nums, int k) {
        int right=0;
        int left=0;
        int c=0;
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                c++;
            }
            while(c>k)
            {
                if(nums[left]==0)
                {
                    c--;
                }
                left++;
            }
            max=Math.max(max,right-left+1);
            right++;
        }
        return max;

    }
}
class Solution {
    public int dominantIndex(int[] nums) {
        int f = -1,s = -1,idx = -1;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(nums[i] > f)
            {
                s = f;
                f = nums[i];
                idx = i;
            }
            else if(nums[i] > s)
            {
                s = nums[i];
                
            }
        }
        if(f >= s * 2)
            return idx;
        return -1;
    }
}
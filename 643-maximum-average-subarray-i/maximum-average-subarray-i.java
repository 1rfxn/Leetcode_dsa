class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int res = 0;
        for(int i = 0 ; i < k ; i++)
        {
            res += nums[i];
        }
        int max = res;
        for(int i = k ; i < nums.length ; i++)
        {
            res -= nums[i - k];
            res += nums[i];
            if(res > max)
                max = res;
        }
        return (double)max / k;
    }
}
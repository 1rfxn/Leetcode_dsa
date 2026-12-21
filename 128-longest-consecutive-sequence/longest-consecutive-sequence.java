class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> s = new HashSet<>();
        for(int n : nums)
            s.add(n);
        int max = 0;
        for(int n : s)
        {
            if(!s.contains(n - 1))
            {
                int c = 1;
                int cur = n;
                while(s.contains(cur + 1))
                {
                    cur++;
                    c++;
                }
                max = Math.max(max, c);
            }
        }
        return max;
    }
}
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        for(int i = 1 ; i < triangle.size() ; i++)
        {
            for(int j = 0 ; j < triangle.get(i).size() ; j++)
            {
                int res = triangle.get(i).get(j);
                if(j == 0)
                    res += triangle.get(i - 1).get(j);
                else if(j == triangle.get(i).size() - 1)
                    res += triangle.get(i - 1).get(j - 1);
                else
                    res += Math.min(triangle.get(i - 1).get(j), triangle.get(i - 1).get(j - 1));
                triangle.get(i).set(j, res);
            }
        }
        return Collections.min(triangle.get(triangle.size() - 1));
    }
}
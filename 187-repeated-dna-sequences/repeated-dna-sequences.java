class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> res = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Set<String> rpt = new HashSet<>();
        for(int i = 0 ; i <= s.length() - 10 ; i++)
        {
            String str = s.substring(i, i + 10);
            if(seen.contains(str))
                rpt.add(str);
            else
                seen.add(str);
        }
        res.addAll(rpt);
        return res;
    } 
}
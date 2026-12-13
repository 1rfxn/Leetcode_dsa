class Solution {
    public int countSegments(String s) {
        int res = 0;
        s = s.trim();
        if(s.equals(""))
            return res;
        for(int i = 0 ; i < s.length() - 1 ; i++)
        {
            if(s.charAt(i) == ' ' && s.charAt(i + 1) != ' ')
                res++;
        }
        return res + 1;
    }
}
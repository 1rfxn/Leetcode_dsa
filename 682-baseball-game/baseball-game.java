class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> l = new Stack<>();
        for(int i = 0 ; i < operations.length ; i++)
        {
            if(operations[i].equals("C"))
                l.pop();
            else if(operations[i].equals("D"))
                l.push(l.peek() * 2);
            else if(operations[i].equals("+"))
            {
                int a = l.pop();
                int b = l.peek();
                l.push(a);
                l.push(a + b);
            }
            else
                l.push(Integer.parseInt(operations[i]));
        }
        int res = 0;
        while(!l.isEmpty())
        {
            res += l.pop();
        }
        return res;
    }
}
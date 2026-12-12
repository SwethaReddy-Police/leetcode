class Solution {
    public int largestRectangleArea(int[] h) {
         ArrayList<Integer>al=new ArrayList<>();
                Stack<Integer>st=new Stack<>();
                for(int i=0;i<h.length;i++)
                {
                    while(!st.isEmpty() && h[i]<=h[st.peek()])
                    {
                        st.pop();
                    }
                    if(st.isEmpty())
                    {
                        al.add(-1);
                    }
                    else
                    {
                        al.add(st.peek());
                    }
                    st.push(i);
                }
                ArrayList<Integer>al1=new ArrayList<>();
        Stack<Integer>st1=new Stack();
        for(int i=h.length-1;i>=0;i--)
        {
            while(!st1.isEmpty() && h[i]<=h[st1.peek()])
            {
                st1.pop();
            }
            if(st1.isEmpty())
            {
                al1.add(-1);
            }
            else
            {
                al1.add(st1.peek());
            }
            st1.push(i);
        }
        Collections.reverse(al1);
        for(int i=0;i<al1.size();i++)
        {
            if(al1.get(i)==-1)
            {
                al1.set(i,al1.size());
            }
        }
        int max=Integer.MIN_VALUE;
        int r;
        int l;
        int area;
        for(int i=0;i<h.length;i++)
        {
             r=al1.get(i);
              l=al.get(i);
             area=(r-l-1)*h[i];
             max=Math.max(area,max);

        }
    return max;
    }
}
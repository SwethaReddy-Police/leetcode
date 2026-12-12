class Solution {
    public int[] dailyTemperatures(int[] t) {
        Stack<Integer>st=new Stack<>();
        ArrayList<Integer>al=new ArrayList<>();
        for(int i=t.length-1;i>=0;i--)
        {
            while(!st.isEmpty() && t[st.peek()]<=t[i] )
            {
              st.pop();
            }
            if(st.isEmpty())
            {
                al.add(0);
            }
            else
            {
               al.add(st.peek()-i);
            }
            st.push(i);
        }
        Collections.reverse(al);
        int[] arr=new int[t.length];
        for(int i=0;i<t.length;i++)
        {
            arr[i]=al.get(i);
        }
        return arr;
    }
}
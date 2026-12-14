class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1)
        {
            char[] arr=s.toCharArray();
             Arrays.sort(arr);
             return new String(arr);
        }
        else
        {
            String ans=s;
            int n=s.length();
            s=s+s;
            int i=1;
           while(i<n)
           {
             String s2=s.substring(i,i+n);
             int comp=ans.compareTo(s2);
             if(comp>0)
             {
                ans=s2;
             }
             i++;
           }
           return ans;
        }
    }
}
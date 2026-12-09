class Solution {
    public String countAndSay(int n) {
        if(n==1)
        {
            return "1";
        }
        String s="1";
        for(int i=2;i<=n;i++)
        {
            int l=0;
            int r=0;
            int c=0;
            String ans="";
            while(r<s.length())
            {
                if(s.charAt(r)==s.charAt(l))
                {
                    r++;c++;
                }
                else
                {
                    ans=ans+c+s.charAt(l);
                    c=0;
                    l=r;
                }
            }
            ans=ans+c+s.charAt(l);
            s=ans;
                    }
                    return s;
    }
}
/*class Solution {
    public boolean backspaceCompare(String s, String t) {
       StringBuilder sb1=new StringBuilder(s);
       StringBuilder sb2=new StringBuilder(t);
       for(int i=s.length()-1;i>=0;i--)
       {
        if(s.charAt(i)=='#')
        {
            sb1.remove(s.charAt(i));
            if()
             sb1.remove(s.charAt(i-1));
        }
       }
        for(int i=t.length()-1;t>=0;t--)
       {
        if(s.charAt(i)=='#')
        {
            sb2.remove(t.charAt(i));
             sb2.remove(t.charAt(i-1));
        }
       }
       return sb1.toString().equals(sb2.toString());
    }
}*/
class Solution {
    public boolean backspaceCompare(String s, String t) {

        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        int skip = 0;

        for(int i = s.length()-1; i >= 0; i--) {
            if(s.charAt(i) == '#') {
                skip++;
            }
            else if(skip > 0) {
                skip--;
            }
            else {
                sb1.append(s.charAt(i));
            }
        }

        skip = 0;

        for(int i = t.length()-1; i >= 0; i--) {
            if(t.charAt(i) == '#') {
                skip++;
            }
            else if(skip > 0) {
                skip--;
            }
            else {
                sb2.append(t.charAt(i));
            }
        }

        return sb1.toString().equals(sb2.toString());
    }
}
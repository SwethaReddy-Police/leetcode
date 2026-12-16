class Solution {
   
    public int ladderLength(String s, String t, List<String> w) {

        HashSet<String> set = new HashSet<>(w);

        if(!set.contains(t))
        {
            return 0;
        }

        Queue<String> q = new LinkedList<>();
        q.add(s);
        set.remove(s);

        int ans = 1;

        while(!q.isEmpty())
        {
            int size = q.size();

            for(int i = 0; i < size; i++)
            {
                String curr = q.poll();

                if(curr.equals(t))
                {
                    return ans;
                }

                char arr[] = curr.toCharArray();

                for(int j = 0; j < arr.length; j++)
                {
                    char org = arr[j];

                    for(char ch = 'a'; ch <= 'z'; ch++)
                    {
                        if(ch == org)
                        {
                            continue;
                        }

                        arr[j] = ch;

                        String changed = new String(arr);

                        if(set.contains(changed))
                        {
                            q.add(changed);
                            set.remove(changed);
                        }
                    }

                    arr[j] = org;
                }
            }

            ans++;
        }

        return 0;
    }
}
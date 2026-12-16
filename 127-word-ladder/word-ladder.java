class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        if (!set.contains(endWord))
            return 0;
        Queue<String> q = new LinkedList<>();
        int ans = 0;
        q.add(beginWord);
        set.remove(beginWord);
        while (!q.isEmpty()) {
            int size = q.size();
            ans++;
            for (int i = 0; i < size; i++) {
                String curr = q.poll();
                if (curr.equals(endWord))
                    return ans;
                char arr[] = curr.toCharArray();
                for (int j = 0; j < arr.length; j++) {
                    char org = arr[j];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        arr[j] = ch;
                        String changed = new String(arr);
                        if (set.contains(changed)) {
                            q.add(changed);
                            set.remove(changed);
                        }
                    }

                    arr[j] = org;
                }
            }
        }

        return 0;
    }
}
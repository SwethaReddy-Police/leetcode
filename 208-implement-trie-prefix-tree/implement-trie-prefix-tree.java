class node {
    node child[];
    boolean end;
    node() {
        child = new node[26];
        end = false;
    }
}
class Trie {

    node root;

    public Trie() {
        root = new node();
    }

    public void insert(String s) {

        node curr = root;

        for(int i = 0; i < s.length(); i++) {

            int idx = s.charAt(i) - 'a';

            if(curr.child[idx] == null) {
                curr.child[idx] = new node();
            }

            curr = curr.child[idx];
        }

        curr.end = true;
    }

    public boolean search(String s) {

        node curr = root;

        for(int i = 0; i < s.length(); i++) {

            int idx = s.charAt(i) - 'a';

            if(curr.child[idx] == null) {
                return false;
            }

            curr = curr.child[idx];
        }

        return curr.end;
    }

    public boolean startsWith(String prefix) {

        node curr = root;

        for(int i = 0; i < prefix.length(); i++) {

            int idx = prefix.charAt(i) - 'a';

            if(curr.child[idx] == null) {
                return false;
            }

            curr = curr.child[idx];
        }

        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
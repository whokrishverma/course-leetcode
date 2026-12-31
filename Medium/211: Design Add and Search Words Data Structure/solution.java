
class WordDictionary {

    class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }

    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {

        Node curr = root;

        for (char ch : word.toCharArray()) {

            int idx = ch - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int index, Node curr) {

        if (index == word.length()) {
            return curr.isEnd;
        }

        char ch = word.charAt(index);

        if (ch == '.') {

            for (Node child : curr.children) {

                if (child != null &&
                    dfs(word, index + 1, child)) {
                    return true;
                }
            }

            return false;
        }

        int idx = ch - 'a';

        if (curr.children[idx] == null) {
            return false;
        }

        return dfs(word, index + 1, curr.children[idx]);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */
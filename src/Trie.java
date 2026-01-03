class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;

    TrieNode() {
        children = new TrieNode[26];
        isEndOfWord = false;
    }
}
class Trie {
    TrieNode root;

    Trie() {
        root = new TrieNode();
    }
    void insert(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEndOfWord = true;
    }
    boolean search(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return current.isEndOfWord;
    }
    boolean startsWith(String prefix) {
        TrieNode current = root;

        for (int i = 0; i < prefix.length(); i++) {
            int index = prefix.charAt(i) - 'a';

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return true;
    }
    boolean hasChildren(TrieNode node) {
        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null)
                return true;
        }
        return false;
    }
    boolean delete(TrieNode current, String word, int index) {

        if (index == word.length()) {

            // اگر کلمه وجود نداشت
            if (!current.isEndOfWord)
                return false;

            // پایان کلمه را حذف کن
            current.isEndOfWord = false;

            // اگر فرزندی ندارد، این نود قابل حذف است
            return !hasChildren(current);
        }

        int charIndex = word.charAt(index) - 'a';
        TrieNode node = current.children[charIndex];

        if (node == null)
            return false;

        boolean shouldDeleteCurrentNode =
                delete(node, word, index + 1);

        if (shouldDeleteCurrentNode) {
            current.children[charIndex] = null;


            return !current.isEndOfWord && !hasChildren(current);
        }

        return false;
    }
    //متد عمومی
    void delete(String word) {
        delete(root, word, 0);
    }
}
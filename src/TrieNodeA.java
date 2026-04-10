public class TrieNodeA {

    TrieNodeA[] children;
    boolean isEndOfWord;

    public TrieNodeA(boolean isEndOfWord)
    {
        this.isEndOfWord = isEndOfWord;
        children = new TrieNodeA[26];
    }

    public TrieNodeA()
    {
        this.isEndOfWord = false;
        this.children = new TrieNodeA[26];
    }

    public TrieNodeA[] getChildren() {
        return children;
    }

    public void setChildren(TrieNodeA[] children) {
        this.children = children;
    }

    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    public void setEndOfWord(boolean endOfWord) {
        isEndOfWord = endOfWord;
    }
}

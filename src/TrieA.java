public class TrieA {
    TrieNodeA root;

    public TrieA()
    {
        this.root = new TrieNodeA();
    }

    public void insert(String word)
    {
        TrieNodeA current = root;

        for(char c: word.toCharArray())
        {
            if(c < 'a' || c > 'z')
                throw new IllegalArgumentException("TrieA only accepts lowercase characters from a-z. Invalid character: '" + c + "'.");

            int idx = c - 'a';

            if(current.children[idx] == null)
                current.children[idx] = new TrieNodeA();

            current = current.children[idx];
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word)
    {
        TrieNodeA current = root;

        for(char c: word.toCharArray())
        {
            if(c < 'a' || c > 'z')
                throw new IllegalArgumentException("TrieA only accepts lowercase characters from a-z. Invalid character: '" + c + "'.");
            int idx = c - 'a';

            if(current.children[idx] == null)
                return false;

            current = current.children[idx];
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix)
    {
        TrieNodeA current = root;

        for(char c: prefix.toCharArray())
        {
            if(c < 'a' || c > 'z')
                throw new IllegalArgumentException("TrieA only accepts lowercase characters from a-z. Invalid character: '" + c + "'.");
            int idx = c - 'a';

            if(current.children[idx] == null)
                return false;

            current = current.children[idx];
        }
        return true;
    }
}

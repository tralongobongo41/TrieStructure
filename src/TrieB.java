import java.util.*;

public class TrieB {
    TrieNodeB root;

    public TrieB()
    {
        root = new TrieNodeB();
    }

    public void insert(String word)
    {
        TrieNodeB current = root;

        for(char c: word.toCharArray())
        {
            if(!Character.isLetterOrDigit(c))
                throw new IllegalArgumentException("Invalid character: '" + c + "'. Must be a letter or digit.");

            current.children.putIfAbsent(c, new TrieNodeB());
            current = current.children.get(c);
        }
        current.isEndOfWord = true;
    }

    public boolean search(String word)
    {
        TrieNodeB current = root;

        for(char c: word.toCharArray())
        {
            if(!current.children.containsKey(c))
                return false;

            current = current.children.get(c);
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix)
    {
        TrieNodeB current = root;

        for(char c: prefix.toCharArray())
        {
            if(!current.children.containsKey(c))
                return false;

            current = current.children.get(c);
        }
        return current.isEndOfWord;
    }
}

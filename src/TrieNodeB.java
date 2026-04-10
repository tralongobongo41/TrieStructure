import java.util.*;

public class TrieNodeB {
    private Map<Character, TrieNodeB> children;
    private boolean isEndOfWord;

    public TrieNodeB()
    {
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }

}

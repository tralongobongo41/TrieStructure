import java.util.*;

public class TrieNodeB {
    Map<Character, TrieNodeB> children;
    boolean isEndOfWord;

    public TrieNodeB()
    {
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }

}

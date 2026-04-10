import java.util.Scanner;

public class Main {
    public static void Main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        TrieA trieA = new TrieA();
        for(String s: new String[]{"app", "apple", "application", "bat", "batman", "cat"})
            trieA.insert(s);


        TrieB trieB = new TrieB();
        for(String s: new String[]{"Apple", "apple", "App", "Batman99", "CAT", "cat", "R2D2"})
            trieB.insert(s);
    }
}

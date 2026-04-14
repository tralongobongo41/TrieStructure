import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;
import java.util.*;

public class Main
{
    public static void Main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        TrieA trieA = new TrieA();
        for(String s: new String[]{"app", "apple", "application", "bat", "batman", "cat"})
            trieA.insert(s);


        TrieB trieB = new TrieB();
        for(String s: new String[]{"Apple", "apple", "App", "Batman99", "CAT", "cat", "R2D2"})
            trieB.insert(s);



        while(true)
        {
            System.out.println("\n--- Autocomplete Dictionary Engine ---");
            System.out.print("Which trie? (A = lowercase only, B = alphanumeric, 0 = exit): ");

            String trieChoice = scanner.next().toUpperCase();

            if(trieChoice.equals("0"))
                break;

            if(trieChoice.equals("A"))
                handleTrieMenu(scanner, trieA, "TrieA");
            else if(trieChoice.equals("B"))
                handleTrieMenu(scanner, trieB, "TrieB");
            else
                System.out.println("Invalid");


        }
    }

    private static void handleTrieMenu(Scanner scanner, Object trie, String name)
    {
        System.out.println("Words loaded into " + name + ".");

        while(true)
        {
            System.out.println("\n1. Search exact word");
            System.out.println("2. Search prefix");
            System.out.println("0. Back");
            System.out.print("\nChoice: ");

            int choice = scanner.nextInt();

            if(choice == 0)
                return;


            String prompt;

            if(choice == 1)
                prompt = "Enter word: ";
            else if(choice == 2)
                prompt = "Enter prefix: ";
            else
            {
                System.out.println("Invalid input. Try again.");
                handleTrieMenu(scanner, trie, name);
                return;
            }

            System.out.print(prompt);
            String input = scanner.next();


            try
            {
                boolean result;

                if(name.equals("TrieA"))
                {
                    TrieA trieA = (TrieA) trie;

                    if(choice == 1)
                    {
                        result = trieA.search(input);
                    }
                    else
                    {
                        result = trieA.startsWith(input);
                    }
                }
                else
                {
                    TrieB trieB = (TrieB) trie;

                    if(choice == 1)
                    {
                        result = trieB.search(input);
                    }
                    else
                    {
                        result = trieB.startsWith(input);
                    }
                }
            }
            catch(IllegalArgumentException e)
            {
                String reasonForError;
                if(name.equals("TrieA"))
                    reasonForError = "TrieA only accepts lowercase letters a-z.";
                else
                    reasonForError = "TrieB only accepts digits (no symbols or spaces).";


                System.out.println("> [" + name +  "] Invalid input - " + reasonForError);
            }



        }
    }
}

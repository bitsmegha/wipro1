import java.util.*;

public class StrPosition {
    public static void main(String[] args) {

        String s = "Video provides a powerful way to help you prove your point";
        String[] words = s.split(" ");
        Scanner sc = new Scanner(System.in);
	 String pos;

        
                       
        sc.nextLine();
        System.out.print("\n3. Enter position to check: ");
        pos = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter word: ");
        String check = sc.nextLine();

        if (pos >= 1 && pos <= words.length) {
            if (words[pos - 1].equalsIgnoreCase(check))
                System.out.println("Matched");
            else
                System.out.println("Not Matched");
        }
}
}

        
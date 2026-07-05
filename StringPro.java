import java.util.*;

public class StringPro {
    public static void main(String[] args) {

        String s = "Video provides a powerful way to help you prove your point";
        String[] words = s.split(" ");
        Scanner sc = new Scanner(System.in);

        
                System.out.print("\n2. Enter position to print word: ");
        int pos = sc.nextInt();
        if (pos >= 1 && pos <= words.length)
            System.out.println("Word: " + words[pos - 1]);
        else
            System.out.println("Invalid Position");
   }
}

       
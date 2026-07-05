import java.util.*;
 
public class EvenLen {
    public static void main(String[] args) {

        String s = "Video provides a powerful way to help you prove your point";
        String[] words = s.split(" ");
        Scanner sc = new Scanner(System.in);

        
                       
        
                System.out.println("\n6. Even length words:");
        for (String w : words) {
            if (w.length() % 2 == 0)
                System.out.println(w);
        }
}
}
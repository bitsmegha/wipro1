import java.util.*;

public class Size {
    public static void main(String[] args) {

        String s = "Video provides a powerful way to help you prove your point";
        String[] words = s.split(" ");
        Scanner sc = new Scanner(System.in);

        
                       
                System.out.print("\n4. Enter size: ");
        int size = sc.nextInt();

        System.out.println("Words of size " + size + ":");
        for (String w : words) {
            if (w.length() == size)
                System.out.println(w);
        }
}
}
       
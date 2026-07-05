import java.util.*;

public class StrMLR{
    public static void main(String[] args) {

        String s = "Video provides a powerful way to help you prove your point";
        String[] words = s.split(" ");
        Scanner sc = new Scanner(System.in);

        
                       
       
        String str = "Java Programming Language";
        String[] arr = str.split(" ");

        System.out.println("\n7. Left, Middle, Right words:");
        if (arr.length == 3) {
            System.out.println("Left   : " + arr[0]);
            System.out.println("Middle : " + arr[1]);
            System.out.println("Right  : " + arr[2]);
        } else {
            System.out.println("Not a 3-word string");
        }

        sc.close();
    }
}
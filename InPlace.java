public class InPlace {
    public static void main(String[] args) {
        String str = "Maggie Kushi dabbaDivya";
        String[] words = str.split(" ");

        for (String s: words) {
            for (int i = s.length()-1; i >= 0; i--) {
                System.out.print(s.charAt(i));
            }
            System.out.print(" ");
        }
    }
}
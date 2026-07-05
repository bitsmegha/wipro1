public class StringOpe {
    public static void main(String[] args) {

        String str = "ABCDEfghij";

        // Uppercase
        System.out.println("Original String : " + str);
        System.out.println("Uppercase       : " + str.toUpperCase());

        // Lowercase
        System.out.println("Lowercase       : " + str.toLowerCase());

        // Vice Versa (Toggle Case)
        String toggle = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isUpperCase(ch))
                toggle += Character.toLowerCase(ch);
            else if (Character.isLowerCase(ch))
                toggle += Character.toUpperCase(ch);
            else
                toggle += ch;
        }
        System.out.println("Vice Versa      : " + toggle);

        // Reverse String
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }
        System.out.println("Reverse         : " + reverse);
    }
}
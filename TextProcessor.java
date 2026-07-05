public class TextProcessor {

    public static void main(String[] args) {

        String text = "Video provides a powerful way to help you prove";

        String[] words = text.split(" ");

        System.out.println("Length of each word:");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i] + " = " + words[i].length());
        }
    }
}
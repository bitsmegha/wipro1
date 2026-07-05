public class Mean {
    public static void main(String[] args) {

        int B[] = {1, 4, 7, 9, 5, 2, 1, 8, 9, 1, 2};

        int sum = 0;

        for (int i = 0; i < B.length; i++) {
            sum += B[i];
        }

        double mean = (double) sum / B.length;

        System.out.println("Sum = " + sum);
        System.out.println("Mean = " + mean);
    }
}
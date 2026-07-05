public class PosNegZero {
    public static void main(String[] args) {

        int[] a={0,1,-2,8,0,12,-3,5};

        System.out.print("Positive: ");
        for(int x:a)
            if(x>0)
                System.out.print(x+" ");

        System.out.print("\nNegative: ");
        for(int x:a)
            if(x<0)
                System.out.print(x+" ");

        System.out.print("\nZeros: ");
        for(int x:a)
            if(x==0)
                System.out.print(x+" ");
    }
}
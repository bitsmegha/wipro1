public class Henry {
    public static void main(String[] args) {

        int[] a = {1,2,3,4,5,6,7,1,2,3};

        int max = a[0];
        int index = 0;
        boolean duplicate = false;

        for(int i=1;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
                index=i;
                duplicate=false;
            }
            else if(a[i]==max){
                duplicate=true;
            }
        }

        if(duplicate)
            System.out.println("No Henry");
        else
            System.out.println(index);
    }
}
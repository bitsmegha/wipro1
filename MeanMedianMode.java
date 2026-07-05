import java.util.*;

public class MeanMedianMode {
    public static void main(String[] args) {

        int[] a={1,4,7,9,5,2,1,8,9,1,2};

        double sum=0;
        for(int x:a)
            sum+=x;

        System.out.println("Mean = "+sum/a.length);

        Arrays.sort(a);

        if(a.length%2==0)
            System.out.println("Median = "+(a[a.length/2]+a[a.length/2-1])/2.0);
        else
            System.out.println("Median = "+a[a.length/2]);

        int mode=a[0],maxCount=0;

        for(int i=0;i<a.length;i++){
            int count=1;
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j])
                    count++;
            }
            if(count>maxCount){
                maxCount=count;
                mode=a[i];
            }
        }

        System.out.println("Mode = "+mode);
    }
}
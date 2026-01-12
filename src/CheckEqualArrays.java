import java.util.Arrays;
import java.util.Scanner;

public class CheckEqualArrays {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] arr1=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=scan.nextInt();
        }
        int m= scan.nextInt();
        int[] arr2=new int[m];
        for(int i=0;i<m;i++){
            arr2[i]=scan.nextInt();
        }

        if(arr1.length!=arr2.length){
            System.out.println("false");
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]!=arr2[i]){
                System.out.println("false");
            }
        }
        System.out.println("true");;

    }
}

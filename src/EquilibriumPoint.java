import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class EquilibriumPoint {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]=scan.nextInt();
        }
       int totalSum=0,left=0;
        for(int num: ar){
            totalSum+=num;
        }
        for (int i=0;i< ar.length;i++){
            int right=totalSum-left-ar[i];

            if(right==left) {
                System.out.println(i + 1);
            }
            else {
                System.out.println("-1");
            }
            left+=ar[i];
        }



    }
}

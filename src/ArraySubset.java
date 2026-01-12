import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ArraySubset {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        int[] a1=new int[n];
        for(int i=0;i<n;i++){
            a1[i]=scan.nextInt();
        }
        int m= scan.nextInt();
        int[] a2=new int[m];
        for(int i=0;i<m;i++){
            a2[i]=scan.nextInt();
        }
        Arrays.sort(a1);
        Arrays.sort(a2);
        int i=0,j=0;
        while(i<n && j<m){
            if (a1[i] == a2[j]) {
                j++;
            }
            i++;
        }
        if(j==m){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }
    }
}

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Sort0s1s2s {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]=scan.nextInt();
        }
        int l=0,m=0,h=ar.length-1;
        while(m<=h){
            switch (ar[m]){
                case 0:
                    swap(ar,l,m);
                    l++;
                    m++;
                    break;
                case 1:
                    m++;
                    break;
                case 2:
                    swap(ar,m,h);
                    h--;
                    break;
            }
        }

        for(int i=0;i< ar.length;i++){
            System.out.print(ar[i]+" ");
        }
    }
    private static void swap(int[] ar, int s, int w){
        int t=ar[s];
        ar[s]=ar[w];
        ar[w]=t;
    }
}

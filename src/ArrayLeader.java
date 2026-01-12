import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class ArrayLeader {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]=scan.nextInt();
        }
        ArrayList<Integer> list=new ArrayList<>();
        int maValue=Integer.MIN_VALUE;

        for(int i=s-1;i>=0;i--){
            if(ar[i]>=maValue){
                list.add(ar[i]);
                maValue=ar[i];
            }
        }
        Collections.sort(list, Collections.reverseOrder());
        System.out.print(list);

    }
}

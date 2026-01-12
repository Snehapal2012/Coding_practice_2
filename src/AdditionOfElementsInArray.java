import java.util.ArrayList;
import java.util.Scanner;

public class AdditionOfElementsInArray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        int sum=ar.stream().reduce(0,(a,b)->a+b);
        System.out.println(sum);
    }
}

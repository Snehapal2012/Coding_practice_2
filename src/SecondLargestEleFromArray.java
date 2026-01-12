import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class SecondLargestEleFromArray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        Integer ele=ar.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(ele);
    }
}

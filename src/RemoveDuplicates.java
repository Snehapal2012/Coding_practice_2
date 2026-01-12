import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<s;i++){
            arr.add(scan.nextInt());
        }
        List<Integer> list= arr.stream().distinct().toList();
        System.out.println(list);
    }
}

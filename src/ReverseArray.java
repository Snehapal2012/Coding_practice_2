import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        List<Integer> list=ar.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(list);
    }
}

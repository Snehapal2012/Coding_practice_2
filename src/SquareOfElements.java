import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SquareOfElements {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        List<Integer> list=ar.stream().map(i->i*i).toList();
        System.out.println(list);
    }
}

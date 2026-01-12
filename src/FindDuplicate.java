import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicate {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s =scan.nextInt();
        ArrayList<Integer> ar=new ArrayList<>();
        //taking user input for array
        for(int i=0;i<s;i++){
            ar.add(scan.nextInt());
        }
        //taking unique set to check the if elements which are not unique
        Set<Integer> unique=new HashSet<>();
        //here !unique.add(i) means which are not unique already present in the set
        Set<Integer> duplicates=ar.stream().filter(i->!unique.add(i)).collect(Collectors.toSet());
        System.out.println(duplicates);
    }
}

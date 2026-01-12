import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class StringsStartWthNumber {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        ArrayList<String> ar=new ArrayList<>();
        for(int i=0;i<s;i++){
            ar.add(scan.next());
        }
        ar.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);
    }
}

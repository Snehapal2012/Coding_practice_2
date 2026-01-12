import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ReverseEachWordInString {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        String reverse= Arrays.stream(str.split(" ")).map(i->new StringBuffer(i).reverse()).collect(Collectors.joining(" "));
        System.out.println(reverse);
    }
}

import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SumOfAllDigits {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s=scan.nextInt();
        int sum= Stream.of(String.valueOf(s).split("")).
                collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sum);

    }
}

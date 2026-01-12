import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Anagram {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String s1= scan.nextLine();
        String s2=scan.nextLine();

        s1=Stream.of(s1.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
        s2=Stream.of(s2.split("")).map(String::toUpperCase).sorted().collect(Collectors.joining());
        if(s1.equals(s2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not anagram");
        }
    }
}

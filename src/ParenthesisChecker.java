import java.util.Scanner;

public class ParenthesisChecker {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String str=scan.next();
        char[] ch=str.toCharArray();
        if(ch.length%2!=0){
            System.out.println("False");
        }
        else{
            int i=0;
            int c=0;
            while(i<ch.length){
                if(ch[i]!=ch[ch.length-i-1]){
                    c++;
                }
                i++;
            }
            if(c==0) System.out.println("True");
            else System.out.println("False");
        }
    }
}

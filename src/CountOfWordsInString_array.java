import java.util.Scanner;

public class CountOfWordsInString_array {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String str=scanner.nextLine();
        int ar=1;
        char[] ch=str.toCharArray();
        for(int i=0;i<str.length();i++){
            if(ch[i]==' '){
                ar++;
            }
        }

            System.out.println("count of words "+ar);

    }
}

import java.util.Scanner;

public class FrequencyOfCharInString_array {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        char[] ch=str.toLowerCase().toCharArray();
        int[] ar=new int[str.length()];
        for(int i=0;i<str.length();i++){
            ar[i]=1;
            for(int j=i+1;j<str.length();j++){
                if(ch[i]==ch[j]){
                    ar[i]++;
                    ch[j]='o';
                }
            }
        }
        for(int i=0;i<str.length();i++){
            if(ch[i]!=' ' && ch[i]!='o'){
                System.out.println(ch[i]+"="+ar[i]);
            }

        }
    }
}

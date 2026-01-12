import java.util.Scanner;

public class PeakElement {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] arr=new int[s];
        for(int i=0;i<s;i++){
            arr[i]=scan.nextInt();
        }
        int ans = 0;
        for(int i=0;i<s-1;i++){
            if(arr[i]<=arr[i+1]){
                ans=1;
            }
            else ans=0;
        }
        System.out.println(ans);
    }
}

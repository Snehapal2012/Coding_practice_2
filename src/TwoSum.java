import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] arr=new int[s];
        for(int i=0;i<s;i++){
            arr[i]=scan.nextInt();
        }
        int a1[]=new int[2];
        int target=scan.nextInt();
       for(int i=0;i<s-1;i++){
           for(int j=i+1;j<s;j++){
               if(arr[i]+arr[j]==target){
                   a1[0]=i;
                   a1[1]=j;
                   break;
               }
           }
       }
       for(int i=0;i<2;i++){
           System.out.print(a1[i]+" ");
       }

    }
}

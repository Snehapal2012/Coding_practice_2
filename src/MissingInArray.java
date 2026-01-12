import java.util.*;

public class MissingInArray {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] arr=new int[s];
        for(int i=0;i<s;i++){
            arr[i]=scan.nextInt();
        }
     //   int t=0;
//       for(int i=0;i<arr.length-1;i++){
//           for(int j=i+1;j<arr.length;j++){
//               if(arr[i]>arr[j]){
//                  t=arr[j];
//                  arr[j]=arr[i];
//                  arr[i]=t;
//               }
//           }
  //     }
       Arrays.sort(arr);
       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");}
       int g=1,result=0;

       for (int i=0;i<arr.length;i++){
            if(arr[i]==g){
                g++;
            }result=g;
        }
        System.out.println("Missing number is: "+result);
    }
}

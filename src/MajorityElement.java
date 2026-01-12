import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] arr=new int[s];
        for(int i=0;i<s;i++){
            arr[i]=scan.nextInt();
        }
        int count=0, candidate=-1;
        for(int i=0;i<arr.length;i++){
                if(count==0){
                    candidate=arr[i];
                    }
                count+=(candidate==arr[i])? 1:-1;
            System.out.println("count: "+count+" candidate: "+candidate);
                }
        count=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==candidate){
                count++;
            }
        }
        if(count> arr.length/2){
            System.out.println(candidate);
        }else System.out.println("-1");
    }
}

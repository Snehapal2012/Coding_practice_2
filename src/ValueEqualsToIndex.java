import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ValueEqualsToIndex {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s=scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]= scan.nextInt();
        }
        List<Integer> nums=new ArrayList<>();
        for(int i=0;i<s;i++){
            nums.add(ar[i]);
        }
        List<Integer> r=new ArrayList<>();
        for(int i=0;i<nums.size();i++){
            if(nums.get(i)==(i+1)){
              r.add(i+1);
            }
        }
        System.out.println(r);
    }
}

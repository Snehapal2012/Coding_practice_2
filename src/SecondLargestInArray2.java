import java.util.*;

public class SecondLargestInArray2 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]=scan.nextInt();
        }
       Set<Integer> set=new HashSet<>();
        for(int num: ar){
            set.add(num);
        }
        ArrayList<Integer> list=new ArrayList<>(set);
        if(list.stream().count()<2)
            System.out.println("-1");
        else
            System.out.println(list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst());
    }
}

import java.util.*;
import java.util.stream.Collectors;

public class FindDuplicate2 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int s= scan.nextInt();
        int[] ar=new int[s];
        for(int i=0;i<s;i++){
            ar[i]=scan.nextInt();
        }
        Arrays.sort(ar);
        Set<Integer> unique= new HashSet<>();
        Set<Integer> duplicate=new HashSet<>();
        for(int num: ar){
            if(!unique.add(num)){
                duplicate.add(num);
            }
        }
       ArrayList<Integer> list= new ArrayList<>(duplicate);
        Collections.sort(list);
        System.out.println(list);

    }
}

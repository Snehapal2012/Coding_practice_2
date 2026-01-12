import java.util.Scanner;

public class Directions {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int s= scan.nextInt();
        if(s%4==0){
            System.out.println("West");
        } else if (s%4==1) {
            System.out.println("North");
        } else if(s%4==2){
            System.out.println("East");
        }else System.out.println("South");
    }
}

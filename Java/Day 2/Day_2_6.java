
import java.util.Scanner;

public class Day_2_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in );
        System.out.println("Enter your First No : ");
        int x = sc.nextInt();
        System.out.println("Enter Your Second No : ");
        int y = sc.nextInt();
        int sum = x+y;
        int sub = x-y;
        int mul = x*y;
        System.out.println("Sum of these No : " + sum);
        System.out.println("Subtraction of these No : " + sub);
        System.out.println("Multiplication of these No : " + mul);


    }
    
}

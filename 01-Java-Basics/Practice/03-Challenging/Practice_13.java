// Interchange two integer values without declaring a temporary variable. Use arithmetic operators and assume small integers.
import java.util.*;
public class Practice_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 'a' : ");
        int a = sc.nextInt();
        System.out.print("Enter 'b' : ");
        int b = sc.nextInt();

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("a = "+a+" and b = "+b);
    }
}
// Take two integer variables and interchange their values using a third variable.
import java.util.*;
public class Practice_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 'a' value : ");
        int a = sc.nextInt();
        System.out.print("Enter 'b' value : ");
        int b = sc.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("a = "+a+" and b = "+b);
    }
}
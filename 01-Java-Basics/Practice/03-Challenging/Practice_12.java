// Take a positive four-digit integer and calculate the sum of its individual digits without using loops or strings.
import java.util.*;
public class Practice_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        int sum;

        sum = number%10;

        number = number/10;
        sum = sum + (number%10);
        
        number = number/10;
        sum = sum + (number%10);

        number = number/10;
        sum = sum + (number%10);

        System.out.println("Sum of digits : "+sum);
    }
}
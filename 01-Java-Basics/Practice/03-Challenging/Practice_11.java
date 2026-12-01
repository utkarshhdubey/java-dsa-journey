// Take a positive three-digit integer and reverse its digits using only arithmetic operators.
import java.util.*;
public class Practice_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        
        int reverse;
        
        reverse = (number%10);
        number = (number/10);

        reverse = (reverse*10) + (number%10);
        number = (number/10);

        reverse = (reverse*10) + (number%10);

        System.out.println("Reverse : "+reverse);
    }
}
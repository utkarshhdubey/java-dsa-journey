// code to calculate sum of two numbers based on user input
import java.util.*;
public class Sum_UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num_1 = sc.nextInt();
        System.out.print("Enter number : ");
        int num_2 = sc.nextInt();

        int sum = (num_1 + num_2);
        System.out.println("Sum : "+sum);
    }
}
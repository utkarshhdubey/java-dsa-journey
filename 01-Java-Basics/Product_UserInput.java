// code to calulate product of two numbers using user input
import java.util.*;
public class Product_UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num_1 = sc.nextInt();
        System.out.print("Enter number : ");
        int num_2 = sc.nextInt();

        int product = (num_1 * num_2);
        System.out.println("Product : "+product);
    }
}
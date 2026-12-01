//Take three integers as input and print their sum.
import java.util.*;
public class Practice_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num_1 = sc.nextInt();
        System.out.print("Enter number : ");
        int num_2 = sc.nextInt();
        System.out.print("Enter number : ");
        int num_3 = sc.nextInt();

        int sum = (num_1 + num_2 + num_3);
        System.out.println("Sum : "+sum);
    }
}
// Take a positive integer amount in rupees and break it into ₹500, ₹200, ₹100, ₹50, ₹20, ₹10 and ₹1 denominations, using larger denominations first.
import java.util.*;
public class Practice_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount : ");
        int amount = sc.nextInt();

        System.out.println((amount/500)+" * Rs.500 note required.");
        amount = (amount%500);

        System.out.println((amount/200)+" * Rs.200 note requied.");
        amount = (amount%200);

        System.out.println((amount/100)+" * Rs.100 note required.");
        amount = (amount%100);

        System.out.println((amount/50)+" * Rs.50 note required.");
        amount = (amount%50);

        System.out.println((amount/20)+" * Rs.20 note required.");
        amount = (amount%20);

        System.out.println((amount/10)+" * Rs.10 note required.");
        amount = (amount%10);

        System.out.println(amount+" * Rs.1 note required.");
    }
}
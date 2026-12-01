// Take principal amount, annual interest rate and time in years. Calculate simple interest and the final amount.
import java.util.*;
public class Practice_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount : ");
        int principal = sc.nextInt();
        System.out.print("Enter rate of interest : ");
        float rate = sc.nextFloat();
        System.out.print("Enter time(in years) : ");
        int time = sc.nextInt();

        float SI = (principal * rate * time) /100 ;
        System.out.println("Simple interset : "+SI);

        float final_amount = (principal + SI);
        System.out.print("Final Amount : "+final_amount);
    }
}
// Take a basic salary. Calculate HRA (20% of basic), DA (10% of basic), gross salary, PF deduction (12% of basic) and final net salary.
import java.util.*;
public class Practice_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic pay : ");
        float basic_sal = sc.nextFloat();

        float HRA = (0.2f * basic_sal);
        float DA = (0.1f * basic_sal);
        float gross_sal = basic_sal + HRA + DA;
        System.out.println("Gross Salary : "+gross_sal);

        float pf = (0.12f * basic_sal);
        System.out.println("PF deduction : "+pf);

        float net_sal = (gross_sal - pf);
        System.out.println("Final Net Salary : "+net_sal);
    }
}
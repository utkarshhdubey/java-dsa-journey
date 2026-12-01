// Take marks in five subjects, each out of 100. Calculate total marks, average and percentage.
import java.util.*;
public class Practice_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter physics mark : ");
        float Physics = sc.nextFloat();
        System.out.print("Enter chemistry mark : ");
        float Chemistry = sc.nextFloat();
        System.out.print("Enter maths mark : ");
        float Maths = sc.nextFloat();
        System.out.print("Enter english mark : ");
        float English = sc.nextFloat();
        System.out.print("Enter IP mark : ");
        float IP = sc.nextFloat();

        float total_marks = (Physics + Chemistry + Maths + English + IP);
        System.out.println("Total marks : "+total_marks);
        
        float average = (total_marks / 5);
        System.out.println("Average : "+average);
        System.out.println("Percentage : "+average+"%");
    }
}
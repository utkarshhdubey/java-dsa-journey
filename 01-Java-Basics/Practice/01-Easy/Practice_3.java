//Take the length and breadth of a rectangle as input. Calculate its area and perimeter.
import java.util.*;
public class Practice_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length : ");
        int length = sc.nextInt();
        System.out.print("ENter breadth : ");
        int breadth = sc.nextInt();

        int area = (length * breadth);
        System.out.println("Area : "+area);

        int perimeter = 2* (length + breadth);
        System.out.print("Perimeter : "+perimeter);
    }
}
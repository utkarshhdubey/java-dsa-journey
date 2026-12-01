// code to convert charcter to its ASCII value
import java.util.*;
public class  Practice_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character : ");
        char alpha = sc.next().charAt(0);
        int ascii = (int)alpha;
        System.out.println("ASCII value : "+ascii);
    }
}
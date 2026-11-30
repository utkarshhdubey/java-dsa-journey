// code to convert charcter to its ASCII value
import java.util.*;
public class  ascii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter character : ");
        char alpha = sc.next().charAt(0);
        int ascii = alpha;
        System.out.println("ASCII value : "+ascii);
    }
}
// Take the prices of three products. Calculate the subtotal, 18% GST and final payable amount.
import java.util.*;
public class Practice_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter pen's price : ");
        float pen = sc.nextFloat();
        System.out.print("Enter pencil's price : ");
        float pencil = sc.nextFloat();
        System.out.print("Enter eraser's price : ");
        float eraser = sc.nextFloat();

        float sub_total = (pen + pencil + eraser);
        System.out.println("Bill (excluding GST) : "+sub_total);

        float gst = (sub_total * 0.18f);
        System.out.println("GST : "+gst);
        
        float final_bill = (sub_total + gst);
        System.out.println("Total payable bill : "+final_bill);
    }
}
//Convert a temperature from Celsius to Fahrenheit. Preserve decimal precision.
import java.util.*;
public class Practice_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperater(in celcius) : ");
        float celcius = sc.nextFloat();

        float fahrenheit = (celcius * 9/5) + 32;
        System.out.println("Converted temperature : "+fahrenheit);
    }
}
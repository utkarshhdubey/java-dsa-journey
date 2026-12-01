// Take a total number of seconds and convert it into hours, minutes and remaining seconds.
import java.util.*;
public class Practice_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter time(in seconds) : ");
        int seconds = sc.nextInt(); 
        int sec = seconds;

        int hour = (seconds/3600);
        seconds = (seconds%3600);

        int minutes = (seconds/60);
        seconds = (seconds%60);

        System.out.println(sec+" seconds = "+hour+" hours, "+minutes+" minutes and "+seconds+" seconds.");
    }
}
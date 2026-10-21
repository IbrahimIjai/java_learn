
import java.util.Scanner;

public class Orwell {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        
        System.out.println("Give speed:");

        int numm = Integer.valueOf(scan.nextLine());

        if (numm == 1984) {
            System.out.println("Orwell");
        }
    }
}

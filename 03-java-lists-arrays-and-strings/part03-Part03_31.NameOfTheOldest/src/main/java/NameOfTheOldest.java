
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int oldestAge = -1;
        String oldestName = "";

        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }

            String[] parts = line.split(",");
            int age = Integer.parseInt(parts[1].trim());

            if (age > oldestAge) {
                oldestAge = age;
                oldestName = parts[0].trim();
            }
        }

        System.out.println("Name of the oldest: " + oldestName);
    }
}

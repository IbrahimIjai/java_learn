
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String longestName = "";
        int count = 0;
        double totalBirthYears = 0;

        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }

            String[] parts = line.split(",");
            String name = parts[0].trim();
            int birthYear = Integer.parseInt(parts[1].trim());

            if (name.length() > longestName.length()) {
                longestName = name;
            }

            totalBirthYears += birthYear;
            count++;
        }

        System.out.println("Longest name: " + longestName);
        System.out.println("Average of the birth years: " + totalBirthYears / count);


    }
}

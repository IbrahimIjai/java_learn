
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }

            String[] words = line.split("\\s+");
            for (String word : words) {
                if (!word.isEmpty()) {
                    System.out.println(word);
                }
            }
        }

    }
}

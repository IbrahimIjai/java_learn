
import java.util.Scanner;

public class Story {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("I will tell you a story, but I need some information first.");
        System.out.println("What is the main character called?");

        String main_char = reader.nextLine();

        System.out.println("What is their job?");

        String char_job = reader.nextLine();

        System.out.println("Here is the story:");
        System.out.println("Once upon a time there was " + main_char + ", who was " + char_job + ".");
        System.out.println("On the way to work, "+ main_char +" reflected on life.");

        System.out.println("Perhaps " + main_char + " will not be " + char_job + " forever.");

    }
}

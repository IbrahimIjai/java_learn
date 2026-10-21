
public class AdvancedAstrology {

    // Part 1: prints stars, then moves to a new line
    public static void printStars(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }

    // Part 1: prints spaces, stays on the same line
    public static void printSpaces(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print(" ");
        }
    }

    // Part 2: right-leaning triangle
    public static void printTriangle(int size) {
        for (int i = 1; i <= size; i++) {
            printSpaces(size - i);
            printStars(i);
        }
    }

    // Part 3: Christmas tree
    public static void christmasTree(int height) {
        // the tree
        for (int i = 1; i <= height; i++) {
            printSpaces(height - i);
            printStars(i + i - 1);
        }

        // the base: two rows of 3 stars
        for (int i = 0; i < 2; i++) {
            printSpaces(height - 2);
            printStars(3);
        }
    }
    public static void main(String[] args) {
        // The tests are not checking the main, so you can modify it freely.

        printTriangle(5);
        System.out.println("---");
        christmasTree(4);
        System.out.println("---");
        christmasTree(10);
    }
}

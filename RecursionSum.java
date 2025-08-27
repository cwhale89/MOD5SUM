package recursion;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RecursionSum {

    public static int recursiveSum(int[] numbers, int index) {
        if (index == numbers.length) {
            return 0; 
        }
        return numbers[index] + recursiveSum(numbers, index + 1);
    }

    public static void main(String[] args) {
        int[] numbers = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter 5 integers to calculate their sum:");

            for (int i = 0; i < numbers.length; i++) {
                boolean valid = false;
                while (!valid) {
                    System.out.print("Enter number " + (i + 1) + ": ");
                    try {
                        numbers[i] = scanner.nextInt();
                        valid = true;
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter a valid integer.");
                        scanner.next();
                    }
                }
            }
        }

        int result = recursiveSum(numbers, 0);
        System.out.println("The recursive sum of the 5 numbers is: " + result);
    }
}

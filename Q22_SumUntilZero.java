import java.util.Scanner;

public class Q22_SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;

        System.out.println("Enter numbers to add. Enter 0 to stop.");
        int number = input.nextInt();

        while (number != 0) {
            sum += number;
            number = input.nextInt();
        }

        System.out.println("Total sum = " + sum);
        input.close();
    }
}

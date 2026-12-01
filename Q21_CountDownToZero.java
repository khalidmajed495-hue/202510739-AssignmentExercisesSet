import java.util.Scanner;

public class Q21_CountDownToZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number > 0) {
            while (number >= 0) {
                System.out.println(number);
                number--;
            }
        } else {
            System.out.println("Please enter a positive number.");
        }
        input.close();
    }
}

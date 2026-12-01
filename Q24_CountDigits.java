import java.util.Scanner;

public class Q24_CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number > 0) {
            int count = 0;
            while (number > 0) {
                count++;
                number /= 10;
            }
            System.out.println("Number of digits = " + count);
        } else {
            System.out.println("Please enter a positive integer.");
        }
        input.close();
    }
}

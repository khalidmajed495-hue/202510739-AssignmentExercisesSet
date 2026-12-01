import java.util.Scanner;

public class Q28_ItemPriceTotal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0;
        double price;

        do {
            System.out.print("Enter item price (-1 to finish): ");
            price = input.nextDouble();

            if (price != -1) {
                if (price >= 0) {
                    total += price;
                } else {
                    System.out.println("Enter a non-negative price or -1 to finish.");
                }
            }
        } while (price != -1);

        System.out.println("Total price = " + total);
        input.close();
    }
}

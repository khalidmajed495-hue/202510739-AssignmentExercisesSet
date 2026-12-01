public class Q32_LargestArrayValue {
    public static void main(String[] args) {
        int[] numbers = {14, 8, 52, 31, 20};
        int largest = numbers[0];

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Largest value = " + largest);
    }
}

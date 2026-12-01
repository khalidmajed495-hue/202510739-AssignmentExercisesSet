public class Q33_CountAbove50 {
    public static void main(String[] args) {
        int[] numbers = {25, 60, 75, 40, 90, 50, 55};
        int count = 0;

        for (int number : numbers) {
            if (number > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50 = " + count);
    }
}

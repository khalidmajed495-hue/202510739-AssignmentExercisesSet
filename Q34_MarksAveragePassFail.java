public class Q34_MarksAveragePassFail {
    public static void main(String[] args) {
        int[] marks = {75, 48, 90, 50, 35};
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        double average = (double) total / marks.length;
        System.out.println("Average = " + average);

        for (int mark : marks) {
            if (mark >= 50) {
                System.out.println(mark + ": Pass");
            } else {
                System.out.println(mark + ": Fail");
            }
        }
    }
}

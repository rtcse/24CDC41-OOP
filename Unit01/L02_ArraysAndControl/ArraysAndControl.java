public class ArraysAndControl {
    public static void main(String[] args) {
        int[] marks = {80, 65, 90, 65};
        int sum = 0, passed = 0;
        for (int m : marks) {
            sum += m;
            if (m >= 50) passed++;
        }
        double average = (double) sum / marks.length;
        char grade = average >= 80 ? 'A' : average >= 65 ? 'B' : 'C';
        switch (grade) {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Good"); break;
            default: System.out.println("Needs improvement");
        }
        System.out.printf("Average = %.2f; grade %c; passed = %d%n",
                average, grade, passed);
    }
}

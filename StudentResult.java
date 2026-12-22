
import java.util.*;

class StudentResult {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of subjects: ");
        int subjects = input.nextInt();

        int sum = 0;

        int i = 1;
        while (i <= subjects) {
            System.out.print("Enter marks for subject " + i + ": ");
            int mark = input.nextInt();

            sum = sum + mark;
            i++;
        }

        double percentage = sum / (double) subjects;
        String result;

        if (percentage >= 90)
            result = "A";
        else if (percentage >= 80)
            result = "B";
        else if (percentage >= 70)
            result = "C";
        else if (percentage >= 60)
            result = "D";
        else
            result = "F";

        System.out.println("\nTotal Marks: " + sum);
        System.out.printf("Average Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + result);

        input.close();
    }
}

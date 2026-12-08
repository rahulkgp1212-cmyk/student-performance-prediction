
import java.util.Scanner;

public class StudentPerformancePrediction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Attendance (%): ");
        int attendance = sc.nextInt();

        System.out.print("Enter Internal Marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter Study Hours per Day: ");
        int studyHours = sc.nextInt();

        double score = (attendance * 0.3) +
                (marks * 0.5) +
                (studyHours * 2);

        if(score >= 70)
            System.out.println("Prediction: Excellent Performance");
        else if(score >= 50)
            System.out.println("Prediction: Average Performance");
        else
            System.out.println("Prediction: Poor Performance");
    }
}
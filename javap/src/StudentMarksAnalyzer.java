import java.util.Scanner;

class StudentMarksAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        
        int[][] marks = new int[students][subjects];
        double[] studentAvg = new double[students];
        double[] subjectAvg = new double[subjects];
        
        // Input marks
        for (int i = 0; i < students; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }
        
        int highest = marks[0][0];
        int lowest = marks[0][0];
        
        // Calculate student averages and find highest/lowest
        for (int i = 0; i < students; i++) {
            int sum = 0;
            for (int j = 0; j < subjects; j++) {
                int m = marks[i][j];
                sum += m;
                if (m > highest) highest = m;
                if (m < lowest) lowest = m;
            }
            studentAvg[i] = (double) sum / subjects;
        }
        
        // Calculate subject averages
        for (int j = 0; j < subjects; j++) {
            int sum = 0;
            for (int i = 0; i < students; i++) {
                sum += marks[i][j];
            }
            subjectAvg[j] = (double) sum / students;
        }
        
        // Display results
        System.out.println("\n========== PROJECT 1: Student Marks Analyzer ==========");
        System.out.println("Student Averages:");
        for (int i = 0; i < students; i++) {
            System.out.printf("Student %d: %.2f%n", (i + 1), studentAvg[i]);
        }
        System.out.println("\nSubject Averages:");
        for (int j = 0; j < subjects; j++) {
            System.out.printf("Subject %d: %.2f%n", (j + 1), subjectAvg[j]);
        }
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println();

        sc.close();
    }
}
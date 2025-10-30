import java.util.Scanner;

class QuizScoreAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        
        int[][] scores = new int[students][subjects];
        
        System.out.println("Enter scores:");
        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("\n========== PROJECT 12: Quiz Score Analyzer ==========");
        System.out.println("Student-wise Analysis:");
        
        for (int i = 0; i < students; i++) {
            int total = 0;
            for (int j = 0; j < subjects; j++) {
                total += scores[i][j];
            }
            double average = total / (double) subjects;
            System.out.printf("Student %d - Total: %d, Average: %.2f%n", (i + 1), total, average);
        }
        
        System.out.println("\nSubject-wise Analysis:");
        for (int j = 0; j < subjects; j++) {
            int sum = 0;
            for (int i = 0; i < students; i++) {
                sum += scores[i][j];
            }
            double avgSubject = sum / (double) students;
            System.out.printf("Subject %d - Average: %.2f%n", (j + 1), avgSubject);
        }
        
        sc.close();
    }
}
import java.util.Scanner;

class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        // 2D Array: ID, Name, Salary
        String[][] employees = new String[n][3];
        
        System.out.println("Enter employee details:");
        for (int i = 0; i < n; i++) {
            System.out.print("Employee " + (i + 1) + " ID: ");
            employees[i][0] = sc.nextLine();
            System.out.print("Name: ");
            employees[i][1] = sc.nextLine();
            System.out.print("Salary: ");
            employees[i][2] = sc.nextLine();
        }
        
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += Double.parseDouble(employees[i][2]);
        }
        double avgSalary = sum / n;
        
        System.out.println("\n========== PROJECT 11: Employee Salary Calculator ==========");
        System.out.println("Average Salary: $" + avgSalary);
        
        System.out.println("\nEmployees earning above average:");
        for (int i = 0; i < n; i++) {
            double salary = Double.parseDouble(employees[i][2]);
            if (salary > avgSalary) {
                System.out.printf("ID: %s, Name: %s, Salary: $%s%n", employees[i][0], employees[i][1], employees[i][2]);
            }
        }
        
        System.out.println("\nEmployees earning below average:");
        for (int i = 0; i < n; i++) {
            double salary = Double.parseDouble(employees[i][2]);
            if (salary < avgSalary) {
                System.out.printf("ID: %s, Name: %s, Salary: $%s%n", employees[i][0], employees[i][1], employees[i][2]);
            }
        }
        System.out.println();

        sc.close();
    }
}
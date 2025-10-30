import java.util.Scanner;

class NameSorter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of people: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        // 2D Array: names and IDs
        String[][] data = new String[n][2];
        
        System.out.println("Enter names and IDs:");
        for (int i = 0; i < n; i++) {
            System.out.print("Name " + (i + 1) + ": ");
            data[i][0] = sc.nextLine();
            System.out.print("ID " + (i + 1) + ": ");
            data[i][1] = sc.nextLine();
        }
        
        System.out.println("\n========== PROJECT 7: Sorting Names ==========");
        System.out.println("Original Data:");
        printData(data);
        
        // Bubble sort by names
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (data[j][0].compareTo(data[j + 1][0]) > 0) {
                    String[] temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
        
        System.out.println("\nSorted Data (by names):");
        printData(data);
        System.out.println();
        sc.close();
    }
    
    static void printData(String[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Name: " + data[i][0] + ", ID: " + data[i][1]);
        }
    }
}
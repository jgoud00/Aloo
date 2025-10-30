import java.util.Scanner;

class DuplicateFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        
        int[][] arr = new int[rows][cols];
        
        System.out.println("Enter array elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("\n========== PROJECT 3: Duplicate Finder ==========");
        System.out.print("Duplicates found: ");
        boolean found = false;
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (isDuplicate(arr, i, j)) {
                    System.out.print(arr[i][j] + " ");
                    found = true;
                }
            }
        }
        
        if (!found) System.out.print("None");
        System.out.println("\n");
        sc.close();
    }
    
    static boolean isDuplicate(int[][] arr, int row, int col) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == arr[row][col]) count++;
                if (count > 1) return true;
            }
        }
        return false;
    }
    
}
import java.util.Scanner;


class ArrayReversal {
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
        
        System.out.println("\n========== PROJECT 4: Array Reversal ==========");
        System.out.println("Original Array:");
        printArray(arr);
        
        // Reverse rows
        for (int i = 0; i < rows / 2; i++) {
            int[] temp = arr[i];
            arr[i] = arr[rows - 1 - i];
            arr[rows - 1 - i] = temp;
        }
        
        System.out.println("\nReversed Array (rows reversed):");
        printArray(arr);
        System.out.println();

        sc.close();
    }
    
    static void printArray(int[][] arr) {
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
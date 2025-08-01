import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {
        print2DArray();
    }

    public static void print2DArray() {
        int matrix[][] = new int[3][3];
        int n = matrix.length;
        int m = matrix[0].length;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        search(matrix);
    }

    public static void search(int matrix[][]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter key: ");
        int key = sc.nextInt();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    System.out.println("key found at cell " + i + " " + j);
                }
            }
        }
    }

    public static void spiralPattern(int matrix[][]) {
        int startRow = 4;
        int startColumn = 4;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;
    }
}

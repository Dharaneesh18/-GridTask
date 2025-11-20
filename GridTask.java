import java.util.*;

public class GridTask {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 0;
        while (true) {
            try {
                System.out.print("Enter array size (for NxN array): ");
                n = Integer.parseInt(sc.nextLine());

                if (n <= 0) {
                    System.out.println("Please enter positive number only");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("Invalid number, try again");
            }
        }

        int[][] arr = new int[n][n];
        Random r = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = (r.nextInt(10) + 1) * 2;
            }
        }

        System.out.println("\nGenerated 2D array:");
        printGrid(arr, -1);

        int highlight = 0;
        while (true) {
            try {
                System.out.print("\nEnter a number to highlight (even number 2-20): ");
                highlight = Integer.parseInt(sc.nextLine());

                if (highlight < 2 || highlight > 20 || highlight % 2 != 0) {
                    System.out.println("Please enter only even number 2 to 20");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("Invalid input, try again");
            }
        }

        System.out.println("\nArray with " + highlight + " highlighted:");
        int count = printGrid(arr, highlight);

        System.out.println("\nNumber " + highlight + " appeared " + count + " time(s)");
    }

    static int printGrid(int[][] a, int mark) {
        int n = a.length;
        int count = 0;

        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (a[i][j] == mark) {
                    System.out.print("[" + a[i][j] + "] ");
                    count++;
                } else {
                    System.out.printf("%02d ", a[i][j]);
                }
            }
            System.out.println();
        }

        return count;
    }
}

import java.util.Scanner;

public class ArrayStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int max = arr[0];
        int maxIndex = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }
        double average = (double) sum / n;
        System.out.println("Total sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Maximum element: " + max + " at index " + maxIndex);
        System.out.println("Time complexity: O(n)");
        System.out.println("Space complexity: O(n)");

    }
}
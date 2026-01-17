public class FirstLastOccurrence {
    public static int firstOccurrence(int[] arr, int n, int target) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static int lastOccurrence(int[] arr, int n, int target) {
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2};
        int n = 6;
        int target = 2;
        System.out.println("First: " + firstOccurrence(arr, n, target));
        System.out.println("Last: " + lastOccurrence(arr, n, target));
    }
}
public class LinearCount {
    public static int countOccurrences(int[] arr, int n, int target) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 2};
        int n = 6;
        int target = 2;
        System.out.println("Occurrences: " + countOccurrences(arr, n, target));
    }
}
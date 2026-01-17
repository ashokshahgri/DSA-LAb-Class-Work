public class RecursiveBinarySearch {
    public static int recursiveBinary(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] > target) return recursiveBinary(arr, target, low, mid - 1);
        return recursiveBinary(arr, target, mid + 1, high);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = 5;
        System.out.println(recursiveBinary(arr, 3, 0, n - 1));
    }
}
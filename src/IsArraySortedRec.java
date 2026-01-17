public class IsArraySortedRec {
    public static boolean isSorted(int[] arr, int index, int n) {
        if (index == n - 1) return true;
        return arr[index] <= arr[index + 1] && isSorted(arr, index + 1, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = 5;
        System.out.println(isSorted(arr, 0, n));
    }
}
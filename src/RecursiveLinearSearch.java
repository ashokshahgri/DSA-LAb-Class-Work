public class RecursiveLinearSearch {
    public static int recursiveLinear(int[] arr, int target, int index, int n) {
        if (index == n) return -1;
        if (arr[index] == target) return index;
        return recursiveLinear(arr, target, index + 1, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = 5;
        System.out.println(recursiveLinear(arr, 3, 0, n));
    }
}
public class FirstOccurrenceRec {
    public static int firstOccurrence(int[] arr, int target, int index, int n) {
        if (index == n) return -1;
        if (arr[index] == target) return index;
        return firstOccurrence(arr, target, index + 1, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4};
        int n = 5;
        System.out.println(firstOccurrence(arr, 2, 0, n));
    }
}
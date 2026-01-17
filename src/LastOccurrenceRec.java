public class LastOccurrenceRec {
    public static int lastOccurrence(int[] arr, int target, int index) {
        if (index == -1) return -1;
        if (arr[index] == target) return index;
        return lastOccurrence(arr, target, index - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4};
        System.out.println(lastOccurrence(arr, 2, 4));
    }
}
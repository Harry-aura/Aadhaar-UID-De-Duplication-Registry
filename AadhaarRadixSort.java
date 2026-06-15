import java.util.Arrays;

public class AadhaarRadixSort {
    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    public static void radixSort(int[] arr, int maxDigits) {
        int exp = 1;
        for (int i = 0; i < maxDigits; i++) {
            countingSortByDigit(arr, exp);
            exp *= 10;
        }
    }

    public static void main(String[] args) {
        int[] uids = {384, 715, 826}; // 3-digit miniature subset example
        radixSort(uids, 3);
        System.out.println("Sorted Registry: " + Arrays.toString(uids));
    }
}
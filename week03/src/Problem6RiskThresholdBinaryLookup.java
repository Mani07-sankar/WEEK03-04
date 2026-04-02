import java.util.*;

public class Problem6RiskThresholdBinaryLookup {

    // 🔵 Linear Search (unsorted)
    public static int linearSearch(int[] arr, int target) {
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear: Found at index " + i);
                System.out.println("Comparisons: " + comparisons);
                return i;
            }
        }

        System.out.println("Linear: Not Found");
        System.out.println("Comparisons: " + comparisons);
        return -1;
    }

    // 🟢 Binary Search - Find insertion point
    public static int binaryInsertion(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                System.out.println("\nBinary: Exact match at index " + mid);
                System.out.println("Comparisons: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("\nBinary: Not Found");
        System.out.println("Insertion Point Index: " + low);
        System.out.println("Comparisons: " + comparisons);
        return low;
    }

    // 🔴 Floor (largest ≤ target)
    public static int floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                result = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    // 🔴 Ceiling (smallest ≥ target)
    public static int ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                result = arr[mid];
                high = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        int target = 30;

        // 🔹 Linear Search
        System.out.println("Linear Search:");
        linearSearch(risks, target);

        // 🔹 Binary Search (Insertion Point)
        int index = binaryInsertion(risks, target);

        // 🔹 Floor & Ceiling
        int f = floor(risks, target);
        int c = ceiling(risks, target);

        System.out.println("\nFloor of " + target + ": " + f);
        System.out.println("Ceiling of " + target + ": " + c);
    }
}
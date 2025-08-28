/**
 * Merge Sort Implementation in Java
 * 
 * Merge Sort is a divide-and-conquer algorithm that divides the input array
 * into two halves, recursively sorts both halves, and then merges the sorted
 * halves to produce the final sorted array.
 * 
 * Time Complexity: O(n log n) in all cases (best, average, worst)
 * Space Complexity: O(n) for the temporary arrays used during merging
 * 
 * @author Assistant
 */
public class MergeSort {
    
    /**
     * Main merge sort method that sorts an array using divide-and-conquer approach
     * 
     * @param arr The array to be sorted
     * @param left The starting index of the subarray to sort
     * @param right The ending index of the subarray to sort
     */
    public static void mergeSort(int[] arr, int left, int right) {
        // Base case: if left >= right, the subarray has 0 or 1 element (already sorted)
        if (left < right) {
            // Find the middle point to divide the array into two halves
            int mid = left + (right - left) / 2; // Prevents integer overflow
            
            // Recursively sort the first half
            mergeSort(arr, left, mid);
            
            // Recursively sort the second half
            mergeSort(arr, mid + 1, right);
            
            // Merge the two sorted halves
            merge(arr, left, mid, right);
        }
    }
    
    /**
     * Merges two sorted subarrays into one sorted array
     * 
     * @param arr The main array containing both subarrays
     * @param left The starting index of the first subarray
     * @param mid The ending index of the first subarray
     * @param right The ending index of the second subarray
     */
    private static void merge(int[] arr, int left, int mid, int right) {
        // Calculate sizes of the two subarrays to be merged
        int n1 = mid - left + 1;  // Size of left subarray
        int n2 = right - mid;     // Size of right subarray
        
        // Create temporary arrays for the two subarrays
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        // Copy data to temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }
        
        // Merge the temporary arrays back into arr[left..right]
        int i = 0;    // Initial index of first subarray
        int j = 0;    // Initial index of second subarray
        int k = left; // Initial index of merged subarray
        
        // Compare elements from both arrays and merge in sorted order
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        // Copy remaining elements of leftArray[], if any
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        
        // Copy remaining elements of rightArray[], if any
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
    
    /**
     * Convenience method to sort an entire array
     * 
     * @param arr The array to be sorted
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; // Array is already sorted or empty
        }
        mergeSort(arr, 0, arr.length - 1);
    }
    
    /**
     * Utility method to print an array
     * 
     * @param arr The array to print
     * @param message Optional message to display before the array
     */
    public static void printArray(int[] arr, String message) {
        if (message != null && !message.isEmpty()) {
            System.out.print(message + ": ");
        }
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    /**
     * Main method with example usage and test cases
     */
    public static void main(String[] args) {
        System.out.println("=== Merge Sort Implementation ===\n");
        
        // Test Case 1: Regular unsorted array
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90, 88, 76, 50, 42};
        System.out.println("Test Case 1: Regular Array");
        printArray(arr1, "Original array");
        sort(arr1);
        printArray(arr1, "Sorted array");
        System.out.println();
        
        // Test Case 2: Already sorted array
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Test Case 2: Already Sorted Array");
        printArray(arr2, "Original array");
        sort(arr2);
        printArray(arr2, "Sorted array");
        System.out.println();
        
        // Test Case 3: Reverse sorted array
        int[] arr3 = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        System.out.println("Test Case 3: Reverse Sorted Array");
        printArray(arr3, "Original array");
        sort(arr3);
        printArray(arr3, "Sorted array");
        System.out.println();
        
        // Test Case 4: Array with duplicates
        int[] arr4 = {5, 2, 8, 2, 9, 1, 5, 5, 3, 2};
        System.out.println("Test Case 4: Array with Duplicates");
        printArray(arr4, "Original array");
        sort(arr4);
        printArray(arr4, "Sorted array");
        System.out.println();
        
        // Test Case 5: Single element array
        int[] arr5 = {42};
        System.out.println("Test Case 5: Single Element Array");
        printArray(arr5, "Original array");
        sort(arr5);
        printArray(arr5, "Sorted array");
        System.out.println();
        
        // Test Case 6: Empty array
        int[] arr6 = {};
        System.out.println("Test Case 6: Empty Array");
        printArray(arr6, "Original array");
        sort(arr6);
        printArray(arr6, "Sorted array");
        System.out.println();
        
        // Performance demonstration with larger array
        System.out.println("Performance Test: Large Array (1000 elements)");
        int[] largeArray = generateRandomArray(1000, 1, 1000);
        
        long startTime = System.nanoTime();
        sort(largeArray);
        long endTime = System.nanoTime();
        
        double durationMs = (endTime - startTime) / 1_000_000.0;
        System.out.printf("Sorting 1000 elements took: %.2f ms%n", durationMs);
        System.out.println("First 10 elements of sorted array:");
        for (int i = 0; i < Math.min(10, largeArray.length); i++) {
            System.out.print(largeArray[i] + " ");
        }
        System.out.println("...");
    }
    
    /**
     * Utility method to generate a random array for testing
     * 
     * @param size The size of the array
     * @param min Minimum value for array elements
     * @param max Maximum value for array elements
     * @return A randomly generated array
     */
    private static int[] generateRandomArray(int size, int min, int max) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
        return arr;
    }
}
package com.nitish.array;

import java.util.Arrays;

public class Program11 {
    public static void main(String[] args) {
        int[] arr = {5,2,8,1,3};

        // 1. toString() - Print array
        System.out.println("toString: " + Arrays.toString(arr));

        // 2. sort() - Sort array
        int[] a1 = arr.clone();
        Arrays.sort(a1);
        System.out.println("sort: " + Arrays.toString(a1));

        // 3. binarySearch() - Search element in sorted array
        System.out.println("binarySearch: " + Arrays.binarySearch(a1, 5));

        // 4. equals() - Compare two arrays
        int[] a2 = {1, 2, 3, 5, 8};
        System.out.println("equals: " + Arrays.equals(a1, a2));

        // 5. fill() - Fill array with a value
        int[] a3 = new int[5];
        Arrays.fill(a3, 10);
        System.out.println("fill: " + Arrays.toString(a3));

        // 6. copyOf() - Copy array with specified length
        int[] a4 = Arrays.copyOf(arr, 7);
        System.out.println("copyOf: " + Arrays.toString(a4));

        // 7. copyOfRange() - Copy specific range
        int[] a5 = Arrays.copyOfRange(arr, 1, 4);
        System.out.println("copyOfRange: " + Arrays.toString(a5));

        // 8. compare() - Compare two arrays lexicographically
        System.out.println("compare: " + Arrays.compare(a1, a2));

        // 9. mismatch() - Find first mismatching index
        int[] a6 = {1, 2, 4, 5, 8};
        System.out.println("mismatch: " + Arrays.mismatch(a1, a6));

        // 10. deepToString() - Print multidimensional array
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println("deepToString: " + Arrays.deepToString(matrix));

        // 11. deepEquals() - Compare multidimensional arrays
        int[][] matrix2 = {{1, 2}, {3, 4}};
        System.out.println("deepEquals: " + Arrays.deepEquals(matrix, matrix2));

        // 12. hashCode() - Generate array hash code
        System.out.println("hashCode: " + Arrays.hashCode(arr));

        // 13. deepHashCode() - Hash code for multidimensional array
        System.out.println("deepHashCode: " + Arrays.deepHashCode(matrix));

        // 14. setAll() - Generate values using a function
        int[] a7 = new int[5];
        Arrays.setAll(a7, i -> i * 2);
        System.out.println("setAll: " + Arrays.toString(a7));

        // 15. parallelSetAll() - Generate values in parallel
        int[] a8 = new int[5];
        Arrays.parallelSetAll(a8, i -> i * 3);
        System.out.println("parallelSetAll: " + Arrays.toString(a8));

        // 16. parallelSort() - Sort array using parallel processing
        int[] a9 = {9, 4, 7, 2, 1};
        Arrays.parallelSort(a9);
        System.out.println("parallelSort: " + Arrays.toString(a9));

        // 17. stream() - Convert array into IntStream
        int sum = Arrays.stream(arr).sum();
        System.out.println("stream sum: " + sum);

        // 18. parallelPrefix() - Cumulative operation
        int[] a10 = {1, 2, 3, 4};
        Arrays.parallelPrefix(a10, (x, y) -> x + y);
        System.out.println("parallelPrefix: " + Arrays.toString(a10));

        // 19. compareUnsigned() - Compare arrays as unsigned integers
        byte[] b1 = {1, 2, 3};
        byte[] b2 = {1, 2, 4};
        System.out.println("compareUnsigned: " + Arrays.compareUnsigned(b1, b2));
    }
}

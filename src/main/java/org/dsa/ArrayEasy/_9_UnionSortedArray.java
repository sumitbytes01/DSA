
package org.dsa.ArrayEasy;

import java.util.Arrays;

public class _9_UnionSortedArray {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {2, 3, 4, 4, 5, 7, 9, 11};

        int m = arr1.length;
        int n = arr2.length;

        int[] arr3 = new int[m + n];

        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {

            int value;

            if (arr1[i] < arr2[j]) {
                value = arr1[i++];
            } else if (arr1[i] > arr2[j]) {
                value = arr2[j++];
            } else {
                value = arr1[i];
                i++;
                j++;
            }

            if (k == 0 || arr3[k - 1] != value) {
                arr3[k++] = value;
            }
        }

        while (i < m) {
            if (k == 0 || arr3[k - 1] != arr1[i]) {
                arr3[k++] = arr1[i];
            }
            i++;
        }

        while (j < n) {
            if (k == 0 || arr3[k - 1] != arr2[j]) {
                arr3[k++] = arr2[j];
            }
            j++;
        }

        System.out.println(
                Arrays.toString(Arrays.copyOf(arr3, k))
        );
    }
}

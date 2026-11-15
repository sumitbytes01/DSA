package atoz.beginnersproblem.sorting;

import java.util.Arrays;

public class BubbleSort {
    static void main() {
        int[] nums = {2, 5, 1, 9, 65, 21, 72, 1,6, 8};
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            boolean swapped = false;
            for (int j = 1; j < n - i; j++) {
                if (nums[j] < nums[j - 1]) {
                    int temp = nums[j - 1];
                    nums[j - 1] = nums[j];
                    nums[j] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    Arrays.stream(nums).forEach(System.out::println);
    }
}

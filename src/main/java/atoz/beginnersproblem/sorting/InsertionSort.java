package atoz.beginnersproblem.sorting;

import java.util.Arrays;

public class InsertionSort {
    static void main() {
        int[] nums = {2, 5, 1, 9, 65, 21, 72, 1,6, 8};
        // array is divided into sorted and unsorted parts
        // one element is picked from the unsorted array and put in the correct place of the sorted array
        for (int i = 1; i < nums.length; i++) {
            int temp = nums[i];
            int j = i-1;
            while(j>=0 && nums[j]>temp){
                nums[j+1] = nums[j];
                j--;
            }
            nums[j+1] = temp;
        }
        Arrays.stream(nums).forEach(System.out::println);
    }
}

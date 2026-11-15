package atoz.beginnersproblem.arrays.logicbuilding;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
    static void main() {
        int[] nums = {0, 0, 3, 3, 5, 6};
        int j = 0;
        for (int i = 1; i <nums.length; i++) {
            if(nums[i] != nums[j]){
                j++;
                nums[j] = nums[i];
            }
        }
        // until j+1 elements are all unique.
        Arrays.stream(nums).forEach(System.out::println);
    }
}

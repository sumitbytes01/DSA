package atoz.beginnersproblem.arrays.logicbuilding;

import java.util.Arrays;

public class MoveZeroesToEnd {
    static void main() {
        int[] nums = {0, 1, 4, 0, 5, 2};
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                if(i != j){
                    nums[j] = nums[i];
                    nums[i] = 0;
                }
                j++;
            }
        }
        Arrays.stream(nums).forEach(System.out::println);
    }
}

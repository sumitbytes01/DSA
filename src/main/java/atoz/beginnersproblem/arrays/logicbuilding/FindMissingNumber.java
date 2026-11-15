package atoz.beginnersproblem.arrays.logicbuilding;

import java.util.HashSet;
import java.util.Set;

public class FindMissingNumber {
    static void main() {
        int[] nums = {0, 2, 3, 1, 4};
        System.out.println(approach1(nums));
        nums = new int[] {0, 1, 2, 4, 5, 6};
        System.out.println(approach1(nums));

        nums = new int[] {0, 2, 3, 1, 4};
        System.out.println(approach2(nums));
        nums = new int[] {0, 1, 2, 4, 5, 6};
        System.out.println(approach2(nums));

        nums = new int[] {0, 2, 3, 1, 4};
        System.out.println(approach3(nums));
        nums = new int[] {0, 1, 2, 4, 5, 6};
        System.out.println(approach3(nums));
    }

    private static int approach3(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor = xor^nums[i]^i;
        }
        return xor;
    }

    private static int approach2(int[] nums) {
        int n = nums.length;
        int actualSum = n*(n+1)/2;
        int givenSum = 0;
        for(int num: nums){
            givenSum += num;
        }
        return actualSum-givenSum==0?n:actualSum-givenSum;
    }

    private static int approach1(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums)
            set.add(num);
        for(int i = 0; i<nums.length; i++){
            if(!set.contains(i))
                return i;
        }
    return nums.length;
    }
}

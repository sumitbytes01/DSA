package atoz.beginnersproblem.arrays.faqmedium;

import java.util.HashMap;
import java.util.Map;

public class MajorityElem1 {
    static void main() {
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(approach1(nums));

        nums = new int[]{7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(approach2(nums));

        nums = new int[]{7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(approach3(nums));
    }

    private static int approach3(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
            if(map.get(num)>n/2) {
                return num;
            }
        }
    return -1;
    }

    private static int approach2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        // moore's algo
        int elem = -1;
        int elemCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (elemCount == 0) {
                elem = nums[i];
                elemCount = 1;
            } else if (nums[i] == elem) {
                elemCount++;
            } else
                elemCount--;
        }
        // Phase 2: Verify candidate
        int count = 0;
        for (int num : nums) {
            if (num == elem) {
                count++;
            }
        }
    return count > nums.length / 2 ? elem : -1;
    }

    private static int approach1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int number = 0;
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j])
                    count++;
            }
            if (count > nums.length / 2) {
                number = nums[i];
                break;
            }
        }
        return number;
    }
}

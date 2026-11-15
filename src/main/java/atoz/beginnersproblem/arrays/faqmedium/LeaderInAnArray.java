package atoz.beginnersproblem.arrays.faqmedium;

import java.util.ArrayList;
import java.util.List;

public class LeaderInAnArray {
    static void main() {
        int[] nums = {1, 2, 5, 3, 1, 2};
        List<Integer> leaders = approach1(nums);
        leaders.forEach(System.out::println);

        leaders = approach2(nums);
        leaders.forEach(System.out::println);
    }

    private static List<Integer> approach2(int[] nums) {
        int maxNum = Integer.MIN_VALUE;
        List<Integer> leaders = new ArrayList<>();
        for(int i = nums.length-1; i>=0; i--){
            if(nums[i]>maxNum){
                leaders.add(nums[i]);
                maxNum = nums[i];
            }
        }
    return leaders.reversed();
    }

    private static List<Integer> approach1(int[] nums) {
        List<Integer> leaders = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            boolean flag = true;
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i]<nums[j]){
                    flag = false;
                }
            }
            if(flag)
                leaders.add(nums[i]);
        }
    return leaders;
    }
}

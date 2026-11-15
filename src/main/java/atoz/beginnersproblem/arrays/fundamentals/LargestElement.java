package atoz.beginnersproblem.arrays.fundamentals;

public class LargestElement {
    static void main() {
        int[] nums = {3, 3, 6, 1};
        System.out.println(approach1(nums));
    }

    private static int approach1(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        return max;
    }
}

package atoz.beginnersproblem.arrays.fundamentals;

public class LinerSearch {
    static void main() {
        int[] nums = {2, 3, 4, 5, 3};
        int target = 3;
        System.out.println(approach1(nums, target));
    }

    private static int approach1(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == target)
                return i;
        }
    return -1;
    }
}

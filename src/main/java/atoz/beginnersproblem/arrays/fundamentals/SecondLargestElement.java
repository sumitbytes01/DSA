package atoz.beginnersproblem.arrays.fundamentals;

public class SecondLargestElement {
    static void main() {
        int[] nums = {8, 8, 7, 6, 5};
        System.out.println(approach1(nums));
        nums = new int[] {10, 10, 10, 10, 10};
        System.out.println(approach1(nums));
    }

    private static int approach1(int[] nums) {
        int largestElem = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        boolean foundSecondLargest = false;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]>largestElem){
                secondLargest = largestElem;
                largestElem = nums[i];
            }
            else if(nums[i]>secondLargest && nums[i] != largestElem){
                secondLargest = nums[i];
                foundSecondLargest = true;
            }
        }
    return foundSecondLargest?secondLargest:-1;
    }
}

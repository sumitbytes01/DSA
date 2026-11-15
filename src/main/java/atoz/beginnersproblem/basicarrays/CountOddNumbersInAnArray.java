package atoz.beginnersproblem.basicarrays;

public class CountOddNumbersInAnArray {
    public static void main() {
        int[] nums = {1, 2, 3, 4, 5};
        int count = approach1(nums);
        System.out.println(count);
    }

    private static int approach1(int[] nums) {
        int count =0;
        for (int n: nums){
            if(n%2 != 0){
                count++;
            }
        }
    return count;
    }
}

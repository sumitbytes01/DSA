package atoz.beginnersproblem.basicarrays;

public class SumOfArrayElements {
    static void main() {
        int[] nums = {1, 2, 3, 4, 5};
        int sum = approach1(nums);
        System.out.println(sum);
    }

    private static int approach1(int[] nums) {
        int sum = 0;
        for(int num: nums){
            sum+= num;
        }
    return sum;
    }
}

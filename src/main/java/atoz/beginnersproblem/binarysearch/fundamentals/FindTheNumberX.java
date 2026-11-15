package atoz.beginnersproblem.binarysearch.fundamentals;

public class FindTheNumberX {
    static void main() {
        int[] nums = {-1,0,3,5,9,12};
        int target = 9;
        System.out.println(binarySearch(nums, target));
    }

    private static int binarySearch(int[] nums, int target) {
        int l = 0;
        int r = nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid] == target)
                return mid;
            else if (nums[mid] > target) {
                r = mid-1;
            }
            else
                l = mid+1;
        }
    return -1;
    }
}

package atoz.beginnersproblem.binarysearch.logicbuilding;

public class SearchInsertPosition {
    static void main() {
        int[] nums = {1, 3, 5, 6};
        int target = 5;
        // lower bound
        System.out.println(searchInsertPosition(nums, target));
    }

    private static int searchInsertPosition(int[] nums, int target) {
        int l = 0;
        int r = nums.length-1;
        int ans = nums.length;
        while (l<=r){
            int mid = l + (r-l)/2;
            if(nums[mid] >= target){
                r = mid-1;
                ans = mid;
            }
            else{
                l = mid+1;
            }
        }
    return ans;
    }
}

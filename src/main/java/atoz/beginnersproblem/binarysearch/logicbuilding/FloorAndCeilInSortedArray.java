package atoz.beginnersproblem.binarysearch.logicbuilding;

import java.util.Arrays;

public class FloorAndCeilInSortedArray {
    static void main() {
        int[] nums = {3, 4, 4, 7, 8, 10};
        int x= 5;
        // Output: 4 7
        Arrays.stream(findFloorAndCeil(nums, x)).forEach(System.out::println);
    }

    private static int[] findFloorAndCeil(int[] nums, int x) {
        int[] ans = {-1, -1};
        // floor
        int l = 0;
        int r = nums.length-1;
        while (l<=r){
            int mid = l +(r-l)/2;
            if(nums[mid] <= x){
                l = mid+1;
                ans[0] = nums[mid];
            }
            else{
                r = mid-1;
            }
        }
        // ceil - lower bound
        l = 0;
        r = nums.length-1;
        while (l<=r){
            int mid = l +(r-l)/2;
            if(nums[mid] >= x){
                r = mid-1;
                ans[1] = nums[mid];
            }
            else{
                l = mid+1;
            }
        }
    return ans;
    }
}

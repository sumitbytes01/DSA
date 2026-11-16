package atoz.beginnersproblem.binarysearch.logicbuilding;

import java.util.Arrays;

public class FirstAndLastOccurrence {
    static void main() {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        // Output: [3, 4]
        //int[] ans = {-1,-1};
        // <=x, >=x
        Arrays.stream(findFloorAndCeil(nums, target)).forEach(System.out::println);
    }

    private static int[] findFloorAndCeil(int[] nums, int x) {
        int[] ans = {-1, -1};
        // first
        int l = 0;
        int r = nums.length-1;
        while (l<=r){
            int mid = l +(r-l)/2;
            if(nums[mid] == x){
                r = mid-1;
                ans[0] = mid;
            }
            else if (nums[mid] < x){
                l = mid+1;
            }
            else
                r = mid-1;
        }
        // last index
        l = 0;
        r = nums.length-1;
        while (l<=r){
            int mid = l +(r-l)/2;
            if(nums[mid] == x){
                l = mid+1;
                ans[1] = mid;
            }
            else if (nums[mid] < x){
                l = mid+1;
            }
            else
                r = mid-1;
        }
        return ans;
    }
}

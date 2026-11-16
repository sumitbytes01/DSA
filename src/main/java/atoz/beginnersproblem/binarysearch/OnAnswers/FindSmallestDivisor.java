package atoz.beginnersproblem.binarysearch.OnAnswers;

import java.util.Arrays;

public class FindSmallestDivisor {
    static void main() {
        int[] nums = {1, 2, 3, 4, 5};
        int limit = 8;
        int ans = smallestDivisor(limit, nums);
        System.out.println(ans);
    }

    private static int smallestDivisor(int limit, int[] nums) {
        int l = 1;
        int r = Arrays.stream(nums).max().getAsInt();
        int ans = -1;
        while(l <= r){
            int mid = l+(r-l)/2;
            int sum = 0;
            for(int num: nums){
                sum = sum + (int)Math.ceil((double)num/mid);
            }
            if(sum<= limit){
                r = mid-1;
                ans = mid;
            }
            else
                l = mid+1;
        }
        return ans;
    }
}

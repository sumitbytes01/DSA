package atoz.beginnersproblem.binarysearch.fundamentals;

public class LowerBound {
    static void main() {
        int[] nums= {1,2,2,3};
        int x = 2;
        System.out.println(lowerBound(nums, x));
    }

    private static int lowerBound(int[] nums, int x) {
        int l = 0;
        int r = nums.length-1;
        int ans = nums.length;
        while (l <=r){
            int mid = l + (r- l)/2;
            if(nums[mid] >= x){
                ans = mid;
                r = mid-1;
            }
            else
                l = mid+1;
        }
    return ans;
    }
}

package atoz.beginnersproblem.binarysearch.OnAnswers;

public class FindSquareRoot {
    static void main() {

        // Input: n = 36
        // Output: 6
        int n = 36;
        // O(n)
        System.out.println(squareRootBruteForce(n));
        System.out.println(squareRootBruteForce(28));
        // O(log n)
        System.out.println(squareRootBinary(n));
        System.out.println(squareRootBinary(28));

    }

    private static int squareRootBinary(int n) {
        int l = 0;
        int r = n;
        int ans = -1;
        while (l<=r){
            int mid = l+(r-l)/2;
            long square = (long) mid*mid;
            if(square <= n) {
                ans = mid;
                l = mid+1;
            }
            else {
                r = mid-1;
            }
        }
    return ans;
    }

    private static int squareRootBruteForce(int n) {
        int ans = -1;
        for(int i = 0; i<=n; i++){
            if((long)i*i <= n)
                ans = i;
            else
                break;
        }
    return ans;
    }
}

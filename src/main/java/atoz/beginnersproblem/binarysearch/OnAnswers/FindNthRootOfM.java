package atoz.beginnersproblem.binarysearch.OnAnswers;

public class FindNthRootOfM {
    static void main() {
        // Input: N = 3, M = 27
        // Output: 3
        int n = 3, m = 27;
        System.out.println(nthRootOfM(m, n));
        System.out.println(nthRootOfMBinarySearch(m, n));
    }

    private static int nthRootOfMBinarySearch(int m, int n) {
        int l = 0;
        int r = m;
        while(l<=r){
            int mid = l +(r-l)/2;
            long ans = 1;
            for(int i = 0; i<n; i++){
                ans = ans*mid;
            }
            if(ans == m){
                return mid;
            }
            else if (ans<m) {
                l = mid+1;
            }
            else
                r = mid-1;

        }
    return -1;
    }

    private static int nthRootOfM(int m, int n) {
       for(int i = 1; i<=m; i++){
           long ans = 1;
           for (int j = 0; j < n; j++) {
               ans = ans*i;
               if(ans > m)
                   break;
           }
           if(ans > m)
               break;

           if(ans == m)
               return i;
       }
    return -1;
    }
}

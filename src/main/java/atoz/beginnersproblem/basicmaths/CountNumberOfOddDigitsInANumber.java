package atoz.beginnersproblem.basicmaths;

public class CountNumberOfOddDigitsInANumber {
    static void main() {
        int n = 45231;
        // Time complexity O(log n)
        // Space complexity O(1)
        int countOdd = approach1(n);
        System.out.println(countOdd);
    }

    private static int approach1(int n) {
        n = Math.abs(n);
        int count = 0;
        while(n != 0){
            int digit = n%10;
            if(digit%2 != 0)
                count++;
            n =n /10;
        }
    return count;
    }
}

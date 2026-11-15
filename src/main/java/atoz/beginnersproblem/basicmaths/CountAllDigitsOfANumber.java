package atoz.beginnersproblem.basicmaths;

public class CountAllDigitsOfANumber {
    static void main() {
        int n = 123;
        // TC = O(log10 n)
        // SC = O(1)
        int count = approach1(n);
        System.out.println(count);
        count = approach1(-123);
        System.out.println(count);

        count = approach2(-123);
        System.out.println(count);
    }

    private static int approach2(int n) {
        return (int) (Math.log10(Math.abs((long)n)) + 1);
    }

    private static int approach1(int n) {
        long num = Math.abs((long)n);
        if(num == 0)
            return 1;
        int count = 0;
        while(num != 0){
            count++;
            num = num/10;
        }
    return count;
    }
}

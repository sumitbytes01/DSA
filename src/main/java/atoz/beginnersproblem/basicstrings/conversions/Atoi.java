package atoz.beginnersproblem.basicstrings.conversions;

public class Atoi {
    static void main() {
        String str = " -12345";
        System.out.println(returnAtoi(str));
    }

    private static int returnAtoi(String str) {
        int n = str.length();
        long result = 0;
        int i = 0;
        while (i < n && str.charAt(i) == ' ') {
            i++;
        }

        int sign = 1;
        if (i < n && (str.charAt(i) == '+' || str.charAt(i) == '-')) {
            if (str.charAt(i) == '-')
                sign = -1;
            i++;
        }

        while (i < n && str.charAt(i) >= '0' && str.charAt(i) <= '9') {
            int digit = str.charAt(i) - '0';
            result = result * 10 + digit;
            i++;

            // Check after every digit and return a limit immediately.
            // This prevents a long input from building a huge number.
            long signedValue = sign * result;
            if (signedValue >= Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (signedValue <= Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }
        return sign* (int)result;
    }
}

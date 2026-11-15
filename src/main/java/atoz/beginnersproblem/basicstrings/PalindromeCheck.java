package atoz.beginnersproblem.basicstrings;

public class PalindromeCheck {
    static void main() {
        String s = "hannah";
        boolean isPalindrome = approach1(s);
        System.out.println(isPalindrome);

        isPalindrome = approach2(s);
        System.out.println(isPalindrome);
    }

    private static boolean approach2(String s) {
        int r = 0;
        int l = s.length() - 1;
        while (l <= r) {
            if(s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }

    private static boolean approach1(String s) {
        char[] charStr = s.toCharArray();
        int r = 0;
        int l = s.length() - 1;
        while (l <= r) {
            char temp = charStr[l];
            charStr[l] = charStr[r];
            charStr[r] = temp;
            l++;
            r--;
        }
        return String.valueOf(charStr).equals(s);
    }
}

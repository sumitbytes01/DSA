package atoz.beginnersproblem.basicstrings.substring;

public class LongestPalindromeInString {
    static void main() {
        String str = "babad";
        System.out.println(bruteForce(str));
        System.out.println(expandAroundCenter(str));
        str = "cbbd";
        System.out.println(bruteForce(str));
        System.out.println(expandAroundCenter(str));
    }

    private static String expandAroundCenter(String str) {
        int bestStart = 0;
        int bestLength = 0;
        for (int i = 0; i < str.length(); i++) {
            // odd length
            int[] odd = expand(str, i, i);
            // even length
            int[] even = expand(str, i, i+1);

            int[] candidate = odd[1]>=even[1]?odd:even;

            if(candidate[1] > bestLength){
                bestStart = candidate[0];
                bestLength = candidate[1];
            }
        }
    return str.substring(bestStart, bestStart+bestLength);
    }

    private static int[] expand(String str, int left, int right) {
            while(left>=0 && right<str.length() && str.charAt(left) == str.charAt(right)){
                left --;
                right ++;
            }
            return new int[]{left+1, right-left-1};
    }

    private static String bruteForce(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        String maxLenSubstring =  str.substring(0, 1);
        for(int i = 0; i< str.length(); i++){
            for (int j = i+1; j <=str.length() ; j++) {
                String str1 = str.substring(i,j);
                if(str1.equals(new StringBuilder(str1).reverse().toString())) {
                    if (str1.length() > maxLenSubstring.length())
                        maxLenSubstring = str1;
                }
            }
        }
        return maxLenSubstring;
    }
}

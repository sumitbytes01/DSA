package atoz.beginnersproblem.basicstrings;

public class ReverseString {
    static void main() {

        // Input : s = ["h", "e" ,"l" ,"l" ,"o"]
        // Output : ["o", "l", "l", "e", "h"]
        String[] str = {"h", "e" ,"l" ,"l" ,"o"};
        approach1(str);
        String result = String.join("", str);
        System.out.println(result);
    }

    private static void approach1(String[] str) {
        int l = 0;
        int r = str.length-1;
        while(l<=r){
            String temp = str[l];
            str[l] = str[r];
            str[r] = temp;
            l++;
            r--;
        }
    }
}

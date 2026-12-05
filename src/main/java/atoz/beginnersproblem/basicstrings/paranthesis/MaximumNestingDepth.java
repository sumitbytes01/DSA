package atoz.beginnersproblem.basicstrings.paranthesis;

public class MaximumNestingDepth {
    static void main() {
        String s = "(1+(2*3)+((8)/4))+1";
        System.out.println(maxDepth(s));
        s = "(1)+((2))+(((3)))";
        System.out.println(maxDepth(s));
    }

    private static int maxDepth(String s) {
        int counter = 0;
        int maxDepth = 0;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '('){
                counter++;
                maxDepth = Math.max(maxDepth, counter);
            }
            else if(s.charAt(i) == ')'){
                counter--;
            }
        }
    return maxDepth;
    }
}

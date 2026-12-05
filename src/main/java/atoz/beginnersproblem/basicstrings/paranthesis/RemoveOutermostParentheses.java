package atoz.beginnersproblem.basicstrings.paranthesis;

public class RemoveOutermostParentheses {
    static void main() {
        // TC: O(n)
        String str  = "(()())()(())";
        StringBuilder result = new StringBuilder();
        int counter = 0;
        for(int i =0; i< str.length(); i++){
            if(str.charAt(i) == '('){
                if(counter!= 0){
                    result.append('(');
                }
                counter++;
            }
            else if(str.charAt(i) == ')'){
                counter--;
                if(counter!= 0){
                    result.append(')');
                }
            }
        }
        System.out.println(result);
    }
}

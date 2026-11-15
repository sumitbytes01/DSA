package atoz.beginnersproblem.basicrecursion;

public class FactorialOfAGivenNumber {
    static void main() {
        int ans = factorial(5);
        System.out.println(ans);
    }

    private static int factorial(int num) {
        if(num ==0 || num == 1)
            return 1;
        return num*factorial(num-1);
    }
}

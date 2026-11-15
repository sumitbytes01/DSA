package atoz.beginnersproblem.basicrecursion;

public class SumOfFirstNNumbers {
    static void main() {
        int sum = sumOfFirstNNumbers(10);
        System.out.println(sum);
    }

    private static int sumOfFirstNNumbers(int num) {
        if(num == 0)
            return 0;
        return num + sumOfFirstNNumbers(num-1);
    }
}

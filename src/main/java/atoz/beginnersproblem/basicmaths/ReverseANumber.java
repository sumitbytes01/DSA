package atoz.beginnersproblem.basicmaths;

public class ReverseANumber {
    static void main() {
        int n = 12345;
        int reversedNum = approach1(n);
        System.out.println(reversedNum);
    }

    private static int approach1(int n) {
        int revNum = 0;
        while (n != 0){
            int digit = n%10;
            revNum = revNum*10 + digit;
            n = n/10;
        }
        System.out.println();
    return revNum;
    }
}

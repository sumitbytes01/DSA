package atoz.beginnersproblem.patterns;

public class Pattern2 {
    static void main() {
        int num = 5;
        for (int i = 0; i < num; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

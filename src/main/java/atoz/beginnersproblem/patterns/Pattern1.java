package atoz.beginnersproblem.patterns;

public class Pattern1 {
    static void main() {
        int num = 5;
        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

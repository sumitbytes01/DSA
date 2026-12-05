    package atoz.beginnersproblem.bitmanipulation;

    public class DecimalToBinaryToDecimal {
        static void main() {
            // decimal to binary
            System.out.println(decimalToBinary());

            // binary to decimal
            System.out.println(binaryToDecimal());

        }

        private static int binaryToDecimal() {
            // Time Complexity	O(log₁₀ n)
            // Space Complexity	O(1)
            int binaryNum = 1101;
            int pow2 = 1;
            int decimalNum = 0;
            while (binaryNum != 0) {
                int digit = binaryNum % 10;
                decimalNum = decimalNum + digit * pow2;
                pow2 = pow2 * 2;
                binaryNum = binaryNum / 10;
            }
            return decimalNum;
        }

        private static String decimalToBinary() {
            // TC - O(log2n)
            // SC - O(log2n)
            int decimalNum = 13;
            StringBuilder binaryNum = new StringBuilder();
            while (decimalNum != 0) {
                if (decimalNum % 2 == 1) {
                    binaryNum.append(1);
                } else
                    binaryNum.append(0);
                decimalNum = decimalNum / 2;
            }
            return binaryNum.reverse().toString();
        }
    }

package atoz.beginnersproblem.bitmanipulation;

public class TwosComplement {
    static void main() {
        int num = 13;
        StringBuilder binaryNum = new StringBuilder();
        while(num != 0){
            if(num % 2 == 1)
                binaryNum.append(1);
            else binaryNum.append(0);
            num = num/2;
        }
        binaryNum.reverse();
        System.out.println(binaryNum); // 1101
        StringBuilder onesComplement = new StringBuilder();
        for(int i = 0; i<binaryNum.length(); i++) {
            if(binaryNum.charAt(i) == '1')
                onesComplement.append(0);
            else
                onesComplement.append(1);
        }
        System.out.println(onesComplement);
        System.out.println(Integer.parseInt(onesComplement.toString()) & 1);
    }
}

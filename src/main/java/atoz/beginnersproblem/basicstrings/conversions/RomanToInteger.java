package atoz.beginnersproblem.basicstrings.conversions;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    static void main() {
        String str = "XLII";
        System.out.println(romanToInt(str));
    }

    private static int romanToInt(String str) {
        int result = 0;
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            int currentIntVal = map.get(currentChar);
            //result = result+currentIntVal;
            if(i+1< str.length() && currentIntVal < map.get(str.charAt(i+1))){
                result = result - map.get(str.charAt(i)) + map.get(str.charAt(i+1));
                i = i+1;
            }
            else{
                result = result + map.get(str.charAt(i));
            }

        }
        return result;
    }
}

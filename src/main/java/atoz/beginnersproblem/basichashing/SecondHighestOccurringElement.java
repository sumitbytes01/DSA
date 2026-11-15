package atoz.beginnersproblem.basichashing;

import java.util.HashMap;
import java.util.Map;

public class SecondHighestOccurringElement {
    static void main() {
        int[] arr = {1, 2, 2, 3, 3, 3};
        int highestFreq = -1;
        int secondHighestFreq = -1;
        int highestFreqNum = -1;
        int secondHighestFreqNum = -1;

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            freqMap.put(arr[i], freqMap.getOrDefault(arr[i], 0)+1);
        }
        for(Map.Entry<Integer, Integer> e: freqMap.entrySet()){
            if(e.getValue()>highestFreq){
                secondHighestFreq = highestFreq;
                secondHighestFreqNum = highestFreqNum;
                highestFreq = e.getValue();
                highestFreqNum = e.getKey();
            }
            else if(e.getValue() == highestFreq){
                highestFreqNum = Math.max(e.getKey(), highestFreqNum);
            }
            else if (e.getValue()>secondHighestFreq && e.getValue() != highestFreq) {
                secondHighestFreq = e.getValue();
                secondHighestFreqNum = e.getKey();
            }
            else if(e.getValue() == secondHighestFreq){
                secondHighestFreqNum = Math.max(e.getKey(), secondHighestFreqNum);
            }

        }
        System.out.println(secondHighestFreqNum);
    }
}

package atoz.beginnersproblem.basichashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HighestOccurringElementInAnArray {
    static void main() {
        int[] arr = {4, 1, 4, 2, 1};

        // Time: O(n + m), where m is the maximum element.
        // Space: O(m).
        int num = approach1(arr);
        System.out.println(num);

        num = approach2(arr);
        System.out.println(num);
    }

    private static int approach2(int[] arr) {
        int highestOccrElem = -1;
        int highestOccrFreq = -1;
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            freqMap.put(arr[i], freqMap.getOrDefault(arr[i], 0)+1);
            if(freqMap.get(arr[i]) > highestOccrFreq) {
                highestOccrFreq = freqMap.get(arr[i]);
                highestOccrElem = arr[i];
            }
            // tie-breaker
            else if (freqMap.get(arr[i]) == highestOccrFreq) {
                highestOccrElem = Math.max(arr[i], highestOccrElem);
            }

        }
        return highestOccrElem;
    }

    private static int approach1(int[] arr) {
        if(arr.length == 0)
            return -1;
        int maxElem = Arrays.stream(arr).max().getAsInt();
        int highestFreqNum = -1;
        int highestFreq = -1;
        int[] nums = new int[maxElem + 1];
        for (int n : arr) {
            nums[n]++;
            if (nums[n] > highestFreq) {
                highestFreq = nums[n];
                highestFreqNum = n;
            }
            else if(nums[n] == highestFreq) {
                highestFreqNum = Math.max(highestFreqNum, n);
            }
        }
        return highestFreqNum;
    }
}
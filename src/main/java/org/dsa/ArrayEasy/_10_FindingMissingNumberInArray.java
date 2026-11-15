package org.dsa.ArrayEasy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class _10_FindingMissingNumberInArray {
    public static void main(String[] args) {
        int array[] = {0,1, 2, 4, 5};
        System.out.println(approach1(array));
        System.out.println(approach2(array));
        System.out.println(approach3(array));
        
    }

    private static int approach3(int[] nums) {
        int xor = nums.length;
        for(int i = 0; i<nums.length; i++){
            xor = xor^i^nums[i];
        }
        return xor;
    }

    private static int approach2(int[] nums) {
        HashSet<Integer> hash = new HashSet();
        for(int num: nums){
            hash.add(num);
        }
        for(int i = 0; i< nums.length; i++){
            if(!hash.contains(i))
                return i;
        }
        return nums.length;
    }

    private static int approach1(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0; i<nums.length; i++){
            if(nums[i] != i)
                return i;
        }
        return nums.length;
    }
}

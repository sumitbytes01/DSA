package org.dsa.ArrayEasy;

import java.util.Arrays;

public class _8_MoveZeroesToEnd {
    public static void main(String[] args) {
        int[] input = {1 ,0 ,2 ,3 ,0 ,4 ,0 ,1};
        int j = 0;
        for(int i = 0; i<input.length; i++){
            if(input[i] != 0){
                int temp = input[i];
                input[i] = input[j];
                input[j] = temp;
                j++;
            }
        }
    for(int num: input){
        System.out.println(num+ " ");
    }
    }
}

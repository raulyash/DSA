package com.dsa.twopointers;

import java.util.Arrays;

public class RemoveDuplicates3 {

    public static void removeDuplicates(int[] arr){
        int compPointer = 3;
        for(int read=3; read<arr.length; read++){
            if(arr[read] != arr[compPointer-3]){
                arr[compPointer] = arr[read];
                compPointer++;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,1,1,1,1,2,2,2,2,2,3,3,3,4,4,4,4,4};
        removeDuplicates(arr);
        System.out.println(Arrays.toString(arr));
    }
    
}

package com.dsa.twopointers;

import java.util.Arrays;

public class RemoveDuplicate {

    public static void removeDuplicates(int[] arr){
        int write = 1;

        for(int read = 1; read <= arr.length-1; read++){
            if(arr[read-1]!=arr[read]){
                arr[write] = arr[read];
                write++;
            }
        }
        System.out.println("write :: " + write);
        
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2};
        removeDuplicates(arr);
        System.out.println(Arrays.toString(arr));    
    }
    
}

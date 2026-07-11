package com.dsa.twopointers;

import java.util.Arrays;

public class MoveZeros {

    public static void moveZeros(int[] arr){
        int write = 0;
        for(int read=0; read<arr.length; read++){
            if(arr[read]!=0){
                arr[write] = arr[read];
                write++;
            }
        }

        // logic to update zeros at last
        for(int start=write; start<=arr.length-1; start++){
            arr[start] = 0;
        }

        System.out.println(Arrays.toString(arr));

    }
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};
        moveZeros(arr);
    }
    
}

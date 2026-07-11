package com.dsa.twopointers;

import java.util.Arrays;

public class RemoveDuplicates2 {

    public static int removeDuplicates(int[] arr) {
        int write = 2;
        for(int read=2; read<arr.length; read++){
            if(arr[read]!=arr[write-2]){
                arr[write]=arr[read];
                write++;
            }
        }
        return write;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 2, 2, 3 };
        removeDuplicates(arr);
    }

}

package com.dsa.twopointers;

import java.util.Arrays;

public class RemoveElements {

    public static int removeElements(int[] arr, int val){
        int k = 0;
        for(int read = 0; read < arr.length; read++){
            if(arr[read]!=val){
                arr[k] = arr[read];
                k++;
            }
        }
        System.out.println(Arrays.toString(arr));
        return k;
    } 

    public static void main(String[] args) {
        int[] arr = {1,2,2,3};
        removeElements(arr, 1);
    }
    
}

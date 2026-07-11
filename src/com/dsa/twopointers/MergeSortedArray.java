package com.dsa.twopointers;

import java.util.Arrays;

public class MergeSortedArray {

    public static void mergeSortedArray(int[] arr1, int m, int[] arr2, int n){
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        // 1 2 2 3 5 6 7
        //   i 
        //   k
        // 2 5 6 7
        // j

        while(i>=0 && j>=0){
            if(arr1[i]>arr2[j]){
                arr1[k] = arr1[i];
                i--;
            } else {
                arr1[k] = arr2[j];
                j--;
            }
            k--;
        }

        while(j>=0){
            arr1[k] = arr2[j];
            k--;
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,3,0,0,0,0};
        int[] arr2 = {2,5,6,7};
        mergeSortedArray(arr1,3, arr2, 4);
        System.out.println(Arrays.toString(arr1));

    }
    
}

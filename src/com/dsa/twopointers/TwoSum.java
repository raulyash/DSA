package com.dsa.twopointers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] twoSum(int[] arr, int target){
    Map<Integer, Integer> map = new HashMap<>();
    System.out.println("map :: " + map);
    int i = 0;
    int num = 0;
    while(i<arr.length){
        num = target - arr[i];
        if(map.get(num)!=null){
            return new int[]{map.get(num), i};
        } else {
            map.put(arr[i], i);
        }
        i++;
    }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {2,7,11,15};
        System.out.println(Arrays.toString(twoSum(arr, 26)));
    }
    
}

package com.dsa.twopointers;

public class ValidPalindrome3 {

    public static boolean palindromeHelper(int start, int end, String s){
        while (start<end) {
            if(s.charAt(start)!= s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean validPalindrome(String s){
        int start = 0;
        int end = s.length() - 1;
        while(start<end){
            if(s.charAt(start) != s.charAt(end)){
                return palindromeHelper(start+1, end, s) || palindromeHelper(start, end-1, s);
            } else {
                start++;
                end--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "abacbca";
        System.out.println(validPalindrome(s));
    }
    
}

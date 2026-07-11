package com.dsa.twopointers;

public class ValidPalindrome2 {

    public static boolean isValidPalin(String s){
        int start = 0;
        int end = s.length() - 1;

        while(start<end){
            if(Character.isLetterOrDigit(start)){
                start++;
                continue;
            }

            if(Character.isLetterOrDigit(end)){
                end--;
                continue;
            }

            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        isValidPalin(s);
    }
}

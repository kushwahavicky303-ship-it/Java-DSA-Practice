package Strings.Stringbasics;

public class Palindrome1 {
    public static void main(String args[]){
        String s = "malayalam";
        int i=0;
        int j= s.length()-1;
        boolean isPalindrome = true;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                isPalindrome = false;
            }
            i++;
            j--;
        }
        System.out.println(isPalindrome);
    }
}

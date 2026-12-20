package Strings.Stringbasics;

public class Vowels {
    public static void main(String args[]){
        System.out.println("finds vowels in a String");
        String s = "anbcvdcsaeloiii";
        int count = 0;
        for(int i=0; i<s.length(); i++){
            char x = s.charAt(i);
            if(x=='a' ||x=='e' ||x=='i' ||x=='o' ||x=='u'){
                count++;
            }
        }
        System.out.println("Vowels: " +count);
    }
}

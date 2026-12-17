package Strings;

public class consonentVowels {
    public static void main(String args[]){
        System.out.println("Finding vowels and consonents: ");
        String str = "Java Programming";
        int vowels = 0;
        int consonents = 0;
        for(int i=0; i<str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(ch>='a' && ch<='z'){
                if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u'){
                    vowels++;
                }
                else{
                    consonents++;
                }
            }
        }
        System.out.println("vowels: " +vowels);
        System.out.println("consonents: " +consonents);
    }
}
